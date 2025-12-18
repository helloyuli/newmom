package com.cnatii.mom.product.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.OrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.wms.client.StockReceiptClient;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.InstructForm;
import com.cnatii.mom.product.entity.ModelSize;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.service.OrderDetailsService;
import com.cnatii.mom.product.service.OrderService;
import com.cnatii.mom.product.vo.output.OrderDetailsGetVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 销售订单详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
@Slf4j
public class OrderDetailsServiceImpl implements OrderDetailsService {

    private final ModelBiz modelBiz;

    private final OrderBiz orderBiz;

    private final OrderDetailsBiz orderDetailsBiz;

    private final OrderService orderService;

    @Resource
    private DataSizeClient dataSizeClient;

    private final CommonLogic commonLogic;

    private final ModelSizeBiz modelSizeBiz;
    private final InstructFormBiz instructFormBiz;

    @Resource
    private StockReceiptClient stockReceiptClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Autowired
    public OrderDetailsServiceImpl(ModelBiz modelBiz, OrderBiz orderBiz, OrderDetailsBiz orderDetailsBiz, OrderService orderService, CommonLogic commonLogic, ModelSizeBiz modelSizeBiz, InstructFormBiz instructFormBiz) {
        this.modelBiz = modelBiz;
        this.orderBiz = orderBiz;
        this.orderDetailsBiz = orderDetailsBiz;
        this.orderService = orderService;
        this.commonLogic = commonLogic;
        this.modelSizeBiz = modelSizeBiz;
        this.instructFormBiz = instructFormBiz;
    }

    @Override
    public PageInfo<ModelViewDto> pageOrderStatistic(ModelQueryDto queryModelDto) {

        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).noMemo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        queryModelDto.setStageDictionaryDetailCodeList(dictCodeList);

        PageInfo<ModelViewDto> modelViewDtoPageInfo = modelBiz.queryOrderStatisticPage(queryModelDto);

        if (modelViewDtoPageInfo == null){
            return null;
        }

        List<String> modelIdList = modelViewDtoPageInfo.getList().stream().map(ModelViewDto::getId).distinct().toList();

        //款式主键及键值对
        Map<String, List<OrderDetails>> detailMap = new HashMap<>();
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().styleIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(orders)){
            List<String> idList = orders.stream().map(Order::getId).filter(StrUtil::isNotBlank).distinct().toList();
            if (CollUtil.isNotEmpty(idList)) {
                List<OrderDetails> orderDetailList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(idList).build());
                if (CollUtil.isNotEmpty(orderDetailList)) {
                    detailMap = orderDetailList.stream().collect(Collectors.groupingBy(OrderDetails::getStyleId));
                }
            }
        }

        for (ModelViewDto modelViewDto : modelViewDtoPageInfo.getList()) {
            if (detailMap.containsKey(modelViewDto.getId())){
                modelViewDto.setOrderSumQuality(detailMap.get(modelViewDto.getId()).stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetails::getNumber).sum());
            }
        }

        return modelViewDtoPageInfo;
    }

    /**
     * 查询订单详情列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @Override
    public List<OrderDetailsViewDto> queryList(OrderDetailsQueryDto queryDto) {
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(queryDto);
        return OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetails);
    }

    /**
     * 通过订单主键查询颜色尺码订单详情    实现方法
     *
     * @param orderId 订单id
     * @return {@link Object}
     */
    @Override
    public Object queryMeasureList(String orderId) {
        Order order = orderBiz.queryById(orderId);
        Boolean canBeModify = checkCanBeModify(order, Boolean.FALSE);
        JSONObject rootObj = JSONUtil.createObj();
        JSONObject tableObj = JSONUtil.parseObj(commonLogic.mixTrendsTable(order.getStyleId(), orderId, Boolean.FALSE));
        tableObj.set("isHideOperation", Boolean.TRUE);
        tableObj.set("isHidePagination", Boolean.TRUE);
        rootObj.set("tableConfig", tableObj);
        return rootObj;
    }


    /**
     * 通过款式主键和颜色来获得各个尺码的总计    实现方法
     *
     * @param modelId   型号id
     * @param articleNo 文章编号
     * @return {@link List}<{@link OrderDetailsViewDto}>
     */
    @Override
    public List<OrderDetailsViewDto> queryByModelIdAndColor(String modelId, String articleNo, List<String> orderIdList) {
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleId(modelId).orderIdList(orderIdList).articleNo(articleNo).build());
        List<OrderDetailsViewDto> returnList = new ArrayList<>();

        if (CollUtil.isEmpty(orderDetails)) {
            throw new ServiceException("当前国家订单下面未找到订单详情");
        }
        Map<String, List<OrderDetails>> measureMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getMeasures));
        measureMap.forEach((k, v) -> {
            OrderDetailsViewDto viewDto = new OrderDetailsViewDto();
            viewDto.setStyleId(modelId);
            viewDto.setArticleNo(articleNo);
            viewDto.setMeasures(k);
            if (CollUtil.isNotEmpty(v)) {
                viewDto.setSumNumber(v.stream().mapToLong(OrderDetails::getNumber).sum());
                if (viewDto.getSumNumber() == 0) {
                    throw new ServiceException("尺码:" + k + ",剩余订单数量为0");
                }
            }
            returnList.add(viewDto);
        });
        return returnList;
    }

    @Override
    public List<OrderDetailsViewDto> queryByModelIdAndColorList(String styleId, List<String> articleNoList, List<String> orderIdList) {
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleId(styleId).orderIdList(orderIdList).articleNoList(articleNoList).build());
        List<OrderDetailsViewDto> returnList = new ArrayList<>();

        if (CollUtil.isEmpty(orderDetails)) {
            throw new ServiceException("当前国家订单下面未找到订单详情");
        }

        Map<String, List<OrderDetails>> articleNoGroup = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getArticleNo));

        articleNoGroup.forEach((articleNo,orderDetailList) -> {

            Map<String, List<OrderDetails>> measureArticleNoMap = orderDetailList.stream().collect(Collectors.groupingBy(OrderDetails::getMeasures));
            measureArticleNoMap.forEach((measures, v) -> {
                OrderDetailsViewDto viewDto = new OrderDetailsViewDto();
                viewDto.setStyleId(styleId);
                viewDto.setArticleNo(articleNo);
                viewDto.setMeasures(measures);
                if (CollUtil.isNotEmpty(v)) {
                    viewDto.setSumNumber(v.stream().mapToLong(OrderDetails::getNumber).sum());
                    if (viewDto.getSumNumber() == 0) {
                        throw new ServiceException("货号:"+ articleNo + ",尺码:" + measures + ",剩余订单数量为0");
                    }
                }
                returnList.add(viewDto);
            });
        });
        return returnList;
    }

    @Override
    public Object measureDetails(String styleId) {
        List<OrderDetailsViewDto> detailsViewDtoList = orderDetailsBiz.selectOrderDetailNum(styleId);
        if (CollectionUtil.isEmpty(detailsViewDtoList)) {
            ObjectNode resultNode = JsonUtils.createJson();
            resultNode.putPOJO("columns", this.buildMeasureDetailsTitle(new ArrayList<>()));
            resultNode.putPOJO("dataSource", JsonUtils.createArrayJson());
            return resultNode;
        }
        //所有存在的尺码
        Set<String> allExistingMeasure = detailsViewDtoList.stream().map(OrderDetailsViewDto::getMeasures).collect(Collectors.toSet());
        //要返回给前端的排序尺码
        List<String> resultSizeList = this.getResultSizeList(allExistingMeasure, styleId);
        //货号颜色
        Map<String, String> colorMap = new HashMap<>();
        //货号尺码的数量
        Map<String, Long> sizeMap = new LinkedHashMap<>();
        //列表维度的数据
        Set<String> dataSet = new LinkedHashSet<>();
        //所有货号
        Set<String> articleNoSet = new LinkedHashSet<>();
        detailsViewDtoList.forEach(i -> {
            String date = "";
            if (!Objects.isNull(i.getDeliveryTime())) {
                date = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, i.getDeliveryTime());
            }
            colorMap.put(i.getArticleNo(), i.getColour());
            String keySize = i.getArticleNo() + "," + date + "," + i.getMeasures();
            Long sizeN = sizeMap.getOrDefault(keySize, 0L);
            sizeMap.put(keySize, i.getNumber() + sizeN);
            dataSet.add(i.getArticleNo() + "," + date);
            articleNoSet.add(i.getArticleNo());
        });
        AtomicInteger sn = new AtomicInteger(1);
        List<Map<String, Object>> nodeList = new ArrayList<>();
        //第一次遍历取到所有节点
        dataSet.forEach(i -> {
            String[] str = CommonStringUtils.split(i, ",");
            Map<String, Object> json = new HashMap<>();
            String articleNo = str[0];
            json.put("sn", sn.getAndIncrement());
            json.put("articleNo", articleNo);
            json.put("color", colorMap.get(articleNo));
            json.put("deliveryTime", "");
            if (str.length > 1) {
                json.put("deliveryTime", str[1]);
            }
            AtomicReference<Long> count = new AtomicReference<>(0L);
            resultSizeList.forEach(j -> {
                Long num = sizeMap.getOrDefault(i + "," + j, 0L);
                json.put(j, num);
                count.updateAndGet(v -> v + num);
            });
            json.put("total", count.get());
            nodeList.add(json);
        });
        //所有货号，尺码数量总和：格式:{A={Type1=10, Type2=20}, B={Type1=30, Type2=40}}
        Map<String, Map<String, Long>> sizeTotalMap = detailsViewDtoList.stream()
                .collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo,
                        Collectors.groupingBy(OrderDetailsViewDto::getMeasures,
                                Collectors.summingLong(OrderDetailsViewDto::getNumber))));
        //所有货号数量总和
        Map<String, Long> articleNoTotalMap = detailsViewDtoList.stream()
                .collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo, Collectors.summingLong(OrderDetailsViewDto::getNumber)));

        ArrayNode dataSourceNode = JsonUtils.createArrayJson();
        //第二次遍历算合计
        articleNoSet.forEach(i -> {
//            ObjectNode sonObjectNode = JsonUtils.createJson();
//            ArrayNode sonTable = JsonUtils.createArrayJson();
            //合计数据的json节点
            ObjectNode sumNode = JsonUtils.createJson();
            nodeList.forEach(j -> {
                String articleNo = (String) j.get("articleNo");
                if (CommonStringUtils.equals(i, articleNo)) {
//                    sonTable.add(JsonUtils.parseObject(JsonUtils.toJsonString(j), ObjectNode.class));
                    dataSourceNode.add(JsonUtils.parseObject(JsonUtils.toJsonString(j), ObjectNode.class));
                    //单个货号的尺码数量
                    Map<String, Long> singleSizeTotalMap = sizeTotalMap.get(articleNo);
                    if (Objects.isNull(singleSizeTotalMap)) {
                        singleSizeTotalMap = new HashMap<>();
                    }
                    sumNode.put("sn", "合计");
                    ObjectNode spanNode = JsonUtils.createJson();
                    spanNode.put("colSpan", 4);
                    sumNode.put("sn_cellConfig", spanNode);
                    ObjectNode noSpanNode = JsonUtils.createJson();
                    noSpanNode.put("colSpan", 0);
                    sumNode.put("articleNo_cellConfig", noSpanNode);
                    sumNode.put("color_cellConfig", noSpanNode);
                    sumNode.put("deliveryTime_cellConfig", noSpanNode);
                    Map<String, Long> finalSingleSizeTotalMap = singleSizeTotalMap;
                    resultSizeList.forEach(k -> {
                        Long sizeNum = finalSingleSizeTotalMap.getOrDefault(k, 0L);
                        sumNode.put(k, sizeNum);
                    });
                    Long articleNoNum = articleNoTotalMap.getOrDefault(articleNo, 0L);
                    sumNode.put("total", articleNoNum);
                }
            });
            //           sonObjectNode.putPOJO("sonTable", sonTable);
//            sonObjectNode.putPOJO("sum", sumNode);
            dataSourceNode.add(sumNode);
        });

        ObjectNode resultNode = JsonUtils.createJson();
        resultNode.putPOJO("columns", this.buildMeasureDetailsTitle(resultSizeList));
        resultNode.putPOJO("dataSource", dataSourceNode);
        resultNode.putPOJO("isHideOperation", true);
        resultNode.putPOJO("isHidePagination", true);

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("tableConfig", resultNode);

        return resultMap;
    }

    @Override
    public Object measureGroupBy(String styleId) {
        List<OrderDetailsViewDto> detailsViewDtoList = orderDetailsBiz.selectMeasureNum(styleId);
        if (CollectionUtil.isEmpty(detailsViewDtoList)) {
            ObjectNode resultNode = JsonUtils.createJson();
            resultNode.putPOJO("columns", this.buildMeasureGroupByTitle(new ArrayList<>()));
            resultNode.putPOJO("dataSource", JsonUtils.createArrayJson());
            return resultNode;
        }
        //所有存在的尺码
        Set<String> allExistingMeasure = detailsViewDtoList.stream().map(OrderDetailsViewDto::getMeasures).collect(Collectors.toSet());
        //要返回给前端的排序尺码
        List<String> resultSizeList = this.getResultSizeList(allExistingMeasure, styleId);
        //货号颜色
        Map<String, String> colorMap = new HashMap<>();
        //货号尺码的数量
        Map<String, Long> sizeMap = new LinkedHashMap<>();
        //所有货号
        Set<String> articleNoSet = new LinkedHashSet<>();
        detailsViewDtoList.forEach(i -> {
            colorMap.put(i.getArticleNo(), i.getColour());
            sizeMap.put(i.getArticleNo() + "," + i.getMeasures(), i.getNumber());
            articleNoSet.add(i.getArticleNo());
        });
        //所有尺码数量总和
        Map<String, Long> measureTotalMap = detailsViewDtoList.stream()
                .collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures, Collectors.summingLong(OrderDetailsViewDto::getNumber)));
        AtomicInteger sn = new AtomicInteger(1);
        List<Map<String, Object>> nodeList = new ArrayList<>();
        //第一次遍历取到所有节点
        articleNoSet.forEach(i -> {
            Map<String, Object> json = new HashMap<>();
            json.put("sn", sn.getAndIncrement());
            json.put("articleNo", i);
            json.put("color", colorMap.get(i));
            AtomicReference<Long> count = new AtomicReference<>(0L);
            resultSizeList.forEach(j -> {
                Long num = sizeMap.getOrDefault(i + "," + j, 0L);
                json.put(j, num);
                count.updateAndGet(v -> v + num);
            });
            json.put("total", count.get());
            nodeList.add(json);
        });
        Map<String, Object> sumNode = new HashMap<>();
        sumNode.put("sn", "合计");
        //所有总数量
        AtomicReference<Long> totalSum = new AtomicReference<>(0L);
        resultSizeList.forEach(j -> {
            Long num = measureTotalMap.getOrDefault(j, 0L);
            sumNode.put(j, num);
            totalSum.updateAndGet(v -> v + num);
        });
        sumNode.put("total", totalSum.get());
        ObjectNode spanNode = JsonUtils.createJson();
        spanNode.put("colSpan", 3);
        sumNode.put("sn_cellConfig", spanNode);
        ObjectNode noSpanNode = JsonUtils.createJson();
        noSpanNode.put("colSpan", 0);
        sumNode.put("articleNo_cellConfig", noSpanNode);
        sumNode.put("color_cellConfig", noSpanNode);
        nodeList.add(sumNode);

        ObjectNode resultNode = JsonUtils.createJson();
        resultNode.putPOJO("columns", this.buildMeasureGroupByTitle(resultSizeList));
        resultNode.putPOJO("dataSource", nodeList);
        resultNode.putPOJO("isHideOperation", true);
        resultNode.putPOJO("isHidePagination", true);

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("tableConfig", resultNode);

        return resultMap;
    }


    /**
     * 修改订单数量
     *
     * @param requestParam
     * @return 结果
     */
    @Override
    public Boolean changeOrderNum(String requestParam) {
        JSONObject paramJb = checkParam(requestParam);
        Order order = orderBiz.queryById(paramJb.getStr("orderId"));
        checkCanBeModify(order, Boolean.TRUE);
        JSONObject trendsTableJb = paramJb.getJSONObject("trendsTable");

        JSONArray columnsJa = trendsTableJb.getJSONArray("columns");
        // key和尺码键值对
        Map<String, String> sizeMap = MapUtil.newIdentityMap(columnsJa.size() - 2);
        for (int i = 2; i < columnsJa.size(); i++) {
            JSONObject columnsJb = columnsJa.getJSONObject(i);
            sizeMap.put(columnsJb.getStr("dataIndex"), columnsJb.getStr("title"));
        }

        List<OrderDetailsAddDto> needAddOrderDetaillist = new ArrayList<>();
        JSONArray dataSourceJa = trendsTableJb.getJSONArray("dataSource");
        for (int i = 0; i < dataSourceJa.size(); i++) {
            JSONObject dataSourceJb = dataSourceJa.getJSONObject(i);
            for (String sizeKey : sizeMap.keySet()) {
                // 数量未填写则跳过
                if (!dataSourceJb.containsKey(sizeKey) || dataSourceJb.get(sizeKey) == null || dataSourceJb.getLong(sizeKey) == 0) {
                    continue;
                }
                OrderDetailsAddDto addDto = new OrderDetailsAddDto();
                addDto.setArticleNo(dataSourceJb.getStr("articleNo"));
                addDto.setColour(dataSourceJb.getStr("color"));
                addDto.setOrderId(order.getId());
                addDto.setStyleId(order.getStyleId());
                addDto.setMeasures(sizeMap.get(sizeKey));
                addDto.setNumber(dataSourceJb.getLong(sizeKey));
                needAddOrderDetaillist.add(addDto);
            }
        }
        List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderId(order.getId()).build());
        if (CollUtil.isNotEmpty(orderDetailsList)) {
            orderDetailsList.stream().map(OrderDetails::getId).forEach(orderDetailsBiz::delete);
        }
        return CollUtil.isNotEmpty(orderDetailsBiz.batchAdd(needAddOrderDetaillist))?Boolean.TRUE:Boolean.FALSE;
    }


    @Override
    public Object measureCountryGroupBy(String styleId) {


        //校验数据
        List<OrderDetailsViewDto> detailsViewDtoList = orderDetailsBiz.selectOrderIdMeasureNum(styleId);
        if (CollectionUtil.isEmpty(detailsViewDtoList)) {
            ObjectNode resultNode = JsonUtils.createJson();
            resultNode.putPOJO("columns", this.buildMeasureGroupByTitle(new ArrayList<>()));
            resultNode.putPOJO("dataSource", JsonUtils.createArrayJson());
            return resultNode;
        }

        //所有存在的尺码
        Set<String> allExistingMeasure = detailsViewDtoList.stream().map(OrderDetailsViewDto::getMeasures).collect(Collectors.toSet());
        //要返回给前端的排序尺码
        List<String> resultSizeList = this.getResultSizeList(allExistingMeasure, styleId);
        //所有尺码数量总和
        Map<String, Long> measureTotalMap = detailsViewDtoList.stream()
                .collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures, Collectors.summingLong(OrderDetailsViewDto::getNumber)));


        //订单分组一下
        Map<String, List<OrderDetailsViewDto>> orderDetailsByOrderIdGroup = detailsViewDtoList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getOrderId));

        //销售订单 区分国家
        List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().styleId(styleId).build());
        Map<String, List<Order>> orderByCountryIdGroup = orderList.stream().collect(Collectors.groupingBy(Order::getCountryId,LinkedHashMap::new,Collectors.toList()));

        //组装数据
        List<Map<String, Object>> nodeList = new ArrayList<>();
        //遍历不同国家
        for (Map.Entry<String, List<Order>> entry : orderByCountryIdGroup.entrySet()) {

            //对应国家下的订单数据
            List<Order> value = entry.getValue();
            List<OrderDetailsViewDto> orderDetailsViewDtos = new ArrayList<>();
            for (Order order : value) {
                List<OrderDetailsViewDto> detailsViewDtos = orderDetailsByOrderIdGroup.get(order.getId());
                if (CollUtil.isNotEmpty(detailsViewDtos)){
                    orderDetailsViewDtos.addAll(detailsViewDtos);
                }
            }

            //国家
            String countryName = value.get(0).getCountryName();

            //货号颜色
            Map<String, String> colorMap = new HashMap<>();
            //货号尺码的数量
            Map<String, Long> sizeMap = new LinkedHashMap<>();
            //所有货号
            Set<String> articleNoSet = new LinkedHashSet<>();
            orderDetailsViewDtos.forEach(i -> {
                colorMap.put(i.getArticleNo(), i.getColour());

                sizeMap.merge(i.getArticleNo() + "," + i.getMeasures(),i.getNumber(),Long::sum);
//                sizeMap.merge(sizeEntry.getKey(), markerPropMap.get(sizeEntry.getKey()) * prop.getStorey(), Integer::sum);

//                sizeMap.put(i.getArticleNo() + "," + i.getMeasures(), i.getNumber());
                articleNoSet.add(i.getArticleNo());
            });

            AtomicInteger sn = new AtomicInteger(1);
            //第一次遍历取到所有节点
            articleNoSet.forEach(i -> {
                Map<String, Object> json = new HashMap<>();
                json.put("sn", sn.getAndIncrement());
                json.put("countryName", countryName);
                json.put("articleNo", i);
                json.put("color", colorMap.get(i));
                AtomicReference<Long> count = new AtomicReference<>(0L);
                resultSizeList.forEach(j -> {
                    Long num = sizeMap.getOrDefault(i + "," + j, 0L);
                    json.put(j, num);
                    count.updateAndGet(v -> v + num);
                });
                json.put("total", count.get());
                nodeList.add(json);
            });
        }



        Map<String, Object> sumNode = new HashMap<>();
        sumNode.put("sn", "合计");
        //所有总数量
        AtomicReference<Long> totalSum = new AtomicReference<>(0L);
        resultSizeList.forEach(j -> {
            Long num = measureTotalMap.getOrDefault(j, 0L);
            sumNode.put(j, num);
            totalSum.updateAndGet(v -> v + num);
        });
        sumNode.put("total", totalSum.get());
        ObjectNode spanNode = JsonUtils.createJson();
        spanNode.put("colSpan", 3);
        sumNode.put("sn_cellConfig", spanNode);
        ObjectNode noSpanNode = JsonUtils.createJson();
        noSpanNode.put("colSpan", 0);
        sumNode.put("articleNo_cellConfig", noSpanNode);
        sumNode.put("color_cellConfig", noSpanNode);
        nodeList.add(sumNode);

        ObjectNode resultNode = JsonUtils.createJson();
        resultNode.putPOJO("columns", this.buildMeasureGroupByTitle(resultSizeList));
        resultNode.putPOJO("dataSource", nodeList);
        resultNode.putPOJO("isHideOperation", true);
        resultNode.putPOJO("isHidePagination", true);

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("tableConfig", resultNode);

        return resultMap;
    }

    @Override
    public List<OrderDetailsGetVo> transferArticleNo(OrderDetailsQueryDto orderDetailsQueryDto) {
        orderDetailsQueryDto.setOrderId(orderDetailsQueryDto.getTransferModelCode());
        PageInfo<OrderDetailsViewDto> orderDetails = orderDetailsBiz.queryOrderDetailsPage(orderDetailsQueryDto);
        if (orderDetails==null){
            return null;
        }
        Map<String, OrderViewDto> orderViewDtoMap = new HashMap<>();
        if (StrUtil.isBlank(orderDetailsQueryDto.getTransferModelCode())){
            List<String> orderIdList = orderDetails.getList().stream().map(OrderDetailsViewDto::getOrderId).distinct().collect(Collectors.toList());
            List<OrderViewDto> orderViewDtos = orderService.queryList(OrderQueryDto.builder().idList(orderIdList).build());
            orderViewDtoMap = orderViewDtos.stream().collect(Collectors.toMap(OrderViewDto::getId, Function.identity()));
        }else {
            List<OrderViewDto> orderViewDtos = orderService.queryList(OrderQueryDto.builder().id(orderDetailsQueryDto.getOrderId()).build());
            orderViewDtoMap = orderViewDtos.stream().collect(Collectors.toMap(OrderViewDto::getId, Function.identity()));
        }
        List<String> articleNoList = orderDetails.getList().stream().map(OrderDetailsViewDto::getArticleNo).collect(Collectors.toList());
        List<StockReceiptViewDto> stockReceiptViewDtos = stockReceiptClient.queryList(StockReceiptQueryDto.builder().articleNoList(articleNoList).build());
        Map<String, List<StockReceiptViewDto>> stockReceiptViewDtoMap= new HashMap<>();
        if (CollUtil.isNotEmpty(stockReceiptViewDtos)){
            stockReceiptViewDtoMap = stockReceiptViewDtos.stream().collect(Collectors.groupingBy(s -> s.getArticleNo() + "_" + s.getModelCode()));
        }

        List<OrderDetailsGetVo> orderDetailsGetVos = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        List<OrderDetailsViewDto> orderDetailsList = orderDetails.getList().stream().filter(i -> seen.add(i.getArticleNo())).collect(Collectors.toList());
        for (OrderDetailsViewDto details : orderDetailsList) {
            OrderDetailsGetVo detailsGetVo = new OrderDetailsGetVo();
            BeanUtil.copyProperties(details, detailsGetVo);

            if (orderViewDtoMap.containsKey(details.getOrderId())){
                OrderViewDto orderViewDto = orderViewDtoMap.get(details.getOrderId());
                detailsGetVo.setArtclNoModelCode(detailsGetVo.getArticleNo()+"_"+orderViewDto.getModelCode()+"_"+orderViewDto.getId());
                if (stockReceiptViewDtoMap.containsKey(details.getArticleNo() + "_" + orderViewDto.getModelCode())){
                    List<StockReceiptViewDto> stockReceiptViewDtoList = stockReceiptViewDtoMap.get(details.getArticleNo() + "_" + orderViewDto.getModelCode());
                    BigDecimal stockQuality = stockReceiptViewDtoList.stream().filter(s -> s.getStockQuantity() != null).map(StockReceiptViewDto::getStockQuantity)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    detailsGetVo.setTransferStockQuantity(stockQuality);
                }
            }
            orderDetailsGetVos.add(detailsGetVo);
        }
        return orderDetailsGetVos;
    }


    private JSONObject checkParam(String requestParam) {
        JSONObject paramJb = JSONUtil.parseObj(requestParam);
        if (!paramJb.containsKey("orderId")) {
            throw new ServiceException("未传递订单主键");
        }
        if (!paramJb.containsKey("trendsTable")) {
            throw new ServiceException("数据不能为空");
        }
        return paramJb;
    }

    /**
     * @describe 校验是否能修改销售订单数量信息
     * @author sxm
     * @date 2023/12/14 20:24
     **/
    private Boolean checkCanBeModify(Order order, Boolean submitBool) {
        InstructForm instructForm = instructFormBiz.queryByModel(InstructFormQueryDto.builder().eqStyleId(order.getStyleId()).build());
        if (submitBool && instructForm != null) {
            throw new ServiceException("该款式已创建工作指令单,无法进行修改");
        }
        if (submitBool && !Source.INSERT.getCode().equals(order.getSource())) {
            throw new ServiceException("该单来源非手动创建或Excel导入,无法进行修改");
        }
        // 未生成计划 且来源为插入 可再修改
        return instructForm == null && Source.INSERT.getCode().equals(order.getSource());
    }


    /**
     * 要返回给前端的排序尺码
     *
     * @param allExistingMeasure
     * @return
     */
    private List<String> getResultSizeList(Set<String> allExistingMeasure, String modelId) {
        ModelSize modelSize = modelSizeBiz.queryByModel(ModelSizeQueryDto.builder().eqModelId(modelId).build());
        if (Objects.isNull(modelSize)) {
            throw new ServiceException("该款式没有设置ModelSize数据");
        }
        //需要按照基础数据的尺码顺序排序
        DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
        sizeQueryDto.setSortColumn("+sort");
        sizeQueryDto.setSizeType(modelSize.getSizeDictionaryDetailCode());
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);
        //从基础数据里拿到所有尺码的排序数据
        List<String> allSize = dataSizeViewDtoList.stream().map(DataSizeViewDto::getName).collect(Collectors.toList());
        Set<String> allSizeSet = new LinkedHashSet<>(allSize);
        //要返回给前端的排序尺码
        return allSizeSet.stream().filter(allExistingMeasure::contains).toList();
    }

    /**
     * 组装列头
     *
     * @param resultSizeList
     * @return
     */
    private ArrayNode buildMeasureDetailsTitle(List<String> resultSizeList) {
        ArrayNode arrayNode = JsonUtils.createArrayJson();
        ObjectNode json = JsonUtils.createJson();
        json.put("dataIndex", "sn");
        json.put("title", "序号");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "articleNo");
        json.put("title", "货号");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "color");
        json.put("title", "颜色");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "deliveryTime");
        json.put("title", "确认合同期");
        arrayNode.add(json);
        resultSizeList.forEach(i -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("dataIndex", i);
            node.put("title", i);
            arrayNode.add(node);
        });
        json = JsonUtils.createJson();
        json.put("dataIndex", "total");
        json.put("title", "合计数量");
        arrayNode.add(json);
        return arrayNode;
    }

    private ArrayNode buildMeasureGroupByTitle(List<String> resultSizeList) {
        ArrayNode arrayNode = JsonUtils.createArrayJson();
        ObjectNode json = JsonUtils.createJson();
        json.put("dataIndex", "sn");
        json.put("title", "序号");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "countryName");
        json.put("title", "国家");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "articleNo");
        json.put("title", "货号");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "color");
        json.put("title", "颜色");
        arrayNode.add(json);
        resultSizeList.forEach(i -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("dataIndex", i);
            node.put("title", i);
            arrayNode.add(node);
        });
        json = JsonUtils.createJson();
        json.put("dataIndex", "total");
        json.put("title", "合计数量");
        arrayNode.add(json);
        return arrayNode;
    }

}
