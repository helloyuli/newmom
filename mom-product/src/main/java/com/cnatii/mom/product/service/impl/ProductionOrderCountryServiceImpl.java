package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.product.KvgrBrandType;
import com.cnatii.mom.common.enums.product.KvgrSizeType;
import com.cnatii.mom.common.enums.product.OrderType;
import com.cnatii.mom.common.enums.product.SpartType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncOrderDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncOrderLineDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncTaOrderParam;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.OrderColorPriceMapper;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.mapper.ProductionOrderCountryInfoMapper;
import com.cnatii.mom.product.mapper.ProductionOrderCountryMapper;
import com.cnatii.mom.product.service.ModelService;
import com.cnatii.mom.product.service.ProductionOrderCountryService;
import com.cnatii.mom.product.vo.input.poi.EasyPoiProductionOrderCountryDto;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 生产订单关联国家 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Slf4j
@Service
public class ProductionOrderCountryServiceImpl implements ProductionOrderCountryService {

    @Resource
    private ModelService modelService;
    @Resource
    private ProductionOrderCountryBiz productionOrderCountryBiz;
    @Resource
    private ProductionOrderCountryInfoBiz productionOrderCountryInfoBiz;
    @Resource
    private ProductionOrderCountryInfoLinkBiz productionOrderCountryInfoLinkBiz;
    @Resource
    private ProductionOrderCountrySizeBiz productionOrderCountrySizeBiz;
    @Resource
    private ModelSizeBiz modelSizeBiz;
    @Resource
    private OrderBiz orderBiz;
    @Resource
    private OrderDetailsBiz orderDetailsBiz;
    @Resource
    private OrderColorPriceBiz orderColorPriceBiz;
    @Resource
    private CommonLogic commonLogic;
    @Resource
    private DataCustomerClient dataCustomerClient;
    @Resource
    private ThirdSapClient thirdSapClient;
    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;
    @Resource
    private ProductionOrderBiz productionOrderBiz;

    @Override
    public ProductionOrderCountryInfoViewDto queryProductionOrderCountryInfoById(String id) {
        ProductionOrderCountryInfo viewDto = productionOrderCountryInfoBiz.queryById(id);
        if (viewDto == null) {
            return null;
        }

        ProductionOrderCountryInfoViewDto getProductionOrderCountryVo = ProductionOrderCountryInfoMapper.INSTANCE.entity2ViewDto(viewDto);
        initListResult(List.of(getProductionOrderCountryVo));
        return getProductionOrderCountryVo;
    }

    @Override
    public PageInfo<ProductionOrderCountryInfoViewDto> queryProductionOrderCountryInfoPage(ProductionOrderCountryInfoQueryDto queryProductionOrderCountryDto) {
        PageInfo<ProductionOrderCountryInfoViewDto> pageInfo = productionOrderCountryInfoBiz.queryProductionOrderCountryInfoPage(queryProductionOrderCountryDto);

        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;

    }

    @Override
    public Object queryCountrySizeList(String productionOrderCountryInfoId) {
        ProductionOrderCountryInfo productionOrderCountryInfo = productionOrderCountryInfoBiz.queryById(productionOrderCountryInfoId);
        if (productionOrderCountryInfo == null) {
            throw new ServiceException("生产订单国家信息不存在");
        }

        List<ProductionOrderCountryInfoLink> productionOrderCountryInfoLinkList = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder()
                        .productionOrderCountryInfoId(productionOrderCountryInfoId)
                        .build()
        );
        if (CollUtil.isEmpty(productionOrderCountryInfoLinkList)) {
            return Map.of();
        }

        List<String> productionOrderCountryIdList = productionOrderCountryInfoLinkList.stream()
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryId)
                .distinct()
                .toList();
        List<ProductionOrderCountry> productionOrderCountryList = productionOrderCountryBiz.queryList(ProductionOrderCountryQueryDto.builder()
                .idList(productionOrderCountryIdList).build());
        if (CollectionUtil.isEmpty(productionOrderCountryList)) {
            return Map.of();
        }

        // 创建根对象
        JSONObject rootObj = JSONUtil.createObj();

        // 生成生产订单国家的尺码表格
        JSONObject tableObj = buildProductionOrderCountryTrendsTable(
                productionOrderCountryInfo,
                productionOrderCountryList.stream().map(ProductionOrderCountry::getModelId).distinct().toList(),
                productionOrderCountryList.stream().map(ProductionOrderCountry::getId).distinct().toList()
        );

        // 设置表格隐藏操作和分页
        tableObj.set("isHideOperation", Boolean.TRUE);
        tableObj.set("isHidePagination", Boolean.TRUE);

        rootObj.set("tableConfig", tableObj);
        return rootObj;
    }

    @Override
    public List<ProductionOrderCountryProductOrderViewDto> queryProductOrderList(String productionOrderCountryInfoId) {
        List<ProductionOrderCountryInfoLink> productionOrderCountryInfoLinkList = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder()
                        .productionOrderCountryInfoId(productionOrderCountryInfoId)
                        .build()
        );
        if (CollUtil.isEmpty(productionOrderCountryInfoLinkList)) {
            return List.of();
        }

        List<ProductionOrderCountry> productionOrderCountryList = productionOrderCountryBiz.queryList(
                ProductionOrderCountryQueryDto.builder()
                        .idList(productionOrderCountryInfoLinkList.stream()
                                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryId)
                                .filter(StrUtil::isNotBlank)
                                .distinct()
                                .toList())
                        .build()
        );
        if (CollUtil.isEmpty(productionOrderCountryList)) {
            return List.of();
        }

        // 2. 查询国家尺码数据
        List<ProductionOrderCountrySize> productionOrderCountrySizeList = productionOrderCountrySizeBiz.queryList(
                ProductionOrderCountrySizeQueryDto.builder()
                        .productionOrderCountryIdList(productionOrderCountryList.stream()
                                .map(ProductionOrderCountry::getId)
                                .filter(StrUtil::isNotBlank)
                                .distinct()
                                .toList())
                        .build()
        );

        if (CollUtil.isEmpty(productionOrderCountrySizeList)) {
            return List.of();
        }

        // 4. 查询销售订单数据
        List<Order> orders = orderBiz.queryList(
                OrderQueryDto.builder()
                        .idList(productionOrderCountrySizeList.stream()
                                .map(ProductionOrderCountrySize::getOrderId)
                                .filter(StrUtil::isNotBlank)
                                .distinct()
                                .toList())
                        .build()
        );

        if (CollUtil.isEmpty(orders)) {
            return List.of();
        }

        // 5. 转换为视图DTO（手动转换）
        List<ProductionOrderCountryProductOrderViewDto> result = ProductionOrderCountryMapper.INSTANCE.productOrderList2ProductOrderViewDtoList(orders);

        // 6. 初始化列表结果数据
        initProductOrderListResult(result);

        return result;
    }


    /**
     * 同安-将销售订单同步到SAP
     * <p>
     * 该方法负责将同安系统的销售订单数据转换为SAP格式并同步到SAP系统
     * 采用多维度分组策略和三级分批处理机制确保数据一致性和系统可靠性
     *
     * @param orderQueryDto 查询参数，包含要同步的订单ID列表
     * @return 同步结果，true表示成功，false表示失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean taSyncOrderToSap(ProductionOrderCountryInfoQueryDto orderQueryDto) {
        try {
            // 1. 订单验证与预处理
            SyncOrderContext context = validateAndPrepareOrders(orderQueryDto);

            // 2. 构建SAP同步参数
            List<ThirdSapSyncTaOrderParam> sapSyncParams = buildSapSyncParameters(context);

            if (CollUtil.isEmpty(sapSyncParams)) {
                throw new ServiceException("没有可同步的订单");
            }

            // 3. 调用SAP接口
            List<ThirdSapSyncOrderDto> sapResponse = callSapInterface(sapSyncParams);

            // 4. 处理SAP响应并更新本地数据

            return processSapResponseAndUpdateLocal(sapResponse, context);

        } catch (Exception e) {
            throw new ServiceException("SAP订单同步失败: " + e.getMessage());
        }
    }

    @Override
    public void taExportExcel(HttpServletResponse response, ProductionOrderCountryInfoQueryDto orderQueryDto) {
        List<ProductionOrderCountryInfoViewDto> exportDataList = new ArrayList<>();

        // 查询导出数据
        if (CollUtil.isNotEmpty(orderQueryDto.getIdList())) {
            // 根据ID列表查询
            PageInfo<ProductionOrderCountryInfoViewDto> pageInfo = queryProductionOrderCountryInfoPage(
                    ProductionOrderCountryInfoQueryDto.builder()
                            .idList(orderQueryDto.getIdList())
                            .index(1)
                            .size(orderQueryDto.getIdList().size())
                            .build()
            );
            exportDataList = pageInfo != null ? pageInfo.getList() : new ArrayList<>();
        } else {
            // 查询所有数据
            orderQueryDto.setIndex(1);
            orderQueryDto.setSize(10000);
            PageInfo<ProductionOrderCountryInfoViewDto> pageInfo = queryProductionOrderCountryInfoPage(orderQueryDto);
            exportDataList = pageInfo != null ? pageInfo.getList() : new ArrayList<>();
        }

        if (CollUtil.isEmpty(exportDataList)) {
            throw new ServiceException("当前条件未查询到需要导出的生产订单国家数据");
        }

        // 转换为导出对象列表 - 使用MapStruct自动转换
        List<EasyPoiProductionOrderCountryDto> easyPoiProductionOrderCountryList =
                ProductionOrderCountryInfoMapper.INSTANCE.viewDtoList2ExportDtoList(exportDataList);

        try {
            String filename = "订单信息" + DateUtil.format(new Date(), DatePattern.PURE_DATETIME_PATTERN);
            ExcelUtil.exportExcel(easyPoiProductionOrderCountryList, filename, EasyPoiProductionOrderCountryDto.class, response);
        } catch (Exception e) {
            log.error("ProductionOrderCountryServiceImpl.taExportExcel:{}", e.getMessage());
            throw new ServiceException("导出失败");
        }
    }


    /**
     * 初始化生产订单关联销售订单列表结果
     *
     * @param resultList 结果列表
     */
    private void initProductOrderListResult(List<ProductionOrderCountryProductOrderViewDto> resultList) {
        if (CollUtil.isEmpty(resultList)) {
            return;
        }

        // 1. 获取款式相关信息
        Map<String, ModelViewDto> modelMap = getModelViewDtoMap(resultList);
        // 2. 获取订单详情数据计算订单数量
        Map<String, List<OrderDetails>> orderDetailsMap = getDetailsMap(resultList);

        // 3. 初始化每个订单的数据
        for (ProductionOrderCountryProductOrderViewDto dto : resultList) {
            // 设置款式相关信息
            if (CollUtil.isNotEmpty(modelMap) && StrUtil.isNotBlank(dto.getStyleId())) {
                ModelViewDto model = modelMap.get(dto.getStyleId());
                if (model != null) {
                    dto.setBrandName(model.getBrandName());
                    dto.setModelCode(model.getModelCode());
                    dto.setTopicName(model.getTopicName());
                    dto.setStoryPack(model.getStoryPack());
                    dto.setStyleClassifyName(model.getStyleClassifyName());
                    dto.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
                    dto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                    dto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                    dto.setKnitWovenDictionaryDetailName(model.getKnitWovenDictionaryDetailName());
                    dto.setSeriesName(model.getSeriesName());
                    dto.setBusinessPieceName(model.getBusinessPieceName());
                    dto.setImgUrlList(model.getImgUrlList());
                }
            }

            // 设置是否免费名称
            if (dto.getFreeFlag() != null) {
                dto.setFreeFlagName(dto.getFreeFlag() ? "是" : "否");
            }

            // 计算订单数量
            if (CollUtil.isNotEmpty(orderDetailsMap)) {
                List<OrderDetails> orderDetails = orderDetailsMap.get(dto.getId());
                if (CollUtil.isNotEmpty(orderDetails)) {
                    long orderQuality = orderDetails.stream()
                            .filter(detail -> detail.getNumber() != null)
                            .mapToLong(OrderDetails::getNumber)
                            .sum();
                    dto.setOrderQuality(orderQuality);
                }
            }

            // 设置审核状态名称
            if (dto.getAuditStatus() != null) {
                dto.setAuditStatusName(dto.getAuditStatus() ? "已审核" : "待审核");
            }

            // 设置短出数默认值
            if (dto.getShortage() == null) {
                dto.setShortage(0);
            }
        }
    }

    private Map<String, List<OrderDetails>> getDetailsMap(List<ProductionOrderCountryProductOrderViewDto> resultList) {
        List<String> orderIdList = resultList.stream()
                .map(ProductionOrderCountryProductOrderViewDto::getId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();

        Map<String, List<OrderDetails>> orderDetailsMap = new HashMap<>();
        if (CollUtil.isNotEmpty(orderIdList)) {
            List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(
                    OrderDetailsQueryDto.builder().orderIdList(orderIdList).build()
            );
            if (CollUtil.isNotEmpty(orderDetailsList)) {
                orderDetailsMap = orderDetailsList.stream().collect(
                        Collectors.groupingBy(OrderDetails::getOrderId)
                );
            }
        }
        return orderDetailsMap;
    }

    private Map<String, ModelViewDto> getModelViewDtoMap(List<ProductionOrderCountryProductOrderViewDto> resultList) {
        List<String> styleIdList = resultList.stream()
                .map(ProductionOrderCountryProductOrderViewDto::getStyleId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();

        Map<String, ModelViewDto> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(styleIdList)) {
            List<ModelViewDto> modelViewDtoList = modelService.queryModelList(
                    ModelQueryDto.builder().idList(styleIdList).build()
            );
            if (CollUtil.isNotEmpty(modelViewDtoList)) {
                modelMap = modelViewDtoList.stream().collect(
                        Collectors.toMap(ModelViewDto::getId, Function.identity())
                );
            }
        }
        return modelMap;
    }

    private void initListResult(List<ProductionOrderCountryInfoViewDto> list) {
        if (CollectionUtil.isEmpty(list)) {
            return;
        }

        // 1. 查询关联数据并构建映射关系
        InitDataContext dataContext = buildInitDataContext(list);

        // 2. 计算订单数量
        Map<String, Long> orderCountMap = calculateOrderCount(dataContext);

        // 3. 填充视图对象数据
        fillViewData(list, dataContext, orderCountMap);
    }

    /**
     * 查询关联数据并构建初始化数据上下文
     */
    private InitDataContext buildInitDataContext(List<ProductionOrderCountryInfoViewDto> list) {
        // 提取主键列表
        List<String> infoIds = list.stream()
                .map(ProductionOrderCountryInfoViewDto::getId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        // 查询关联表
        List<ProductionOrderCountryInfoLink> linkList = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder()
                        .productionOrderCountryInfoIdList(infoIds)
                        .build()
        );

        // 查询款式数据
        List<String> modelIds = list.stream()
                .map(ProductionOrderCountryInfoViewDto::getModelId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();
        List<ModelViewDto> modelList = modelService.queryModelList(ModelQueryDto.builder().idList(modelIds).build());
        Map<String, ModelViewDto> modelMap = Optional.ofNullable(modelList).orElseGet(List::of).stream()
                .collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        // 如果linkList为空，返回空的InitDataContext对象而不是null
        if (CollUtil.isEmpty(linkList)) {
            return new InitDataContext(Map.of(), modelMap, Map.of(), Map.of());
        }

        // 构建关联映射
        Map<String, Set<String>> infoIdToCountryIdsMap = linkList.stream()
                .collect(Collectors.groupingBy(
                        ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId,
                        Collectors.mapping(ProductionOrderCountryInfoLink::getProductionOrderCountryId, Collectors.toSet())
                ));


        // 获取最后订单批次名称
        Map<String, String> countryInfoLastBatchMap = list.stream()
                .filter(dto -> StrUtil.isNotBlank(dto.getLastOrderBatchName()))
                .collect(Collectors.toMap(ProductionOrderCountryInfoViewDto::getId, ProductionOrderCountryInfoViewDto::getLastOrderBatch));

        // 查询生产订单国家数据
        List<String> countryIds = linkList.stream()
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();
        List<ProductionOrderCountrySize> countrySizeList = productionOrderCountrySizeBiz.queryList(
                ProductionOrderCountrySizeQueryDto.builder().productionOrderCountryIdList(countryIds).build()
        );

        Map<String, List<ProductionOrderCountrySize>> countryIdToCountrySizeMap = Optional.ofNullable(countrySizeList).orElseGet(List::of).stream()
                .collect(Collectors.groupingBy(ProductionOrderCountrySize::getProductionOrderCountryId));

        return new InitDataContext(infoIdToCountryIdsMap, modelMap, countryInfoLastBatchMap, countryIdToCountrySizeMap);
    }

    /**
     * 计算订单数量
     */
    private Map<String, Long> calculateOrderCount(InitDataContext dataContext) {
        Map<String, Long> result = new HashMap<>();

        // 遍历每个生产订单国家信息，汇总订单数量
        for (Map.Entry<String, Set<String>> entry : dataContext.infoIdToCountryIdsMap.entrySet()) {
            String infoId = entry.getKey();
            Set<String> countryIds = entry.getValue();

            String lastOrderBatch = dataContext.countryInfoLastBatchMap.get(infoId);
            long totalCount = countryIds.stream()
                    .mapToLong(countryId -> {
                        List<ProductionOrderCountrySize> countrySizeList = dataContext.countryIdToCountrySizeMap.getOrDefault(countryId, List.of());
                        return countrySizeList.stream()
                                .filter(countrySize -> ObjUtil.equals(countrySize.getOrderBatch(), lastOrderBatch))
                                .mapToLong(ProductionOrderCountrySize::getNumber)
                                .sum();
                    })
                    .sum();

            result.put(infoId, totalCount);
        }

        return result;
    }

    /**
     * 填充视图对象数据
     */
    private void fillViewData(List<ProductionOrderCountryInfoViewDto> list, InitDataContext dataContext, Map<String, Long> orderCountMap) {
        for (ProductionOrderCountryInfoViewDto viewDto : list) {
            ModelViewDto modelDto = dataContext.modelMap.get(viewDto.getModelId());
            if (modelDto != null) {
                // 设置款式相关信息
                viewDto.setModelCode(viewDto.getSuitModelCode());
                viewDto.setStyleClassifyName(modelDto.getStyleClassifyName());
                viewDto.setBrandId(modelDto.getBrandId());
                viewDto.setBrandName(modelDto.getBrandName());
                viewDto.setKnitWovenDictionaryDetailCode(modelDto.getKnitWovenDictionaryDetailCode());
                viewDto.setKnitWovenDictionaryDetailName(modelDto.getKnitWovenDictionaryDetailName());
                viewDto.setBusinessPieceId(modelDto.getBusinessPieceId());
                viewDto.setBusinessPieceName(modelDto.getBusinessPieceName());
                viewDto.setSeriesId(modelDto.getSeriesId());
                viewDto.setSeriesName(modelDto.getSeriesName());
            }

            // 设置订单数量
            viewDto.setOrderCount(orderCountMap.getOrDefault(viewDto.getId(), 0L));
        }
    }

    /**
     * 初始化数据上下文 - 封装初始化过程中需要的数据
     */
    private record InitDataContext(
            /**
             * 生产订单国家信息ID到生产订单国家ID列表的映射
             */
            Map<String, Set<String>> infoIdToCountryIdsMap,

            /**
             * 款式ID到款式视图的映射
             */
            Map<String, ModelViewDto> modelMap,

            /**
             * 生产订单国家信息ID到生产订单国家最后批次名称的映射
             */
            Map<String, String> countryInfoLastBatchMap,

            /**
             * 生产订单国家ID到生产订单ID的映射
             */
            Map<String, List<ProductionOrderCountrySize>> countryIdToCountrySizeMap
    ) {
    }

    /**
     * 生产订单国家页面生成动态表格方法
     *
     * @param modelIdList                  样式id
     * @param productionOrderCountryIdList 生产订单国家id
     * @return {@link JSONObject}
     */
    private JSONObject buildProductionOrderCountryTrendsTable(
            ProductionOrderCountryInfo productionOrderCountryInfo,
            List<String> modelIdList,
            List<String> productionOrderCountryIdList
    ) {
        JSONObject returnObj = JSONUtil.createObj();
        if (CollectionUtil.isEmpty(modelIdList) || CollectionUtil.isEmpty(productionOrderCountryIdList)) {
            return returnObj;
        }

        // 获取款式尺码信息
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelSizes)) {
            modelSizes = modelSizes.stream().sorted(Comparator.comparing(ModelSize::getSort)).toList();
        }

        List<ProductionOrderCountry> productionOrderCountries = productionOrderCountryBiz.queryList(
                ProductionOrderCountryQueryDto.builder()
                        .idList(productionOrderCountryIdList)
                        .build()
        );
        Map<String, ProductionOrderCountry> productionOrderCountryMap = Optional.ofNullable(productionOrderCountries).orElseGet(List::of).stream()
                .collect(Collectors.toMap(ProductionOrderCountry::getId, productionOrderCountry -> productionOrderCountry));

        // 获取生产订单国家尺码数据
        List<ProductionOrderCountrySize> productionOrderCountrySizes = productionOrderCountrySizeBiz.queryList(
                ProductionOrderCountrySizeQueryDto.builder()
                        .productionOrderCountryIdList(productionOrderCountryIdList)
                        .orderBatch(productionOrderCountryInfo.getLastOrderBatch())
                        .build()
        );

        // 整理数据 - 按货号和交期分组
        Map<String, List<ProductionOrderCountrySize>> articleMap = Optional.ofNullable(productionOrderCountrySizes).orElseGet(List::of).stream()
                .collect(Collectors.groupingBy(size -> size.getArticleNo() + "-" + (size.getDeliveryTime() != null ? size.getDeliveryTime().toString() : "null")));

        // 拼接表头
        JSONArray columns = JSONUtil.createArray();
        // 货号
        columns.add(createColumnObject("articleNo", "货号"));
        // 颜色
        columns.add(createColumnObject("color", "颜色"));
        // 交期
        columns.add(createColumnObject("deliveryTime", "交期"));
        // 交期
        columns.add(createColumnObject("posnr", "SAP行号"));

        // 尺码列
        int i = 1;
        Map<String, String> sizeDataMap = new HashMap<>();
        Map<String, Object> fieldPropsMap = new HashMap<>();
        fieldPropsMap.put("min", 0);
        fieldPropsMap.put("complexBool", Boolean.TRUE);

        for (ModelSize modelSize : modelSizes) {
            columns.add(createColumnPointObject("size" + i, modelSize.getDataSizeName(), "number", fieldPropsMap));
            sizeDataMap.put(modelSize.getDataSizeName(), "size" + i);
            i++;
        }

        // 添加合计列
        columns.add(createColumnPointObject("total", "合计", "number", fieldPropsMap));
        returnObj.set("columns", columns);

        // 拼接数据
        JSONArray dataSource = JSONUtil.createArray();

        if (CollUtil.isNotEmpty(articleMap)) {
            // 按货号和交期组合键排序
            List<String> sortedArticleNos = articleMap.keySet().stream().sorted().toList();

            for (String articleNoWithDeliveryTime : sortedArticleNos) {
                List<ProductionOrderCountrySize> sizesForArticle = articleMap.get(articleNoWithDeliveryTime);

                ProductionOrderCountrySize firstSize = sizesForArticle.get(0);
                ProductionOrderCountry country = productionOrderCountryMap.get(firstSize.getProductionOrderCountryId());
                // 从组合键中分离货号
                String articleNo = firstSize.getArticleNo();

                // 获取颜色信息（假设同一货号的颜色相同）
                String color = firstSize.getColour();
                JSONObject tmpDataSource = JSONUtil.createObj();
                tmpDataSource.set("articleNo", articleNo);
                tmpDataSource.set("color", color);
                tmpDataSource.set("deliveryTime", firstSize.getDeliveryTime() != null ? LocalDateTimeUtil.format(firstSize.getDeliveryTime(), "yyyy-MM-dd") : null);
                tmpDataSource.set("posnr", country.getPosnr());

                long total = 0; // 用于存储每行的合计值

                // 填充尺码数据
                for (ProductionOrderCountrySize countrySize : sizesForArticle) {
                    String sizeKey = sizeDataMap.get(countrySize.getMeasures());
                    if (StrUtil.isNotBlank(sizeKey) && countrySize.getNumber() != null) {
                        Long num = tmpDataSource.getLong(sizeKey);
                        tmpDataSource.set(sizeKey, Optional.ofNullable(num).orElse(0L) + countrySize.getNumber());
                        total += ObjUtil.equals(productionOrderCountryInfo.getLastOrderBatch(), countrySize.getOrderBatch()) ?
                                countrySize.getNumber() : 0L; // 累加每个尺码的数量到合计值
                    }
                }

                tmpDataSource.set("total", total); // 设置合计值
                dataSource.add(tmpDataSource);
            }
        }

        // 添加合计行
        addTotalRow(dataSource, sizeDataMap);
        returnObj.set("dataSource", dataSource);

        return returnObj;
    }

    /**
     * 创建表头对象
     *
     * @param dataIndex 数据索引
     * @param title     标题
     * @return {@link JSONObject}
     */
    private JSONObject createColumnObject(String dataIndex, String title) {
        JSONObject obj = JSONUtil.createObj();
        obj.set("dataIndex", dataIndex);
        obj.set("title", title);
        return obj;
    }

    /**
     * 创建带数值类型的表头对象
     *
     * @param dataIndex  数据索引
     * @param title      标题
     * @param valueType  值类型
     * @param fieldProps 字段属性
     * @return {@link JSONObject}
     */
    private JSONObject createColumnPointObject(String dataIndex, String title, String valueType, Map<String, Object> fieldProps) {
        JSONObject obj = createColumnObject(dataIndex, title);
        obj.set("valueType", valueType);
        JSONObject fieldProp = JSONUtil.createObj();
        if (CollUtil.isNotEmpty(fieldProps)) {
            fieldProp.putAll(fieldProps);
        }
        obj.set("fieldProps", fieldProp);
        return obj;
    }

    /**
     * 添加合计行
     *
     * @param dataSource  数据源
     * @param sizeDataMap 尺码数据映射
     */
    private void addTotalRow(JSONArray dataSource, Map<String, String> sizeDataMap) {
        JSONObject totalRow = JSONUtil.createObj();
        totalRow.set("articleNo", "合计");
        totalRow.set("color", "color");

        // 配置货号字段的 cellConfig，colSpan 为 2
        Map<String, Integer> articleNoCellConfig = new HashMap<>();
        articleNoCellConfig.put("colSpan", 2);
        totalRow.set("articleNo_cellConfig", articleNoCellConfig);

        // 配置颜色字段的 cellConfig，colSpan 为 0
        Map<String, Integer> colorCellConfig = new HashMap<>();
        colorCellConfig.put("colSpan", 0);
        totalRow.set("color_cellConfig", colorCellConfig);
        totalRow.set("disabled", true);

        // 初始化每个尺码的合计值
        Map<String, Long> sizeTotals = new HashMap<>();
        for (String sizeKey : sizeDataMap.values()) {
            sizeTotals.put(sizeKey, 0L);
        }

        // 计算每个尺码的合计值
        for (int j = 0; j < dataSource.size(); j++) {
            JSONObject row = dataSource.getJSONObject(j);
            for (Map.Entry<String, Long> entry : sizeTotals.entrySet()) {
                String key = entry.getKey();
                // 获取值并处理可能的null情况
                Object valueObj = row.get(key);
                if (valueObj != null) {
                    long value = 0;
                    if (valueObj instanceof Number) {
                        value = ((Number) valueObj).longValue();
                    } else if (valueObj instanceof String) {
                        try {
                            value = Long.parseLong((String) valueObj);
                        } catch (NumberFormatException e) {
                            // 如果转换失败，保持默认值0
                        }
                    }
                    entry.setValue(entry.getValue() + value);
                }
            }
        }

        // 设置每个尺码的合计值到合计行，包括所有尺码列（即使为0也要设置）
        for (String sizeKey : sizeDataMap.values()) {
            Long sizeTotal = sizeTotals.getOrDefault(sizeKey, 0L);
            totalRow.set(sizeKey, sizeTotal);
        }

        // 计算总合计值
        long grandTotal = sizeTotals.values().stream().mapToLong(Long::longValue).sum();
        totalRow.set("total", grandTotal);

        // 将合计行添加到数据源
        dataSource.add(totalRow);
    }

    // =========================== SAP同步相关方法 ===========================

    /**
     * SAP同步上下文信息
     * 封装同步过程中需要的各种数据和映射关系
     */
    @Data
    private static class SyncOrderContext {
        /**
         * 销售订单列表
         */
        private List<OrderViewDto> orders;
        /**
         * 生产订单国家列表
         */
        private List<ProductionOrderCountry> productionOrderCountries;
        /**
         * 生产订单国家ID映射
         */
        private Map<String, ProductionOrderCountry> productionOrderCountryMap;
        /**
         * 销售订单分组 - 按生产订单号+国家+交期+翻单标识
         */
        private Map<String, List<OrderViewDto>> orderGroupMap;
        /**
         * 客户映射
         */
        private Map<String, DataCustomerViewDto> customerMap;
        /**
         * 款式映射
         */
        private Map<String, Model> modelMap;
        /**
         * SAP基础配置信息
         */
        private BasicInfoConfigDto basicInfoConfig;
    }

    /**
     * 1. 订单验证与预处理
     * 根据SAP系统集成规范，进行严格的数据校验和预处理
     *
     * @param orderQueryDto 查询参数
     * @return 同步上下文信息
     */
    private SyncOrderContext validateAndPrepareOrders(ProductionOrderCountryInfoQueryDto orderQueryDto) {
        // 参数校验
        List<String> productionOrderCountryInfoIdList = orderQueryDto.getIdList();
        if (CollUtil.isEmpty(productionOrderCountryInfoIdList)) {
            throw new ServiceException("请选择要同步的订单！");
        }

        SyncOrderContext context = new SyncOrderContext();

        // 查询并验证订单数据
        List<OrderViewDto> orders = queryAndValidateOrders(productionOrderCountryInfoIdList);
        context.setOrders(orders);

        // 查询生产订单国家数据
        List<ProductionOrderCountry> productionOrderCountries = queryProductionOrderCountries(orders);
        context.setProductionOrderCountries(productionOrderCountries);

        // 构建数据映射关系
        buildDataMappings(context);

        return context;
    }

    /**
     * 查询并验证订单数据
     * 确保订单为正式订单且已审核
     */
    private List<OrderViewDto> queryAndValidateOrders(List<String> productionOrderCountryInfoIdList) {

        List<String> orderIds = this.queryTargetOrderIds(productionOrderCountryInfoIdList);

        // 查询销售订单数据
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder()
                .idList(orderIds.stream().toList())
                .auditStatus(true)  // 只查询已审核的订单
                .build());

        if (CollUtil.isEmpty(orders)) {
            throw new ServiceException("查询不到对应的销售订单数据！");
        }

        // 验证订单审核状态
        List<String> unAuditedOrderNumbers = orders.stream()
                .filter(order -> !order.getAuditStatus())
                .map(Order::getOrderNumber)
                .toList();

        if (CollUtil.isNotEmpty(unAuditedOrderNumbers)) {
            throw new ServiceException("存在未审核的订单：" + String.join(",", unAuditedOrderNumbers));
        }

        // 转换为视图对象并初始化详细信息
        return convertToOrderViewDtos(orders);
    }

    private List<String> queryTargetOrderIds(List<String> productionOrderCountryInfoIdList) {
        // 1. 数据查询 (与原版一致)
        List<ProductionOrderCountryInfo> productionOrderCountryInfos = productionOrderCountryInfoBiz.listByIds(productionOrderCountryInfoIdList);
        if (CollUtil.isEmpty(productionOrderCountryInfos)) {
            throw new ServiceException("未找到有效的生产订单国家信息！");
        }

        List<ProductionOrderCountryInfoLink> productionOrderCountryInfoLinks = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder().productionOrderCountryInfoIdList(productionOrderCountryInfoIdList).build()
        );
        if (CollUtil.isEmpty(productionOrderCountryInfoLinks)) {
            throw new ServiceException("未找到有效的生产订单国家视图记录！");
        }

        List<String> productionOrderCountryIds = productionOrderCountryInfoLinks.stream()
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryId)
                .distinct() // 去重，减少后续数据库查询的数据量
                .toList();

        List<ProductionOrderCountrySize> productionOrderCountrySizeList = productionOrderCountrySizeBiz.queryList(
                ProductionOrderCountrySizeQueryDto.builder().productionOrderCountryIdList(productionOrderCountryIds).build()
        );
        if (CollUtil.isEmpty(productionOrderCountrySizeList)) {
            throw new ServiceException("未找到有效的生产订单国家 或订单国家尺码记录！");
        }

        // 2. 优化核心：预处理数据到Map，将循环和过滤转为高效查找
        // 创建 Map<ProductionOrderCountryInfoId, LastOrderBatch>
        Map<String, String> infoIdToBatchMap = productionOrderCountryInfos.stream()
                .collect(Collectors.toMap(ProductionOrderCountryInfo::getId, ProductionOrderCountryInfo::getLastOrderBatch));

        // 创建 Map<ProductionOrderCountryId, List<ProductionOrderCountrySize>>
        Map<String, List<ProductionOrderCountrySize>> countryIdToSizesMap = productionOrderCountrySizeList.stream()
                .collect(Collectors.groupingBy(ProductionOrderCountrySize::getProductionOrderCountryId));

        // 3. 优化核心：使用Stream API进行扁平化处理，替代多层嵌套循环
        Set<String> orderIds = productionOrderCountryInfoLinks.stream()
            // flatMap将每个infoLink对象转换为一个或多个orderId的Stream，最后汇集成一个Stream
            .flatMap(infoLink -> {
                // 高效查找：根据infoLink的ID直接从Map获取对应的batchCode
                String batchCode = infoIdToBatchMap.get(infoLink.getProductionOrderCountryInfoId());
                if (batchCode == null) {
                    return java.util.stream.Stream.empty(); // 如果找不到，返回一个空流
                }

                // 高效查找：根据infoLink的CountryId直接从Map获取对应的尺码列表
                List<ProductionOrderCountrySize> sizes = countryIdToSizesMap.get(infoLink.getProductionOrderCountryId());
                if (CollUtil.isEmpty(sizes)) {
                    return java.util.stream.Stream.empty();
                }

                // 在小范围的尺码列表（而不是整个大列表）中进行过滤
                return sizes.stream()
                        .filter(size -> batchCode.equals(size.getOrderBatch()) && StrUtil.isNotBlank(size.getOrderId()))
                        .map(ProductionOrderCountrySize::getOrderId);
            })
            .collect(Collectors.toSet()); // 直接收集到Set中，自动完成去重

        if (CollUtil.isEmpty(orderIds)) {
            throw new ServiceException("未找到有效的销售订单！");
        }
        
        // 因为orderIds已经是Set，本身就是去重的，直接转为List即可
        return new ArrayList<>(orderIds);
    }

    /**
     * 查询生产订单国家数据
     */
    private List<ProductionOrderCountry> queryProductionOrderCountries(List<OrderViewDto> orders) {
        List<String> productNumbers = orders.stream()
                .map(OrderViewDto::getProductNumber)
                .filter(Objects::nonNull)
                .filter(StrUtil::isNotBlank)
                .flatMap(productNumber -> Arrays.stream(productNumber.split(",")))
                .distinct()
                .toList();

        List<ProductionOrderCountry> productionOrderCountries = productionOrderCountryBiz.queryList(
                ProductionOrderCountryQueryDto.builder().productionNumberList(productNumbers).build()
        );

        if (CollUtil.isEmpty(productionOrderCountries)) {
            throw new ServiceException("同步失败，合并生产订单关联国家失败");
        }

        return productionOrderCountries;
    }

    /**
     * 构建数据映射关系
     * 根据多维度分组策略构建各种映射关系
     */
    private void buildDataMappings(SyncOrderContext context) {
        // 构建生产订单国家ID映射
        context.setProductionOrderCountryMap(context.getProductionOrderCountries().stream()
                .collect(Collectors.toMap(ProductionOrderCountry::getId, Function.identity())));

        // 按多维度业务键对销售订单进行分组：生产订单号+国家+交期+翻单标识
        context.setOrderGroupMap(context.getOrders().stream()
                .collect(Collectors.groupingBy(order ->
                        order.getProductNumber() + "-" + order.getCountryCode() + "-" +
                                order.getDeliveryTime() + "-" + order.getReplicationStatus())));

        // 获取SAP基础配置信息
        context.setBasicInfoConfig(getSapBasicConfig(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.SAPDATA.getCode()));

        // 构建客户映射
        context.setCustomerMap(buildCustomerMapping(context.getOrders()));

        // 构建款式映射
        context.setModelMap(buildModelMapping(context.getProductionOrderCountries()));
    }

    /**
     * 转换订单实体为视图对象并初始化详细信息
     * 包括订单详情、颜色价格等关联数据
     */
    private List<OrderViewDto> convertToOrderViewDtos(List<Order> orders) {

        List<String> orderIds = orders.stream().map(Order::getId).toList();
        List<String> stageList = CollUtil.toList("首样", "头版", "一选", "二选", "销样", "封样", "大货", "其他");

        List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIds).build());
        Map<String, List<OrderDetails>> orderDetailsMap = Optional.ofNullable(orderDetailsList).orElseGet(List::of)
                .stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));

        // 查询颜色价格信息
        List<OrderColorPrice> orderColorPriceList = orderColorPriceBiz.queryList(OrderColorPriceQueryDto.builder().orderIdList(orderIds).build());
        Map<String, List<OrderColorPrice>> orderColorPriceMap = Optional.ofNullable(orderColorPriceList).orElseGet(List::of)
                .stream().collect(Collectors.groupingBy(OrderColorPrice::getOrderId));

        List<OrderViewDto> orderViewList = new ArrayList<>();
        Map<String, ModelViewDto> modelViewMap = commonLogic.getModelViewMap(orders.stream().map(Order::getStyleId).toList());
        for (Order order : orders) {
            ModelViewDto modelViewDto = modelViewMap.getOrDefault(order.getStyleId(), new ModelViewDto());
            OrderViewDto orderViewDto = new OrderViewDto();
            // 基础信息复制
            orderViewDto.setId(order.getId());
            orderViewDto.setOrderNumber(order.getOrderNumber());
            orderViewDto.setStyleId(order.getStyleId());
            orderViewDto.setProductNumber(order.getProductNumber());
            orderViewDto.setCustomerId(order.getCustomerId());
            orderViewDto.setServiceCustomerId(order.getServiceCustomerId());
            orderViewDto.setCountryCode(order.getCountryCode());
            orderViewDto.setDeliveryTime(order.getDeliveryTime());
            orderViewDto.setReplicationStatus(!CollUtil.contains(stageList, orderViewDto.getStageDictionaryDetailName()) ? 1 : 0);
            orderViewDto.setOrderBatch(order.getOrderBatch());
            orderViewDto.setAuditStatus(order.getAuditStatus());
            orderViewDto.setBrandName(modelViewDto.getBrandName());
            orderViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());

            orderViewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetailsMap.getOrDefault(order.getId(), new ArrayList<>())));
            orderViewDto.setPriceList(OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(orderColorPriceMap.getOrDefault(order.getId(), new ArrayList<>())));

            orderViewList.add(orderViewDto);
        }

        return orderViewList;
    }

    /**
     * 获取SAP基础配置信息
     * 用于SAP系统集成的基础参数配置
     */
    private BasicInfoConfigDto getSapBasicConfig(String tenantId, String sapData) {
        List<BasicInfoConfigDto> basicInfoConfigDtoList = dataBasicInfoConfigClient.queryListByParentCode(tenantId, sapData);
        if (CollUtil.isEmpty(basicInfoConfigDtoList)) {
            throw new ServiceException("获取SAP基础配置失败: tenantId=" + tenantId + "; sapData=" + sapData);
        }

        return basicInfoConfigDtoList.stream().filter(configDto -> tenantId.equals(configDto.getCode())).findFirst().orElse(null);
    }

    /**
     * 构建客户映射关系
     * 包括销售方和送达方客户信息
     */
    private Map<String, DataCustomerViewDto> buildCustomerMapping(List<OrderViewDto> orders) {
        if (CollUtil.isEmpty(orders)) {
            return new HashMap<>();
        }

        // 收集所有客户ID（销售方和送达方）
        List<String> allCustomerIds = new ArrayList<>();

        orders.forEach(order -> {
            if (StrUtil.isNotBlank(order.getCustomerId())) {
                allCustomerIds.add(order.getCustomerId());
            }
            if (StrUtil.isNotBlank(order.getServiceCustomerId())) {
                allCustomerIds.add(order.getServiceCustomerId());
            }
        });

        if (CollUtil.isEmpty(allCustomerIds)) {
            return new HashMap<>();
        }

        // 查询客户信息
        List<DataCustomerViewDto> customerList = dataCustomerClient.queryList(
                DataCustomerQueryDto.builder()
                        .idList(allCustomerIds.stream().distinct().toList())
                        .build()
        );

        if (CollUtil.isEmpty(customerList)) {
            return new HashMap<>();
        }

        return customerList.stream().collect(
                Collectors.toMap(DataCustomerViewDto::getId, Function.identity())
        );
    }

    /**
     * 构建款式映射关系
     * 用于获取款式相关的SAP同步参数
     */
    private Map<String, Model> buildModelMapping(List<ProductionOrderCountry> productionOrderCountries) {
        if (CollUtil.isEmpty(productionOrderCountries)) {
            return new HashMap<>();
        }

        List<String> modelIds = productionOrderCountries.stream()
                .map(ProductionOrderCountry::getModelId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();

        return commonLogic.getModelMap(modelIds);
    }

    /**
     * 2. 构建SAP同步参数
     * 根据多维度分组策略和三级分批处理机制构建SAP同步参数
     *
     * @param context 同步上下文
     * @return SAP同步参数列表
     */
    private List<ThirdSapSyncTaOrderParam> buildSapSyncParameters(SyncOrderContext context) {
        List<ThirdSapSyncTaOrderParam> sapSyncParams = new ArrayList<>();

        // 按生产订单国家+货号组合构建参数（与原始代码保持一致）
        Map<String, List<OrderViewDto>> orderMap = buildOrderMapByCountryAndArticle(context);

        for (Map.Entry<String, List<OrderViewDto>> entry : orderMap.entrySet()) {
            List<OrderViewDto> orderViewDtoList = entry.getValue();

            if (CollUtil.isEmpty(orderViewDtoList)) {
                continue;
            }

            // 解析分组key获取生产订单国家和货号信息
            String[] keyParts = entry.getKey().split("\\*");
            if (keyParts.length < 2) {
                continue;
            }

            String productionOrderCountryId = keyParts[0];
            String articleNo = keyParts[1];

            ProductionOrderCountry orderCountry = context.getProductionOrderCountryMap().get(productionOrderCountryId);
            if (orderCountry == null || !Objects.equals(orderCountry.getArticleNo(), articleNo)) {
                continue;
            }

            // 构建单个SAP同步参数
            ThirdSapSyncTaOrderParam sapParam = buildSingleSapSyncParam(
                    context, orderViewDtoList, orderCountry
            );

            sapSyncParams.add(sapParam);
        }

        return sapSyncParams;
    }

    /**
     * 按生产订单国家+货号构建订单映射
     */
    private Map<String, List<OrderViewDto>> buildOrderMapByCountryAndArticle(SyncOrderContext context) {
        Map<String, List<OrderViewDto>> orderMap = new HashMap<>();

        for (ProductionOrderCountry orderCountry : context.getProductionOrderCountries()) {
            String groupKey = orderCountry.getId() + "*" + orderCountry.getArticleNo();

            // 查找匹配的订单
            List<OrderViewDto> matchingOrders = context.getOrders().stream()
                    .filter(order -> {
                        // 根据生产订单号和国家代码匹配
                        if (order.getProductNumber() == null) {
                            return false;
                        }
                        String[] productNumbers = order.getProductNumber().split(",");
                        return Arrays.stream(productNumbers)
                                .anyMatch(pn -> Objects.equals(pn.trim(), orderCountry.getProductionNumber())) &&
                                Objects.equals(order.getCountryCode(), orderCountry.getCountryCode());
                    })
                    .toList();

            if (CollUtil.isNotEmpty(matchingOrders)) {
                orderMap.put(groupKey, matchingOrders);
            }
        }

        return orderMap;
    }

    /**
     * 构建单个SAP同步参数（按原始代码逻辑重构）
     */
    private ThirdSapSyncTaOrderParam buildSingleSapSyncParam(
            SyncOrderContext context,
            List<OrderViewDto> orderViewDtoList,
            ProductionOrderCountry orderCountry) {

        try {
            // 获取订单基础信息
            String[] orderStrResult = getOrderInfo(orderViewDtoList);
            String customerId = orderStrResult[0];
            String serviceCustomerId = orderStrResult[1];

            ThirdSapSyncTaOrderParam sapParam = new ThirdSapSyncTaOrderParam();

            // 款号信息
            sapParam.setFshMgAt1(orderCountry.getSuitModelCode());

            // 物料号（货号+套装）
            if (StrUtil.isNotBlank(orderCountry.getSuit())) {
                sapParam.setMatnr(orderCountry.getArticleNo() + "/" + orderCountry.getSuit());
            } else {
                sapParam.setMatnr(orderCountry.getArticleNo());
            }

            // 基础SAP信息
            sapParam.setZnation(orderCountry.getCountryCode());
            sapParam.setAuart(OrderType.Z021.getCode());
            sapParam.setVkorg(context.getBasicInfoConfig().getExdStr1());
            sapParam.setWerks(context.getBasicInfoConfig().getName());
            sapParam.setVtweg("10");
            sapParam.setSpart(SpartType.SPART_FZ.getCode());

            // 客户信息
            if (CollUtil.isNotEmpty(context.getCustomerMap()) && context.getCustomerMap().containsKey(customerId)) {
                sapParam.setKunnr(context.getCustomerMap().get(customerId).getCode());
            }

            if (CollUtil.isNotEmpty(context.getCustomerMap()) && context.getCustomerMap().containsKey(serviceCustomerId)) {
                sapParam.setKunwe(context.getCustomerMap().get(serviceCustomerId).getCode());
            }

            // 根据阶段设置订单类型
            Model model = context.getModelMap().get(orderCountry.getModelId());
            String stageDictionaryDetailName = Optional.ofNullable(model)
                    .map(Model::getStageDictionaryDetailName)
                    .orElse("");

            if (stageDictionaryDetailName.contains("补单")) {
                sapParam.setKvgr1("20");
            } else if (stageDictionaryDetailName.contains("补款")) {
                sapParam.setKvgr1("30");
            } else {
                sapParam.setKvgr1("10");
            }


            // 订单信息
            OrderViewDto orderViewDto = orderViewDtoList.get(0);

            // 品牌信息
            String sapBrandCode = commonLogic.brandToSapBrand(orderViewDto.getBrandName());
            sapParam.setKvgr2(KvgrBrandType.getCodeByName(sapBrandCode));

            // 尺码类型
            String brandSizeGroup = commonLogic.brandToBrandSize(orderViewDto.getBrandName());
            sapParam.setKvgr22(KvgrSizeType.getCodeByName(brandSizeGroup));

            // 订单批次
            String orderBatchName = Optional.ofNullable(orderViewDto.getOrderBatchName()).orElse("");
            if (orderBatchName.contains("预订单")) {
                sapParam.setKvgr3("10");
            } else if (orderBatchName.contains("初步订单") || orderBatchName.contains("最终订单")) {
                sapParam.setKvgr3("20");
            } else {
                sapParam.setKvgr3("30");
            }

            // 其他订单信息
            sapParam.setZstage(orderViewDto.getStageDictionaryDetailName());
            sapParam.setBstnk(orderViewDto.getCustomerExample());
            sapParam.setEdatu(LocalDateTimeUtil.format(orderViewDto.getDeliveryTime(), "yyyyMMdd"));
            sapParam.setUmson("");
            sapParam.setKschl("Z001"); // 非免费行项目，必须填写，固定为Z001

            // 价格信息
            sapParam.setKbetr("0");
            sapParam.setWaers("CNY");
            if (CollUtil.isNotEmpty(orderViewDto.getPriceList())) {
                orderViewDto.getPriceList().stream()
                        .filter(price -> price.getArticleNo().equals(orderCountry.getArticleNo()))
                        .findFirst()
                        .ifPresent(price -> {
                            BigDecimal fobPrice = Optional.ofNullable(price.getFobPrice()).orElse(BigDecimal.ZERO);
                            sapParam.setKbetr(String.valueOf(fobPrice));
                            sapParam.setWaers(price.getFobUnit());
                        });
            }

            // 处理尺码数据
            buildSapSizeData(sapParam, orderViewDtoList, orderCountry, brandSizeGroup);

            // 其他信息
            sapParam.setAudat(LocalDateTimeUtil.format(orderCountry.getCreateTime().toLocalDate(), "yyyyMMdd"));
            sapParam.setVrkme(orderViewDto.getOrderUnitName());
            // 修改：同步给SAP使用销售订单号而不是生产订单号
            sapParam.setMesVbeln(orderViewDto.getOrderNumber());
            sapParam.setMesVbelp(orderCountry.getId());

            // 设置操作类型（更新或插入）
            if (StrUtil.isNotBlank(orderCountry.getVbeln()) && StrUtil.isNotBlank(orderCountry.getPosnr())) {
                sapParam.setType("U");
                sapParam.setVbelnCr(orderCountry.getVbeln());
                sapParam.setPosnrCr(orderCountry.getPosnr());
            } else {
                sapParam.setType("I");
            }

            return sapParam;

        } catch (Exception e) {
            throw new ServiceException("构建SAP同步参数失败: " + e.getMessage());
        }
    }

    /**
     * 构建SAP尺码数据（使用反射设置尺码字段）
     * 基于原始OrderTaServiceImpl的尺码处理逻辑
     */
    private void buildSapSizeData(
            ThirdSapSyncTaOrderParam sapParam,
            List<OrderViewDto> orderViewDtoList,
            ProductionOrderCountry orderCountry,
            String brandSizeGroup
    ) {

        // 收集所有订单详情
        List<OrderDetailsViewDto> allOrderDetails = new ArrayList<>();
        for (OrderViewDto orderViewDto : orderViewDtoList) {
            if (CollUtil.isNotEmpty(orderViewDto.getDetailList())) {
                // 过滤出匹配当前货号的订单详情
                List<OrderDetailsViewDto> filteredDetails = orderViewDto.getDetailList()
                        .stream()
                        .filter(detail -> detail.getArticleNo().equals(orderCountry.getArticleNo()))
                        .toList();
                allOrderDetails.addAll(filteredDetails);
            }
        }

        if (CollUtil.isNotEmpty(allOrderDetails)) {
            // 按尺码分组并聚合数量，然后使用反射设置字段
            Map<String, Long> sizeQuantityMap = allOrderDetails.stream()
                    .filter(detail -> StrUtil.isNotBlank(detail.getMeasures()) && detail.getNumber() != null)
                    .collect(Collectors.groupingBy(
                            OrderDetailsViewDto::getMeasures,
                            Collectors.summingLong(OrderDetailsViewDto::getNumber)
                    ));

            // 使用commonLogic转换尺码名称并通过反射设置SAP参数中的尺码字段
            sizeQuantityMap.forEach((measures, number) -> {
                // 获取SAP尺码字段标题
                String title = commonLogic.brandSizeToSapSizeTitle(brandSizeGroup, measures);
                if (StrUtil.isNotBlank(title)) {
                    // 将标题首字母大写，形成setter方法名
                    title = StrUtil.upperFirst(title.toLowerCase());
                    try {
                        // 使用反射调用对应的setter方法设置尺码数量
                        ReflectUtil.invoke(sapParam, "set" + title, String.valueOf(number));
                    } catch (Exception e) {
                        // 如果反射设置失败，记录日志但不中断处理
                        // 这里可以添加日志记录，但不抛出异常以免影响整个同步流程
                    }
                }
            });
        }
    }


    /**
     * 获取订单基础信息
     * 返回客户ID、服务客户ID、国家代码
     */
    private String[] getOrderInfo(List<OrderViewDto> orderViewDtoList) {
        String customerId = "";
        String serviceCustomerId = "";
        String countryCode = "";

        for (OrderViewDto orderViewDto : orderViewDtoList) {
            if (StrUtil.isNotBlank(orderViewDto.getCustomerId())) {
                customerId = orderViewDto.getCustomerId();
            }
            if (StrUtil.isNotBlank(orderViewDto.getServiceCustomerId())) {
                serviceCustomerId = orderViewDto.getServiceCustomerId();
            }
            if (StrUtil.isNotBlank(orderViewDto.getCountryCode())) {
                countryCode = orderViewDto.getCountryCode();
            }

            // 如果所有值都找到了，可以提前结束循环
            if (StrUtil.isNotBlank(customerId) &&
                    StrUtil.isNotBlank(serviceCustomerId) &&
                    StrUtil.isNotBlank(countryCode)) {
                break;
            }
        }

        return new String[]{customerId, serviceCustomerId, countryCode};
    }

    /**
     * 3. 调用SAP接口
     * 将构建好的参数发送到SAP系统
     *
     * @param sapSyncParams SAP同步参数列表
     * @return SAP系统响应结果
     */
    private List<ThirdSapSyncOrderDto> callSapInterface(List<ThirdSapSyncTaOrderParam> sapSyncParams) {
        try {
            log.info("开始调用SAP接口 req={}", JSONUtil.toJsonStr(sapSyncParams));
            List<ThirdSapSyncOrderDto> res = thirdSapClient.pushTaOrder(sapSyncParams);
            log.info("SAP接口返回 res={}", JSONUtil.toJsonStr(res));
            return res;
        } catch (Exception e) {
            throw new ServiceException("调用SAP接口失败: " + e.getMessage());
        }
    }

    /**
     * 4. 处理SAP响应并更新本地数据
     * 根据SAP系统返回的结果更新本地订单状态和SAP单据号
     *
     * @param sapResponse SAP响应结果
     * @param context     同步上下文
     * @return 处理结果
     */
    private boolean processSapResponseAndUpdateLocal(
            List<ThirdSapSyncOrderDto> sapResponse, SyncOrderContext context) {

        if (CollUtil.isEmpty(sapResponse)) {
            throw new ServiceException("SAP系统无响应数据");
        }

        List<ProductionOrderCountry> updateProductionOrderCountryList = new ArrayList<>();
        Map<String, List<ThirdSapSyncOrderLineDto>> thirdSapSyncOrderLineMap = new HashMap<>();

        // 处理SAP响应数据
        for (ThirdSapSyncOrderDto sapSyncOrderDto : sapResponse) {
            if (!"S02".equals(sapSyncOrderDto.getMsgType())) {
                throw new ServiceException(sapSyncOrderDto.getMsgText());
            }

            ProductionOrderCountry orderCountry = context.getProductionOrderCountryMap().get(sapSyncOrderDto.getMesVbelp());
            if (orderCountry == null) {
                continue;
            }

            // 检查SAP单据号是否已存在，避免重复更新
            if (StrUtil.isBlank(sapSyncOrderDto.getVbeln()) || StrUtil.isBlank(sapSyncOrderDto.getPosnr())) {
                continue;
            }

            // 更新SAP单据信息
            orderCountry.setVbeln(sapSyncOrderDto.getVbeln());
            orderCountry.setPosnr(sapSyncOrderDto.getPosnr());
            orderCountry.setSyncStatus(true);
            updateProductionOrderCountryList.add(orderCountry);

            // 收集尺码行号信息
            if (CollUtil.isNotEmpty(sapSyncOrderDto.getLines())) {
                thirdSapSyncOrderLineMap.put(orderCountry.getId(), sapSyncOrderDto.getLines());
            }
        }

        boolean flag = productionOrderCountryBiz.updateBatchById(updateProductionOrderCountryList);
        if (!flag) {
            throw new ServiceException("更新生产订单国家失败");
        }

        // 维护尺码行号信息
        updateProductionOrderCountrySizeLines(thirdSapSyncOrderLineMap);

        // 批量更新生产订单国家信息
        updateProductionOrderCountryInfo(updateProductionOrderCountryList);

        return true;
    }

    /**
     * 批量更新生产订单国家信息
     *
     * @param updateProductionOrderCountryList 需要更新的生产订单国家列表
     */
    private void updateProductionOrderCountryInfo(List<ProductionOrderCountry> updateProductionOrderCountryList) {
        List<String> productionOrderCountryIdList = updateProductionOrderCountryList.stream()
                .map(ProductionOrderCountry::getId)
                .toList();
        List<ProductionOrderCountryInfoLink> productionOrderCountryInfoLinkList = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder()
                        .productionOrderCountryIdList(productionOrderCountryIdList)
                        .build()
        );
        if (CollUtil.isEmpty(productionOrderCountryInfoLinkList)) {
            return;
        }

        Set<String> productionOrderCountryInfoIdSet = productionOrderCountryInfoLinkList.stream()
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId)
                .collect(Collectors.toSet());
        Map<String, String> productionCountryIdAndVbelMap = updateProductionOrderCountryList.stream()
                .collect(Collectors.toMap(ProductionOrderCountry::getId, ProductionOrderCountry::getVbeln));

        // 构建生产订单国家信息ID到生产订单国家ID的映射
        Map<String, String> productionOrderCountryInfoIdToCountryIdMap = productionOrderCountryInfoLinkList.stream()
                .collect(Collectors.toMap(
                        ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId,
                        ProductionOrderCountryInfoLink::getProductionOrderCountryId,
                        (existing, replacement) -> existing
                ));

        // 构建 productionCountryInfoIdAndVbelMap 映射
        Map<String, String> productionCountryInfoIdAndVbelMap = new HashMap<>();
        for (String productionOrderCountryInfoId : productionOrderCountryInfoIdSet) {
            String productionOrderCountryId = productionOrderCountryInfoIdToCountryIdMap.get(productionOrderCountryInfoId);
            if (StrUtil.isNotBlank(productionOrderCountryId)) {
                String vbeln = productionCountryIdAndVbelMap.get(productionOrderCountryId);
                if (StrUtil.isNotBlank(vbeln)) {
                    productionCountryInfoIdAndVbelMap.put(productionOrderCountryInfoId, vbeln);
                }
            }
        }

        productionOrderCountryInfoBiz.updateBatchById(productionOrderCountryInfoIdSet.stream().map(productionOrderCountryInfoId -> ProductionOrderCountryInfo.builder()
                .id(productionOrderCountryInfoId)
                .vbeln(productionCountryInfoIdAndVbelMap.get(productionOrderCountryInfoId))
                .syncTime(LocalDateTime.now())
                .build()).toList());
    }

    /**
     * 维护生产订单国家尺码的SAP行号信息
     * 将SAP系统返回的订单行号信息同步到本地数据库
     *
     * @param thirdSapSyncOrderLineMap SAP同步订单行号数据映射表
     */
    private void updateProductionOrderCountrySizeLines(Map<String, List<ThirdSapSyncOrderLineDto>> thirdSapSyncOrderLineMap) {
        if (CollUtil.isEmpty(thirdSapSyncOrderLineMap)) {
            return;
        }

        // 提取生产订单国家ID列表
        List<String> productionOrderCountryIdList = thirdSapSyncOrderLineMap.keySet().stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList());


        // 查询相关的生产订单国家尺码数据
        List<ProductionOrderCountrySize> productionOrderCountrySizeList = productionOrderCountrySizeBiz.queryList(ProductionOrderCountrySizeQueryDto.builder()
                .productionOrderCountryIdList(productionOrderCountryIdList).build());

        if (CollUtil.isEmpty(productionOrderCountryIdList) || CollUtil.isEmpty(productionOrderCountrySizeList)) {
            return;
        }

        // 按生产订单国家ID分组
        Map<String, List<ProductionOrderCountrySize>> productionOrderCountrySizeMap = productionOrderCountrySizeList.stream()
                .collect(Collectors.groupingBy(ProductionOrderCountrySize::getProductionOrderCountryId));

        List<ProductionOrderCountrySize> updateProductionOrderCountrySizeList = new ArrayList<>();

        // 遍历每个生产订单国家，处理SAP行号同步
        for (Map.Entry<String, List<ProductionOrderCountrySize>> entry : productionOrderCountrySizeMap.entrySet()) {
            String productionOrderCountryId = entry.getKey();
            List<ProductionOrderCountrySize> productionOrderCountrySizes = entry.getValue();
            if (CollUtil.isEmpty(productionOrderCountrySizes)) {
                continue;
            }

            // 获取该国家对应的SAP行号数据
            List<ThirdSapSyncOrderLineDto> thirdSapSyncOrderLines = thirdSapSyncOrderLineMap.get(productionOrderCountryId);
            if (CollUtil.isEmpty(thirdSapSyncOrderLines)) {
                continue;
            }

            // 构建尺码到生产订单国家尺码的映射
            Map<String, List<ProductionOrderCountrySize>> sizeToProductionOrderCountrySizeMap = productionOrderCountrySizes.stream()
                    .collect(Collectors.groupingBy(ProductionOrderCountrySize::getMeasures));

            // 遍历SAP行号数据，匹配并更新本地尺码记录
            for (ThirdSapSyncOrderLineDto thirdSapSyncOrderLineDto : thirdSapSyncOrderLines) {
                String sapSize = thirdSapSyncOrderLineDto.getSize();
                String sapVbelp = thirdSapSyncOrderLineDto.getVbelp();
                if (StrUtil.isBlank(sapSize) || StrUtil.isBlank(sapVbelp)) {
                    continue;
                }

                List<ProductionOrderCountrySize> productionOrderCountrySize = sizeToProductionOrderCountrySizeMap.get(sapSize);
                if (CollectionUtil.isEmpty(productionOrderCountrySize)) {
                    continue;
                }

                // 更新SAP行号信息

                updateProductionOrderCountrySizeList.addAll(productionOrderCountrySize.stream().map(m -> m.setVbelp(sapVbelp)).toList());
            }
        }

        // 批量更新数据库中的尺码行号信息
        if (CollUtil.isNotEmpty(updateProductionOrderCountrySizeList)) {
            boolean updateResult = productionOrderCountrySizeBiz.updateBatchById(updateProductionOrderCountrySizeList);
            if (!updateResult) {
                throw new ServiceException("生产订单国家尺码SAP行号批量更新失败");
            }
        }
    }
}
