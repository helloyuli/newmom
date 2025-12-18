package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.YieldDayAddDto;
import com.cnatii.mom.common.hanger.dto.add.YieldHourAddDto;
import com.cnatii.mom.common.hanger.dto.es.TaHangerWorkDetailEs;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldHourQueryDto;
import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.common.product.client.MakingOrderClient;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.biz.YieldDayBiz;
import com.cnatii.mom.hanger.biz.YieldHourBiz;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.entity.YieldDay;
import com.cnatii.mom.hanger.entity.YieldHour;
import com.cnatii.mom.hanger.service.TAHangerService;
import com.cnatii.mom.hanger.vo.output.TAHangerDetailAggregateVo;
import com.cnatii.mom.hanger.vo.output.TAHangerLineOutputSummaryVo;
import com.cnatii.mom.hanger.vo.query.TAHangerDetailAggregateQueryVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.composite.CompositeAggregation;
import org.elasticsearch.search.aggregations.bucket.composite.CompositeAggregationBuilder;
import org.elasticsearch.search.aggregations.bucket.composite.CompositeValuesSourceBuilder;
import org.elasticsearch.search.aggregations.bucket.composite.TermsValuesSourceBuilder;
import org.elasticsearch.search.aggregations.metrics.Max;
import org.elasticsearch.search.aggregations.metrics.Sum;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.rmi.ServerException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 同安吊挂服务实现类
 * </p>
 *
 * @author system
 * @since 2025-12-11
 */
@Slf4j
@Service
public class TAHangerServiceImpl implements TAHangerService {
    @Resource
    private EsIndexConfig config;

    @Resource
    private RestHighLevelClient restHighLevelClient;

    @Resource
    private YieldDayBiz yieldDayBiz;

    @Resource
    private YieldHourBiz yieldHourBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private DataProcessLibClient dataProcessLibClient;

    @Resource
    private MakingOrderClient makingOrderClient;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 使用ES聚合查询，按组别分组并计算总数量
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 组别数量汇总Map，key为组别（workLine），value为数量汇总
     */
    @Override
    public List<TAHangerLineOutputSummaryVo> queryLineAggregateData(String startTime, String endTime) throws IOException {
        if (StrUtil.isBlank(startTime) || StrUtil.isBlank(endTime)) {
            throw new ServerException("开始时间和结束时间不能为空");
        }
        List<TAHangerLineOutputSummaryVo> resultMap = new ArrayList<>();
        Map<String, Object> afterKey = null;
        int batchSize = 10000; // 每批返回10000条聚合结果
        do {
            SearchRequest searchRequest = new SearchRequest(config.getTaHangerWorkDetailIndexPattern());
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

            // 构建查询条件：InsOrder=1，endTime在指定区间内，seqCode为AB0750
            BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
            boolQueryBuilder.must(QueryBuilders.termQuery("insOrder", 1));
            boolQueryBuilder.must(QueryBuilders.termQuery("seqCode.keyword", "AB0750"));
            org.elasticsearch.index.query.RangeQueryBuilder rangeQuery = QueryBuilders.rangeQuery("endTime");
            rangeQuery.gte(startTime);
            rangeQuery.lt(endTime);
            boolQueryBuilder.must(rangeQuery);

            searchSourceBuilder.query(boolQueryBuilder);
            searchSourceBuilder.size(0); // 不返回原始文档，只返回聚合结果

            // 构建Composite聚合，只按组别（workLine）分组
            List<CompositeValuesSourceBuilder<?>> sources = new ArrayList<>();
            sources.add(new TermsValuesSourceBuilder("workLine")
                    .field("workLine.keyword")
                    .missingBucket(true));

            CompositeAggregationBuilder compositeAgg = AggregationBuilders.composite("grouped_data", sources)
                    .size(batchSize);

            // 添加sum聚合，计算qty字段的总和
            compositeAgg.subAggregation(AggregationBuilders.sum("totalQty").field("qty"));

            // 如果有afterKey，设置分页
            if (afterKey != null) {
                compositeAgg.aggregateAfter(afterKey);
            }

            searchSourceBuilder.aggregation(compositeAgg);
            searchRequest.source(searchSourceBuilder);

            SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
            Aggregations aggregations = searchResponse.getAggregations();
            if (aggregations == null) {
                break;
            }

            CompositeAggregation compositeAggregation = aggregations.get("grouped_data");
            if (compositeAggregation == null) {
                break;
            }

            // 处理聚合结果
            for (CompositeAggregation.Bucket bucket : compositeAggregation.getBuckets()) {
                Map<String, Object> key = bucket.getKey();
                Sum sumAgg = bucket.getAggregations().get("totalQty");
                double totalQty = sumAgg != null ? sumAgg.getValue() : 0;

                String workLine = getStringValue(key, "workLine");
                if (StrUtil.isNotBlank(workLine)) {
                    // 累加同一组别的数量
                    resultMap.add(TAHangerLineOutputSummaryVo.builder()
                            .qty((int) totalQty)
                            .lineCode(workLine)
                            //时间显示格式为 2025-01-01 7 - 2025-01-31
                            .timeRange(startTime + " - " + endTime)
                            .build());
                }
            }
            // 获取下一页的afterKey
            afterKey = compositeAggregation.afterKey();
            if (afterKey == null || compositeAggregation.getBuckets().size() < batchSize) {
                break;
            }

        } while (true);

        return resultMap;
    }

    /**
     * 查询同安产量明细聚合数据
     * 按制单号、款号、颜色、尺码、工序号、代码、工号、姓名、站位、组别、工序名称分组并统计数量
     *
     * @return 产量明细聚合结果列表
     * @throws IOException IO异常
     */
    @Override
    public List<TAHangerDetailAggregateVo> queryDetailAggregateData(TAHangerDetailAggregateQueryVo param) throws IOException {
        if (param.getStartTime() == null || param.getEndTime() == null) {
            throw new ServerException("开始时间和结束时间不能为空");
        }
        //开始时间和结束时间去除分钟和秒
        param.setStartTime(LocalDateTime.of(param.getStartTime().getYear(), param.getStartTime().getMonth(), param.getStartTime().getHour(), 0, 0));
        param.setEndTime(LocalDateTime.of(param.getEndTime().getYear(), param.getEndTime().getMonth(), param.getEndTime().getHour(), 0, 0));


        List<TAHangerDetailAggregateVo> resultList = new ArrayList<>();
        Map<String, Object> afterKey = null;
        int batchSize = 10000; // 每批返回10000条聚合结果

        do {
            SearchRequest searchRequest = new SearchRequest(config.getTaHangerWorkDetailIndexPattern());
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

            // 构建查询条件：InsOrder=1，endTime在指定区间内
            BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
            boolQueryBuilder.must(QueryBuilders.termQuery("insOrder", 1));

            // 添加endTime区间查询条件（必填）
            org.elasticsearch.index.query.RangeQueryBuilder rangeQuery = QueryBuilders.rangeQuery("endTime");
            rangeQuery.gte(param.getStartTime());
            rangeQuery.lt(param.getEndTime());
            boolQueryBuilder.must(rangeQuery);

            // 添加可选查询条件：workLine
            if (StrUtil.isNotBlank(param.getWorkLine())) {
                boolQueryBuilder.must(QueryBuilders.termQuery("workLine.keyword", param.getWorkLine()));
            }

            // 添加可选查询条件：moNo
            if (StrUtil.isNotBlank(param.getMoNo())) {
                boolQueryBuilder.must(QueryBuilders.termQuery("moNo.keyword", param.getMoNo()));
            }

            searchSourceBuilder.query(boolQueryBuilder);
            searchSourceBuilder.size(0); // 不返回原始文档，只返回聚合结果

            // 构建Composite聚合，按多个字段分组
            List<CompositeValuesSourceBuilder<?>> sources = new ArrayList<>();

            // 制单号
            sources.add(new TermsValuesSourceBuilder("moNo")
                    .field("moNo.keyword")
                    .missingBucket(true));
            //款号
            sources.add(new TermsValuesSourceBuilder("styleNo")
                    .field("styleNo.keyword")
                    .missingBucket(true));

            // 颜色编号
            sources.add(new TermsValuesSourceBuilder("colorNo")
                    .field("colorNo.keyword")
                    .missingBucket(true));

            // 尺码名称
            sources.add(new TermsValuesSourceBuilder("sizeName")
                    .field("sizeName.keyword")
                    .missingBucket(true));

            // 工序号
            sources.add(new TermsValuesSourceBuilder("seqNo")
                    .field("seqNo")
                    .missingBucket(true));

            // 序列代码
            sources.add(new TermsValuesSourceBuilder("seqCode")
                    .field("seqCode.keyword")
                    .missingBucket(true));
            //工序名称
            sources.add(new TermsValuesSourceBuilder("seqName")
                    .field("seqName.keyword")
                    .missingBucket(true));

            // 员工ID
            sources.add(new TermsValuesSourceBuilder("empId")
                    .field("empId.keyword")
                    .missingBucket(true));
            // 员工姓名
            sources.add(new TermsValuesSourceBuilder("empName")
                    .field("empName.keyword")
                    .missingBucket(true));

            // 站位ID
            sources.add(new TermsValuesSourceBuilder("stationId")
                    .field("stationId")
                    .missingBucket(true));

            // 产线（组别）
            sources.add(new TermsValuesSourceBuilder("workLine")
                    .field("workLine.keyword")
                    .missingBucket(true));

            CompositeAggregationBuilder compositeAgg = AggregationBuilders.composite("grouped_data", sources)
                    .size(batchSize);

            // 添加sum聚合，计算qty字段的总和
            compositeAgg.subAggregation(AggregationBuilders.sum("totalQty").field("qty"));

            // 如果有afterKey，设置分页
            if (afterKey != null) {
                compositeAgg.aggregateAfter(afterKey);
            }

            searchSourceBuilder.aggregation(compositeAgg);
            searchRequest.source(searchSourceBuilder);

            SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
            Aggregations aggregations = searchResponse.getAggregations();
            if (aggregations == null) {
                break;
            }

            CompositeAggregation compositeAggregation = aggregations.get("grouped_data");
            if (compositeAggregation == null) {
                break;
            }


            // 处理聚合结果
            for (CompositeAggregation.Bucket bucket : compositeAggregation.getBuckets()) {
                Map<String, Object> key = bucket.getKey();
                Sum sumAgg = bucket.getAggregations().get("totalQty");
                double totalQty = sumAgg != null ? sumAgg.getValue() : 0;

                String moNoValue = getStringValue(key, "moNo");
                String colorNo = getStringValue(key, "colorNo");
                String sizeNameValue = getStringValue(key, "sizeName");
                Integer seqNoValue = getIntegerValue(key, "seqNo");
                String seqCodeValue = getStringValue(key, "seqCode");
                String empIdValue = getStringValue(key, "empId");
                Integer stationIdValue = getIntegerValue(key, "stationId");
                String workLineValue = getStringValue(key, "workLine");
                String styleNo = getStringValue(key, "styleNo");
                String empName = getStringValue(key, "empName");
                String seqName = getStringValue(key, "seqName");

                TAHangerDetailAggregateVo vo = TAHangerDetailAggregateVo.builder()
                        .moNo(moNoValue)
                        .styleNo(styleNo)
                        .color(colorNo)
                        .sizeName(sizeNameValue)
                        .seqNo(seqNoValue)
                        .seqCode(seqCodeValue)
                        .empId(empIdValue)
                        .empName(empName)
                        .stationId(stationIdValue)
                        .workLine(workLineValue)
                        .seqName(seqName)
                        .totalQty((int) totalQty)
                        .build();

                resultList.add(vo);
            }

            // 获取下一页的afterKey
            afterKey = compositeAggregation.afterKey();
            if (afterKey == null || compositeAggregation.getBuckets().size() < batchSize) {
                break;
            }
        } while (true);

        return resultList;
    }

    @Override
    public void exportDetailAggregateData(TAHangerDetailAggregateQueryVo param, HttpServletResponse response) throws IOException {
        List<TAHangerDetailAggregateVo> list = queryDetailAggregateData(param);
        //导出数据
        ExcelUtil.exportExcel(list, "产量汇总", TAHangerDetailAggregateVo.class, response);
    }

    /**
     * 批量汇总产量数据
     * 从ES读取TaHangerWorkDetailEs表数据，使用ES聚合查询按指定字段分组并聚合产量总数
     *
     * @param preLastId 上次最后ID
     * @return 最大ID值
     * @throws IOException IO异常
     */
    @Override
    public Integer batchSummarizeWorkDetail(int preLastId) throws IOException {
        log.info("开始批量汇总产量数据，preLastId: {}", preLastId);

        // 1. 先获取ES最大的ID
        Integer maxId = getMaxNidFromEs();
        if (maxId == null || maxId <= 0) {
            throw new ServerException("未查询到ES中的最大ID");
        }
        // 如果最大ID等于上次最后ID，说明没有新数据需要汇总，直接返回
        if (maxId == preLastId) {
            return maxId;
        }
        log.info("ES最大ID: {}", maxId);

        // 2. 使用ES聚合查询，按指定字段分组并计算总数量（查询范围：preLastId到maxId）
        List<AggregationResult> aggregationResults = queryEsAggregation(preLastId, maxId);
        if (CollUtil.isEmpty(aggregationResults)) {
            log.info("未查询到需要汇总的数据，返回最大ID: {}", maxId);
            return maxId;
        }

        log.info("ES聚合查询返回{}组数据", aggregationResults.size());

        // 3. 先按分组key合并聚合结果，避免同一天多条数据重复添加
        // 3.1 按YieldDay分组key合并（不包含dayTime）
        Map<String, AggregationResult> yieldDayGroupMap = new HashMap<>();
        // 3.2 按YieldHour分组key合并（包含dayTime）
        Map<String, AggregationResult> yieldHourGroupMap = new HashMap<>();

        for (AggregationResult result : aggregationResults) {
            // 构建YieldDay分组key（不包含dayTime）
            String yieldDayKey = buildYieldDayGroupKey(result);
            yieldDayGroupMap.merge(yieldDayKey, result, (existing, newResult) -> {
                // 如果已存在，累加数量
                existing.setTotalQty(existing.getTotalQty() + newResult.getTotalQty());
                return existing;
            });

            // 构建YieldHour分组key（包含dayTime）
            String yieldHourKey = buildYieldHourGroupKey(result);
            yieldHourGroupMap.merge(yieldHourKey, result, (existing, newResult) -> {
                // 如果已存在，累加数量
                existing.setTotalQty(existing.getTotalQty() + newResult.getTotalQty());
                return existing;
            });
        }

        log.info("合并后YieldDay分组{}组，YieldHour分组{}组", yieldDayGroupMap.size(), yieldHourGroupMap.size());

        // 4. 批量查询产线、站位、员工、工序和款式信息（避免N+1查询问题）
        Map<String, Line> lineMap = buildLineMap(yieldDayGroupMap.values());
        Map<String, Station> stationMap = buildStationMap(yieldDayGroupMap.values());
        Map<String, AccountUserViewDto> userMap = buildUserMap(yieldDayGroupMap.values());
        Map<String, DataProcessLibViewDto> processLibMap = buildProcessLibMap(yieldDayGroupMap.values());
        Map<String, MakingOrderViewDto> makingOrderViewDtoMap = buildModelMap(yieldDayGroupMap.values());

        // 5. 处理合并后的YieldDay数据
        List<YieldDayAddDto> yieldDayAddDtoList = new ArrayList<>();
        for (AggregationResult result : yieldDayGroupMap.values()) {
            LocalDate dayDate = parseDate(result.getDDate());
            TaHangerWorkDetailEs representative = buildRepresentativeData(result);

            YieldDayQueryDto yieldDayQueryDto = YieldDayQueryDto.builder()
                    .eqWorkNo(representative.getEmpId()) // 工号
                    .lineCode(representative.getWorkLine())// 产线
                    .stationId(representative.getStationCode())
                    .articleNo(representative.getMoNo()) // TODO: 制单号映射到货号
                    .color(representative.getColorName()) // 颜色
                    .measures(representative.getSizeName()) // 尺码
                    .processLibCode(representative.getSeqCode()) // 工序编码映射
                    .startDayDate(dayDate)
                    .endDayDate(dayDate)
                    .build();
            YieldDay existingYieldDay = yieldDayBiz.queryByModel(yieldDayQueryDto);

            if (existingYieldDay != null) {
                // 存在则累加产量
                existingYieldDay.setDayNum(existingYieldDay.getDayNum() + result.getTotalQty());
                log.debug("更新日产量记录，ID: {}, 增加数量: {}", existingYieldDay.getId(), result.getTotalQty());
                yieldDayBiz.updateById(existingYieldDay);
            } else {
                // 不存在则新增
                YieldDayAddDto yieldDayAddDto = buildYieldDayAddDto(representative, dayDate, result.getTotalQty(), lineMap, stationMap, userMap, processLibMap, makingOrderViewDtoMap);
                yieldDayAddDtoList.add(yieldDayAddDto);
            }
        }

        // 6. 处理合并后的YieldHour数据
        List<YieldHourAddDto> yieldHourAddDtoList = new ArrayList<>();
        for (AggregationResult result : yieldHourGroupMap.values()) {
            LocalDate dayDate = parseDate(result.getDDate());
            Integer dayTime = result.getDayTime();
            TaHangerWorkDetailEs representative = buildRepresentativeData(result);

            YieldHourQueryDto yieldHourQueryDto = YieldHourQueryDto.builder()
                    .workNo(representative.getEmpId())
                    .lineCode(representative.getWorkLine())
                    .stationCode(representative.getStationCode())
                    .articleNo(representative.getMoNo()) // TODO: 制单号映射到货号，可能需要关联查询
                    .color(representative.getColorName()) // 颜色
                    .measures(representative.getSizeName()) // 尺码
                    .processLibCode(representative.getSeqCode()) // 工序编码
                    .dayDate(dayDate)
                    .dayTime(dayTime)
                    .build();
            YieldHour existingYieldHour = yieldHourBiz.queryByModel(yieldHourQueryDto);

            if (existingYieldHour != null) {
                // 存在则累加产量
                existingYieldHour.setHourNum(existingYieldHour.getHourNum() + result.getTotalQty());
                log.debug("更新时段产量记录，ID: {}, 增加数量: {}", existingYieldHour.getId(), result.getTotalQty());
                yieldHourBiz.updateById(existingYieldHour);
            } else {
                // 不存在则新增
                YieldHourAddDto yieldHourAddDto = buildYieldHourAddDto(representative, dayDate, dayTime, result.getTotalQty(), lineMap, stationMap, userMap, processLibMap, makingOrderViewDtoMap);
                yieldHourAddDtoList.add(yieldHourAddDto);
            }
        }

        // 7. 批量保存新增的数据
        if (CollUtil.isNotEmpty(yieldDayAddDtoList)) {
            for (YieldDayAddDto addDto : yieldDayAddDtoList) {
                yieldDayBiz.add(addDto);
            }
            log.info("批量新增日产量记录{}条", yieldDayAddDtoList.size());
        }

        if (CollUtil.isNotEmpty(yieldHourAddDtoList)) {
            for (YieldHourAddDto addDto : yieldHourAddDtoList) {
                addDto.setIsAutoFillSpecial(true);
                yieldHourBiz.add(addDto);
            }
            log.info("批量新增时段产量记录{}条", yieldHourAddDtoList.size());
        }

        log.info("批量汇总产量数据完成，返回最大ID: {}", maxId);
        return maxId;
    }

    /**
     * 获取ES中nid字段的最大值
     *
     * @return 最大ID值，如果查询失败返回null
     * @throws IOException IO异常
     */
    private Integer getMaxNidFromEs() throws IOException {
        SearchRequest searchRequest = new SearchRequest(config.getTaHangerWorkDetailIndexPattern());
        SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

        // 构建查询条件：InsOrder=1
        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
        boolQueryBuilder.must(QueryBuilders.termQuery("insOrder", 1));

        searchSourceBuilder.query(boolQueryBuilder);
        searchSourceBuilder.size(0); // 不返回原始文档，只返回聚合结果

        // 添加Max聚合，获取nid字段的最大值
        searchSourceBuilder.aggregation(AggregationBuilders.max("maxNid").field("nid"));

        searchRequest.source(searchSourceBuilder);

        SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        Aggregations aggregations = searchResponse.getAggregations();
        if (aggregations == null) {
            return null;
        }

        Max maxAgg = aggregations.get("maxNid");
        if (maxAgg == null || Double.isInfinite(maxAgg.getValue()) || Double.isNaN(maxAgg.getValue())) {
            return null;
        }

        return (int) maxAgg.getValue();
    }

    /**
     * 使用ES聚合查询，按指定字段分组并计算总数量
     *
     * @param preLastId 上次最后ID
     * @param maxId     最大ID
     * @return 聚合结果列表
     * @throws IOException IO异常
     */
    private List<AggregationResult> queryEsAggregation(int preLastId, int maxId) throws IOException {
        List<AggregationResult> resultList = new ArrayList<>();
        Map<String, Object> afterKey = null;
        int batchSize = 10000; // 每批返回1000条聚合结果

        do {
            SearchRequest searchRequest = new SearchRequest(config.getTaHangerWorkDetailIndexPattern());
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

            // 构建查询条件：InsOrder=1，nid > preLastId 且 nid <= maxId
            BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
            boolQueryBuilder.must(QueryBuilders.termQuery("insOrder", 1));
            boolQueryBuilder.must(QueryBuilders.rangeQuery("nid").gt(preLastId).lte(maxId));

            searchSourceBuilder.query(boolQueryBuilder);
            searchSourceBuilder.size(0); // 不返回原始文档，只返回聚合结果

            // 构建Composite聚合，支持多字段分组
            List<CompositeValuesSourceBuilder<?>> sources = new ArrayList<>();

            // 制单号
            sources.add(new TermsValuesSourceBuilder("moNo")
                    .field("moNo.keyword")
                    .missingBucket(true));

            // 颜色编号
            sources.add(new TermsValuesSourceBuilder("colorNo")
                    .field("colorNo.keyword")
                    .missingBucket(true));

            // 尺码名称
            sources.add(new TermsValuesSourceBuilder("sizeName")
                    .field("sizeName.keyword")
                    .missingBucket(true));

            // 工序号
            sources.add(new TermsValuesSourceBuilder("seqNo")
                    .field("seqNo")
                    .missingBucket(true));

            // 序列代码
            sources.add(new TermsValuesSourceBuilder("seqCode")
                    .field("seqCode.keyword")
                    .missingBucket(true));

            // 员工ID
            sources.add(new TermsValuesSourceBuilder("empId")
                    .field("empId.keyword")
                    .missingBucket(true));

            // 站位ID
            sources.add(new TermsValuesSourceBuilder("stationId")
                    .field("stationId")
                    .missingBucket(true));

            // 产线
            sources.add(new TermsValuesSourceBuilder("workLine")
                    .field("workLine.keyword")
                    .missingBucket(true));

            // 日期
            sources.add(new TermsValuesSourceBuilder("dDate")
                    .field("dDate.keyword")
                    .missingBucket(true));

            // 当日统计时间（直接使用dayTime字段）
            sources.add(new TermsValuesSourceBuilder("dayTime")
                    .field("dayTime")
                    .missingBucket(true));

            CompositeAggregationBuilder compositeAgg = AggregationBuilders.composite("grouped_data", sources)
                    .size(batchSize);

            // 添加sum聚合，计算qty字段的总和
            compositeAgg.subAggregation(AggregationBuilders.sum("totalQty").field("qty"));

            // 如果有afterKey，设置分页
            if (afterKey != null) {
                compositeAgg.aggregateAfter(afterKey);
            }

            searchSourceBuilder.aggregation(compositeAgg);
            searchRequest.source(searchSourceBuilder);

            SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
            Aggregations aggregations = searchResponse.getAggregations();
            if (aggregations == null) {
                break;
            }

            CompositeAggregation compositeAggregation = aggregations.get("grouped_data");
            if (compositeAggregation == null) {
                break;
            }

            // 处理聚合结果
            for (CompositeAggregation.Bucket bucket : compositeAggregation.getBuckets()) {
                Map<String, Object> key = bucket.getKey();
                Sum sumAgg = bucket.getAggregations().get("totalQty");
                double totalQty = sumAgg != null ? sumAgg.getValue() : 0;

                AggregationResult result = new AggregationResult();
                result.setMoNo(getStringValue(key, "moNo"));
                result.setColorName(getStringValue(key, "colorName"));
                result.setSizeName(getStringValue(key, "sizeName"));
                result.setSeqNo(getIntegerValue(key, "seqNo"));
                result.setSeqCode(getStringValue(key, "seqCode"));
                result.setEmpId(getStringValue(key, "empId"));

                result.setWorkLine(getStringValue(key, "workLine"));
                result.setDDate(getStringValue(key, "dDate"));
                result.setDayTime(getIntegerValue(key, "dayTime"));
                result.setTotalQty((int) totalQty);

                result.setStationCode(result.getWorkLine() + "-" + getIntegerValue(key, "stationId"));

                resultList.add(result);
            }

            // 获取下一页的afterKey
            afterKey = compositeAggregation.afterKey();
            if (afterKey == null || compositeAggregation.getBuckets().size() < batchSize) {
                break;
            }

        } while (true);

        return resultList;
    }

    /**
     * 从Map中获取String值
     */
    private String getStringValue(Map<String, Object> map, String key) {
        Object value = map.get(key);
        return value != null ? value.toString() : null;
    }

    /**
     * 从Map中获取Integer值
     */
    private Integer getIntegerValue(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer) value;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        try {
            return Integer.parseInt(value.toString());
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 构建YieldDay分组key（不包含dayTime）
     *
     * @param result 聚合结果
     * @return 分组key
     */
    private String buildYieldDayGroupKey(AggregationResult result) {
        return String.join("|",
                StrUtil.blankToDefault(result.getMoNo(), ""), // 制单号
                StrUtil.blankToDefault(result.getColorName(), ""), // 颜色名称
                StrUtil.blankToDefault(result.getSizeName(), ""), // 尺码
                result.getSeqNo() != null ? result.getSeqNo().toString() : "", // 工序号
                StrUtil.blankToDefault(result.getSeqCode(), ""), // 代码
                StrUtil.blankToDefault(result.getEmpId(), ""), // 工号
                result.getStationCode(), // 站位
                StrUtil.blankToDefault(result.getWorkLine(), ""), // 组别
                StrUtil.blankToDefault(result.getDDate(), "") // 日期
        );
    }

    /**
     * 构建YieldHour分组key（包含dayTime）
     *
     * @param result 聚合结果
     * @return 分组key
     */
    private String buildYieldHourGroupKey(AggregationResult result) {
        return String.join("|",
                StrUtil.blankToDefault(result.getMoNo(), ""), // 制单号
                StrUtil.blankToDefault(result.getColorName(), ""), // 颜色名称
                StrUtil.blankToDefault(result.getSizeName(), ""), // 尺码
                result.getSeqNo() != null ? result.getSeqNo().toString() : "", // 工序号
                StrUtil.blankToDefault(result.getSeqCode(), ""), // 代码
                StrUtil.blankToDefault(result.getEmpId(), ""), // 工号
                result.getStationCode(), // 站位
                StrUtil.blankToDefault(result.getDDate(), ""), // 日期
                result.getDayTime() != null ? result.getDayTime().toString() : "" // 当日统计时间
        );
    }

    /**
     * 构建代表数据对象（用于查询和构建DTO）
     */
    private TaHangerWorkDetailEs buildRepresentativeData(AggregationResult result) {
        TaHangerWorkDetailEs esData = new TaHangerWorkDetailEs();
        esData.setMoNo(result.getMoNo());
        esData.setColorName(result.getColorName());
        esData.setSizeName(result.getSizeName());
        esData.setSeqNo(result.getSeqNo());
        esData.setSeqCode(result.getSeqCode());
        esData.setEmpId(result.getEmpId());
        esData.setStationCode(result.getStationCode());
        esData.setWorkLine(result.getWorkLine());
        esData.setDDate(result.getDDate());
        esData.setProPart(null); // 部件信息需要从其他地方获取
        // 构建endTime用于解析dayTime（如果需要）
        if (result.getDayTime() != null && result.getDDate() != null) {
            esData.setEndTime(result.getDDate() + "T" + String.format("%02d:00:00", result.getDayTime()));
        }
        return esData;
    }

    /**
     * 聚合结果内部类
     */
    @Data
    private static class AggregationResult {
        /**
         * 制单号
         */
        private String moNo;
        /**
         * 颜色名称
         */
        private String colorName;
        /**
         * 尺码名称
         */
        private String sizeName;
        /**
         * 工序号
         */
        private Integer seqNo;
        /**
         * 工序代码
         */
        private String seqCode;
        /**
         * 员工工号
         */
        private String empId;
        /**
         * 站位Code
         */
        private String stationCode;
        /**
         * 产线
         */
        private String workLine;
        /**
         * 生产日期
         */
        private String dDate;
        /**
         * 当日统计时间（小时）
         */
        private Integer dayTime;
        /**
         * 总数量
         */
        private Integer totalQty;
    }


    /**
     * 解析日期
     *
     * @param dateStr 日期字符串
     * @return LocalDate
     */
    private LocalDate parseDate(String dateStr) {
        if (StrUtil.isBlank(dateStr)) {
            return LocalDate.now();
        }
        try {
            // 尝试解析 yyyy-MM-dd 格式
            if (dateStr.length() >= 10) {
                return LocalDate.parse(dateStr.substring(0, 10), DATE_FORMATTER);
            }
        } catch (Exception e) {
            log.warn("解析日期失败: {}", dateStr, e);
        }
        return LocalDate.now();
    }

    /**
     * 从结束时间解析当日统计时间（小时）
     *
     * @param endTimeStr 结束时间字符串
     * @return 小时数（0-23），解析失败返回null
     */
    private Integer parseDayTime(String endTimeStr) {
        if (StrUtil.isBlank(endTimeStr)) {
            return null;
        }
        try {
            // 尝试解析时间格式，提取小时部分
            // 格式可能是：yyyy-MM-dd'T'HH:mm:ss 或 yyyy-MM-dd HH:mm:ss
            if (endTimeStr.contains("T")) {
                // ISO格式：yyyy-MM-dd'T'HH:mm:ss
                String[] parts = endTimeStr.split("T");
                if (parts.length > 1) {
                    String timePart = parts[1];
                    String[] timeParts = timePart.split(":");
                    if (timeParts.length > 0) {
                        return Integer.parseInt(timeParts[0]);
                    }
                }
            } else if (endTimeStr.contains(" ")) {
                // 空格分隔格式：yyyy-MM-dd HH:mm:ss
                String[] parts = endTimeStr.split(" ");
                if (parts.length > 1) {
                    String timePart = parts[1];
                    String[] timeParts = timePart.split(":");
                    if (timeParts.length > 0) {
                        return Integer.parseInt(timeParts[0]);
                    }
                }
            }
        } catch (Exception e) {
            log.warn("解析当日统计时间失败: {}", endTimeStr, e);
        }
        return null;
    }


    /**
     * 构建产线Map（按产线编号），使用Redis缓存优化性能
     *
     * @param aggregationResults 聚合结果集合
     * @return 产线Map，key为产线编号
     */
    private Map<String, Line> buildLineMap(java.util.Collection<AggregationResult> aggregationResults) {
        Map<String, Line> lineMap = new HashMap<>();
        // 收集所有不重复的产线编号
        List<String> lineCodeList = aggregationResults.stream()
                .map(AggregationResult::getWorkLine)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());

        if (CollUtil.isEmpty(lineCodeList)) {
            return lineMap;
        }

        // 批量查询产线信息（先查缓存，收集缓存未命中的）
        List<String> lineCodeMissList = new ArrayList<>();
        for (String lineCode : lineCodeList) {
            String lineRedisKey = RedisConstant.LINE_INFO + lineCode;
            Line line = RedisUtils.getCacheObject(lineRedisKey);
            if (line != null) {
                lineMap.put(lineCode, line);
            } else {
                lineCodeMissList.add(lineCode);
            }
        }

        // 批量查询缓存未命中的产线信息
        if (CollUtil.isNotEmpty(lineCodeMissList)) {
            for (String lineCode : lineCodeMissList) {
                try {
                    Line line = lineBiz.queryByModel(HangerLineQueryDto.builder().eqLineCode(lineCode).build());
                    if (line != null) {
                        lineMap.put(lineCode, line);
                        // 写入缓存
                        String lineRedisKey = RedisConstant.LINE_INFO + lineCode;
                        RedisUtils.setCacheObject(lineRedisKey, line, Duration.ofDays(365));
                    }
                } catch (Exception e) {
                    log.warn("查询产线信息失败，产线编号: {}", lineCode, e);
                }
            }
        }

        return lineMap;
    }

    /**
     * 构建站位Map（站位Code），使用Redis缓存优化性能
     *
     * @param aggregationResults 聚合结果集合
     * @return 站位Map，key为站位Code（String）
     */
    private Map<String, Station> buildStationMap(java.util.Collection<AggregationResult> aggregationResults) {
        Map<String, Station> stationMap = new HashMap<>();
        // 收集所有不重复的站位ID
        List<String> stationCodeList = aggregationResults.stream()
                .map(AggregationResult::getStationCode)
                .map(Object::toString)
                .distinct()
                .collect(java.util.stream.Collectors.toList());

        if (CollUtil.isEmpty(stationCodeList)) {
            return stationMap;
        }

        // 批量查询站位信息（先查缓存，收集缓存未命中的）
        List<String> stationCodeMissList = new ArrayList<>();
        for (String stationCode : stationCodeList) {
            // 如果通过ID查询不到，尝试通过站位编号查询缓存
            String stationRedisKeyByCode = RedisConstant.STATION_INFO + stationCode;
            Station station = RedisUtils.getCacheObject(stationRedisKeyByCode);

            if (station != null) {
                stationMap.put(stationCode, station);
            } else {
                stationCodeMissList.add(stationCode);
            }
        }

        // 批量查询缓存未命中的站位信息
        if (CollUtil.isNotEmpty(stationCodeMissList)) {
            try {
                List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder()
                        .stationCodeList(stationCodeMissList)
                        .build()
                );

                if (CollUtil.isNotEmpty(stationList)) {
                    for (Station station : stationList) {
                        stationMap.put(station.getStationCode(), station);
                        // 写入缓存
                        String stationRedisKeyByCode = RedisConstant.STATION_INFO + station.getStationCode();
                        RedisUtils.setCacheObject(stationRedisKeyByCode, station, Duration.ofDays(365));
                        break;

                    }
                }
            } catch (Exception e) {
                log.warn("批量查询站位信息失败", e);
            }
        }

        return stationMap;
    }

    /**
     * 构建员工Map（按员工工号），使用Redis缓存优化性能
     *
     * @param aggregationResults 聚合结果集合
     * @return 员工Map，key为员工工号
     */
    private Map<String, AccountUserViewDto> buildUserMap(java.util.Collection<AggregationResult> aggregationResults) {
        Map<String, AccountUserViewDto> userMap = new HashMap<>();
        // 收集所有不重复的员工工号
        List<String> workNoList = aggregationResults.stream()
                .map(AggregationResult::getEmpId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());

        if (CollUtil.isEmpty(workNoList)) {
            return userMap;
        }

        // 批量查询员工信息（先查缓存，收集缓存未命中的）
        List<String> workNoMissList = new ArrayList<>();
        for (String workNo : workNoList) {
            String userRedisKey = RedisConstant.ACCOUNT_USER_INFO_WORKNO + workNo;
            AccountUserViewDto user = RedisUtils.getCacheObject(userRedisKey);
            if (user != null) {
                userMap.put(workNo, user);
            } else {
                workNoMissList.add(workNo);
            }
        }

        // 批量查询缓存未命中的员工信息
        if (CollUtil.isNotEmpty(workNoMissList)) {
            try {
                String tenantId = TenantEnum.TONGAN.getCode();
                List<AccountUserViewDto> userList = accountUserClient.queryList(
                        AccountUserQueryDto.builder()
                                .eqTenantId(tenantId)
                                .workNoList(workNoMissList)
                                .status(0)
                                .build()
                );

                if (CollUtil.isNotEmpty(userList)) {
                    for (AccountUserViewDto user : userList) {
                        if (StrUtil.isNotBlank(user.getWorkNo())) {
                            userMap.put(user.getWorkNo(), user);
                            // 写入缓存
                            String userRedisKey = RedisConstant.ACCOUNT_USER_INFO_WORKNO + user.getWorkNo();
                            RedisUtils.setCacheObject(userRedisKey, user, Duration.ofDays(30));
                        }
                    }
                }
            } catch (Exception e) {
                log.warn("批量查询员工信息失败", e);
            }
        }

        return userMap;
    }

    /**
     * 构建工序库Map（按工序编码），使用Redis缓存优化性能
     *
     * @param aggregationResults 聚合结果集合
     * @return 工序库Map，key为工序编码
     */
    private Map<String, DataProcessLibViewDto> buildProcessLibMap(java.util.Collection<AggregationResult> aggregationResults) {
        Map<String, DataProcessLibViewDto> processLibMap = new HashMap<>();
        // 收集所有不重复的工序编码
        List<String> processCodeList = aggregationResults.stream()
                .map(AggregationResult::getSeqCode)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());

        if (CollUtil.isEmpty(processCodeList)) {
            return processLibMap;
        }

        // 批量查询工序库信息（先查缓存，收集缓存未命中的）
        List<String> processCodeMissList = new ArrayList<>();
        for (String processCode : processCodeList) {
            String processLibRedisKey = RedisConstant.PROCESS_LIB_INFO + processCode;
            DataProcessLibViewDto processLib = RedisUtils.getCacheObject(processLibRedisKey);
            if (processLib != null) {
                processLibMap.put(processCode, processLib);
            } else {
                processCodeMissList.add(processCode);
            }
        }

        // 批量查询缓存未命中的工序库信息
        if (CollUtil.isNotEmpty(processCodeMissList)) {
            try {
                List<DataProcessLibViewDto> processLibList = dataProcessLibClient.queryList(
                        DataProcessLibQueryDto.builder()
                                .processCodeList(processCodeMissList)
                                .build()
                );

                if (CollUtil.isNotEmpty(processLibList)) {
                    for (DataProcessLibViewDto processLib : processLibList) {
                        if (StrUtil.isNotBlank(processLib.getProcessCode())) {
                            processLibMap.put(processLib.getProcessCode(), processLib);
                            // 写入缓存
                            String processLibRedisKey = RedisConstant.PROCESS_LIB_INFO + processLib.getProcessCode();
                            RedisUtils.setCacheObject(processLibRedisKey, processLib, Duration.ofDays(30));
                        }
                    }
                }
            } catch (Exception e) {
                log.warn("批量查询工序库信息失败", e);
            }
        }

        return processLibMap;
    }

    /**
     * 构建款式Map（按制单号），使用Redis缓存优化性能
     *
     * @param aggregationResults 聚合结果集合
     * @return 款式Map，key为制单号，value包含modelId和modelCode
     */
    private Map<String, MakingOrderViewDto> buildModelMap(java.util.Collection<AggregationResult> aggregationResults) {
        Map<String, MakingOrderViewDto> modelMap = new HashMap<>();
        // 收集所有不重复的制单号
        List<String> makingNumberList = aggregationResults.stream()
                .map(AggregationResult::getMoNo)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());

        if (CollUtil.isEmpty(makingNumberList)) {
            return modelMap;
        }

        // 批量查询制单信息（先查缓存，收集缓存未命中的）
        List<String> makingNumberMissList = new ArrayList<>();
        for (String makingNumber : makingNumberList) {
            String makingOrderRedisKey = RedisConstant.PRODUCT_MAKINGORDER_MAKINGNUMBER + makingNumber;
            MakingOrderViewDto makingOrder = RedisUtils.getCacheObject(makingOrderRedisKey);
            if (makingOrder != null) {
                modelMap.put(makingNumber, makingOrder);
            } else {
                makingNumberMissList.add(makingNumber);
            }
        }

        // 批量查询缓存未命中的制单信息（由于不支持批量查询，只能逐个查询）
        if (CollUtil.isNotEmpty(makingNumberMissList)) {
            for (String makingNumber : makingNumberMissList) {
                try {
                    List<MakingOrderViewDto> makingOrderList = makingOrderClient.queryList(
                            MakingOrderQueryDto.builder()
                                    .makingNumber(makingNumber)
                                    .build()
                    );

                    if (CollUtil.isNotEmpty(makingOrderList)) {
                        MakingOrderViewDto makingOrder = makingOrderList.get(0);
                        modelMap.put(makingNumber, makingOrder);
                        // 写入缓存
                        String makingOrderRedisKey = RedisConstant.PRODUCT_MAKINGORDER_MAKINGNUMBER + makingNumber;
                        RedisUtils.setCacheObject(makingOrderRedisKey, makingOrder, Duration.ofDays(7));
                    }
                } catch (Exception e) {
                    log.warn("查询制单信息失败，制单号: {}", makingNumber, e);
                }
            }
        }

        return modelMap;
    }

    /**
     * 构建YieldDay新增DTO
     *
     * @param esData                ES数据
     * @param dayDate               日期
     * @param totalQty              总数量
     * @param lineMap               产线Map
     * @param stationMap            站位Map
     * @param userMap               员工Map
     * @param processLibMap         工序库Map
     * @param makingOrderViewDtoMap 制单Map
     * @return YieldDayAddDto
     */
    private YieldDayAddDto buildYieldDayAddDto(TaHangerWorkDetailEs esData, LocalDate dayDate, int totalQty,
                                               Map<String, Line> lineMap, Map<String, Station> stationMap,
                                               Map<String, AccountUserViewDto> userMap,
                                               Map<String, DataProcessLibViewDto> processLibMap,
                                               Map<String, MakingOrderViewDto> makingOrderViewDtoMap) {
        // 获取产线信息
        // 获取产线信息
        Line line = lineMap.get(esData.getWorkLine());
        if (line == null) {
            line = Line.builder()
                    .id(esData.getWorkLine())
                    .lineCode(esData.getWorkLine())
                    .lineName(esData.getWorkLine())
                    .build();
        }

        // 获取站位信息
        Station station = stationMap.get(esData.getStationCode());
        if (station == null) {
            station = Station.builder()
                    .id(esData.getStationCode())
                    .stationCode(esData.getStationCode())
                    .stationName(esData.getStationCode())
                    .build();
        }

        // 获取员工信息
        AccountUserViewDto user = userMap.get(esData.getEmpId());
        if (user == null) {
            user = AccountUserViewDto.builder()
                    .id(esData.getEmpId())
                    .workNo(esData.getEmpId())
                    .name(esData.getEmpId())
                    .build();
        }

        // 获取工序库信息
        DataProcessLibViewDto processLib = processLibMap.get(esData.getSeqCode());
        if (processLib == null) {
            processLib = DataProcessLibViewDto.builder()
                    .id(esData.getSeqCode())
                    .processCode(esData.getSeqCode())
                    .processName(esData.getSeqCode())
                    .build();
        }

        // 获取制单信息（包含款式信息）
        // 获取制单信息（包含款式信息）
        MakingOrderViewDto makingOrder = makingOrderViewDtoMap.get(esData.getMoNo());
        if (makingOrder == null) {
            makingOrder = MakingOrderViewDto.builder()
                    .modelId(esData.getMoNo())
                    .modelCode(esData.getMoNo())
                    .articleNo(esData.getMoNo())
                    .build();
        }

        YieldDayAddDto addDto = YieldDayAddDto.builder()
                .userId(user.getId())
                .workNo(user.getWorkNo())
                .userName(user.getName())
                .stationId(station.getId())
                .stationCode(station.getStationCode())
                .stationName(station.getStationName())
                .lineId(line.getId())
                .lineCode(line.getLineCode())
                .lineName(line.getLineName())
                .modelId(makingOrder.getModelId())
                .modelCode(makingOrder.getModelCode())
                .articleNo(makingOrder.getArticleNo())//todo 货号要根据颜色获取
                .color(StrUtil.blankToDefault(esData.getColorNo(), esData.getColorName())) // 颜色
                .measures(esData.getSizeName()) // 尺码
//                .modelPartId(null) //  款式部位主键映射，需要关联查询
//                .modelPartCode(null) //  款式部位编码映射，需要关联查询
//                .modelPartName(esData.getProPart()) //  部件映射到款式部位名称
//                .rankId(null) //  人机排位ID映射，需要关联查询
//                .rankLineId(null) //  人机对应产线ID映射，需要关联查询
                .processLibId(processLib.getId())
                .processLibCode(processLib.getProcessCode())
                .processLibName(processLib.getProcessName())
                .dayNum(totalQty) // 当日产量
                .dayDate(dayDate) // 日期
                .build();
        return addDto;
    }

    /**
     * 构建YieldHour新增DTO
     *
     * @param esData                ES数据
     * @param dayDate               日期
     * @param dayTime               当日统计时间
     * @param totalQty              总数量
     * @param lineMap               产线Map
     * @param stationMap            站位Map
     * @param userMap               员工Map
     * @param processLibMap         工序库Map
     * @param makingOrderViewDtoMap 制单Map
     * @return YieldHourAddDto
     */
    private YieldHourAddDto buildYieldHourAddDto(TaHangerWorkDetailEs esData, LocalDate dayDate, Integer dayTime, int totalQty,
                                                 Map<String, Line> lineMap, Map<String, Station> stationMap,
                                                 Map<String, AccountUserViewDto> userMap,
                                                 Map<String, DataProcessLibViewDto> processLibMap,
                                                 Map<String, MakingOrderViewDto> makingOrderViewDtoMap) {
        // 获取产线信息
        Line line = lineMap.get(esData.getWorkLine());
        if (line == null) {
            line = Line.builder()
                    .id(esData.getWorkLine())
                    .lineCode(esData.getWorkLine())
                    .lineName(esData.getWorkLine())
                    .build();
        }

        // 获取站位信息
        Station station = stationMap.get(esData.getStationCode());
        if (station == null) {
            station = Station.builder()
                    .id(esData.getStationCode())
                    .stationCode(esData.getStationCode())
                    .stationName(esData.getStationCode())
                    .build();
        }

        // 获取员工信息
        AccountUserViewDto user = userMap.get(esData.getEmpId());
        if (user == null) {
            user = AccountUserViewDto.builder()
                    .id(esData.getEmpId())
                    .workNo(esData.getEmpId())
                    .name(esData.getEmpId())
                    .build();
        }

        // 获取工序库信息
        DataProcessLibViewDto processLib = processLibMap.get(esData.getSeqCode());
        if (processLib == null) {
            processLib = DataProcessLibViewDto.builder()
                    .id(esData.getSeqCode())
                    .processCode(esData.getSeqCode())
                    .processName(esData.getSeqCode())
                    .build();
        }

        // 获取制单信息（包含款式信息）
        // 获取制单信息（包含款式信息）
        MakingOrderViewDto makingOrder = makingOrderViewDtoMap.get(esData.getMoNo());
        if (makingOrder == null) {
            makingOrder = MakingOrderViewDto.builder()
                    .modelId(esData.getMoNo())
                    .modelCode(esData.getMoNo())
                    .articleNo(esData.getMoNo())
                    .build();
        }

        YieldHourAddDto addDto = YieldHourAddDto.builder()
                .userId(user.getId())
                .workNo(esData.getEmpId())
                .userName(user.getName())
                .stationId(station.getId())
                .stationCode(station.getStationCode())
                .stationName(station.getStationName())
                .lineId(line.getId())
                .lineCode(line.getLineCode())
                .lineName(line.getLineName())
                .modelId(makingOrder.getModelId())
                .modelCode(makingOrder.getModelCode())
                .articleNo(makingOrder.getArticleNo())//todo 货号要根据颜色获取
                .color(StrUtil.blankToDefault(esData.getColorNo(), esData.getColorName())) // 颜色
                .measures(esData.getSizeName()) // 尺码
//                .modelPartId(null) //  款式部位主键映射，需要关联查询
//                .modelPartCode(null) //  款式部位编码映射，需要关联查询
//                .modelPartName(esData.getProPart()) //  部件映射到款式部位名称
//                .rankId(null) //  人机排位ID映射，需要关联查询
//                .rankLineId(null) //  人机对应产线ID映射，需要关联查询
                .processLibId(processLib.getId())
                .processLibCode(processLib.getProcessCode())
                .processLibName(processLib.getProcessName())
                .hourNum(totalQty) // 当前时段产量
                .dayDate(dayDate) // 日期
                .dayTime(dayTime) // 当日统计时间
                .build();
        return addDto;
    }
}
