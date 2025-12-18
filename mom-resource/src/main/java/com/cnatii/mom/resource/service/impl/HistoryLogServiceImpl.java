package com.cnatii.mom.resource.service.impl;

import com.cnatii.mom.resource.service.IHistoryLogService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Slf4j
@RequiredArgsConstructor
@Service
public class HistoryLogServiceImpl implements IHistoryLogService {
    @Resource
    RestHighLevelClient restHighLevelClient;

    @Override
    public void getHistoryLogStatistics() throws IOException {

        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        sourceBuilder.query(buildQuery());
        // 构造聚合条件
        sourceBuilder.aggregation(AggregationBuilders.terms("username")
                .field("username.keyword")
                .size(Integer.MAX_VALUE)
                .subAggregation(AggregationBuilders.terms("title").field("title.keyword")
                        .size(Integer.MAX_VALUE))
                .subAggregation(AggregationBuilders.terms("operName").field("operName.keyword")));

        SearchRequest searchRequest = new SearchRequest("mes_gmom_dev_history_log_*");
        // 设置返回结果大小为0，只获取聚合结果
        sourceBuilder.size(0);

        searchRequest.source(sourceBuilder);
        SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        Aggregations aggregations = searchResponse.getAggregations();
        if (aggregations == null) {
            return;
        }
        Terms accountTerms = aggregations.get("username");
        for (Terms.Bucket accountBucket : accountTerms.getBuckets()) {
            String account = accountBucket.getKeyAsString();
            String operName = ((Terms) accountBucket.getAggregations().get("operName")).getBuckets().get(0).getKeyAsString();
            Terms titleTerms = accountBucket.getAggregations().get("title");

            for (Terms.Bucket bucket : titleTerms.getBuckets()) {
                String title = bucket.getKeyAsString();
                long docCount = bucket.getDocCount();
            }
        }

    }

    private static BoolQueryBuilder buildQuery() {
        // 构建查询条件
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        // 添加 operTime 查询条件
        long startTime = 1725663914335L; // 示例起始时间
        long endTime = 1725663914335L + 24 * 60 * 60 * 1000; // 示例结束时间
        boolQuery.filter(QueryBuilders.rangeQuery("operTime").from(startTime).to(endTime));
        return boolQuery;
    }
}
