package com.cnatii.mom.third.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;
import com.cnatii.mom.third.service.HistoryLogService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.rest.RestStatus;
import org.elasticsearch.script.Script;
import org.elasticsearch.script.ScriptType;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class HistoryLogServiceImpl implements HistoryLogService {
    @Resource
    RestHighLevelClient restHighLevelClient;
    @Resource
    public EsIndexConfig esIndexConfig;

    @Override
    public List<UserUsedDailyAddDto> getHistoryLogStatistics(LocalDate date) throws IOException {
        // 构建查询条件
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        ZonedDateTime today = date.atStartOfDay(ZoneOffset.ofHours(8));
        //转化当天的开始时间戳
        long startTime = today.toInstant().toEpochMilli();
        long endTime = today.plusDays(1).toInstant().toEpochMilli();

        boolQuery.filter(QueryBuilders.rangeQuery("operTime").from(startTime).to(endTime));
//        if (StringUtils.isNotBlank(tenantId)) {
//            boolQuery.filter(QueryBuilders.termQuery("tenantId.keyword", tenantId));
//        }
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        sourceBuilder.query(boolQuery);

        // 使用 script 源拼接 title 和 functionPath
        Script script = new Script(ScriptType.INLINE, "painless",
                "doc['username.keyword'].value " +
                        "+ '-' + doc['operName.keyword'].value " +
                        "+ '-' + doc['tenantId.keyword'].value" +
                        "+ '-' + doc['userType.keyword'].value", Collections.emptyMap());

//        // 构造聚合条件
        sourceBuilder.aggregation(AggregationBuilders.terms("functionPath")
                .field("functionPath.keyword")
                .size(10000)
                .subAggregation(AggregationBuilders.terms("userinfo")
                        .script(script)
                        .size(10000))
                .subAggregation(AggregationBuilders.terms("title").field("title.keyword")));

        SearchRequest searchRequest = new SearchRequest(esIndexConfig.getHistoryLogIndex(date));
        // 设置返回结果大小为0，只获取聚合结果
        sourceBuilder.size(0);
        searchRequest.source(sourceBuilder);
        SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        if (searchResponse.status() != RestStatus.OK) {
            log.info("ES查询错误：{}", searchResponse);
        }
        Aggregations aggregations = searchResponse.getAggregations();
        if (aggregations == null) {
            return new ArrayList<>();
        }
        List<UserUsedDailyAddDto> list = new ArrayList<>();
        Terms functionPathTerms = aggregations.get("functionPath");
        for (Terms.Bucket functionPathBucket : functionPathTerms.getBuckets()) {
            String functionPath = functionPathBucket.getKeyAsString();
            if (functionPath.contains(":")) {
                functionPath = functionPath.replaceAll(":", "/");
            }
            if (!functionPath.startsWith("/")) {
                functionPath = "/" + functionPath;
            }
            String title = getBucketString(functionPathBucket, "title");
            Terms userinfoTerms = functionPathBucket.getAggregations().get("userinfo");
            for (Terms.Bucket bucket : userinfoTerms.getBuckets()) {
                String userinfo = bucket.getKeyAsString();
                String[] split = userinfo.split("-");
                String workNo = split[0];
                String operName = split[1];
                String tenantId = split[2];
                String userType = split[3];
                long docCount = bucket.getDocCount();
                UserUsedDailyAddDto build = UserUsedDailyAddDto.builder()
                        .userName(operName)
                        .workNo(workNo)
                        .functionName(title)
                        .functionPath(functionPath)
                        .clickFrequency(Math.toIntExact(docCount))
                        .usedDate(date)
                        .build();
                build.setTenantId(tenantId);
                if (StringUtils.isNotEmpty(userType)) {
                    build.setUserType(Integer.parseInt(userType));
                }
                list.add(build);
            }
        }
        return list;
    }

    private static String getBucketString(Terms.Bucket bucket, String key) {
        List<? extends Terms.Bucket> moduleNameList = ((Terms) bucket.getAggregations().get(key)).getBuckets();
        String moduleName = "";
        if (CollUtil.isNotEmpty(moduleNameList)) {
            moduleName = moduleNameList.get(0).getKeyAsString();
        }
        return moduleName;
    }
}
