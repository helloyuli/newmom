package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.enums.product.OrderBatchEnum;
import com.cnatii.mom.common.enums.product.ProductionOrderStatus;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.*;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.event.ProductionRefreshEvent;
import com.cnatii.mom.product.mapper.*;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.query.ModelSyncVo;
import com.cnatii.mom.product.vo.query.ProductionOrderQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.StopWatch;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 生产订单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Slf4j
@Service
public class ProductionOrderServiceImpl implements ProductionOrderService {

    @Resource
    private ProductionOrderBiz biz;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private OrderBiz orderBiz;

    @Resource
    private ProductionOrderDetailBiz productionOrderDetailBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private OrderAddQuantityBiz orderAddQuantityBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private ModelColourGroupService modelColourGroupService;

    @Resource
    private ModelService modelService;

    @Resource
    private DataDictionaryDetailClient dictClient;
    @Resource
    private ModelBomService modelBomService;
    @Resource
    private OrderAddQuantityService orderAddQuantityService;

    @Autowired
    private ProductionOrderHisService productionOrderHisService;

    @Resource
    private ProductionOrderCountryBiz productionOrderCountryBiz;

    @Resource
    private OrderColorPriceBiz orderColorPriceBiz;

    @Resource
    private OrderProductionLinkBiz orderProductionLinkBiz;

    @Resource
    private ThirdSapClient thirdSapClient;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private ProductionOrderCountrySizeBiz productionOrderCountrySizeBiz;

    @Resource
    private ProductionOrderCountryInfoBiz productionOrderCountryInfoBiz;

    @Resource
    private ProductionOrderCountryInfoLinkBiz productionOrderCountryInfoLinkBiz;

    @Resource
    private ModelAnalysisBiz modelAnalysisBiz;

    @Resource
    private MakingOrderService makingOrderService;

    @Resource
    private ApplicationEventPublisher eventPublisher;

    /**
     * 分页查询生产订单字段
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ProductionOrderViewDto }>
     */
    @Override
    public PageInfo<ProductionOrderViewDto> queryPage(ProductionOrderQueryDto queryDto) {
        PageInfo<ProductionOrderViewDto> pageInfo = biz.queryProductionOrderPage(queryDto);

        if (pageInfo == null) {
            return new PageInfo<>();
        }
        initListResult(pageInfo.getList());

        return pageInfo;
    }

    /**
     * 按id查询
     *
     * @param id 本我
     * @return {@link ProductionOrderViewDto }
     */
    @Override
    public ProductionOrderViewDto queryById(String id) {
        ProductionOrder productionOrder = biz.queryById(id);
        if (productionOrder == null) {
            return null;
        }
        ProductionOrderViewDto viewDto = ProductionOrderMapper.INSTANCE.entity2ViewDto(productionOrder);
        initVoResult(viewDto);
        return viewDto;
    }

    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(ProductionOrderViewDto viewDto) {
        Model model = modelBiz.queryById(viewDto.getModelId());
        ModelViewDto modelViewDto = ModelMapper.INSTANCE.entity2ViewDto(model);
        if (model != null) {
            if (viewDto.getProductionStatus() != null) {
                viewDto.setProductionStatusName(ProductionOrderStatus.getNameByCode(viewDto.getProductionStatus()));
            }
            initModelInfo(viewDto, modelViewDto);

            //色组信息
            List<ModelColourGroupViewDto> modelColourGroupViewDtoList = modelColourGroupService.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelViewDto.getId()).build());
            if (modelColourGroupViewDtoList != null) {

                //使用oldArticleNo 字段分组，取第一条货号数据 （对货号去重，防止查询套装标识的货号重复）
                modelColourGroupViewDtoList = modelColourGroupViewDtoList.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getOldArticleNo)).values().stream().map(modelColourGroupViewDtos -> {
                    //这里的作用是 bom列表查询，前端使用的是 colourArticleNo，这里需要赋值，否则前端无法查询到数据
                    ModelColourGroupViewDto modelColourGroupViewDto = modelColourGroupViewDtos.get(0);
                    modelColourGroupViewDto.setColourArticleNo(modelColourGroupViewDto.getOldArticleNo());
                    return modelColourGroupViewDto;
                }).sorted(Comparator.comparing(ModelColourGroupViewDto::getColourArticleNo)).collect(Collectors.toList());

                viewDto.setModelColourGroupList(modelColourGroupViewDtoList);
            }

        }
    }


    /**
     * init列表结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<ProductionOrderViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

            List<String> modelIdList = viewDtoList.stream().map(ProductionOrderViewDto::getModelId).distinct().toList();
            Map<String, ModelViewDto> modelViewMap = commonLogic.getModelViewMap(modelIdList);

            for (ProductionOrderViewDto tmpView : viewDtoList) {
                if (tmpView.getReplicationStatus() != null) {
                    tmpView.setReplicationStatusName(BooleanEnum.getNameByIntCode(tmpView.getReplicationStatus()));
                }
                tmpView.setBtnsStatus(0);
                if (ProductionOrderStatus.FINISH_PRODUCTION.getCode().equals(tmpView.getProductionStatus())) {
                    tmpView.setBtnsStatus(1);
                }
                if (tmpView.getProductionStatus() != null) {
                    tmpView.setProductionStatusName(ProductionOrderStatus.getNameByCode(tmpView.getProductionStatus()));
                }
                if (CollUtil.isNotEmpty(modelViewMap) && modelViewMap.containsKey(tmpView.getModelId())) {
                    ModelViewDto modelViewDto = modelViewMap.get(tmpView.getModelId());
                    initModelInfo(tmpView, modelViewDto);
                }
            }
        }
    }


    /**
     * 初始化款式对象
     *
     * @param viewDto      查看dto
     * @param modelViewDto 模型视图dto
     */
    private void initModelInfo(ProductionOrderViewDto viewDto, ModelViewDto modelViewDto) {
        viewDto.setBrandName(modelViewDto.getBrandName());
        viewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
        viewDto.setStageName(modelViewDto.getStageDictionaryDetailName());
        viewDto.setKnitWovenName(modelViewDto.getKnitWovenDictionaryDetailName());
        viewDto.setBusinessPieceName(modelViewDto.getBusinessPieceName());
        viewDto.setSeriesName(modelViewDto.getSeriesName());
        viewDto.setStoryPack(modelViewDto.getStoryPack());
    }


    /**
     * 更新生产订单
     *
     * @param orderList 订单列表
     */
    @Override
    public void updateProductionOrder(List<Order> orderList) {
        StopWatch stopWatch = StopWatch.createStarted();
        try {
            //判断审核订单是否为空
            if (CollUtil.isEmpty(orderList)) {
                return;
            }
            //通过本次订单查询出本次的款看是否存在已有的生产单(判断当前订单是新生成生产订单/更新生产订单)
            List<OrderViewDto> orderViewList = initOrderView(orderList);
            if (CollUtil.isEmpty(orderViewList)) {
                return;
            }
            //获取所有的款号
            List<String> modelCodeList = orderViewList.stream().map(OrderViewDto::getModelCode).distinct().toList();
            //获取所有的套装款号
            List<String> suitModelCodeList = orderViewList.stream().map(OrderViewDto::getSuitModelCode).distinct().toList();
            //获取所有的季度代码
            List<String> quarterCodeList = orderViewList.stream().map(OrderViewDto::getQuarterDictionaryDetailCode).distinct().toList();
            //查询出对应的生产订单
            List<ProductionOrder> productionOrderList = biz.queryList(ProductionOrderQueryDto.builder().modelCodeList(modelCodeList).quarterCodeList(quarterCodeList).build());
            Map<String, ProductionOrder> existProductionOrderMap = Optional.ofNullable(productionOrderList).orElseGet(List::of).stream()
                    .collect(Collectors.toMap(i -> i.getSuitModelCode() + "-" + i.getQuarterCode() + "-" + i.getReplicationStatus(), Function.identity()));

            Map<String, ProductionOrderAddDto> newAddNumber = new HashMap<>();
            List<ProductionOrderAddDto> batchProductionOrderAddList = new ArrayList<>();
            List<ProductionOrderCountryAddDto> batchProductionOrderCountryAddList = new ArrayList<>();

            // ProductionOrderCountryInfo相关集合
            List<ProductionOrderCountryInfoAddDto> batchProductionOrderCountryInfoSaveList = new ArrayList<>();

            // 查询生产订单关联国家
            List<ProductionOrderCountry> productionOrderCountryList = productionOrderCountryBiz.queryList(ProductionOrderCountryQueryDto.builder()
                    .modelCodeList(modelCodeList)
                    .quarterCodeList(quarterCodeList).build());
            Map<String, String> productionOrderCountryMap = Optional.ofNullable(productionOrderCountryList).orElse(List.of())
                    .stream().collect(Collectors.toMap(ProductionOrderCountry::getOrderUnique, ProductionOrderCountry::getProductionNumber, (old, newValue) -> newValue));

            // 查询现有的ProductionOrderCountryInfo记录
            List<ProductionOrderCountryInfo> existProductionOrderCountryInfoList = productionOrderCountryInfoBiz.queryList(ProductionOrderCountryInfoQueryDto.builder()
                    .suitModelCodeList(suitModelCodeList)
                    .quarterCodeList(quarterCodeList)
                    .build());

            // 创建ProductionOrderCountryInfo映射（共享状态）
            Map<String, ProductionOrderCountryInfo> productionOrderCountryInfoMap = Optional.ofNullable(existProductionOrderCountryInfoList).orElse(List.of()).stream()
                    .collect(Collectors.toMap(view -> view.getSuitModelCode() + "-" + view.getCountryCode() + "-" +
                                    view.getQuarterCode() + "-" + view.getReplicationStatus(),
                            Function.identity(), (old, newValue) -> newValue));

            // 查询生产订单关联销售订单
            List<String> orderIdList = orderViewList.stream().map(OrderViewDto::getId).distinct().toList();
            List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder().orderIdList(orderIdList).build());
            Map<String, String> orderProductionLinkMap = Optional.ofNullable(orderProductionLinks).orElse(List.of()).stream()
                    .collect(Collectors.toMap(link -> link.getOrderId() + "-" + link.getProductionNumber(), OrderProductionLink::getProductionNumber));

            List<OrderProductionLinkAddDto> orderProductionLinkAddDtoList = new ArrayList<>();

            Map<String, List<String>> orderAndProductionOrderMap = new HashMap<>();
            for (OrderViewDto orderViewDto : orderViewList) {
                String productionId;
                // 生产订单的key 套装款号 + 季度编号 + 翻单状态
                String productionOrderKey = orderViewDto.getSuitModelCode() + "-" + orderViewDto.getQuarterDictionaryDetailCode() + "-" + orderViewDto.getReplicationStatus();
                //是否存在生产订单
                if (CollUtil.isNotEmpty(existProductionOrderMap) && existProductionOrderMap.containsKey(productionOrderKey)) {
                    ProductionOrder productionOrder = existProductionOrderMap.get(productionOrderKey);
                    orderViewDto.setProductNumber(productionOrder.getProductionNumber());
                    productionId = productionOrder.getId();
                    addOrderProductionLink(orderViewDto, productionOrder.getId(), productionOrder.getProductionNumber(), orderProductionLinkMap, orderProductionLinkAddDtoList);
                } else {
                    //新增新的生产订单
                    //之前的单子是否添加过，如果添加过，则只更新订单的生产单号码
                    if (newAddNumber.containsKey(productionOrderKey)) {
                        ProductionOrderAddDto productionOrderAddDto = newAddNumber.get(productionOrderKey);
                        orderViewDto.setProductNumber(productionOrderAddDto.getProductionNumber());
                        productionId = productionOrderAddDto.getId();
                        addOrderProductionLink(orderViewDto, productionOrderAddDto.getId(), productionOrderAddDto.getProductionNumber(), orderProductionLinkMap, orderProductionLinkAddDtoList);
                    } else {
                        //新增生产单
                        ProductionOrderAddDto productionOrderAddDto = new ProductionOrderAddDto();
                        productionOrderAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                        productionOrderAddDto.setProductionNumber(commonLogic.getProductionNumber());
                        productionOrderAddDto.setModelId(orderViewDto.getStyleId());
                        productionOrderAddDto.setModelCode(orderViewDto.getModelCode());
                        productionOrderAddDto.setSuitModelCode(orderViewDto.getSuitModelCode());
                        productionOrderAddDto.setProductionStatus(0);
                        productionOrderAddDto.setReplicationStatus(orderViewDto.getReplicationStatus());
                        productionOrderAddDto.setQuarterCode(orderViewDto.getQuarterDictionaryDetailCode());
                        productionOrderAddDto.setQuarterName(orderViewDto.getQuarterDictionaryDetailName());
                        productionOrderAddDto.setSuit(orderViewDto.getSuit());
                        batchProductionOrderAddList.add(productionOrderAddDto);
                        productionId = productionOrderAddDto.getId();
                        newAddNumber.put(orderViewDto.getSuitModelCode() + "-" + orderViewDto.getQuarterDictionaryDetailCode() + "-" + orderViewDto.getReplicationStatus(), productionOrderAddDto);
                        orderViewDto.setProductNumber(productionOrderAddDto.getProductionNumber());
                        addOrderProductionLink(orderViewDto, productionOrderAddDto.getId(), productionOrderAddDto.getProductionNumber(), orderProductionLinkMap, orderProductionLinkAddDtoList);
                    }
                }

                String existProductionNumber = orderViewDto.getProductNumber();
                addProductionOrderCountry(orderViewDto, existProductionNumber, productionOrderCountryMap, productionId, batchProductionOrderCountryAddList);

                // 维护ProductionOrderCountryInfo
                if (!Source.ZZMES.getCode().equals(orderViewDto.getSource())) {
                    addProductionOrderCountryInfo(orderViewDto, productionOrderCountryInfoMap, batchProductionOrderCountryInfoSaveList);
                }

                // 记录更新销售订单
                orderAndProductionOrderMap.computeIfAbsent(orderViewDto.getId(), k -> new ArrayList<>()).add(orderViewDto.getProductNumber());
            }


            //批量新增新的生产订单
            if (CollUtil.isNotEmpty(batchProductionOrderAddList)) {
                biz.batchAdd(batchProductionOrderAddList);
            }

            // 批量新增ProductionOrderCountryInfo记录
            List<ProductionOrderCountryInfo> savedProductionOrderCountryInfoList = productionOrderCountryInfoBiz.saveOrUpdateBatchList(batchProductionOrderCountryInfoSaveList);

            // 批量新增新的生产订单关联国家
            if (CollUtil.isNotEmpty(batchProductionOrderCountryAddList)) {
                productionOrderCountryBiz.batchAddList(batchProductionOrderCountryAddList);
            }

            List<ProductionOrderCountry> allProductionOrderCountryList = this.queryRelationProductionOrderCountry(orderViewList);
            
            // 重要：在ProductionOrderCountry保存后，查询已保存的记录并创建ProductionOrderCountrySize数据
            this.createProductionOrderCountrySizeAfterSave(orderViewList, allProductionOrderCountryList);

            // 建立ProductionOrderCountryInfo与ProductionOrderCountry的关联关系
            createProductionOrderCountryInfoLinks(savedProductionOrderCountryInfoList, allProductionOrderCountryList);

            if (CollUtil.isNotEmpty(orderProductionLinkAddDtoList)) {
                orderProductionLinkBiz.batchAdd(orderProductionLinkAddDtoList);
            }

            updateOrder(orderAndProductionOrderMap);

            //将所有的生产订单号传入，重跑生产订单的各个数量
            List<String> newProductNumberList = batchProductionOrderAddList.stream().map(ProductionOrderAddDto::getProductionNumber).toList();
            Set<String> productionNumberSet = new HashSet<>(newProductNumberList);
            List<String> updateProductionNumberList = orderViewList.stream().map(OrderViewDto::getProductNumber).toList();
            productionNumberSet.addAll(updateProductionNumberList);
            refreshOrderQuantity(new ArrayList<>(productionNumberSet));
        } catch (Exception e) {
            log.error("生产订单更新失败，处理订单数: {}", orderList.size(), e);
            throw new ServiceException("生产订单更新失败: " + e.getMessage());
        } finally {
            // 记录性能指标
            stopWatch.stop();
            log.info("生产订单更新完成，处理订单数: {}，耗时: {}ms", orderList.size(), stopWatch.getTime(TimeUnit.MILLISECONDS));
        }
    }

    private List<ProductionOrderCountry> queryRelationProductionOrderCountry(List<OrderViewDto> orderViewList) {
        if (CollUtil.isEmpty(orderViewList)) {
            log.warn("查询ProductionOrderCountry记录：订单列表为空");
            return new ArrayList<>();
        }

        // 获取所有相关的modelCode和quarterCode
        List<String> modelCodeList = orderViewList.stream()
                .map(OrderViewDto::getModelCode)
                .distinct()
                .collect(Collectors.toList());
        List<String> quarterCodeList = orderViewList.stream()
                .map(OrderViewDto::getQuarterDictionaryDetailCode)
                .distinct()
                .collect(Collectors.toList());

        log.info("查询ProductionOrderCountry记录：订单数={}, 款号数={}, 季度数={}", 
                orderViewList.size(), modelCodeList.size(), quarterCodeList.size());

        // 查询所有相关的ProductionOrderCountry记录
        List<ProductionOrderCountry> result = productionOrderCountryBiz.queryList(ProductionOrderCountryQueryDto.builder()
                .modelCodeList(modelCodeList)
                .quarterCodeList(quarterCodeList)
                .build());
        
        log.info("查询ProductionOrderCountry记录完成：返回记录数={}", result != null ? result.size() : 0);
        
        return result;
    }

    /**
     * 更新订单
     *
     * @param orderAndProductionOrderMap 订单和生产单
     */
    private void updateOrder(Map<String, List<String>> orderAndProductionOrderMap) {
        if (CollUtil.isEmpty(orderAndProductionOrderMap)) {
            return;
        }

        List<Order> orderList = orderAndProductionOrderMap.entrySet().stream()
                .map(entry -> Order.builder()
                        .id(entry.getKey())
                        .productNumber(String.join(",", entry.getValue()))
                        .auditor(LoginHelper.getUserId())
                        .auditName(LoginHelper.getNickname())
                        .auditTime(LocalDateTime.now())
                        .auditStatus(Boolean.TRUE)
                        .build())
                .toList();

        // 批量更新订单
        orderBiz.updateBatchById(orderList);
    }

    /**
     *  添加生产单国家
     *
     * @param orderViewDto 订单
     * @param existProductionNumber 订单的已有生产单号
     * @param productionOrderCountryMap 生产单国家
     * @param productionId 生产单id
     * @param batchProductionOrderCountryAddList 新增生产单国家
     */
    private void addProductionOrderCountry(OrderViewDto orderViewDto, String existProductionNumber, Map<String, String> productionOrderCountryMap, String productionId, List<ProductionOrderCountryAddDto> batchProductionOrderCountryAddList) {
        if (CollUtil.isEmpty(orderViewDto.getPriceList())) {
            return;
        }
        for (OrderColorPriceViewDto priceViewDto : orderViewDto.getPriceList()) {
            // 订单国家key ： 生产单号-套装款号-货号-国家-翻单状态
            String countryCodeKey = existProductionNumber + "-" + orderViewDto.getSuitModelCode() + "-" +
                    priceViewDto.getArticleNo() + "-" + orderViewDto.getCountryCode()
                    + "-" + orderViewDto.getReplicationStatus();
            String orderCountry = productionOrderCountryMap.get(countryCodeKey);
            if (StrUtil.isBlank(orderCountry)) {
                ProductionOrderCountryAddDto orderCountryAddDto = ProductionOrderCountryAddDto
                        .builder()
                        .productionOrderId(productionId)
                        .productionNumber(existProductionNumber)
                        .modelId(priceViewDto.getStyleId())
                        .modelCode(orderViewDto.getModelCode())
                        .suitModelCode(orderViewDto.getSuitModelCode())
                        .articleNo(priceViewDto.getArticleNo())
                        .suit(orderViewDto.getSuit())
                        .countryCode(orderViewDto.getCountryCode())
                        .countryName(orderViewDto.getCountryName())
                        .replicationStatus(orderViewDto.getReplicationStatus())
                        .quarterCode(orderViewDto.getQuarterDictionaryDetailCode())
                        .quarterName(orderViewDto.getQuarterDictionaryDetailName())
                        .orderUnique(countryCodeKey)
                        .build();
                batchProductionOrderCountryAddList.add(orderCountryAddDto);
                productionOrderCountryMap.put(countryCodeKey, existProductionNumber);

            }
        }
    }

    /**
     * 在ProductionOrderCountry保存后创建ProductionOrderCountrySize数据
     *
     * @param orderViewList                           订单视图列表
     * @param allProductionOrderCountryList            所有已保存的ProductionOrderCountry记录
     */
    private void createProductionOrderCountrySizeAfterSave(List<OrderViewDto> orderViewList, List<ProductionOrderCountry> allProductionOrderCountryList) {
        if (CollUtil.isEmpty(orderViewList)) {
            return;
        }

        try {
            if (CollUtil.isEmpty(allProductionOrderCountryList)) {
                return;
            }

            // 预加载订单详情数据
            List<String> orderIdList = orderViewList.stream().map(OrderViewDto::getId).distinct().toList();
            List<OrderDetails> allOrderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
            Map<String, List<OrderDetails>> orderDetailsMap = Optional.ofNullable(allOrderDetails).orElse(List.of()).stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));

            List<ProductionOrderCountrySizeAddDto> batchProductionOrderCountrySizeAddList = new ArrayList<>();

            // **新增：查询已存在的尺码数据，支持删除后重新创建**
            List<String> productionOrderCountryIdList = allProductionOrderCountryList.stream()
                    .map(ProductionOrderCountry::getId)
                    .distinct()
                    .toList();
            List<ProductionOrderCountrySize> existSizeList = productionOrderCountrySizeBiz.queryList(
                    ProductionOrderCountrySizeQueryDto.builder()
                            .productionOrderCountryIdList(productionOrderCountryIdList)
                            .build()
            );

            // 如果已存在数据，先删除，然后重新创建（处理反审核修改的情况）
            if (CollUtil.isNotEmpty(existSizeList)) {
                log.info("检测到已存在尺码数据，准备删除旧数据，条数={}", existSizeList.size());
                productionOrderCountrySizeBiz.removeBatchByIds(existSizeList);
            }

            log.info("准备生成新尺码数据：ProductionOrderCountry记录数={}", allProductionOrderCountryList.size());

            // 基于已保存的ProductionOrderCountry记录创建ProductionOrderCountrySize数据
            createProductionOrderCountrySize(allProductionOrderCountryList, orderViewList, orderDetailsMap, batchProductionOrderCountrySizeAddList);
            
            // 批量新增生产订单国家尺码数据
            if (CollUtil.isNotEmpty(batchProductionOrderCountrySizeAddList)) {
                productionOrderCountrySizeBiz.batchAdd(batchProductionOrderCountrySizeAddList);
            }
        } catch (Exception e) {
            log.error("在ProductionOrderCountry保存后创建ProductionOrderCountrySize数据失败", e);
            throw new ServiceException("创建ProductionOrderCountrySize数据失败: " + e.getMessage());
        }
    }

    /**
     *  添加生产订单关联
     *
     * @param orderViewDto 订单
     * @param productionOrderId 生产订单id
     * @param productionNumber 生产单号
     * @param orderProductionLinkMap 生产订单关联
     * @param orderProductionLinkAddDtoList 生产订单关联添加
     */
    private void addOrderProductionLink(OrderViewDto orderViewDto, String productionOrderId , String productionNumber, Map<String, String> orderProductionLinkMap, List<OrderProductionLinkAddDto> orderProductionLinkAddDtoList) {
        String productionLinkKey = orderViewDto.getId() + "-" + productionNumber;
        String productionLink = orderProductionLinkMap.get(productionLinkKey);
        if (StrUtil.isBlank(productionLink)) {
            OrderProductionLinkAddDto productionLinkAddDto = new OrderProductionLinkAddDto();
            productionLinkAddDto.setOrderId(orderViewDto.getId());
            productionLinkAddDto.setProductionOrderId(productionOrderId);
            productionLinkAddDto.setProductionNumber(productionNumber);
            orderProductionLinkAddDtoList.add(productionLinkAddDto);
            orderProductionLinkMap.put(productionLinkKey, productionNumber);
        }
    }
    
    /**
     * 验证订单详情数据
     *
     * @param orderDetailsList 订单详情列表
     * @param orderViewDto     订单视图
     */
    private void validateOrderDetailsData(List<OrderDetails> orderDetailsList, OrderViewDto orderViewDto) {
        for (OrderDetails detail : orderDetailsList) {
            if (StrUtil.isBlank(detail.getStyleId())) {
                throw new CheckedException("订单详情中款式ID为空，订单号: " + orderViewDto.getOrderNumber());
            }
            if (StrUtil.isBlank(detail.getMeasures())) {
                throw new CheckedException("订单详情中尺码为空，订单号: " + orderViewDto.getOrderNumber());
            }
            if (detail.getNumber() == null || detail.getNumber() <= 0) {
                throw new CheckedException("订单详情中数量无效，订单号: " + orderViewDto.getOrderNumber());
            }
        }
    }

    /**
     * 根据已保存的ProductionOrderCountry记录创建ProductionOrderCountrySize数据
     *
     * @param savedProductionOrderCountryList 已保存的生产订单国家记录列表
     * @param orderViewList                   订单视图列表
     * @param orderDetailsMap                 订单详情映射
     * @param batchProductionOrderCountrySizeAddList 批量新增尺码列表
     */
    private void createProductionOrderCountrySize(List<ProductionOrderCountry> savedProductionOrderCountryList,
                                                  List<OrderViewDto> orderViewList,
                                                  Map<String, List<OrderDetails>> orderDetailsMap,
                                                  List<ProductionOrderCountrySizeAddDto> batchProductionOrderCountrySizeAddList) {

        if (CollUtil.isEmpty(savedProductionOrderCountryList) || CollUtil.isEmpty(orderViewList)) {
            return;
        }

        for (ProductionOrderCountry country : savedProductionOrderCountryList) {
            try {
                List<ProductionOrderCountrySizeAddDto> newSizes = generateCountrySizeForSingleCountry(country, orderViewList, orderDetailsMap);
                batchProductionOrderCountrySizeAddList.addAll(newSizes);
            } catch (Exception e) {
                log.error("处理ProductionOrderCountry记录失败: 国家ID={}, 货号={}", country.getId(), country.getArticleNo(), e);
            }
        }
        log.info("createProductionOrderCountrySize完成，处理ProductionOrderCountry记录数: {}, 生成尺码数据条数: {}",
                savedProductionOrderCountryList.size(), batchProductionOrderCountrySizeAddList.size());
    }

    private List<ProductionOrderCountrySizeAddDto> generateCountrySizeForSingleCountry(
            ProductionOrderCountry country,
            List<OrderViewDto> allOrderViews,
            Map<String, List<OrderDetails>> allOrderDetailsMap) {

        List<ProductionOrderCountrySizeAddDto> generatedSizes = new ArrayList<>();

        for (OrderViewDto orderView : allOrderViews) {
            if (!isCountryMatchOrderView(country, orderView)) {
                continue;
            }

            // 获取订单详情
            List<OrderDetails> orderDetailsList = allOrderDetailsMap.get(orderView.getId());
            if (CollUtil.isEmpty(orderDetailsList)) {
                continue;
            }

            // 过滤出当前国家记录对应的订单详情（根据货号匹配）
            List<OrderDetails> filteredOrderDetails = orderDetailsList.stream()
                    .filter(detail -> country.getArticleNo().equals(detail.getArticleNo()))
                    .toList();

            if (CollUtil.isEmpty(filteredOrderDetails)) {
                continue;
            }

            // 验证订单详情数据
            validateOrderDetailsData(filteredOrderDetails, orderView);

            // 基于新的业务规则（尺码不重复），直接进行转换，不再需要合并逻辑
            List<ProductionOrderCountrySizeAddDto> newlyGeneratedSizes = new ArrayList<>();
            for (OrderDetails detail : filteredOrderDetails) {
                ProductionOrderCountrySizeAddDto sizeDto = ProductionOrderCountrySizeAddDto.builder()
                        .productionOrderCountryId(country.getId())
                        .orderId(orderView.getId())
                        .articleNo(country.getArticleNo())
                        .measures(detail.getMeasures())
                        .colour(detail.getColour())
                        .number(detail.getNumber())
                        .deliveryTime(orderView.getDeliveryTime())
                        .orderBatch(orderView.getOrderBatch())
                        .build();
                newlyGeneratedSizes.add(sizeDto);
            }

            generatedSizes.addAll(newlyGeneratedSizes);

            log.info("处理ProductionOrderCountry记录成功: 国家ID={}, 货号={}, 生成尺码数据条数={}",
                    country.getId(), country.getArticleNo(), newlyGeneratedSizes.size());
        }
        return generatedSizes;
    }

    private boolean isCountryMatchOrderView(ProductionOrderCountry country, OrderViewDto orderView) {
        // 1. 从 orderView 中获取可能包含多个值的生产单号字符串
        String orderProductionNumbers = orderView.getProductNumber();

        // 2. 安全检查，如果 orderView 没有关联任何生产单，则直接返回 false
        if (StrUtil.isBlank(orderProductionNumbers)) {
            return false;
        }

        // 3. 将 orderView 的生产单号字符串按逗号分割成一个列表
        List<String> productionNumberList = List.of(orderProductionNumbers.split(","));

        // 4. 获取 country 的单个生产单号
        String countryProductionNumber = country.getProductionNumber();

        // 5. 判断 country 的单号是否存在于 orderView 的单号列表中，并组合其他匹配条件
        return productionNumberList.contains(countryProductionNumber) &&
                country.getCountryCode().equals(orderView.getCountryCode()) &&
                Objects.equals(country.getReplicationStatus(), orderView.getReplicationStatus());
    }


    /**
     * 手工关单
     *
     * @param productionOrderId 生产订单id
     */
    @Override
    public void finishProductionOrder(String productionOrderId) {
        ProductionOrder productionOrder = biz.queryById(productionOrderId);
        productionOrder.setProductionStatus(ProductionOrderStatus.FINISH_PRODUCTION.getCode());
        biz.updateById(productionOrder);
    }

    /**
     * 查询生产单对应销售订单详情
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    @Override
    public Object querySalesOrderDetail(ProductionOrderQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new CheckedException("生产订单主键不能为空");
        }


        List<OrderDetailsViewDto> orderDetailsViewList = getSalesOrderDetailList(queryDto);
        List<String> modelIds = orderDetailsViewList.stream().map(OrderDetailsViewDto::getStyleId).filter(StrUtil::isNotBlank).distinct().toList();
        List<ModelSize> modelSizeList = Optional.ofNullable(modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIds).build())).orElseGet(List::of)
                .stream().sorted(Comparator.nullsLast(Comparator.comparing(ModelSize::getSort))).toList();
        JSONObject jsonObject = new JSONObject();
        if (CollUtil.isNotEmpty(orderDetailsViewList)) {

            //写入表头
            Map<String, Object> columnMap = new LinkedHashMap<>();
            columnMap.put("序号", "id");
            columnMap.put("货号", "articleNo");
            columnMap.put("颜色", "color");
            columnMap.put("国家", "country");
            columnMap.put("合同期", "delivery");
            // 获取所有实际存在的尺码
            Set<String> actualMeasures = orderDetailsViewList.stream().map(OrderDetailsViewDto::getMeasures).collect(Collectors.toSet());
            // 按照modelSizeList的顺序添加尺码列，只添加实际存在的尺码
            for (ModelSize modelSize : modelSizeList) {
                if (actualMeasures.contains(modelSize.getDataSizeName())) {
                    columnMap.put(modelSize.getDataSizeName(), modelSize.getDataSizeName());
                }
            }
            columnMap.put("合计", "sumRow");

            List<Map<String, Object>> dataList = new ArrayList<>();
            int i = 1;
            Map<String, List<OrderDetailsViewDto>> detailMap = orderDetailsViewList.stream().collect(Collectors.groupingBy(j -> j.getArticleNo() + "-" + j.getCountryName() + "-" + j.getDeliveryDate()));
            // 按照articleNo升序排序
            for (Map.Entry<String, List<OrderDetailsViewDto>> entry : detailMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toList())) {
                OrderDetailsViewDto tmpView = entry.getValue().get(0);
                Map<String, Object> map = new HashMap<>();
                map.put("id", i);
                map.put("articleNo", tmpView.getArticleNo());
                map.put("color", tmpView.getColour());
                map.put("country", tmpView.getCountryName());
                map.put("delivery", tmpView.getDeliveryDate());
                entry.getValue().stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, measureList) -> map.put(measure, measureList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum()));
                map.put("sumRow", entry.getValue().stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
                i++;
                dataList.add(map);
            }
            //写入汇总
            Map<String, Object> sumMap = new HashMap<>();
            sumMap.put("id", "合计");
            sumMap.put("articleNo", "-");
            sumMap.put("color", "-");
            sumMap.put("country", "-");
            sumMap.put("delivery", "-");
            orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, tmpList) -> {
                sumMap.put(measure, tmpList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
            });
            sumMap.put("sumRow", orderDetailsViewList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
            dataList.add(sumMap);
            jsonObject = initTable(columnMap, dataList);
        }
        return jsonObject;
    }

    @Override
    public Object queryColorSum(ProductionOrderQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new CheckedException("生产订单主键不能为空");
        }
        List<OrderDetailsViewDto> orderDetailsViewList = getSalesOrderDetailList(queryDto);
        List<String> modelIds = Optional.ofNullable(orderDetailsViewList).orElseGet(List::of).stream().map(OrderDetailsViewDto::getStyleId).filter(StrUtil::isNotBlank).distinct().toList();
        List<ModelSize> modelSizeList = Optional.ofNullable(modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIds).build())).orElseGet(List::of)
                .stream().sorted(Comparator.nullsLast(Comparator.comparing(ModelSize::getSort))).toList();
        JSONObject jsonObject = new JSONObject();
        if (CollUtil.isNotEmpty(orderDetailsViewList)) {

            //写入表头
            Map<String, Object> columnMap = new LinkedHashMap<>();
            columnMap.put("序号", "id");
            columnMap.put("货号", "articleNo");
            columnMap.put("颜色", "color");
            // 获取所有实际存在的尺码
            Set<String> actualMeasures = orderDetailsViewList.stream().map(OrderDetailsViewDto::getMeasures).collect(Collectors.toSet());
            // 按照modelSizeList的顺序添加尺码列，只添加实际存在的尺码
            for (ModelSize modelSize : modelSizeList) {
                if (actualMeasures.contains(modelSize.getDataSizeName())) {
                    columnMap.put(modelSize.getDataSizeName(), modelSize.getDataSizeName());
                }
            }
            columnMap.put("合计", "sumRow");

            List<Map<String, Object>> dataList = new ArrayList<>();
            int i = 1;
            Map<String, List<OrderDetailsViewDto>> detailMap = orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo));
            for (Map.Entry<String, List<OrderDetailsViewDto>> entry : detailMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
                OrderDetailsViewDto tmpView = entry.getValue().get(0);
                Map<String, Object> map = new HashMap<>();
                map.put("id", i);
                map.put("articleNo", tmpView.getArticleNo());
                map.put("color", tmpView.getColour());
                entry.getValue().stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, measureList) -> {
                    map.put(measure, measureList.stream().filter(j -> j.getNumber() != null).mapToLong(OrderDetailsViewDto::getNumber).sum());
                });
                map.put("sumRow", entry.getValue().stream().filter(j -> j.getNumber() != null).mapToLong(OrderDetailsViewDto::getNumber).sum());
                i++;
                dataList.add(map);
            }
            //写入汇总
            Map<String, Object> sumMap = new HashMap<>();
            sumMap.put("id", "合计");
            sumMap.put("articleNo", "-");
            sumMap.put("color", "-");
            orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, tmpList) -> {
                sumMap.put(measure, tmpList.stream().filter(j -> j.getNumber() != null).mapToLong(OrderDetailsViewDto::getNumber).sum());
            });
            sumMap.put("sumRow", orderDetailsViewList.stream().filter(j -> j.getNumber() != null).mapToLong(OrderDetailsViewDto::getNumber).sum());
            dataList.add(sumMap);
            jsonObject = initTable(columnMap, dataList);
        }
        return jsonObject;
    }

    @Override
    public Object queryCountrySum(ProductionOrderQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new CheckedException("生产订单主键不能为空");
        }
        List<OrderDetailsViewDto> orderDetailsViewList = getSalesOrderDetailList(queryDto);
        List<String> modelIds = Optional.ofNullable(orderDetailsViewList).orElseGet(List::of).stream().map(OrderDetailsViewDto::getStyleId).filter(StrUtil::isNotBlank).distinct().toList();
        List<ModelSize> modelSizeList = Optional.ofNullable(modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIds).build())).orElseGet(List::of)
                .stream().sorted(Comparator.nullsLast(Comparator.comparing(ModelSize::getSort))).toList();
        JSONObject jsonObject = new JSONObject();
        if (CollUtil.isNotEmpty(orderDetailsViewList)) {

            //写入表头
            Map<String, Object> columnMap = new LinkedHashMap<>();
            columnMap.put("序号", "id");
            columnMap.put("国家", "country");
            Set<String> actualMeasures = orderDetailsViewList.stream().map(OrderDetailsViewDto::getMeasures).collect(Collectors.toSet());
            // 按照modelSizeList的顺序添加尺码列，只添加实际存在的尺码
            for (ModelSize modelSize : modelSizeList) {
                if (actualMeasures.contains(modelSize.getDataSizeName())) {
                    columnMap.put(modelSize.getDataSizeName(), modelSize.getDataSizeName());
                }
            }
            columnMap.put("合计", "sumRow");

            List<Map<String, Object>> dataList = new ArrayList<>();
            int i = 1;
            Map<String, List<OrderDetailsViewDto>> detailMap = orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getCountryName));
            for (Map.Entry<String, List<OrderDetailsViewDto>> entry : detailMap.entrySet()) {
                OrderDetailsViewDto tmpView = entry.getValue().get(0);
                Map<String, Object> map = new HashMap<>();
                map.put("id", i);
                map.put("country", tmpView.getCountryName());
                entry.getValue().stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, measureList) -> {
                    map.put(measure, measureList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
                });
                map.put("sumRow", entry.getValue().stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
                i++;
                dataList.add(map);
            }
            //写入汇总
            Map<String, Object> sumMap = new HashMap<>();
            sumMap.put("id", "合计");
            sumMap.put("country", "-");
            orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, tmpList) -> {
                sumMap.put(measure, tmpList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
            });
            sumMap.put("sumRow", orderDetailsViewList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
            dataList.add(sumMap);
            jsonObject = initTable(columnMap, dataList);
        }
        return jsonObject;
    }

    @Override
    public Object queryAddQuantity(ProductionOrderQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new CheckedException("生产订单主键不能为空");
        }
        List<OrderAddQuantityViewDto> orderDetailsViewList = getSalesAddQuantityViewList(queryDto);
        JSONObject jsonObject = new JSONObject();
        if (CollUtil.isNotEmpty(orderDetailsViewList)) {

            //写入表头
            Map<String, Object> columnMap = new LinkedHashMap<>();
            columnMap.put("序号", "id");
            columnMap.put("货号", "articleNo");
            columnMap.put("颜色", "color");
            for (String measure : orderDetailsViewList.stream().map(OrderAddQuantityViewDto::getMeasures).distinct().toList()) {
                columnMap.put(measure, measure);
            }
            columnMap.put("合计", "sumRow");

            List<Map<String, Object>> dataList = new ArrayList<>();
            int i = 1;
            Map<String, List<OrderAddQuantityViewDto>> detailMap = orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderAddQuantityViewDto::getArticleNo));
            for (Map.Entry<String, List<OrderAddQuantityViewDto>> entry : detailMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
                OrderAddQuantityViewDto tmpView = entry.getValue().get(0);
                Map<String, Object> map = new HashMap<>();
                map.put("id", i);
                map.put("articleNo", tmpView.getArticleNo());
                map.put("color", tmpView.getColour());
                entry.getValue().stream().collect(Collectors.groupingBy(OrderAddQuantityViewDto::getMeasures)).forEach((measure, measureList) -> {
                    map.put(measure, measureList.stream().mapToLong(OrderAddQuantityViewDto::getNumber).sum());
                });
                map.put("sumRow", entry.getValue().stream().mapToLong(OrderAddQuantityViewDto::getNumber).sum());
                i++;
                dataList.add(map);
            }
            //写入汇总
            Map<String, Object> sumMap = new HashMap<>();
            sumMap.put("id", "合计");
            sumMap.put("articleNo", "-");
            sumMap.put("color", "-");
            orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderAddQuantityViewDto::getMeasures)).forEach((measure, tmpList) -> {
                sumMap.put(measure, tmpList.stream().mapToLong(OrderAddQuantityViewDto::getNumber).sum());
            });
            sumMap.put("sumRow", orderDetailsViewList.stream().mapToLong(OrderAddQuantityViewDto::getNumber).sum());
            dataList.add(sumMap);
            jsonObject = initTable(columnMap, dataList);
        }
        return jsonObject;
    }


    @Override
    public void syncBom(ProductionOrderQueryDto queryDto) {
        //获取当前生产订单
        ProductionOrder productionOrder = biz.queryById(queryDto.getId());
        //获取款式
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCode(productionOrder.getModelCode()).eqQuarterDictionaryDetailCode(productionOrder.getQuarterCode()).build());
        if (CollUtil.isNotEmpty(modelList)) {
            Model model = modelList.get(0);
            //同步bom
            modelService.sync(ModelSyncVo.builder()
                    .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                    .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                    .modelCode(model.getModelCode()).build(), true);
        }
    }

    @Override
    public List<Map<String, String>> queryProductionOrderStageList(String productionOrderId) {
        ProductionOrder productionOrder = biz.queryById(productionOrderId);

        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCode(productionOrder.getModelCode()).eqQuarterDictionaryDetailCode(productionOrder.getQuarterCode()).build());
        List<Map<String, String>> resultList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelList)) {
            List<String> allStageStr = modelList.stream().map(i -> i.getStageDictionaryDetailCode() + "," + i.getStageDictionaryDetailName()).distinct().toList();
            for (String stageStr : allStageStr) {
                Map<String, String> tmpMap = new HashMap<>();
                String[] split = stageStr.split(",");
                tmpMap.put("stageCode", split[0]);
                tmpMap.put("stageName", split[1]);
                resultList.add(tmpMap);
            }
        }
        return resultList;
    }

    @Override
    public List<ModelBomViewDto> queryProductionBom(ProductionOrderQueryDto queryDto) {
        ProductionOrder productionOrderList = biz.queryById(queryDto.getId());

        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().eqModelCode(productionOrderList.getModelCode())
                .quarterDictionaryDetailCode(productionOrderList.getQuarterCode())
                .stageDictionaryDetailCode(queryDto.getStageCode()).build());
        if (CollUtil.isNotEmpty(modelList)) {
            Model model = modelList.get(0);
            return modelBomService.queryModelColourGroupList(ModelBomQueryDto.builder()
                    .modelId(model.getId()).colourArticleNo(queryDto.getArticleNo()).build());
        }

        return new ArrayList<>();
    }


    /**
     * 同步生产订单到SAP系统
     * <p>
     * 该方法将选中的生产订单同步到SAP系统，包含完整的业务逻辑处理：
     * 1. 参数校验和数据查询
     * 2. 构建SAP同步参数
     * 3. 调用SAP接口进行同步
     * 4. 更新本地生产订单的SAP相关字段
     *
     * @param queryDto 生产订单查询参数，包含要同步的生产订单ID列表
     * @return 同步是否成功（true表示所有订单同步成功）
     * @throws ServiceException 当同步过程中出现异常时抛出
     */
    @Override
    public Boolean taSynProOrderToSap(ProductionOrderQueryDto queryDto) {
        // 1. 参数校验
        List<String> productionOrderIdList = queryDto.getIdList();
        if (CollectionUtil.isEmpty(productionOrderIdList)) {
            throw new ServiceException("请选择生产订单记录");
        }

        // 2. 查询基础数据
        SapSyncContext syncContext = querySyncData(productionOrderIdList);
        List<ProductionOrder> allOrders = syncContext.getProductionOrderList();

        // 3. 第一级分批：按操作类型（创建/更新）分组
        Map<Boolean, List<ProductionOrder>> operationTypeGroups = allOrders.stream()
                .collect(Collectors.partitioningBy(order -> StrUtil.isNotBlank(order.getFshMprodOrd())));
        List<ProductionOrder> updateList = operationTypeGroups.get(true);
        List<ProductionOrder> createList = operationTypeGroups.get(false);

        List<ThirdSapSyncProductionOrderDto> totalRespList = new ArrayList<>();

        // 4. 处理创建组 - 采用完整业务键分批策略
        processOrdersByFullBusinessKey(createList, syncContext, "1", totalRespList);

        // 5. 处理更新组 - 采用完整业务键分批策略
        processOrdersByFullBusinessKey(updateList, syncContext, "2", totalRespList);

        // 6. 更新本地生产订单的SAP相关字段
        updateProductionOrderSapFields(totalRespList, syncContext);

        // 7. 返回同步结果
        return isSyncSuccess(totalRespList, allOrders.size());
    }

    @Override
    public List<JSONObject> optionsModelCode(ProductionOrderQueryVo queryVo) {

        ProductionOrderQueryDto orderQueryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ProductionOrder> productionOrders = biz.queryList(orderQueryDto);
        if (CollUtil.isEmpty(productionOrders)) {
            throw new ServiceException("未查询到生产单");
        }

        List<JSONObject> resultList = productionOrders.stream().map(i -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("code", i.getModelId());
            jsonObject.put("name", i.getModelCode());
            return jsonObject;
        }).toList();

        return resultList;
    }

    @Override
    public PageInfo<JSONObject> optionsModelCodePage(ProductionOrderQueryVo queryVo) {

        ProductionOrderQueryDto orderQueryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        PageInfo<ProductionOrderViewDto> dtoPageInfo = biz.queryProductionOrderPage(orderQueryDto);
        if (dtoPageInfo ==  null) {
            throw new ServiceException("未查询到生产单");
        }

        PageInfo<JSONObject> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);

        //解析生产订单数据
        Map<String, List<ProductionOrderViewDto>> modelIdGroup = dtoPageInfo.getList().stream().collect(Collectors.groupingBy(g -> g.getModelId() + g.getSuit()));
        List<JSONObject> resultList = new ArrayList<>();
        modelIdGroup.forEach((k, v) -> {
            ProductionOrderViewDto productionOrderViewDto = v.get(0);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("code", productionOrderViewDto.getModelId());
            jsonObject.put("name", StrUtil.isNotBlank(productionOrderViewDto.getSuitModelCode()) ? productionOrderViewDto.getSuitModelCode() : productionOrderViewDto.getModelCode());
            resultList.add(jsonObject);
        });

        pageInfo.setList(resultList);

        return pageInfo;
    }

    /**
     * 第二级分批：按完整业务键分批处理生产订单
     * 解决SAP响应字段不足导致的映射冲突问题
     *
     * @param productionOrderList 同一操作类型的生产订单列表
     * @param syncContext SAP同步上下文
     * @param typeR 操作类型 ("1" for create, "2" for update)
     */
    private void processOrdersByFullBusinessKey(List<ProductionOrder> productionOrderList,
                                                SapSyncContext syncContext,
                                                String typeR,
                                                List<ThirdSapSyncProductionOrderDto> totalRespList
    ) {
        if (CollectionUtil.isEmpty(productionOrderList)) {
            return;
        }

        // 第二级分批：按完整业务键分组
        Map<String, List<ProductionOrder>> fullBusinessKeyGroups = productionOrderList.stream().collect(Collectors.groupingBy(this::buildFullBusinessKey));

        log.info("开始按完整业务键分批处理，操作类型: {}, 原始订单数: {}, 分批数: {}", typeR, productionOrderList.size(), fullBusinessKeyGroups.size());
        
        // 遍历每个业务键分组，分别调用SAP接口
        for (Map.Entry<String, List<ProductionOrder>> entry : fullBusinessKeyGroups.entrySet()) {
            String businessKey = entry.getKey();
            List<ProductionOrder> batchOrders = entry.getValue();
            
            try {
                log.info("处理业务键分批: {}, 订单数量: {}", businessKey, batchOrders.size());
                
                // 构建该批次的SAP同步参数
                ThirdSapSyncTaProductionOrderParam batchParam = buildBatchSapParam(batchOrders, syncContext, typeR);
                
                // 调用SAP接口
                List<ThirdSapSyncProductionOrderDto> batchResp = thirdSapClient.pushTaProductionOrder(batchParam);
                
                if (CollectionUtil.isNotEmpty(batchResp)) {
                    // 这样在后续的映射处理中就能正确匹配
                    batchResp.forEach(resp -> {
                        // 通过上下文映射记录
                        syncContext.addBusinessKeyMapping(resp.getFshMprodOrd(), businessKey, batchOrders);

                        log.debug("SAP响应映射关联: businessKey={}, fshMprodOrd={}, 关联订单数={}", businessKey, resp.getFshMprodOrd(), batchOrders.size());
                    });

                    totalRespList.addAll(batchResp);
                    log.info("业务键分批处理成功: {}, 返回响应数: {}", businessKey, batchResp.size());
                } else {
                    log.warn("业务键分批处理无响应: {}", businessKey);
                }
                
            } catch (Exception e) {
                log.error("业务键分批处理失败: {}, 订单数: {}", businessKey, batchOrders.size(), e);
                // 根据业务需要决定是否继续处理其他批次还是直接抛出异常
                throw new ServiceException("同步SAP失败原因: " + e.getMessage());
            }
        }
    }
    
    /**
     * 构建完整业务键：套装款号-季度代码-翻单状态
     * 这是生产订单的真正业务唯一标识
     * 
     * @param order 生产订单
     * @return 完整业务键
     */
    private String buildFullBusinessKey(ProductionOrder order) {
        return String.format("%s-%s-%s", 
            StrUtil.nullToDefault(order.getSuitModelCode(), ""),
            StrUtil.nullToDefault(order.getQuarterCode(), ""),
            StrUtil.nullToDefault(String.valueOf(order.getReplicationStatus()), "")
        );
    }

    /**
     * 构建批量SAP同步参数
     *
     * @param ordersToProcess 要处理的订单列表 (同为创建或更新)
     * @param syncContext     完整的同步上下文
     * @param typeR           操作类型 ("1" for create, "2" for update)
     * @return SAP同步参数对象
     */
    private ThirdSapSyncTaProductionOrderParam buildBatchSapParam(List<ProductionOrder> ordersToProcess, SapSyncContext syncContext, String typeR) {
        List<ThirdSapSyncTaProductionOrderVBELNDto> vbelnList = new ArrayList<>();
        List<ThirdSapSyncTaProductionOrderADDMENGEDto> addMengeList = new ArrayList<>();
        List<ThirdSapSyncTaProductionOrderAUFNRDto> aufnrList = new ArrayList<>();

        String representativeFshMgAt3 = null;
        String representativeZstage = null;
        String representativeZz = null;
        String representativeWerks = this.getWerksByTenantId();


        for (ProductionOrder productionOrder : ordersToProcess) {
            List<Order> orders = syncContext.getProductionOrderIdOrderMap().get(productionOrder.getId());
            if (CollectionUtil.isEmpty(orders)) {
                throw new ServiceException("同步失败，未找到生产订单对应的销售订单记录: " + productionOrder.getId());
            }

            List<String> styleIds = orders.stream().map(Order::getStyleId).distinct().toList();
            if (CollectionUtil.isEmpty(styleIds) || styleIds.size() > 1) {
                throw new ServiceException("同步失败，未找到生产订单对应的款式记录: " + productionOrder.getId());
            }

            ModelViewDto modelView = syncContext.getModelViewMap().get(styleIds.get(0));
            if (modelView == null) {
                throw new ServiceException("同步失败，未找到生产订单对应的款式记录: " + productionOrder.getId());
            }

            // 判断品牌类型
            boolean isZz = modelView.getSourceType().equals(Source.ZZMES.getCode());

            // 为整个批次选择代表性的头字段
            representativeZz = isZz ? "X" : "";
            representativeZstage = isZz ? modelView.getStageDictionaryDetailName() : "";
            representativeFshMgAt3 = Optional.ofNullable(modelView.getQuarterDictionaryDetailName()).orElse("");

            // 填充行项目列表
            List<ProductionOrderCountry> productionOrderCountry = syncContext.getProductionOrderCountryMap()
                    .getOrDefault(productionOrder.getId(), List.of());
            vbelnList.addAll(productionOrderCountry.stream().map(ProductionOrderCountry::getVbeln).distinct().filter(StrUtil::isNotBlank)
                    .map(m -> ThirdSapSyncTaProductionOrderVBELNDto.builder().vbeln(m).build())
                    .toList());

            OrderAddQuantity orderAddQuantity = syncContext.getOrderAddQuantityMap()
                    .getOrDefault(productionOrder.getId(), null);
            if (orderAddQuantity != null) {
                Map<String, String> productOrderIdvbelnMap = productionOrderCountry.stream()
                        .collect(Collectors.toMap(ProductionOrderCountry::getProductionOrderId,
                                ProductionOrderCountry::getVbeln, (key1, key2) -> key1));
                addMengeList.add(buildAddMengeDto(orderAddQuantity, productOrderIdvbelnMap));
            }

            if ("2".equals(typeR)) {
                List<OrderDetails> orderDetailsList = syncContext.getProductionOrderIdOrderDetailMap().getOrDefault(productionOrder.getId(), new ArrayList<>());
                aufnrList.addAll(buildAufnrDto(productionOrder, orderDetailsList));
            }
        }

        return ThirdSapSyncTaProductionOrderParam.builder()
                .fshMgAt3(representativeFshMgAt3)
                .werks(representativeWerks)
                .zstage(representativeZstage)
                .zz(representativeZz)
                .typeR(typeR)
                .vbeln(vbelnList)
                .addMenge(addMengeList)
                .aufnr(aufnrList.stream().filter(Objects::nonNull).toList())
                .build();
    }

    private String getWerksByTenantId() {
        String tenantId = LoginHelper.getTenantId();
        String sapData = BasicInfoConfigCodeEnum.SAPDATA.getCode();
        List<BasicInfoConfigDto> basicInfoConfigDtoList = dataBasicInfoConfigClient.queryListByParentCode(tenantId, sapData);
        if (CollectionUtil.isEmpty(basicInfoConfigDtoList)) {
            throw new ServiceException("获取SAP基础配置失败: tenantId=" + tenantId + "; sapData=" + sapData);
        }

        // 获取 工厂代码
        return basicInfoConfigDtoList.get(0).getName();
    }


    private List<OrderDetailsViewDto> getSalesOrderDetailList(ProductionOrderQueryDto queryDto) {
        List<OrderDetailsViewDto> orderDetailsViewList = new ArrayList<>();
        //获取生产订单主表
        ProductionOrder productionOrder = biz.queryById(queryDto.getId());
        //获取生产订单加数
//        List<OrderAddQuantity> addList = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder().productionOrderId(queryDto.getId()).build());
//        Map<String, List<OrderAddQuantity>> addMap = null;
//        if (CollUtil.isNotEmpty(addList)) {
//            addMap = addList.stream().collect(Collectors.groupingBy(i -> i.getArticleNoSuitJoint() + i.getMeasures()));
//        }
        //获取对应的销售订单明细
        // 查询销售订单和生产订单中间表
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder().productionOrderId(productionOrder.getId()).build());
        if (CollUtil.isEmpty(orderProductionLinks)) {
            return null;
        }
        List<String> orderList = orderProductionLinks.stream().map(OrderProductionLink::getOrderId).distinct().toList();
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder()
                .idList(orderList).orderBatch(productionOrder.getLastOrderBatch()).build());
        if (CollUtil.isEmpty(orders)) {
            throw new CheckedException("当前生产订单没有关联的销售订单，获取不到对应的订单数据明细");
        }
        List<String> orderIdList = orders.stream().map(Order::getId).toList();
        List<OrderDetails> detailList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());

        String suit = StrUtil.isNotBlank(productionOrder.getSuit()) ? "/" + productionOrder.getSuit() : "";
        Map<String, Order> orderMap = orders.stream().collect(Collectors.toMap(Order::getId, Function.identity()));
//        JSONObject jsonObject = new JSONObject();
        if (CollUtil.isNotEmpty(detailList)) {
            orderDetailsViewList = OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(detailList);
            for (OrderDetailsViewDto orderDetailsViewDto : orderDetailsViewList) {
                if (orderMap.containsKey(orderDetailsViewDto.getOrderId())) {
                    orderDetailsViewDto.setCountryName(orderMap.get(orderDetailsViewDto.getOrderId()).getCountryName());
                    orderDetailsViewDto.setDeliveryDate(orderMap.get(orderDetailsViewDto.getOrderId()).getDeliveryTime());
                }
                orderDetailsViewDto.setArticleNo(orderDetailsViewDto.getArticleNo() + suit);


//                if (CollUtil.isNotEmpty(addMap) && addMap.containsKey(orderDetailsViewDto.getArticleNoSuitJoint() + orderDetailsViewDto.getMeasures())) {
//                    for (OrderAddQuantity orderAddQuantity : addMap.get(orderDetailsViewDto.getArticleNoSuitJoint() + orderDetailsViewDto.getMeasures())) {
//
//                    }
//
//                }
            }
        }
        return orderDetailsViewList;
    }

    /**
     * 获取加数列表详情
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderAddQuantityViewDto }>
     */
    private List<OrderAddQuantityViewDto> getSalesAddQuantityViewList(ProductionOrderQueryDto queryDto) {
        List<OrderAddQuantityViewDto> orderDetailsViewList = new ArrayList<>();
        //获取生产订单主表
        ProductionOrder productionOrder = biz.queryById(queryDto.getId());
        List<Order> orders = commonLogic.getOrderList(productionOrder.getId());
        if (orders == null) {
            return null;
        }
        if (CollUtil.isEmpty(orders)) {
            throw new CheckedException("当前生产订单没有关联的销售订单，获取不到对应的订单数据明细");
        }
        List<OrderAddQuantity> detailList = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder().productionOrderId(productionOrder.getId()).build());
        if (CollUtil.isNotEmpty(detailList)) {
            orderDetailsViewList = OrderAddQuantityMapper.INSTANCE.entityList2ViewDtoList(detailList);
            if (StrUtil.isNotBlank(productionOrder.getSuit())) {
                String suitSuffix = "/" + productionOrder.getSuit();
                orderDetailsViewList.forEach(viewDto ->
                        viewDto.setArticleNo(viewDto.getArticleNo() + suitSuffix)
                );
            }
        }
        return orderDetailsViewList;
    }

    private JSONObject initTable(Map<String, Object> columnMap, List<Map<String, Object>> dataList) {
        JSONObject tableConfig = new JSONObject();
        JSONObject table = new JSONObject();
        //写入表头
        JSONArray column = new JSONArray();
        columnMap.forEach((name, index) -> column.add(initObj(name, index)));
        table.put("columns", column);

        JSONArray dataSource = new JSONArray();
        for (Map<String, Object> objectMap : dataList) {
            JSONObject data = new JSONObject();
            data.putAll(objectMap);
            dataSource.add(data);
        }
        table.put("dataSource", dataSource);
        table.put("isHideOperation", true);
        table.put("isHidePagination", true);
        tableConfig.put("tableConfig", table);
        return tableConfig;
    }


    private JSONObject initObj(String name, Object index) {
        JSONObject obj = new JSONObject();
        obj.put("title", name);
        obj.put("dataIndex", index);
        return obj;
    }

    /**
     * 刷新生产订单的数量
     *
     * @param productionNumberList 生产编号列表
     */
    private void refreshOrderQuantity(List<String> productionNumberList) {
        //获取所有生产订单主表的数据
        List<ProductionOrder> productionOrderList = biz.queryList(ProductionOrderQueryDto.builder().productionNumberList(productionNumberList).build());
        List<ProductionOrderDetail> batchUpdateList = new ArrayList<>();
        List<ProductionOrderDetailAddDto> batchAddList = new ArrayList<>();
        if (CollUtil.isEmpty(productionOrderList)) {
            return;
        }
        List<String> productionOrderIdList = productionOrderList.stream().map(ProductionOrder::getId).toList();
        //获取所有生产订单详情表的数据
        List<ProductionOrderDetail> detailList = productionOrderDetailBiz.queryList(ProductionOrderDetailQueryDto.builder().productionOrderIdList(productionOrderIdList).build());
        Map<String, List<ProductionOrderDetail>> productionOrderDetailMap = null;
        if (CollUtil.isNotEmpty(detailList)) {
            productionOrderDetailMap = detailList.stream().collect(Collectors.groupingBy(ProductionOrderDetail::getProductionOrderId));
        }
        //获取所有跟生产单相关的销售单
        // 先查生产订单和销售订单中间表才能关联生产订单、
        Map<String, List<OrderViewDto>> orderGroup = commonLogic.getOrderGroup(productionOrderIdList);

        //订单批次字典
        List<DataDictionaryDetailViewDto> orderBatchDict = dictClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.ORDER_BATCH.getCode()).build());

        for (ProductionOrder productionOrder : productionOrderList) {
            //获取当前生产单所有的销售单
            if (CollUtil.isEmpty(orderGroup) || !orderGroup.containsKey(productionOrder.getId())) {
                continue;
            }
            List<OrderViewDto> tmpOrderList = orderGroup.get(productionOrder.getId());
            Map<String, Map<String, Long>> numberDetailMap = new HashMap<>();
            Map<String, Long> numberMap = new HashMap<>();
            // 获取所有销售订单详情，并根据货号和订单属性统计数量
            for (OrderViewDto orderViewDto : tmpOrderList) {
                if (CollUtil.isNotEmpty(orderViewDto.getDetailList())) {
                    // 获取订单属性
                    String orderBatch = orderViewDto.getOrderBatch();
                    for (OrderDetailsViewDto detail : orderViewDto.getDetailList()) {
                        // 货号
                        String articleNo = detail.getArticleNo();
                        // 订单数量
                        Long quantity = detail.getNumber();
                        if (quantity == null) {
                            quantity = 0L;
                        }

                        // 初始化货号对应的map
                        numberDetailMap.putIfAbsent(articleNo, new HashMap<>());
                        //根据订单属性更新不同的数量字段
                        orderQuantityHandleSet(orderBatch, numberDetailMap, articleNo, quantity, numberMap);
                    }
                }
            }

            //刷新生产订单的数量 -> 设置生产订单详情新增
            handleProductionOrderDetailAdd(productionOrder, numberDetailMap, productionOrderDetailMap, batchUpdateList, batchAddList);

            productionOrder.setPreOrderQuantity(Math.toIntExact(numberMap.getOrDefault("preOrderQuantity", 0L)));
            productionOrder.setFirstOrderQuantity(Math.toIntExact(numberMap.getOrDefault("firstOrderQuantity", 0L)));
            productionOrder.setFinalOrderQuantity(Math.toIntExact(numberMap.getOrDefault("finalOrderQuantity", 0L)));
            productionOrder.setConfirmOrderQuantity(Math.toIntExact(numberMap.getOrDefault("confirmOrderQuantity", 0L)));

            //写入加数逻辑，并返回加数列表
            List<OrderAddQuantity> addList = orderAddQuantityService.addOrderAddQuantity(tmpOrderList, productionOrder);
            //获取当前所有销售订单的订单批次
            List<String> allOrderBatch = tmpOrderList.stream().map(OrderViewDto::getOrderBatch).distinct().collect(Collectors.toList());
            //去除斐乐备料单
            allOrderBatch.remove(OrderBatchEnum.FILA_PREPARE_MATERIAL_ORDER.getName());
            //获取所有订单批次的键值对
            DataDictionaryDetailViewDto printOrderBatch = orderBatchDict.stream().filter(i -> allOrderBatch.contains(i.getDictCode()) && i.getDictSort() != null).max(Comparator.comparing(DataDictionaryDetailViewDto::getDictSort)).orElse(null);
            if (printOrderBatch != null) {
                productionOrder.setLastOrderBatch(printOrderBatch.getDictCode());
                productionOrder.setLastOrderBatchName(printOrderBatch.getDictName());
                int sumOrderNum = tmpOrderList.stream().filter(i -> i.getOrderBatch().equals(printOrderBatch.getDictCode())).flatMap(i -> i.getDetailList().stream()).filter(i -> i.getNumber() != null).mapToInt(i -> Math.toIntExact(i.getNumber())).sum();
                int sumAddNum = 0;
                if (CollUtil.isNotEmpty(addList)) {
                    sumAddNum = addList.stream().filter(i -> i.getNumber() != null).mapToInt(i -> Math.toIntExact(i.getNumber())).sum();
                }
                productionOrder.setOrderQuantity(sumOrderNum + sumAddNum);
            }
        }

        //刷新生产订单的数量新增或者编辑处理
        refreshOrderQuantityAddOrUpdateLogic(productionOrderList, batchAddList, batchUpdateList, productionNumberList);
    }

    private void refreshOrderQuantityAddOrUpdateLogic(List<ProductionOrder> productionOrderList,
                                                      List<ProductionOrderDetailAddDto> batchAddList,
                                                      List<ProductionOrderDetail> batchUpdateList,
                                                      List<String> productionNumberList) {
        //更新主表
        biz.updateBatchById(productionOrderList);
        //新增子表
        if (CollUtil.isNotEmpty(batchAddList)) {
            productionOrderDetailBiz.batchAdd(batchAddList);
        }
        //更新子表
        if (CollUtil.isNotEmpty(batchUpdateList)) {
            productionOrderDetailBiz.updateBatchById(batchUpdateList);
        }
        //更新记录
        for (ProductionOrder productionOrder : productionOrderList) {
            ProductionOrderViewDto productionView = ProductionOrderMapper.INSTANCE.entity2ViewDto(productionOrder);
            productionOrderHisService.createProductionOrderHis(productionView);
        }

        // 刷新订单 同步消息
//        eventPublisher.publishEvent(new ProductionRefreshEvent(this, productionNumberList));
    }

    private static void handleProductionOrderDetailAdd(ProductionOrder productionOrder, Map<String, Map<String, Long>> numberDetailMap, Map<String, List<ProductionOrderDetail>> productionOrderDetailMap, List<ProductionOrderDetail> batchUpdateList, List<ProductionOrderDetailAddDto> batchAddList) {
        //获取所有的货号
        Set<String> tmpAllArticleNoList = numberDetailMap.keySet();
        //找到明细表则比对并更新
        if (CollUtil.isNotEmpty(productionOrderDetailMap) && productionOrderDetailMap.containsKey(productionOrder.getId())) {
            List<ProductionOrderDetail> tmpDetailList = productionOrderDetailMap.get(productionOrder.getId());
            for (String tmpArticleNo : tmpAllArticleNoList) {
                ProductionOrderDetail tmpDetailVo = tmpDetailList.stream().filter(i -> i.getArticleNo().equals(tmpArticleNo)).findFirst().orElse(null);
                if (tmpDetailVo != null) {
                    tmpDetailVo.setPreOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("preOrderQuantity", 0L)));
                    tmpDetailVo.setFirstOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("firstOrderQuantity", 0L)));
                    tmpDetailVo.setFinalOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("finalOrderQuantity", 0L)));
                    tmpDetailVo.setConfirmOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("confirmOrderQuantity", 0L)));
                    tmpDetailVo.setPrepareMaterialCount(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("prepareMaterialOrderQuantity", 0L)));
                    batchUpdateList.add(tmpDetailVo);
                } else {
                    ProductionOrderDetailAddDto tmpAddDetailVo = getProductionOrderDetailAddDto(productionOrder, tmpArticleNo, numberDetailMap);
                    batchAddList.add(tmpAddDetailVo);
                }
            }

        } else {//如果没有找到明细表则全量新增
            for (String tmpArticleNo : tmpAllArticleNoList) {
                ProductionOrderDetailAddDto tmpAddDetailVo = getProductionOrderDetailAddDto(productionOrder, tmpArticleNo, numberDetailMap);
                batchAddList.add(tmpAddDetailVo);
            }
        }
    }

    private static void orderQuantityHandleSet(String orderBatch, Map<String, Map<String, Long>> numberDetailMap, String articleNo, Long quantity, Map<String, Long> numberMap) {
        // 根据订单属性更新不同的数量字段
        if (OrderBatchEnum.ADVANCE_ORDER.getCode().equals(orderBatch)) {
            numberDetailMap.get(articleNo).put("preOrderQuantity",
                    numberDetailMap.get(articleNo).getOrDefault("preOrderQuantity", 0L) + quantity);
            numberMap.put("preOrderQuantity", numberMap.getOrDefault("preOrderQuantity", 0L) + quantity);
        } else if (OrderBatchEnum.INITIAL_ORDER.getCode().equals(orderBatch)) {
            numberDetailMap.get(articleNo).put("firstOrderQuantity",
                    numberDetailMap.get(articleNo).getOrDefault("firstOrderQuantity", 0L) + quantity);
            numberMap.put("firstOrderQuantity", numberMap.getOrDefault("firstOrderQuantity", 0L) + quantity);
        } else if (OrderBatchEnum.FINAL_ORDER.getCode().equals(orderBatch)) {
            numberDetailMap.get(articleNo).put("finalOrderQuantity",
                    numberDetailMap.get(articleNo).getOrDefault("finalOrderQuantity", 0L) + quantity);
            numberMap.put("finalOrderQuantity", numberMap.getOrDefault("finalOrderQuantity", 0L) + quantity);
        } else if (OrderBatchEnum.OFFICIAL_ORDER.getCode().equals(orderBatch)) {
            numberDetailMap.get(articleNo).put("confirmOrderQuantity",
                    numberDetailMap.get(articleNo).getOrDefault("confirmOrderQuantity", 0L) + quantity);
            numberMap.put("confirmOrderQuantity", numberMap.getOrDefault("confirmOrderQuantity", 0L) + quantity);
        } else if (OrderBatchEnum.FILA_PREPARE_MATERIAL_ORDER.getCode().equals(orderBatch)) {
            numberDetailMap.get(articleNo).put("prepareMaterialOrderQuantity",
                    numberDetailMap.get(articleNo).getOrDefault("prepareMaterialOrderQuantity", 0L) + quantity);
            numberMap.put("prepareMaterialOrderQuantity", numberMap.getOrDefault("prepareMaterialOrderQuantity", 0L) + quantity);
        }
    }

    /**
     * 获取生产订单详细信息并添加数据
     *
     * @param productionOrder 生产订单
     * @param tmpArticleNo    tmp文章编号
     * @param numberDetailMap 数字详细地图
     * @return {@link ProductionOrderDetailAddDto }
     */
    private static ProductionOrderDetailAddDto getProductionOrderDetailAddDto(ProductionOrder productionOrder, String tmpArticleNo, Map<String, Map<String, Long>> numberDetailMap) {
        ProductionOrderDetailAddDto tmpAddDetailVo = new ProductionOrderDetailAddDto();
        tmpAddDetailVo.setProductionNumber(productionOrder.getProductionNumber());
        tmpAddDetailVo.setProductionOrderId(productionOrder.getId());
        tmpAddDetailVo.setModelId(productionOrder.getModelId());
        tmpAddDetailVo.setModelCode(productionOrder.getModelCode());
        tmpAddDetailVo.setArticleNo(tmpArticleNo);
        tmpAddDetailVo.setPreOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("preOrderQuantity", 0L)));
        tmpAddDetailVo.setFirstOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("firstOrderQuantity", 0L)));
        tmpAddDetailVo.setFinalOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("finalOrderQuantity", 0L)));
        tmpAddDetailVo.setConfirmOrderQuantity(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("confirmOrderQuantity", 0L)));
        tmpAddDetailVo.setPrepareMaterialCount(Math.toIntExact(numberDetailMap.get(tmpArticleNo).getOrDefault("prepareMaterialOrderQuantity", 0L)));
        return tmpAddDetailVo;
    }

//    /**
//     * 初始化订单详细信息视图
//     *
//     * @param orderViewDtoList 按顺序查看数据列表
//     */
//    private void initOrderDetailView(List<OrderViewDto> orderViewDtoList) {
//        if (CollUtil.isNotEmpty(orderViewDtoList)) {
//            List<String> orderIdList = orderViewDtoList.stream().map(OrderViewDto::getId).toList();
//            List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
//            Map<String, List<OrderDetails>> orderDetailMap = null;
//            if (CollUtil.isNotEmpty(orderDetails)) {
//                orderDetailMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
//            }
////            List<OrderAddQuantity> addQuantityList = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder().orderIdList(orderIdList).build());
////            Map<String, List<OrderAddQuantity>> addMap = null;
////            if (CollUtil.isNotEmpty(addQuantityList)) {
////                addMap = addQuantityList.stream().collect(Collectors.groupingBy(OrderAddQuantity::getOrderId));
////            }
//
//            for (OrderViewDto orderViewDto : orderViewDtoList) {
//                if (CollUtil.isNotEmpty(orderDetailMap) && orderDetailMap.containsKey(orderViewDto.getId())) {
//                    orderViewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetailMap.get(orderViewDto.getId())));
//                }
////                if (CollUtil.isNotEmpty(addMap) && addMap.containsKey(orderViewDto.getId())) {
////                    orderViewDto.setAddQuantityList(OrderAddQuantityMapper.INSTANCE.entityList2ViewDtoList(addMap.get(orderViewDto.getId())));
////                }
//            }
//        }
//    }


    /**
     * 初始化订单视图
     *
     * @param orderList 订单列表
     * @return {@link List }<{@link OrderViewDto }>
     */
    private List<OrderViewDto> initOrderView(List<Order> orderList) {
        List<String> modelIdList = orderList.stream().map(Order::getStyleId).distinct().toList();
        Map<String, ModelViewDto> modelViewMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            modelViewMap = commonLogic.getModelViewMap(modelIdList);
        }

        List<String> orderIdList = orderList.stream().map(Order::getId).distinct().toList();
        List<OrderColorPrice> orderColorPrices = orderColorPriceBiz.queryList(OrderColorPriceQueryDto
                .builder().orderIdList(orderIdList).build());
        Map<String, List<OrderColorPrice>> orderColorPriceGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(orderColorPrices)) {
            orderColorPriceGroup = orderColorPrices.stream().collect(Collectors.groupingBy(OrderColorPrice::getOrderId));
        }

        //转换为dto对象，款式的部分字段冗余
        List<OrderViewDto> orderViewList = OrderMapper.INSTANCE.entityList2ViewDtoList(orderList);
        List<OrderViewDto> additionalOrderViewList = new ArrayList<>();
        if (CollUtil.isNotEmpty(orderViewList)) {
            Iterator<OrderViewDto> iterator = orderViewList.iterator();
            while (iterator.hasNext()) {
                OrderViewDto orderViewDto = iterator.next();
                orderViewDto.setSuit("");
                if (CollUtil.isEmpty(modelViewMap) || !modelViewMap.containsKey(orderViewDto.getStyleId())) {
                    continue;
                }
                List<OrderColorPrice> colorPrices = orderColorPriceGroup.get(orderViewDto.getId());
                if (CollUtil.isNotEmpty(colorPrices)) {
                    orderViewDto.setPriceList(OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(colorPrices));
                }

                ModelViewDto modelViewDto = modelViewMap.get(orderViewDto.getStyleId());
                orderViewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                orderViewDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
                orderViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                orderViewDto.setModelCode(modelViewDto.getModelCode());
                orderViewDto.setSuitModelCode(modelViewDto.getModelCode());
                List<String> stageList = CollUtil.toList("首样", "头版", "一选", "二选", "销样", "封样", "大货", "其他");
                orderViewDto.setReplicationStatus(0);
                if (!CollUtil.contains(stageList, orderViewDto.getStageDictionaryDetailName())) {
                    orderViewDto.setReplicationStatus(1);
                }

                // 判断这个款号是否为套装，如果是套装的话就需要拆分
                if (StrUtil.isNotBlank(modelViewDto.getUdClothingDictionaryDetailName()) && "套装".equals(modelViewDto.getUdClothingDictionaryDetailName())) {
                    List<String> suitList = CollUtil.toList("T1", "T2");
                    for (String code : suitList) {
                        OrderViewDto copyProperties = BeanUtil.copyProperties(orderViewDto, OrderViewDto.class);
                        copyProperties.setSuitModelCode(modelViewDto.getModelCode() + "/" + code);
                        copyProperties.setSuit(code);
                        additionalOrderViewList.add(copyProperties);
                    }
                    iterator.remove();
                }
            }
        }

        if (CollUtil.isNotEmpty(additionalOrderViewList)) {
            orderViewList.addAll(additionalOrderViewList);
        }
        return orderViewList;
    }

    /**
     * SAP同步上下文对象
     * 用于封装同步过程中需要的所有数据
     */
    @Data
    private static class SapSyncContext {
        private List<ProductionOrder> productionOrderList;
        private List<Order> orderList;
        private Map<String, ModelViewDto> modelViewMap;
        private Map<String, List<ProductionOrderCountry>> productionOrderCountryMap;
        private Map<String, OrderAddQuantity> orderAddQuantityMap;
        private Map<String, List<Order>> productionOrderIdOrderMap;
        private Map<String, List<OrderDetails>> productionOrderIdOrderDetailMap;
        
        // 新增：SAP响应到完整业务键的映射关系
        private Map<String, String> fshMprodOrdToBusinessKeyMap = new HashMap<>();
        // 新增：完整业务键到本地订单列表的映射关系
        private Map<String, List<ProductionOrder>> businessKeyToOrdersMap = new HashMap<>();
        
        /**
         * 添加SAP响应与完整业务键的映射关系
         * 
         * @param fshMprodOrd SAP生产订单号
         * @param businessKey 完整业务键
         * @param orders 对应的本地订单列表
         */
        public void addBusinessKeyMapping(String fshMprodOrd, String businessKey, List<ProductionOrder> orders) {
            if (StrUtil.isNotBlank(fshMprodOrd) && StrUtil.isNotBlank(businessKey)) {
                fshMprodOrdToBusinessKeyMap.put(fshMprodOrd, businessKey);
                businessKeyToOrdersMap.put(businessKey, new ArrayList<>(orders));
            }
        }
        
        /**
         * 根据SAP生产订单号获取完整业务键
         * 
         * @param fshMprodOrd SAP生产订单号
         * @return 完整业务键
         */
        public String getBusinessKeyByFshMprodOrd(String fshMprodOrd) {
            return fshMprodOrdToBusinessKeyMap.get(fshMprodOrd);
        }

    }

    /**
     * 查询同步所需的基础数据
     *
     * @param productionOrderIdList 查询参数
     * @return SAP同步上下文对象
     * @throws ServiceException 当数据查询失败时抛出
     * 根据生产订单ID查询其关联的、符合最后批次条件的销售订单ID
     *
     * @param productionOrderIdList 生产订单ID列表
     * @return 目标销售订单ID列表
     */
    private List<String> queryTargetOrderIds(List<String> productionOrderIdList) {
        // 1. 数据查询
        List<ProductionOrder> productionOrders = biz.queryList(ProductionOrderQueryDto.builder().idList(productionOrderIdList).build());
        if (CollUtil.isEmpty(productionOrders)) {
            throw new ServiceException("未找到有效的生产订单！");
        }

        List<OrderProductionLink> links = orderProductionLinkBiz.queryList(
                OrderProductionLinkQueryDto.builder().productionOrderIdList(productionOrderIdList).build()
        );
        if (CollUtil.isEmpty(links)) {
            throw new ServiceException("未找到有效的生产订单关联！");
        }

        List<String> allLinkedOrderIds = links.stream().map(OrderProductionLink::getOrderId).distinct().toList();
        List<Order> allOrders = orderBiz.queryList(OrderQueryDto.builder().idList(allLinkedOrderIds).build());
        if (CollUtil.isEmpty(allOrders)) {
            throw new ServiceException("未找到有效的销售订单！");
        }

        // 2. 预处理数据到Map，提高查找效率
        Map<String, String> poIdToBatchMap = productionOrders.stream()
                .filter(po -> CharSequenceUtil.isNotBlank(po.getLastOrderBatch()))
                .collect(Collectors.toMap(ProductionOrder::getId, ProductionOrder::getLastOrderBatch));

        Map<String, List<Order>> poIdToOrdersMap = new HashMap<>();
        Map<String, String> orderIdToPoIdMap = links.stream()
                .collect(Collectors.toMap(OrderProductionLink::getOrderId, OrderProductionLink::getProductionOrderId, (a, b) -> a));

        for (Order order : allOrders) {
            String poId = orderIdToPoIdMap.get(order.getId());
            if (poId != null) {
                poIdToOrdersMap.computeIfAbsent(poId, k -> new ArrayList<>()).add(order);
            }
        }

        // 3. 使用Stream API进行扁平化处理和过滤
        Set<String> orderIds = productionOrders.stream()
                .flatMap(po -> {
                    String batchCode = poIdToBatchMap.get(po.getId());
                    if (batchCode == null) {
                        // 如果生产订单没有设置最后批次，则不处理其关联的销售订单
                        return java.util.stream.Stream.empty();
                    }
                    List<Order> linkedOrders = poIdToOrdersMap.get(po.getId());
                    if (CollUtil.isEmpty(linkedOrders)) {
                        return java.util.stream.Stream.empty();
                    }
                    // 过滤出批次匹配的销售订单
                    return linkedOrders.stream()
                            .filter(order -> batchCode.equals(order.getOrderBatch()) && StrUtil.isNotBlank(order.getId()))
                            .map(Order::getId);
                })
                .collect(Collectors.toSet());

        if (CollUtil.isEmpty(orderIds)) {
            throw new ServiceException("未找到与生产订单最后批次匹配的有效销售订单！");
        }

        return new ArrayList<>(orderIds);
    }

    private SapSyncContext querySyncData(List<String> productionOrderIdList) {
        SapSyncContext syncContext = new SapSyncContext();

        // 查询生产订单关联国家 : 过滤销售订单未同步SAP的
        List<ProductionOrderCountry> productionOrderCountryList = productionOrderCountryBiz.queryList(ProductionOrderCountryQueryDto.builder()
                .productionOrderIdList(productionOrderIdList).build()
        ).stream().filter(ProductionOrderCountry::getSyncStatus).toList();
        if (CollUtil.isEmpty(productionOrderCountryList)) {
            throw new ServiceException("同步失败，请先同步对应的销售订单至SAP");
        }

        // 获取生产订单ID ： 已经过滤 销售订单未同步的记录ID
        productionOrderIdList = productionOrderCountryList.stream().map(ProductionOrderCountry::getProductionOrderId).distinct().toList();

        // 查询生产订单
        List<ProductionOrder> productionOrderList = biz.queryList(ProductionOrderQueryDto.builder().idList(productionOrderIdList).build());
        if (CollUtil.isEmpty(productionOrderList)) {
            throw new ServiceException("未找到生产订单记录");
        }

        // 根据最后批次过滤需要同步的销售订单ID
        List<String> targetOrderIdList = queryTargetOrderIds(productionOrderIdList);

        // 查询订单生产链接
        List<OrderProductionLink> orderProductionLinkList = orderProductionLinkBiz.queryList(
                OrderProductionLinkQueryDto.builder()
                        .productionOrderIdList(productionOrderIdList)
                        .orderIdList(targetOrderIdList) // 使用过滤后的订单ID
                        .build()
        );
        if (CollUtil.isEmpty(orderProductionLinkList)) {
            throw new ServiceException("未找到生产订单与目标销售订单的关联记录");
        }

        // 查询销售订单
        List<Order> orderList = Optional.ofNullable(orderBiz.queryList(OrderQueryDto.builder().idList(targetOrderIdList).build())).orElse(List.of());

        List<OrderDetails> orderDetailsList = Optional.ofNullable(orderDetailsBiz.queryList(OrderDetailsQueryDto.builder()
                .orderIdList(targetOrderIdList).build()) // 使用过滤后的订单ID
        ).orElse(List.of());

        // 查询追加数量
        List<OrderAddQuantity> orderAddQuantityList = Optional.ofNullable(orderAddQuantityBiz.queryList(
                OrderAddQuantityQueryDto.builder()
                        .productionOrderIdList(productionOrderIdList)
                        .build())
        ).orElse(List.of());

        // 查询款式信息
        List<String> styleIdList = orderList.stream().map(Order::getStyleId).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ModelViewDto> modelViewMap = commonLogic.getModelViewMap(styleIdList);

        // key 为生产订单id value 为销售订单
        Map<String, List<Order>> productionOrderIdOrderMap = new HashMap<>();
        Map<String, List<OrderDetails>> productionOrderIdOrderDetailMap = new HashMap<>();
        Map<String, Order> orderMap = orderList.stream().collect(Collectors.toMap(Order::getId, Function.identity()));
        Map<String, List<OrderDetails>> orderDetailMap = orderDetailsList.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
        for (OrderProductionLink orderProductionLink : orderProductionLinkList) {
            List<Order> orders = productionOrderIdOrderMap.getOrDefault(orderProductionLink.getProductionOrderId(), new ArrayList<>());
            orders.add(orderMap.get(orderProductionLink.getOrderId()));
            productionOrderIdOrderMap.put(orderProductionLink.getProductionOrderId(), orders);

            List<OrderDetails> orderDetails = productionOrderIdOrderDetailMap.getOrDefault(orderProductionLink.getProductionOrderId(), new ArrayList<>());
            orderDetails.addAll(orderDetailMap.getOrDefault(orderProductionLink.getOrderId(), new ArrayList<>()));
            productionOrderIdOrderDetailMap.put(orderProductionLink.getProductionOrderId(), orderDetails);
        }

        Map<String, List<ProductionOrderCountry>> productionOrderCountryMap = productionOrderCountryList.stream()
                .collect(Collectors.groupingBy(ProductionOrderCountry::getProductionOrderId));

        Map<String, OrderAddQuantity> orderAddQuantityMap = orderAddQuantityList.stream()
                .collect(Collectors.toMap(OrderAddQuantity::getProductionOrderId, Function.identity(), (a, b) -> a));

        // 构建数据映射
        syncContext.setProductionOrderList(productionOrderList);
        syncContext.setOrderList(orderList);
        syncContext.setProductionOrderIdOrderMap(productionOrderIdOrderMap);
        syncContext.setProductionOrderIdOrderDetailMap(productionOrderIdOrderDetailMap);
        syncContext.setModelViewMap(modelViewMap);
        syncContext.setProductionOrderCountryMap(productionOrderCountryMap);
        syncContext.setOrderAddQuantityMap(orderAddQuantityMap);

        return syncContext;
    }

    

    /**
     * 构建ADD MENGE数据传输对象
     *
     * @param orderAddQuantity       追加数量
     * @param productOrderIdvbelnMap 生产订单ID到VBELN的映射
     * @return ADD MENGE数据传输对象
     */
    private ThirdSapSyncTaProductionOrderADDMENGEDto buildAddMengeDto(
            OrderAddQuantity orderAddQuantity, Map<String, String> productOrderIdvbelnMap) {
        return Optional.ofNullable(orderAddQuantity)
                .map(m -> ThirdSapSyncTaProductionOrderADDMENGEDto.builder()
                        .vbeln(productOrderIdvbelnMap.get(m.getProductionOrderId()))
                        .size(m.getMeasures())
                        .menge(m.getMeasures() != null ? String.valueOf(m.getNumber()) : null)
                        .build())
                .orElse(null);
    }

    /**
     * 构建AUFNR数据传输对象
     *
     * @param orderDetails 生产订单
     * @return AUFNR数据传输对象
     */
    private List<ThirdSapSyncTaProductionOrderAUFNRDto> buildAufnrDto(ProductionOrder orderDetails, List<OrderDetails> orderDetailsList) {
        if (CollUtil.isEmpty(orderDetailsList)) {
            return List.of();
        }
        Set<String> uKeySet = new TreeSet<>();
        List<ThirdSapSyncTaProductionOrderAUFNRDto> res = new ArrayList<>();
        for (OrderDetails m : orderDetailsList) {
            String uKey = m.getArticleNo() + "-" + m.getMeasures() + "-" + m.getNumber();
            if (uKeySet.add(uKey)) {
                res.add(ThirdSapSyncTaProductionOrderAUFNRDto.builder()
                        .fshMprodOrd(orderDetails.getFshMprodOrd())
                        .matnr(m.getArticleNo())
                        .size(m.getMeasures())
                        .menge(m.getNumber() != null ? String.valueOf(m.getNumber()) : null)
                        .build());
            }
        }
        return res;
    }

    /**
     * 更新生产订单的SAP相关字段
     *
     * @param respList    SAP响应列表
     * @param syncContext SAP同步上下文对象
     */
    private void updateProductionOrderSapFields(List<ThirdSapSyncProductionOrderDto> respList, SapSyncContext syncContext) {
        if (CollectionUtil.isEmpty(respList) || syncContext == null) {
            return;
        }

        List<ProductionOrder> updateList = new ArrayList<>();
        
        // 方案：利用同步顺序和数据完整性进行映射
        // 由于SAP不返回replicationStatus，我们使用同步上下文中的完整数据进行映射
        Map<String, List<ProductionOrder>> businessKeyToOrdersMap = buildBusinessKeyMapping(syncContext.getProductionOrderList());
        
        // 处理SAP响应数据
        for (ThirdSapSyncProductionOrderDto sapResp : respList) {
            try {
                // 检查SAP响应是否成功
                if (!isSapResponseSuccess(sapResp)) {
                    log.warn("SAP响应失败，跳过更新。消息类型: {}, 消息内容: {}, fshMprodOrd: {}", 
                            sapResp.getMsgType(), sapResp.getMsgText(), sapResp.getFshMprodOrd());
                    continue;
                }
                
                // 构建不完整的业务映射键（不包含replicationStatus）
                String partialBusinessKey = buildFullBusinessMappingKeyFromSap(sapResp, syncContext);
                if (StrUtil.isBlank(partialBusinessKey)) {
                    log.warn("无法构建业务映射键，跳过更新。SAP响应: {}", JSON.toJSONString(sapResp));
                    continue;
                }
                
                // 查找可能匹配的本地生产订单列表
                List<ProductionOrder> candidateOrders = businessKeyToOrdersMap.get(partialBusinessKey);
                if (CollectionUtil.isEmpty(candidateOrders)) {
                    log.warn("未找到匹配的本地生产订单，partialBusinessKey: {}, fshMprodOrd: {}", 
                            partialBusinessKey, sapResp.getFshMprodOrd());
                    continue;
                }
                
                // 精确匹配策略：优先匹配已有fshMprodOrd的订单，否则选择第一个未分配的订单
                ProductionOrder targetOrder = findBestMatchOrder(candidateOrders, sapResp, updateList);
                if (targetOrder == null) {
                    log.warn("无法确定目标生产订单，partialBusinessKey: {}, 候选订单数量: {}, fshMprodOrd: {}", 
                            partialBusinessKey, candidateOrders.size(), sapResp.getFshMprodOrd());
                    continue;
                }
                
                // 创建更新对象
                ProductionOrder updateOrder = ProductionOrder.builder()
                        .id(targetOrder.getId())  // 关键：设置主键ID
                        .fshMprodOrd(sapResp.getFshMprodOrd())
                        .build();
                
                updateList.add(updateOrder);
                
                log.info("成功映射SAP响应到本地生产订单。本地ID: {}, 生产订单号: {}, fshMprodOrd: {}", 
                        targetOrder.getId(), targetOrder.getProductionNumber(), sapResp.getFshMprodOrd());
                
            } catch (Exception e) {
                log.error("处理SAP响应数据时发生异常，fshMprodOrd: {}", sapResp.getFshMprodOrd(), e);
            }
        }
        
        // 批量更新
        if (CollectionUtil.isNotEmpty(updateList)) {
            log.info("开始批量更新生产订单SAP字段，更新数量: {}", updateList.size());
            boolean updateResult = biz.updateBatchById(updateList);
            if (updateResult) {
                log.info("生产订单SAP字段更新成功，更新数量: {}", updateList.size());
            } else {
                log.error("生产订单SAP字段更新失败");
                throw new ServiceException("生产订单SAP字段更新失败");
            }
        } else {
            log.warn("没有找到需要更新的生产订单记录");
        }
    }

    /**
     * 建立本地生产订单的映射关系（使用完整业务键）
     * 解决了部分业务键导致的映射冲突问题
     * 
     * @param productionOrderList 本地生产订单列表
     * @return 完整业务键到生产订单列表的映射
     */
    private Map<String, List<ProductionOrder>> buildBusinessKeyMapping(List<ProductionOrder> productionOrderList) {
        if (CollectionUtil.isEmpty(productionOrderList)) {
            return new HashMap<>();
        }
        
        Map<String, List<ProductionOrder>> mapping = new HashMap<>();
        
        for (ProductionOrder order : productionOrderList) {
            try {
                // 使用完整业务字段组合作为映射键（现在包含replicationStatus）
                // 格式：套装款号-季度代码-翻单状态
                String fullBusinessKey = buildFullBusinessKey(order);
                
                mapping.computeIfAbsent(fullBusinessKey, k -> new ArrayList<>()).add(order);
                
                log.debug("构建本地生产订单映射: fullBusinessKey={}, 生产订单ID={}, 生产订单号={}, 翻单状态={}", 
                        fullBusinessKey, order.getId(), order.getProductionNumber(), order.getReplicationStatus());
                        
            } catch (Exception e) {
                log.error("构建本地生产订单映射失败，生产订单ID: {}", order.getId(), e);
            }
        }
        
        log.info("成功构建本地生产订单映射关系，不同业务键数: {}, 总订单数: {}", 
                mapping.size(), productionOrderList.size());
        return mapping;
    }
    
    /**
     * 从SAP响应数据构建完整业务映射键
     * 在完善的三级分批处理策略下，优先使用上下文映射确保业务键的一致性
     * 
     * @param sapResp SAP响应数据
     * @param syncContext 同步上下文，包含完整的业务信息
     * @return 完整业务映射键，与buildFullBusinessKey格式保持一致
     */
    private String buildFullBusinessMappingKeyFromSap(ThirdSapSyncProductionOrderDto sapResp, SapSyncContext syncContext) {
        if (sapResp == null || syncContext == null) {
            return null;
        }
        
        try {
            // 主要方案：从上下文映射中获取完整业务键
            // 在三级分批处理策略下，这应该是主要的获取方式
            String businessKeyFromContext = syncContext.getBusinessKeyByFshMprodOrd(sapResp.getFshMprodOrd());
            if (StrUtil.isNotBlank(businessKeyFromContext)) {
                log.debug("从上下文映射获取完整业务键: businessKey={}, fshMprodOrd={}", 
                        businessKeyFromContext, sapResp.getFshMprodOrd());
                return businessKeyFromContext;
            }

            // 备用方案：基于SAP响应字段推断（由于SAP接口限制，缺少replicationStatus）
            String suitModelCode = StrUtil.nullToDefault(sapResp.getFshMgAt1(), "");
            String quarterCode = StrUtil.nullToDefault(sapResp.getFshMgAt3(), "");

            // 尝试从本地订单中推断完整业务键
            List<ProductionOrder> allOrders = syncContext.getProductionOrderList();
            List<ProductionOrder> candidateOrders = new ArrayList<>();

            // 第一步：收集所有匹配suitModelCode和quarterCode的订单
            for (ProductionOrder order : allOrders) {
                if (suitModelCode.equals(StrUtil.nullToDefault(order.getSuitModelCode(), "")) &&
                    quarterCode.equals(StrUtil.nullToDefault(order.getQuarterCode(), ""))) {
                    candidateOrders.add(order);
                }
            }

            // 第二步：检查匹配结果的唯一性
            if (candidateOrders.isEmpty()) {
                log.warn("备用方案未找到匹配的本地订单: suitModelCode={}, quarterCode={}, fshMprodOrd={}",
                        suitModelCode, quarterCode, sapResp.getFshMprodOrd());
                return null;
            } else if (candidateOrders.size() == 1) {
                // 理想情况：唯一匹配
                ProductionOrder uniqueOrder = candidateOrders.get(0);
                String fullBusinessKey = buildFullBusinessKey(uniqueOrder);
                log.debug("备用方案唯一匹配成功: fullBusinessKey={}, fshMprodOrd={}, 匹配订单ID={}",
                        fullBusinessKey, sapResp.getFshMprodOrd(), uniqueOrder.getId());
                return fullBusinessKey;
            } else {
                // 风险情况：多个匹配订单（存在不同的replicationStatus）
                log.error("备用方案发现数据歧义：找到{}个匹配订单，存在映射冲突风险。suitModelCode={}, quarterCode={}, fshMprodOrd={}",
                        candidateOrders.size(), suitModelCode, quarterCode, sapResp.getFshMprodOrd());

                // 记录所有候选订单的详细信息
                for (ProductionOrder candidate : candidateOrders) {
                    log.warn("候选订单详情: ID={}, 生产订单号={}, 翻单状态={}, 完整业务键={}",
                            candidate.getId(), candidate.getProductionNumber(),
                            candidate.getReplicationStatus(), buildFullBusinessKey(candidate));
                }

                // 在多匹配情况下，拒绝猜测，返回null以触发上层错误处理
                return null;
            }

        } catch (Exception e) {
            log.error("构建SAP响应业务映射键失败，fshMprodOrd: {}", sapResp.getFshMprodOrd(), e);
            return null;
        }
    }
    
    /**
     * 在候选订单中找到最佳匹配的订单
     * 在完善的分批处理策略下，只需要处理更新场景
     * 
     * @param candidateOrders 候选订单列表
     * @param sapResp SAP响应数据
     * @param alreadyProcessed 已处理的更新列表
     * @return 最佳匹配的订单
     */
    private ProductionOrder findBestMatchOrder(List<ProductionOrder> candidateOrders, 
                                               ThirdSapSyncProductionOrderDto sapResp, 
                                               List<ProductionOrder> alreadyProcessed) {
        
        Set<String> processedOrderIds = alreadyProcessed.stream()
                .map(ProductionOrder::getId)
                .collect(Collectors.toSet());

        // 查找已有相同fshMprodOrd的订单（更新场景）
        for (ProductionOrder order : candidateOrders) {
            if (sapResp.getFshMprodOrd().equals(order.getFshMprodOrd())) {
                log.info("找到已有相同fshMprodOrd的订单，更新模式。订单ID: {}, fshMprodOrd: {}", 
                        order.getId(), sapResp.getFshMprodOrd());
                return order;
            }
        }

        // 查找未分配且未在当前更新列表中的订单
        // 在完善的分批处理和上下文映射策略下，这应该是正常的匹配情况
        for (ProductionOrder order : candidateOrders) {
            if (StrUtil.isBlank(order.getFshMprodOrd()) && !processedOrderIds.contains(order.getId())) {
                log.info("找到未分配的订单进行匹配。订单ID: {}, fshMprodOrd: {}",
                        order.getId(), sapResp.getFshMprodOrd());
                return order;
            }
        }
        
        log.warn("无法找到合适的匹配订单。候选数量: {}, 已处理数量: {}, fshMprodOrd: {}", 
                candidateOrders.size(), processedOrderIds.size(), sapResp.getFshMprodOrd());
        return null;
    }
    
    /**
     * 检查 SAP 响应是否成功
     * 
     * @param sapResp SAP响应数据
     * @return 是否成功
     */
    private boolean isSapResponseSuccess(ThirdSapSyncProductionOrderDto sapResp) {
        if (sapResp == null) {
            return false;
        }
        
        // 根据 SAP 接口文档，S002表示成功，S003表示失败
        String msgType = sapResp.getMsgType();
        boolean isSuccess = "S002".equals(msgType);
        
        if (!isSuccess) {
            log.warn("SAP响应状态不成功: msgType={}, msgText={}, fshMprodOrd={}", 
                    msgType, sapResp.getMsgText(), sapResp.getFshMprodOrd());
        }
        
        return isSuccess;
    }
    
    /**
     * 判断同步是否成功
     *
     * @param respList      SAP响应列表
     * @param originalCount 原始订单数量
     * @return 同步是否成功
     */
    private boolean isSyncSuccess(List<ThirdSapSyncProductionOrderDto> respList, int originalCount) {
        if (CollectionUtil.isEmpty(respList)) {
            return false;
        }
        
        // 统计成功的响应数量
        long successCount = respList.stream()
                .filter(this::isSapResponseSuccess)
                .count();
                
        boolean isSuccess = successCount == originalCount;
        
        log.info("同步结果统计: 原始订单数量={}, SAP响应数量={}, 成功数量={}, 同步结果={}", 
                originalCount, respList.size(), successCount, isSuccess ? "成功" : "失败");
        
        return isSuccess;
    }

    /**
     * 添加生产订单国家视图记录（款式级聚合）
     *
     * @param orderViewDto                           订单视图DTO
     * @param productionOrderCountryInfoMap          现有的视图记录映射（共享状态）
     * @param batchProductionOrderCountryInfoSaveList 批量新增列表
     */
    private void addProductionOrderCountryInfo(OrderViewDto orderViewDto,
                                               Map<String, ProductionOrderCountryInfo> productionOrderCountryInfoMap,
                                               List<ProductionOrderCountryInfoAddDto> batchProductionOrderCountryInfoSaveList) {

        // 根据项目规范，ProductionOrderCountryInfo的聚合维度：套装款号 + 国家代码 + 季度代码 + 翻单状态
        String countryInfoKey = orderViewDto.getSuitModelCode() + "-" + orderViewDto.getCountryCode() + "-" +
                orderViewDto.getQuarterDictionaryDetailCode() + "-" + orderViewDto.getReplicationStatus();

        // 获取当前订单的批次信息
        String currentOrderBatch = orderViewDto.getOrderBatch();
        String currentOrderBatchName = orderViewDto.getOrderBatchName();

        // 如果批次信息为空，不进行后续处理
        if (StrUtil.isBlank(currentOrderBatch) || StrUtil.isBlank(currentOrderBatchName)) {
            log.error("批次信息为空，不进行后续处理。orderViewDtoId: {}", orderViewDto.getId());
            return;
        }

        Integer currentOrderBatchSort = OrderBatchEnum.getSortByName(currentOrderBatchName);

        ProductionOrderCountryInfo existInfo = productionOrderCountryInfoMap.get(countryInfoKey);
        if (existInfo == null) {
            // 新记录：直接使用当前订单的批次信息（排除斐乐备料订单）
            String lastOrderBatch = currentOrderBatch;
            String lastOrderBatchName = currentOrderBatchName;

            // 如果是斐乐备料订单，不设置最后订单批次
            if (OrderBatchEnum.FILA_PREPARE_MATERIAL_ORDER.getName().equals(currentOrderBatchName)) {
                lastOrderBatch = null;
                lastOrderBatchName = null;
            }

            ProductionOrderCountryInfoAddDto countryInfoAddDto = ProductionOrderCountryInfoAddDto.builder()
                    .modelId(orderViewDto.getStyleId())
                    .modelCode(orderViewDto.getModelCode())
                    .suitModelCode(orderViewDto.getSuitModelCode())
                    .suit(orderViewDto.getSuit())
                    .countryCode(orderViewDto.getCountryCode())
                    .countryName(orderViewDto.getCountryName())
                    .replicationStatus(orderViewDto.getReplicationStatus())
                    .quarterCode(orderViewDto.getQuarterDictionaryDetailCode())
                    .quarterName(orderViewDto.getQuarterDictionaryDetailName())
                    .syncStatus(false) // 初始同步状态为未同步
                    .lastOrderBatch(lastOrderBatch)
                    .lastOrderBatchName(lastOrderBatchName)
                    .build();

            batchProductionOrderCountryInfoSaveList.add(countryInfoAddDto);

            // 在内存中标记为已处理，防止重复创建
            ProductionOrderCountryInfo tempCountryInfo = ProductionOrderCountryInfo.builder()
                    .modelId(orderViewDto.getStyleId())
                    .modelCode(orderViewDto.getModelCode())
                    .suitModelCode(orderViewDto.getSuitModelCode())
                    .suit(orderViewDto.getSuit())
                    .countryCode(orderViewDto.getCountryCode())
                    .countryName(orderViewDto.getCountryName())
                    .replicationStatus(orderViewDto.getReplicationStatus())
                    .quarterCode(orderViewDto.getQuarterDictionaryDetailCode())
                    .quarterName(orderViewDto.getQuarterDictionaryDetailName())
                    .syncStatus(false)
                    .lastOrderBatch(lastOrderBatch)
                    .lastOrderBatchName(lastOrderBatchName)
                    .build();
            productionOrderCountryInfoMap.put(countryInfoKey, tempCountryInfo);
        } else {
            // 已存在记录：需要比较订单批次排序，选择排序值最大的作为最后订单批次
            Integer existOrderBatchSort = OrderBatchEnum.getSortByName(existInfo.getLastOrderBatchName());

            // 更新条件：
            // 1. 当前订单不是斐乐备料订单
            // 2. 当前订单的批次排序值大于现有记录的排序值，或者现有记录的最后订单批次为空
            if (!OrderBatchEnum.FILA_PREPARE_MATERIAL_ORDER.getName().equals(currentOrderBatchName) &&
                    (currentOrderBatchSort > existOrderBatchSort || existInfo.getLastOrderBatchName() == null)) {
                
                ProductionOrderCountryInfoAddDto updateCountryInfo = ProductionOrderCountryInfoMapper.INSTANCE.entity2AddDto(existInfo);
                updateCountryInfo.setLastOrderBatch(currentOrderBatch);
                updateCountryInfo.setLastOrderBatchName(currentOrderBatchName);

                batchProductionOrderCountryInfoSaveList.add(updateCountryInfo);
            }
        }
    }

    /**
     * 创建ProductionOrderCountryInfo与ProductionOrderCountry的关联关系
     *
     * @param savedProductionOrderCountryInfoList        已保存的视图记录列表
     */
    private void createProductionOrderCountryInfoLinks(List<ProductionOrderCountryInfo> savedProductionOrderCountryInfoList, List<ProductionOrderCountry> savedProductionOrderCountryList) {
        if (CollUtil.isEmpty(savedProductionOrderCountryInfoList) || CollUtil.isEmpty(savedProductionOrderCountryList)) {
            return;
        }

        // 根据聚合维度建立映射关系
        Map<String, String> infoKeyToIdMap = savedProductionOrderCountryInfoList.stream()
                .collect(Collectors.toMap(
                        view -> view.getSuitModelCode() + "-" + view.getCountryCode() + "-" +
                                view.getQuarterCode() + "-" + view.getReplicationStatus(),
                        ProductionOrderCountryInfo::getId,
                        (old, newValue) -> newValue));

        // 参考addOrderProductionLink的去重策略，添加去重逻辑
        Set<String> processedLinkKeys = new HashSet<>();

        List<ProductionOrderCountryInfoLinkAddDto> batchProductionOrderCountryInfoLinkAddList = new ArrayList<>();
        for (ProductionOrderCountry country : savedProductionOrderCountryList) {
            // ProductionOrderCountry的聚合维度包含货号，需要映射到ProductionOrderCountryInfo的聚合维度（不包含货号）
            String infoKey = country.getSuitModelCode() + "-" + country.getCountryCode() + "-" +
                    country.getQuarterCode() + "-" + country.getReplicationStatus();

            String infoId = infoKeyToIdMap.get(infoKey);
            if (StrUtil.isNotBlank(infoId)) {
                // 构建唯一性检查键，防止重复关联
                String linkKey = infoId + "-" + country.getId();

                // 参考addOrderProductionLink的去重策略
                if (!processedLinkKeys.contains(linkKey)) {
                    ProductionOrderCountryInfoLinkAddDto linkAddDto = ProductionOrderCountryInfoLinkAddDto.builder()
                            .productionOrderCountryInfoId(infoId)
                            .productionOrderCountryId(country.getId())
                            .build();

                    batchProductionOrderCountryInfoLinkAddList.add(linkAddDto);

                    // 标记已处理，防止重复
                    processedLinkKeys.add(linkKey);
                }
            }
        }

        // 批量保存ProductionOrderCountryInfoLink关联关系
        if (CollUtil.isNotEmpty(batchProductionOrderCountryInfoLinkAddList)) {
            productionOrderCountryInfoLinkBiz.batchAdd(batchProductionOrderCountryInfoLinkAddList);
        }
    }


    @Override
    public void refreshQuantitiesByNumbers(List<String> productionNumbers) {
        if (CollUtil.isEmpty(productionNumbers)) {
            return;
        }
        this.refreshOrderQuantity(productionNumbers);
    }

    @Override
    public void genMakingOrder(ProductionOrderQueryVo queryVo) {
        if (queryVo == null || CollUtil.isEmpty(queryVo.getIdList())) {
            throw new ServiceException("请选择需要生成制单的生产订单");
        }

        // 校验此款号工序编排对应此订单的货号的工序版本是否已审核，否则toast提示：工序版本未确定，请确定后再次操作；
        List<ProductionOrder> productionOrderList = biz.queryList(ProductionOrderQueryDto.builder().idList(queryVo.getIdList()).build());
        if (CollUtil.isEmpty(productionOrderList)) {
            throw new ServiceException("未查询到生产订单");
        }

        List<String> modelIdList = productionOrderList.stream().map(ProductionOrder::getModelId).distinct().toList();
        List<ModelAnalysis> modelAnalysisList = modelAnalysisBiz.queryList(ModelAnalysisQueryDto.builder()
                .modelIdList(modelIdList)
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode())
                .build());
        if (CollUtil.isEmpty(modelAnalysisList)) {
            throw new ServiceException("未查询到对应款号工序编排记录");
        }

        if (modelAnalysisList.size() != modelIdList.size()) {
            throw new ServiceException("部分款号对应工序编排记录为生成");
        }

        // 已经审核通过的工序编排数量
        long count = modelAnalysisList.stream().filter(modelAnalysis -> AnalysisStatus.APPROVED.getCode().equals(modelAnalysis.getStatus())).count();
        if (count == 0) {
            throw new ServiceException("请先审核通过所有对应款号工序编排");
        }
        if (count != modelAnalysisList.size()) {
            throw new ServiceException("部分款号对应工序分析记录未审核通过");
        }

        // 校验通过，则按照生产订单-国家-工序版本在生产制单中生成一条数据，制单号自动生成
        makingOrderService.genMakingOrder(productionOrderList, modelAnalysisList);
    }
}
