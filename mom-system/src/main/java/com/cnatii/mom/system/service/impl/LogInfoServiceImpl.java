package com.cnatii.mom.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.common.log.constant.LogConstant;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.system.service.LogInfoService;
import com.cnatii.mom.system.service.SystemFunctionMenuMapService;
import com.cnatii.mom.system.vo.export.OperateLogVo;
import com.cnatii.mom.system.vo.query.LogQueryVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.elasticsearch.action.search.ClearScrollRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.search.SearchScrollRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.Scroll;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.rmi.ServerException;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 日志信息服务impl
 *
 * @author WangY
 * @date 2024/10/09
 */
@Service
@Slf4j
public class LogInfoServiceImpl implements LogInfoService {


    @Resource
    RestHighLevelClient restHighLevelClient;

    @Resource
    public EsIndexConfig esIndexConfig;
    @Resource
    private SystemFunctionMenuMapService mapService;

    /**
     * 查询登录日志
     *
     * @param queryVo 查询vo
     * @return {@link Object }
     */
    @Override
    public RestResult<Object> queryLoginLog(LogQueryVo queryVo) throws IOException {
        //确认索引
        SearchRequest searchRequest = new SearchRequest(esIndexConfig.getIndexName() + LogConstant.LOGGIN_LOG_INDEX + "_*");
        //需要跳过的文档数量
        int from = queryVo.getSize() * (queryVo.getIndex() - 1);
        int size = queryVo.getSize();
        // 构建查询条件
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        //工号和姓名
        if (StrUtil.isNotBlank(queryVo.getWorkNoName())) {
            boolQuery.must(QueryBuilders.matchQuery("workNoName", queryVo.getWorkNoName()));
        }
        //客户端
        if (StrUtil.isNotBlank(queryVo.getClientId())) {
            boolQuery.must(QueryBuilders.termQuery("clientId", queryVo.getClientId()));
        }
        //操作日期
        if (CollUtil.isNotEmpty(queryVo.getOperateTimeSpace())) {
            long startTime = queryVo.getOperateTimeSpace().get(0).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            long endTime = queryVo.getOperateTimeSpace().get(1).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            boolQuery.must(QueryBuilders.rangeQuery("loginTime").from(startTime).to(endTime));
        }
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        sourceBuilder.query(boolQuery).from(from).size(size);
        //执行查询
        searchRequest.source(sourceBuilder);
        SearchResponse response = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        SearchHit[] hits = response.getHits().getHits();
        if (ArrayUtil.isEmpty(hits)) {
            return RestResult.success(null);
        }
        long count = response.getHits().getTotalHits().value;
        long total = count / queryVo.getSize();
        total = count % queryVo.getSize() == 0 ? total : total + 1;
        JSONArray returnArray = new JSONArray();
        for (SearchHit hit : hits) {
            Map<String, Object> sourceAsMap = hit.getSourceAsMap();
            JSONObject tmpObj = new JSONObject();
            tmpObj.put("user", sourceAsMap.getOrDefault("userName", "") + "(" + sourceAsMap.getOrDefault("nickname", "") + ")");
            tmpObj.put("tenantId", sourceAsMap.getOrDefault("tenantId", ""));
            tmpObj.put("userType", sourceAsMap.getOrDefault("userTypeName", ""));
            tmpObj.put("clientName", sourceAsMap.getOrDefault("clientName", ""));
            tmpObj.put("operateType", sourceAsMap.getOrDefault("msg", ""));
            tmpObj.put("result", "成功");
            long loginTime = (long) sourceAsMap.getOrDefault("loginTime", "");
            tmpObj.put("loginTime", LocalDateTimeUtil.format(LocalDateTimeUtil.of(loginTime), DatePattern.NORM_DATETIME_PATTERN));
            tmpObj.put("ip", sourceAsMap.getOrDefault("ipaddr", ""));
            returnArray.add(tmpObj);
        }
        Page page = Page.builder()
                .index(queryVo.getIndex())
                .size(queryVo.getSize())
                .count(count)
                .total(total).build();

        return RestResult.success(returnArray, page);
    }

    /**
     * 查询操作日志
     *
     * @param queryVo 查询vo
     * @return {@link Object }
     */
    @Override
    public RestResult<Object> queryOperateLog(LogQueryVo queryVo) throws IOException {
        SearchResponse response = getOperateLog(queryVo);
        SearchHit[] hits = response.getHits().getHits();
        if (ArrayUtil.isEmpty(hits)) {
            return RestResult.success(null);
        }
        long count = response.getHits().getTotalHits().value;
        long total = count / queryVo.getSize();
        total = count % queryVo.getSize() == 0 ? total : total + 1;
        JSONArray returnArray = new JSONArray();
        for (SearchHit hit : hits) {
            Map<String, Object> sourceAsMap = hit.getSourceAsMap();
            JSONObject tmpObj = new JSONObject();
            tmpObj.put("user", sourceAsMap.getOrDefault("username", "") + "(" + sourceAsMap.getOrDefault("operName", "") + ")");
            tmpObj.put("tenantId", sourceAsMap.getOrDefault("tenantId", ""));
            tmpObj.put("userType", sourceAsMap.getOrDefault("userTypeName", ""));
            tmpObj.put("clientName", sourceAsMap.getOrDefault("clientName", ""));
            tmpObj.put("operateType", sourceAsMap.getOrDefault("msg", ""));
            tmpObj.put("moduleName", sourceAsMap.getOrDefault("moduleName", ""));
            tmpObj.put("operatorType", getNameByOrdinalValue((int) sourceAsMap.getOrDefault("operatorType", -1)));
            tmpObj.put("operParam", sourceAsMap.getOrDefault("operParam", ""));
            tmpObj.put("jsonResult", sourceAsMap.getOrDefault("jsonResult", ""));
            tmpObj.put("operUrl", sourceAsMap.getOrDefault("operUrl", ""));
            tmpObj.put("title", sourceAsMap.getOrDefault("title", ""));
            tmpObj.put("result", "成功");
            long loginTime = (long) sourceAsMap.getOrDefault("operTime", "");
            tmpObj.put("operTime", LocalDateTimeUtil.format(LocalDateTimeUtil.of(loginTime), DatePattern.NORM_DATETIME_PATTERN));
            tmpObj.put("ip", sourceAsMap.getOrDefault("ipaddr", ""));
            returnArray.add(tmpObj);
        }
        Page page = Page.builder()
                .index(queryVo.getIndex())
                .size(queryVo.getSize())
                .count(count)
                .total(total).build();

        return RestResult.success(returnArray, page);
    }

    private SearchResponse getOperateLog(LogQueryVo queryVo) throws IOException {
        //确认索引
        SearchRequest searchRequest = new SearchRequest(esIndexConfig.getIndexName() + LogConstant.HISTORY_LOG + "_*");
        //需要跳过的文档数量
        int from = queryVo.getSize() * (queryVo.getIndex() - 1);
        int size = queryVo.getSize();
        // 构建查询条件
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        //工号
        if (StrUtil.isNotBlank(queryVo.getWorkNoName())) {
            boolQuery.must(QueryBuilders.matchQuery("username", queryVo.getWorkNoName()));
        }
        //客户端
        if (StrUtil.isNotBlank(queryVo.getClientId())) {
            boolQuery.must(QueryBuilders.termQuery("clientId", queryVo.getClientId()));
        }
        //模块名称
        if (StrUtil.isNotBlank(queryVo.getModelName())) {
            boolQuery.must(QueryBuilders.matchQuery("moduleName", queryVo.getModelName()));
        }
        //操作日期
        if (CollUtil.isNotEmpty(queryVo.getOperateTimeSpace())) {
            long startTime = queryVo.getOperateTimeSpace().get(0).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            long endTime = queryVo.getOperateTimeSpace().get(1).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            boolQuery.must(QueryBuilders.rangeQuery("operTime").from(startTime).to(endTime));
        }
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        sourceBuilder.query(boolQuery).from(from).size(size);
        //执行查询
        searchRequest.source(sourceBuilder);
        return restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
    }

    @Override
    public void exportOperateLog(LogQueryVo param, HttpServletResponse response) throws IOException {
        List<OperateLogVo> list = getOperateLogByScrol(param);
        if (ArrayUtil.isEmpty(list)) {
            throw new ServerException("找不到数据，无法导出");
        }
        List<SystemFunctionMenuMapViewDto> mapList = mapService.queryList(SystemFunctionMenuMapQueryDto.builder().build());
        for (OperateLogVo data : list) {
            if (StringUtils.isNotBlank(data.getFunctionPath())) {
                String menuName = mapList.stream().filter(s -> s.getFunctionPath().equals(data.getFunctionPath()))
                        .map(SystemFunctionMenuMapViewDto::getMenuName)
                        .collect(Collectors.joining(";"));
                data.setMenuName(menuName);
            }
        }
        //导出数据
        ExcelUtil.exportExcel(list, "操作日志导出", OperateLogVo.class, response);
    }

    private List<OperateLogVo> getOperateLogByScrol(LogQueryVo param) throws IOException {
        List<OperateLogVo> list = new ArrayList<>();
        //确认索引

        SearchRequest searchRequest = new SearchRequest(esIndexConfig.getIndexName() + LogConstant.HISTORY_LOG + "_*");
        searchRequest.scroll(new Scroll(TimeValue.timeValueMinutes(1)));
        // 构建查询条件
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        //工号
        if (StrUtil.isNotBlank(param.getWorkNoName())) {
            boolQuery.must(QueryBuilders.matchQuery("username", param.getWorkNoName()));
        }
        //客户端
        if (StrUtil.isNotBlank(param.getClientId())) {
            boolQuery.must(QueryBuilders.termQuery("clientId", param.getClientId()));
        }
        //模块名称
        if (StrUtil.isNotBlank(param.getModelName())) {
            boolQuery.must(QueryBuilders.matchQuery("moduleName", param.getModelName()));
        }
        //操作日期
        if (CollUtil.isNotEmpty(param.getOperateTimeSpace())) {
            long startTime = param.getOperateTimeSpace().get(0).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            long endTime = param.getOperateTimeSpace().get(1).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            boolQuery.must(QueryBuilders.rangeQuery("operTime").from(startTime).to(endTime));
        }
        //执行查询
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        sourceBuilder.query(boolQuery).size(10000);
        searchRequest.source(sourceBuilder);
        SearchResponse search = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        log.info("日志查询语句：" + sourceBuilder);
        String scrollId = search.getScrollId();

        int num = 0;
        do {
            num++;
            if (num > 3) {
                continue;
            }
            SearchHits hits = search.getHits();
            log.info("日志导出条数：" + hits.getHits().length + ";scrollId=" + scrollId);
            // 处理返回的数据
            for (SearchHit hit : hits.getHits()) {
                Map<String, Object> sourceAsMap = hit.getSourceAsMap();
                long loginTime = (long) sourceAsMap.getOrDefault("operTime", "");
                String functionPath = sourceAsMap.getOrDefault("functionPath", "").toString();
                OperateLogVo data = OperateLogVo.builder()
                        .workNo(sourceAsMap.getOrDefault("username", "").toString())
                        .userName(sourceAsMap.getOrDefault("operName", "").toString())
                        .operTime(LocalDateTimeUtil.of(loginTime))
                        .functionName(sourceAsMap.getOrDefault("title", "").toString())
                        .functionPath(functionPath)
                        .build();
                list.add(data);
            }


            // 使用 scrollId 获取下一批数据
            SearchScrollRequest scrollRequest = new SearchScrollRequest(scrollId);
            scrollRequest.scroll(new Scroll(TimeValue.timeValueMinutes(1)));
            search = restHighLevelClient.scroll(scrollRequest, RequestOptions.DEFAULT);
            scrollId = search.getScrollId();
        } while (search.getHits().getHits().length > 0);

        // 清理滚动上下文
        ClearScrollRequest clearScrollRequest = new ClearScrollRequest();
        clearScrollRequest.addScrollId(scrollId);
        restHighLevelClient.clearScroll(clearScrollRequest, RequestOptions.DEFAULT);

        return list;
    }


    private String getNameByOrdinalValue(int ordinal) {
        // 假设 ordinal 是从外部获取的一个整数
        if (ordinal >= 0 && ordinal < BusinessType.values().length) {
            BusinessType businessType = BusinessType.values()[ordinal];
            return switch (businessType) {
                case INSERT -> "新增";
                case UPDATE -> "修改";
                case DELETE -> "删除";
                case OTHER -> "其他";
                case QUERY -> "查询";
                case EXPORT -> "导出";
                case IMPORT -> "导入";
                case GRANT -> "授权";
                case FORCE -> "强退";
                case GENCODE -> "生成代码";
                case CLEAN -> "清空数据";
                default -> "";
            };
        }
        return "";
    }
}
