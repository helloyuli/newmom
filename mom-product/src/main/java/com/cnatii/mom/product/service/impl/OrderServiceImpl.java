package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.*;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.*;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.OrderModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdAiscClient;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.client.ThirdZZMesClient;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderDto;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderSizeDto;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscQueryOrderParam;
import com.cnatii.mom.common.third.dto.escm.*;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncOrderDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncOrderParam;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDetailDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderSizeDetailDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.dao.ModelSyncLogDao;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.OrderColorPriceMapper;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.mapper.OrderMapper;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.input.OrderAuditBatchVo;
import com.cnatii.mom.product.vo.input.OrderGetEscmIdPostVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 销售订单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@Service
public class OrderServiceImpl implements OrderService {
    @Resource
    private OrderBiz biz;
    @Resource
    private ModelSyncLogDao modelSyncLogDao;
    @Resource
    private OrderColorPriceBiz priceBiz;
    @Resource
    private OrderDetailsBiz detailsBiz;
    @Resource
    private DataDictionaryDetailClient detailClient;
    @Resource
    private DataReceiveWarehouseClient warehouseClient;
    @Resource
    private DataCustomerClient customerClient;
    @Resource
    private ModelService modelService;

    @Resource
    private ModelBomService modelBomService;
    @Resource
    private DataUnitClient unitClient;
    @Resource
    private CommonLogic commonLogic;
    @Resource
    private DataBrandClient dataBrandClient;
    @Resource
    private DataSizeClient dataSizeClient;
    @Resource
    private ThirdEScmClient thirdEScmClient;
    @Resource
    private ThirdAiscClient thirdAiscClient;
    @Resource
    private ThirdZZMesClient thirdZZMesClient;
    @Resource
    private DataCountryClient dataCountryClient;
    @Resource
    private ModelSizeBiz modelSizeBiz;
    @Resource
    private InstructFormBiz instructFormBiz;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private WaitOrderPoolService waitOrderPoolService;

    @Resource
    private ProcurementOrderService procurementOrderService;

    @Resource
    private ProcurementOrderBiz procurementOrderBiz;

    @Resource
    private ThirdSapClient thirdSapClient;

    @Resource
    private PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private ProductionOrderBiz productionOrderBiz;
    @Resource
    private ProductionOrderHisBiz productionOrderHisBiz;
    @Resource
    private ProductionOrderDetailBiz productionOrderDetailBiz;

    @Resource
    private ModelAnalysisBiz modelAnalysisBiz;
    @Resource
    private ModelAnalysisService modelAnalysisService;
    @Resource
    private InstructSettingOrderBiz instructSettingOrderBiz;
    @Resource
    private OrderAuditHisBiz orderAuditHisBiz;
    @Resource
    private OrderAddQuantityBiz orderAddQuantityBiz;
    @Resource
    private OrderProductionLinkBiz orderProductionLinkBiz;
    @Resource
    private ProductionOrderCountryBiz productionOrderCountryBiz;
    @Resource
    private ProductionOrderCountrySizeBiz productionOrderCountrySizeBiz;
    @Resource
    private ProductionOrderCountryInfoBiz productionOrderCountryInfoBiz;
    @Resource
    private ProductionOrderCountryInfoLinkBiz productionOrderCountryInfoLinkBiz;

    /**
     * 默认客户id
     */
    private final String defaultCustomerId = "1721441684103483394";

    private final String defaultCustomerName = "安踏（中国）有限公司";

    /**
     * 默认国家/地区id
     */
    private final String defaultCountryId = "1718106796305944578";

    private final String defaultCountryCode = "CN";

    private final String defaultCountryName = "中国";

    @Resource
    private ProductionOrderService productionOrderService;

    @Resource
    private SalesOrderHisService salesOrderHisService;

    @Resource
    private OrderAuditHisService orderAuditHisService;


    /**
     * 插入订单    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String insertOrder(OrderAddDto addDto) {
        String orderBatchName = OrderBatchEnum.getNameByCode(addDto.getOrderBatch());
        if (StringUtils.isBlank(orderBatchName)) {
            throw new ServiceException("请选择正确的订单批次");
        }

        //获取款式的季度
        ModelViewDto modelViewDto = modelService.queryById(addDto.getStyleId());
        if (modelViewDto == null) {
            throw new ServiceException("款式关联存在问题");
        }
        //提前先--> 同步款式套装标识数据
        modelBomService.splitSuitModelArticle(addDto.getStyleId());

        //获取销售订单号
        addDto.setOrderNumber(commonLogic.getOrderNumber(modelViewDto.getQuarterDictionaryDetailCode()));
        addDto.setDevelopmentStyleNo(modelViewDto.getModelCode());

        initAddDto(addDto);

        String orderId = biz.add(addDto);
        if (StrUtil.isBlank(orderId)) {
            return "";
        }
        //写入明细表和金额表
        saveTrendTable(addDto.getTrendsTable(), addDto.getStyleId(), orderId);
        //写入采购订单表
        ProcurementOrder procurementOrder = procurementOrderService.addProcurementOrder(orderId);
        //回写销售订单待采购订单主键
        biz.update(new LambdaUpdateWrapper<Order>().set(Order::getProcurementOrderId, procurementOrder.getId())
                .eq(Order::getId, orderId));

        //写入加数逻辑
        //查询当前订单信息及颜色尺码表信息
//        if (TenantEnum.TONGAN.getCode().equals(LoginHelper.getTenantId())) {
//        Order order = biz.queryById(orderId);
//        List<OrderColorPrice> orderColorPrices = priceBiz.queryList(OrderColorPriceQueryDto.builder().eqOrderId(orderId).build());
//        orderAddQuantityService.addOrderAddQuantity(CollUtil.toList(order), orderColorPrices);
//        }
        createHis(orderId);

        //todo 写入待排订单池表
        boolean syncBoolean = waitOrderPoolService.syncWaitOrderPoolByOrderIdList(Collections.singletonList(orderId));

        // 生成工序分析
        if (TenantEnum.CHANGTING.getCode().equals(LoginHelper.getTenantId())) {
            Order order = biz.getById(orderId);
            addAnalyList(Arrays.asList(order));
        }

        return addDto.getOrderNumber();
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean updateOrder(OrderModifyDto modifyDto) {
        Order order = biz.queryById(modifyDto.getId());
        OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);
        checkCanBeModify(Arrays.asList(orderViewDto), Boolean.TRUE);
        //初始化编辑对象
        this.initModifyDto(order, modifyDto);
        biz.update(modifyDto);
        removeOrderDetail(modifyDto.getId());
        saveTrendTable(modifyDto.getTrendsTable(), modifyDto.getStyleId(), modifyDto.getId());

        createHis(modifyDto.getId());

        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateOrderById(OrderModifyDto modifyDto) {
        Order order = biz.queryById(modifyDto.getId());
        if (order == null) {
            throw new ServiceException("销售订单不存在");
        }

        BeanUtil.copyProperties(modifyDto, order);

        // 创建历史
        createHis(modifyDto.getId());

        return biz.updateById(order);
    }

    /**
     * 删除销售订单    实现方法
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteOrder(String id) {
        Order order = biz.queryById(id);

        // 验证是否已同步SAP
        this.verifyHasSyncSap(id);

        // 允许删除的条件 1.没有生成待采销售订单 2.生成待采销售订单 但状态为"作废" 3.生成待采销售订单未同步bom
        if (StrUtil.isNotBlank(order.getProcurementOrderId())) {
            ProcurementOrder procurementOrder = procurementOrderBiz.queryById(order.getProcurementOrderId());
            if (procurementOrder != null) {
                List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().procurementOrderId(procurementOrder.getId()).build());
                if (ApprovalStatusEnum.DELETE.getCode().equals(procurementOrder.getApprovalStatus())
                        || CollUtil.isEmpty(purchaseOrderDetailList)) {
                    // 删除订单关联记录
                    this.removeProductOrder(id);
                    //删除待排订单池数据
                    waitOrderPoolService.delete(id);
                    biz.delete(id);
                } else {
                    throw new ServiceException("该订单已生成待采销售订单且同步bom,无法删除,请作废后再删除");
                }
                // 待采销售订单对应所有的销售订单
                List<Order> orders = biz.queryList(OrderQueryDto.builder().procurementOrderId(order.getProcurementOrderId()).delFlag(Boolean.FALSE).build());
                if (CollUtil.isEmpty(orders)) {
                    // 待采销售订单没有任何销售订单，待采销售订单状态改为已取消
                    if (StrUtil.isNotBlank(order.getProcurementOrderId())) {
                        procurementOrderBiz.update(new LambdaUpdateWrapper<ProcurementOrder>()
                                .set(ProcurementOrder::getApprovalStatus, ApprovalStatusEnum.CANCEL.getCode())
                                .eq(ProcurementOrder::getId, order.getProcurementOrderId()));
                    }
                }
            }
        } else {
            // 删除订单关联记录
            this.removeProductOrder(id);
            //删除待排订单池数据
            waitOrderPoolService.delete(id);
            biz.delete(id);
        }
        return Boolean.TRUE;
    }


    private void removeProductOrder(String salesOrderId) {
        // 1. 查找当前要删除的销售订单，看它关联了哪些生产订单
        List<OrderProductionLink> links = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder().orderId(salesOrderId).build());

        if (CollUtil.isNotEmpty(links)) {
            // 2. 区分处理：判断哪些生产订单会变成“孤儿”，哪些不会
            List<String> orphanedIds = findOrphanedProductionOrderIds(links, salesOrderId);
            List<String> nonOrphanedIds = links.stream()
                    .map(OrderProductionLink::getProductionOrderId)
                    .filter(id -> !orphanedIds.contains(id))
                    .distinct()
                    .collect(Collectors.toList());

            // 3. 统一操作：先删除销售订单与生产订单的直接关联
            orderProductionLinkBiz.remove(new QueryWrapper<OrderProductionLink>().lambda().eq(OrderProductionLink::getOrderId, salesOrderId));

            // 4. 分支处理 A：处理“孤儿”生产订单
            handleOrphanedProductionOrders(orphanedIds);

            // 5. 分支处理 B：处理“非孤儿”生产订单
            handleNonOrphanedProductionOrders(salesOrderId, nonOrphanedIds);
        }

        // 6. 最后，删除只与销售订单本身相关的其他数据
        priceBiz.remove(new QueryWrapper<OrderColorPrice>().lambda().eq(OrderColorPrice::getOrderId, salesOrderId));
        detailsBiz.remove(new QueryWrapper<OrderDetails>().lambda().eq(OrderDetails::getOrderId, salesOrderId));
        orderAuditHisBiz.remove(new QueryWrapper<OrderAuditHis>().lambda().eq(OrderAuditHis::getOrderId, salesOrderId));
    }

    private void removeProductOrderForAuditBack(String salesOrderId) {
        // 第0步：检查SAP同步状态
        if (this.hasSapSync(salesOrderId)) {
            // 如果已同步过SAP，允许反审但不进行数据删除
            return;
        }

        // 1. 查找当前要删除的销售订单，看它关联了哪些生产订单
        List<OrderProductionLink> links = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder().orderId(salesOrderId).build());

        if (CollUtil.isNotEmpty(links)) {
            // 2. 区分处理：判断哪些生产订单会变成“孤儿”，哪些不会
            List<String> orphanedIds = findOrphanedProductionOrderIds(links, salesOrderId);
            List<String> nonOrphanedIds = links.stream()
                    .map(OrderProductionLink::getProductionOrderId)
                    .filter(id -> !orphanedIds.contains(id))
                    .distinct()
                    .collect(Collectors.toList());

            // 3. 统一操作：先删除销售订单与生产订单的直接关联
            orderProductionLinkBiz.remove(new QueryWrapper<OrderProductionLink>().lambda().eq(OrderProductionLink::getOrderId, salesOrderId));

            // 4. 分支处理 A：处理“孤儿”生产订单
            handleOrphanedProductionOrders(orphanedIds);

            // 5. 分支处理 B：处理“非孤儿”生产订单
            handleNonOrphanedProductionOrders(salesOrderId, nonOrphanedIds);
        }
    }

    /**
     * 处理孤儿生产订单的级联删除
     *
     * @param orphanedIds 孤儿生产订单ID列表
     */
    private void handleOrphanedProductionOrders(List<String> orphanedIds) {
        if (CollUtil.isEmpty(orphanedIds)) {
            return;
        }
        // 对于孤儿订单，触发完整的级联删除。
        // 这个方法会负责删除 production_order, country, size, link 等所有相关数据。
        removeProductionOrder(orphanedIds);
    }

    /**
     * 处理非孤儿生产订单的删除后逻辑
     *
     * @param salesOrderId   被删除的销售订单ID
     * @param nonOrphanedIds 非孤儿生产订单ID列表
     */
    private void handleNonOrphanedProductionOrders(String salesOrderId, List<String> nonOrphanedIds) {
        if (CollUtil.isEmpty(nonOrphanedIds)) {
            return;
        }

        // a. 直接删除由该销售订单贡献的 size 表明细记录。
        productionOrderCountrySizeBiz.remove(new QueryWrapper<ProductionOrderCountrySize>().lambda().eq(ProductionOrderCountrySize::getOrderId, salesOrderId));

        // b. 新增逻辑：找出因上述删除而变为空壳的 ProductionOrderCountry 记录，并级联删除
        List<ProductionOrderCountry> possiblyOrphanedCountries = productionOrderCountryBiz.queryList(
                ProductionOrderCountryQueryDto.builder().productionOrderIdList(nonOrphanedIds).build()
        );
        if (CollUtil.isNotEmpty(possiblyOrphanedCountries)) {
            List<String> possiblyOrphanedCountryIds = possiblyOrphanedCountries.stream().map(ProductionOrderCountry::getId).toList();
            List<ProductionOrderCountrySize> remainingSizes = productionOrderCountrySizeBiz.queryList(
                    ProductionOrderCountrySizeQueryDto.builder().productionOrderCountryIdList(possiblyOrphanedCountryIds).build()
            );
            Set<String> countryIdsWithRemainingSizes = remainingSizes.stream()
                    .map(ProductionOrderCountrySize::getProductionOrderCountryId)
                    .collect(Collectors.toSet());

            List<String> orphanedCountryIds = possiblyOrphanedCountryIds.stream()
                    .filter(id -> !countryIdsWithRemainingSizes.contains(id))
                    .toList();

            if (CollUtil.isNotEmpty(orphanedCountryIds)) {
                this.removeProductionOrderCountry(orphanedCountryIds);
            }
        }

        // c. 触发刷新，让上层的 country, detail, production_order 表根据剩余的 size 记录重新计算它们的汇总数量。
        List<ProductionOrder> affectedOrders = productionOrderBiz.queryList(ProductionOrderQueryDto.builder().idList(nonOrphanedIds).build());
        if (CollUtil.isNotEmpty(affectedOrders)) {
            List<String> affectedNumbers = affectedOrders.stream()
                    .map(ProductionOrder::getProductionNumber)
                    .filter(StrUtil::isNotBlank)
                    .flatMap(numberStr -> Arrays.stream(numberStr.split(",")))
                    .distinct()
                    .collect(Collectors.toList());
            productionOrderService.refreshQuantitiesByNumbers(affectedNumbers);
        }

        // d. 刷新受影响的 ProductionOrderCountryInfo 的最新批次信息
        List<ProductionOrderCountry> affectedCountries = productionOrderCountryBiz.queryList(
                ProductionOrderCountryQueryDto.builder().productionOrderIdList(nonOrphanedIds).build()
        );
        if (CollUtil.isNotEmpty(affectedCountries)) {
            List<String> affectedCountryIds = affectedCountries.stream().map(ProductionOrderCountry::getId).toList();
            List<ProductionOrderCountryInfoLink> affectedLinks = productionOrderCountryInfoLinkBiz.queryList(
                    ProductionOrderCountryInfoLinkQueryDto.builder().productionOrderCountryIdList(affectedCountryIds).build()
            );
            if (CollUtil.isNotEmpty(affectedLinks)) {
                List<String> infoIdsToRefresh = affectedLinks.stream()
                        .map(ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId)
                        .distinct()
                        .toList();
                // 在这种非孤儿场景下，没有Country记录被删除，因此deletingCountryIdSet为空
                refreshNonOrphanCountryInfoBatch(infoIdsToRefresh, Collections.emptySet());
            }
        }
    }


    private void removeProductionOrderCountry(List<String> productionOrderCountryIdList) {
        if (CollectionUtil.isEmpty(productionOrderCountryIdList)) {
            return;
        }

        // 第1步：找出与待删除Country关联的Link，并获取它们关联的InfoID
        List<ProductionOrderCountryInfoLink> linksToBeDeleted = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder()
                        .productionOrderCountryIdList(productionOrderCountryIdList)
                        .build());

        if (CollUtil.isNotEmpty(linksToBeDeleted)) {
            // 第2步：用【完整数据】进行判断，区分出孤儿和非孤儿
            List<String> orphanedInfoIds = findOrphanedProductionOrderCountryInfoIds(
                    linksToBeDeleted,
                    productionOrderCountryIdList);

            List<String> allPotentiallyAffectedInfoIds = linksToBeDeleted.stream()
                    .map(ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId)
                    .distinct()
                    .toList();

            List<String> nonOrphanedInfoIds = allPotentiallyAffectedInfoIds.stream()
                    .filter(id -> !orphanedInfoIds.contains(id))
                    .collect(Collectors.toList());

            // 第3步分支A：处理非孤儿记录，更新其最新批次信息
            if (CollUtil.isNotEmpty(nonOrphanedInfoIds)) {
                refreshNonOrphanCountryInfoBatch(nonOrphanedInfoIds, new HashSet<>(productionOrderCountryIdList));
            }

            // 第3步分支B：删除真正的孤儿Info记录
            if (CollectionUtil.isNotEmpty(orphanedInfoIds)) {
                productionOrderCountryInfoBiz.removeBatchByIds(orphanedInfoIds);
            }
        }

        // 第4步：清理其他关联数据
        // 删除关联链接
        productionOrderCountryInfoLinkBiz.remove(new QueryWrapper<ProductionOrderCountryInfoLink>().lambda()
                .in(ProductionOrderCountryInfoLink::getProductionOrderCountryId, productionOrderCountryIdList));

        // 删除尺寸数据
        productionOrderCountrySizeBiz.remove(new QueryWrapper<ProductionOrderCountrySize>().lambda()
                .in(ProductionOrderCountrySize::getProductionOrderCountryId, productionOrderCountryIdList));

        // 删除生产订单国家
        productionOrderCountryBiz.removeBatchByIds(productionOrderCountryIdList);
    }

    /**
     * 刷新非孤儿的国家信息记录的最新批次
     *
     * @param nonOrphanedInfoIds   非孤儿的国家信息ID列表
     * @param deletingCountryIdSet 正在被删除的国家ID集合
     */
    private void refreshNonOrphanCountryInfoBatch(List<String> nonOrphanedInfoIds, Set<String> deletingCountryIdSet) {
        // 1. 获取所有非孤儿Info的【全部】关联Link
        List<ProductionOrderCountryInfoLink> allLinksForNonOrphans = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder().productionOrderCountryInfoIdList(nonOrphanedInfoIds).build()
        );

        // 2. 过滤掉即将被删除的关联，得到真实剩余的Link
        List<ProductionOrderCountryInfoLink> trulyRemainingLinks = allLinksForNonOrphans.stream()
                .filter(link -> !deletingCountryIdSet.contains(link.getProductionOrderCountryId()))
                .toList();
        if (CollUtil.isEmpty(trulyRemainingLinks)) {
            return; // Should not happen for non-orphans
        }

        // 3. 获取剩余的 Country IDs
        List<String> remainingCountryIds = trulyRemainingLinks.stream()
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryId).distinct().toList();

        // 4. 根据剩余的CountryIDs，找到所有关联的CountrySize记录
        List<ProductionOrderCountrySize> remainingSizes = productionOrderCountrySizeBiz.queryList(
                ProductionOrderCountrySizeQueryDto.builder().productionOrderCountryIdList(remainingCountryIds).build()
        );
        if (CollUtil.isEmpty(remainingSizes)) {
            return; // No sizes left to determine the batch from.
        }

        // 5. 构建用于高效查找的映射关系
        // InfoID -> List<CountryID>
        Map<String, List<String>> infoIdToCountryIdsMap = trulyRemainingLinks.stream()
                .collect(Collectors.groupingBy(
                        ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId,
                        Collectors.mapping(ProductionOrderCountryInfoLink::getProductionOrderCountryId, Collectors.toList())
                ));
        // CountryID -> List<BatchCode>
        Map<String, List<String>> countryIdToBatchesMap = remainingSizes.stream()
                .filter(size -> StrUtil.isNotBlank(size.getOrderBatch()))
                .collect(Collectors.groupingBy(
                        ProductionOrderCountrySize::getProductionOrderCountryId,
                        Collectors.mapping(ProductionOrderCountrySize::getOrderBatch, Collectors.toList())
                ));
        // BatchCode -> Enum
        Map<String, OrderBatchEnum> codeToEnumMap = Arrays.stream(OrderBatchEnum.values())
                .filter(f -> !f.getCode().equals(OrderBatchEnum.FILA_PREPARE_MATERIAL_ORDER.getCode()))
                .collect(Collectors.toMap(OrderBatchEnum::getCode, Function.identity()));

        // 6. 遍历每个非孤儿Info，计算并准备更新
        List<ProductionOrderCountryInfo> infosToUpdate = new ArrayList<>();
        for (String infoId : nonOrphanedInfoIds) {
            // a. 找到当前Info关联的所有批次代码
            Set<String> batchCodesForInfo = infoIdToCountryIdsMap.getOrDefault(infoId, Collections.emptyList()).stream()
                    .flatMap(countryId -> countryIdToBatchesMap.getOrDefault(countryId, Collections.emptyList()).stream())
                    .collect(Collectors.toSet());

            if (CollUtil.isEmpty(batchCodesForInfo)) {
                continue;
            }

            // b. 根据Enum的sort字段，找到最新的批次
            Optional<OrderBatchEnum> latestEnumOptional = batchCodesForInfo.stream()
                    .map(codeToEnumMap::get)
                    .filter(Objects::nonNull)
                    .max(java.util.Comparator.comparing(OrderBatchEnum::getSort));

            // c. 如果找到，则准备更新实体
            if (latestEnumOptional.isPresent()) {
                OrderBatchEnum latestBatchEnum = latestEnumOptional.get();
                ProductionOrderCountryInfo infoToUpdate = new ProductionOrderCountryInfo();
                infoToUpdate.setId(infoId);
                infoToUpdate.setLastOrderBatch(latestBatchEnum.getCode());
                infoToUpdate.setLastOrderBatchName(latestBatchEnum.getName());
                infosToUpdate.add(infoToUpdate);
            }
        }

        // 7. 批量更新数据库
        if (CollUtil.isNotEmpty(infosToUpdate)) {
            productionOrderCountryInfoBiz.updateBatchById(infosToUpdate);
        }
    }

    /**
     * 找出在删除指定的生产订单国家后变成孤儿的国家信息记录ID
     * <p>
     * 孤儿记录：那些只与要删除的生产订单国家关联，没有其他关联的国家信息记录
     *
     * @param linksToBeDeleted             所有相关链接
     * @param productionOrderCountryIdList 要删除的生产订单国家ID列表
     * @return 需要删除的孤儿国家信息ID列表
     */
    private List<String> findOrphanedProductionOrderCountryInfoIds(
            List<ProductionOrderCountryInfoLink> linksToBeDeleted,
            List<String> productionOrderCountryIdList) {

        // 获取所有可能成为孤儿的InfoID
        List<String> potentiallyOrphanedInfoIds = linksToBeDeleted.stream()
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId)
                .distinct()
                .toList();

        // 第2步：查询这些InfoID的【全部】关联链接
        List<ProductionOrderCountryInfoLink> productionOrderCountryInfoLinkList = productionOrderCountryInfoLinkBiz.queryList(
                ProductionOrderCountryInfoLinkQueryDto.builder()
                        .productionOrderCountryInfoIdList(potentiallyOrphanedInfoIds)
                        .build());

        Set<String> productionOrderCountryIdSet = new HashSet<>(productionOrderCountryIdList);

        // 找出所有关联的国家信息ID
        Set<String> allRelatedInfoIds = productionOrderCountryInfoLinkList.stream()
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId)
                .collect(Collectors.toSet());

        // 找出除了要删除的国家外，还有其他关联的国家信息ID
        Set<String> hasOtherAssociations = productionOrderCountryInfoLinkList.stream()
                .filter(link -> !productionOrderCountryIdSet.contains(link.getProductionOrderCountryId()))
                .map(ProductionOrderCountryInfoLink::getProductionOrderCountryInfoId)
                .collect(Collectors.toSet());

        // 孤儿记录：所有关联的记录中，那些没有其他关联的记录
        return allRelatedInfoIds.stream()
                .filter(infoId -> !hasOtherAssociations.contains(infoId))
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * 找出在删除指定的销售订单后变成孤儿的生产订单ID
     * <p>
     * 孤儿记录：那些只与要删除的销售订单关联，没有其他关联的生产订单记录
     *
     * @param currentOrderLinks 当前销售订单与生产订单的关联链接
     * @param productOrderId    要删除的销售订单ID
     * @return 需要删除的孤儿生产订单ID列表
     */
    private List<String> findOrphanedProductionOrderIds(
            List<OrderProductionLink> currentOrderLinks,
            String productOrderId) {

        // 获取当前销售订单关联的所有生产订单ID
        List<String> currentProductionOrderIds = currentOrderLinks.stream()
                .map(OrderProductionLink::getProductionOrderId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(currentProductionOrderIds)) {
            return List.of();
        }

        // 查询这些生产订单的所有关联记录（完整数据）
        List<OrderProductionLink> allRelatedLinks = orderProductionLinkBiz.queryList(
                OrderProductionLinkQueryDto.builder()
                        .productionOrderIdList(currentProductionOrderIds)
                        .build());

        // 找出除了要删除的销售订单外，还有其他关联的生产订单ID
        Set<String> hasOtherAssociations = allRelatedLinks.stream()
                .filter(link -> !productOrderId.equals(link.getOrderId()))
                .map(OrderProductionLink::getProductionOrderId)
                .collect(Collectors.toSet());

        // 孤儿记录：所有相关记录中，那些没有其他关联的记录
        return currentProductionOrderIds.stream()
                .filter(productionOrderId -> !hasOtherAssociations.contains(productionOrderId))
                .distinct()
                .collect(Collectors.toList());
    }

    private void removeProductionOrder(List<String> productionOrderIdList) {
        if (CollUtil.isEmpty(productionOrderIdList)) {
            return;
        }

        List<ProductionOrderCountry> productionOrderCountryList = productionOrderCountryBiz.queryList(
                ProductionOrderCountryQueryDto.builder()
                        .productionOrderIdList(productionOrderIdList)
                        .build()
        );
        if (CollUtil.isNotEmpty(productionOrderCountryList)) {
            List<String> productionOrderCountryIdList = productionOrderCountryList.stream()
                    .map(ProductionOrderCountry::getId)
                    .filter(Objects::nonNull)
                    .distinct()
                    .toList();
            this.removeProductionOrderCountry(productionOrderCountryIdList);
        }

        // 删除生产订单
        productionOrderBiz.removeBatchByIds(productionOrderIdList);

        // 删除生产订单历史
        productionOrderHisBiz.remove(new QueryWrapper<ProductionOrderHis>().lambda().in(ProductionOrderHis::getProductionOrdderId, productionOrderIdList));

        // 删除生产订单详情
        productionOrderDetailBiz.remove(new QueryWrapper<ProductionOrderDetail>().lambda().in(ProductionOrderDetail::getProductionOrderId, productionOrderIdList));

        // 删除加数
        orderAddQuantityBiz.remove(new QueryWrapper<OrderAddQuantity>().lambda().in(OrderAddQuantity::getProductionOrderId, productionOrderIdList));
    }

    /**
     * 验证是否已同步SAP
     *
     * @param orderId
     */
    private void verifyHasSyncSap(String orderId) {
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder().orderId(orderId).build());
        if (CollUtil.isEmpty(orderProductionLinks)) {
            return;
        }

        List<String> productionOrderIdList = orderProductionLinks.stream().map(OrderProductionLink::getProductionOrderId).filter(Objects::nonNull).distinct().toList();
        List<ProductionOrderCountry> productionOrderCountries = productionOrderCountryBiz.queryList(ProductionOrderCountryQueryDto.builder().productionOrderIdList(productionOrderIdList).build());
        if (CollUtil.isEmpty(productionOrderCountries)) {
            return;
        }

        for (ProductionOrderCountry country : productionOrderCountries) {
            if (Boolean.TRUE.equals(country.getSyncStatus())) {
                throw new ServiceException("该订单已生成生产订单且同步SAP,禁止删除");
            }
        }
    }

    /**
     * 检查是否已同步SAP
     * 检查销售订单或关联的生产订单/生产订单国家是否已同步SAP
     *
     * @param salesOrderId 销售订单ID
     * @return true-已同步SAP，false-未同步SAP
     */
    private boolean hasSapSync(String salesOrderId) {
        // 1. 检查销售订单是否已同步SAP
        Order order = biz.queryById(salesOrderId);
        if (order != null && CharSequenceUtil.isNotBlank(order.getSapNo())) {
            return true;
        }

        // 2. 检查关联的生产订单是否已同步SAP
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(
                OrderProductionLinkQueryDto.builder().orderId(salesOrderId).build());
        if (CollUtil.isEmpty(orderProductionLinks)) {
            return false;
        }

        List<String> productionOrderIdList = orderProductionLinks.stream()
                .map(OrderProductionLink::getProductionOrderId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        if (CollUtil.isEmpty(productionOrderIdList)) {
            return false;
        }

        // 3. 【新增】检查生产订单是否已同步SAP（检查fshMprodOrd字段）
        List<ProductionOrder> productionOrders = productionOrderBiz.queryList(
                ProductionOrderQueryDto.builder().idList(productionOrderIdList).build());
        if (CollUtil.isNotEmpty(productionOrders)) {
            boolean hasProdOrderSync = productionOrders.stream()
                    .anyMatch(prodOrder -> StrUtil.isNotBlank(prodOrder.getFshMprodOrd()));
            if (hasProdOrderSync) {
                return true;
            }
        }

        // 4. 检查生产订单国家是否已同步SAP（原有逻辑）
        List<ProductionOrderCountry> productionOrderCountries = productionOrderCountryBiz.queryList(
                ProductionOrderCountryQueryDto.builder().productionOrderIdList(productionOrderIdList).build());

        if (CollUtil.isNotEmpty(productionOrderCountries)) {
            for (ProductionOrderCountry country : productionOrderCountries) {
                if (Boolean.TRUE.equals(country.getSyncStatus())) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * 列表查询订单    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link OrderViewDto}>
     */
    @Override
    public List<OrderViewDto> queryList(OrderQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }
        List<Order> orders = biz.queryList(queryDto);
        if (CollUtil.isEmpty(orders)) {
            return null;
        }
        List<OrderViewDto> dtoList = OrderMapper.INSTANCE.entityList2ViewDtoList(orders);
        initListResult(dtoList);
        return dtoList;
    }

    /**
     * 分页查询订单    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link OrderViewDto}>
     */
    @Override
    public PageInfo<OrderViewDto> queryPage(OrderQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }
        PageInfo<OrderViewDto> pageInfo = biz.queryOrderPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        checkCanBeModify(pageInfo.getList(), Boolean.FALSE);
        return pageInfo;
    }

    @Override
    public List<TotalVO> queryPageTotal(OrderQueryDto queryDto) {
        List<TotalVO> totalList = List.of(
                TotalVO.builder().title("总款数").number("0").build(),
                TotalVO.builder().title("总订单数").number("0").build(),
                TotalVO.builder().title("总SKU数").number("0").build()
        );

        if (!initQuery(queryDto)) {
            return totalList;
        }

        Long modelCount = biz.countModel(queryDto);
        Long orderCount = biz.countOrder(queryDto);
        Long skuCount = biz.countSku(queryDto);

        return List.of(
                TotalVO.builder().title("总款数").number(String.valueOf(Optional.ofNullable(modelCount).orElse(0L))).build(),
                TotalVO.builder().title("总订单数").number(String.valueOf(Optional.ofNullable(orderCount).orElse(0L))).build(),
                TotalVO.builder().title("总SKU数").number(String.valueOf((Optional.ofNullable(skuCount).orElse(0L)))).build()
        );
    }

    /**
     * 分页查询采购订单
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link OrderViewDto}>
     */
    @Override
    public PageInfo<OrderViewDto> queryPurchaseOrderPage(OrderQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }
        PageInfo<OrderViewDto> pageInfo = biz.queryOrderPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }


    /**
     * @describe 校验是否能修改销售订单数量信息
     * @author sxm
     * @date 2023/12/14 20:24
     **/
    private void checkCanBeModify(List<OrderViewDto> orderList, Boolean submitBool) {
        List<String> styleIdList = orderList.stream().map(OrderViewDto::getStyleId).distinct().collect(Collectors.toList());
        List<InstructForm> instructFormList = instructFormBiz.queryList(InstructFormQueryDto.builder().styleIdList(styleIdList).build());
        List<String> instructStyleIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormList)) {
            instructStyleIdList = instructFormList.stream().map(InstructForm::getStyleId).collect(Collectors.toList());
        }

        if (submitBool && !Collections.disjoint(instructStyleIdList, styleIdList)) {
            throw new ServiceException("该款式已创建工作指令单,无法进行修改");
        }
        if (submitBool && orderList.stream().anyMatch(item -> !Source.INSERT.getCode().equals(item.getSource()))) {
            throw new ServiceException("该单来源非手动创建或Excel导入,无法进行修改");
        }
        // 未生成计划 且来源为插入 可再修改
        for (OrderViewDto orderViewDto : orderList) {
            if (orderViewDto.getAuditStatus()) {
                orderViewDto.setBtnsStatus(2);
            } else {
                Boolean canBeModify = !instructStyleIdList.contains(orderViewDto.getStyleId()) && Source.INSERT.getCode().equals(orderViewDto.getSource());
                orderViewDto.setBtnsStatus(canBeModify ? 1 : 0);
            }
        }
    }


    /**
     * 根据主键查询订单详情    实现方法
     *
     * @param id id
     * @return {@link OrderViewDto}
     */
    @Override
    public OrderViewDto queryById(String id) {
        Order order = biz.queryById(id);
        if (order == null) {
            return null;
        }
        OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);
        initVoResult(orderViewDto);
        return orderViewDto;
    }

    /**
     * 同步订单信息
     *
     * @param orderSyncAddDto 订单同步添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean syncOrderInfo(OrderSyncAddDto orderSyncAddDto) {
        //获取当前用户对应的租户号
        String tenantId = LoginHelper.getTenantId();
        //获取参数的中文
        List<DataDictionaryDetailViewDto> dictDetailList = detailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCodeList(CollUtil.toList(SelectDataSource.ORDER_BATCH.getCode(),
                        SelectDataSource.DEVELOPMENT_PHASE.getCode(), SelectDataSource.QUARTER.getCode(),
                        SelectDataSource.ORDER_PROPERTIES.getCode(), SelectDataSource.SALES_TYPE.getCode()))
                .build());
        if (CollUtil.isEmpty(dictDetailList)) {
            throw new CheckedException("获取字典数据错误，请联系管理员");
        }
        //季度
        DataDictionaryDetailViewDto quarter = useDictMapGetData(dictDetailList, SelectDataSource.QUARTER.getCode(), orderSyncAddDto.getQuarter());
        if (ObjectUtil.isEmpty(quarter)) {
            throw new CheckedException("季度匹配失败，无法同步数据");
        }
        //阶段
        DataDictionaryDetailViewDto stage = useDictMapGetData(dictDetailList, SelectDataSource.DEVELOPMENT_PHASE.getCode(), orderSyncAddDto.getStage());
        if (ObjectUtil.isEmpty(stage)) {
            throw new CheckedException("阶段匹配失败，无法同步数据");
        }
        //订单批次
        // 如果是大货批次就转成正式订单
        if (TenantEnum.TONGAN.getCode().equals(tenantId) && "4".equals(orderSyncAddDto.getOrderBatch())) {
            orderSyncAddDto.setOrderBatch("ZSDD");
        }
        DataDictionaryDetailViewDto orderBatch = useDictMapGetData(dictDetailList, SelectDataSource.ORDER_BATCH.getCode(), orderSyncAddDto.getOrderBatch());
        if (ObjectUtil.isEmpty(orderBatch)) {
            throw new CheckedException("订单批次匹配失败，无法同步数据");
        }

        //获取品牌参数
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(orderSyncAddDto.getBrandId());
        if (dataBrandViewDto == null) {
            throw new CheckedException("品牌匹配失败，无法同步数据");
        }
        if (StringUtils.isEmpty(dataBrandViewDto.getEscmBrandName())) {
            throw new CheckedException("没有维护escm品牌，无法同步数据");
        }

        //调用同步接口
        String escmOrderBatchName = orderBatch.getDictName();
        if ("正式订单".equals(escmOrderBatchName)) {
            escmOrderBatchName = "大货";
        }
        List<ThirdEScmOrderDto> orderInfoList;
        orderInfoList = thirdEScmClient.getOrderInfo(ThirdEScmQueryOrderDto.builder()
                .brand(dataBrandViewDto.getEscmBrandName())
                .orderBatch(escmOrderBatchName)
                .Season(quarter.getDictName())
                .Stage(stage.getDictName())
                .styleNo(orderSyncAddDto.getModelCode())
                .build());
        if (orderInfoList == null || orderInfoList.isEmpty()) {
            throw new CheckedException("获取不到订单数据");
        }

        ModelSyncLog syncLog = ModelSyncLog.builder()
                .brandId(dataBrandViewDto.getId())
                .brandName(dataBrandViewDto.getBrandName())
                .quarterDictionaryDetailCode(quarter.getDictCode())
                .quarterDictionaryDetailName(quarter.getDictName())
                .stageDictionaryDetailCode(stage.getDictCode())
                .stageDictionaryDetailName(stage.getDictName())
                .orderBatchDictionaryDetailCode(orderBatch.getDictCode())
                .orderBatchDictionaryDetailName(orderBatch.getDictName())
                .syncType(ModelSyncType.ORDER.getCode())
                .build();
        //数据落地
        if (orderSyncAddDto.getUpdateFlag() == null || !orderSyncAddDto.getUpdateFlag()) {
            log.info("获取订单：开始同步订单信息");
            resolveAndSaveOrderInfo(orderInfoList, orderBatch,
                    getDictMap(dictDetailList, SelectDataSource.ORDER_PROPERTIES.getCode()),
                    getDictMap(dictDetailList, SelectDataSource.SALES_TYPE.getCode()),
                    orderSyncAddDto.getStage(), orderSyncAddDto.getQuarter(), syncLog, orderSyncAddDto, tenantId);
        } else {
            log.info("获取订单：开始修改订单信息");
            resolveAndModifyOrderInfo(orderInfoList, orderBatch,
                    getDictMap(dictDetailList, SelectDataSource.ORDER_PROPERTIES.getCode()),
                    getDictMap(dictDetailList, SelectDataSource.SALES_TYPE.getCode()),
                    orderSyncAddDto.getStage(), orderSyncAddDto.getQuarter(), syncLog, orderSyncAddDto, tenantId);
        }

        return true;
    }

    /**
     * 同步订单信息
     *
     * @param orderSyncAddDto 订单同步添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean syncOrderInfoByAisc(OrderSyncAddDto orderSyncAddDto) {
        //获取当前用户对应的租户号
        String tenantId = LoginHelper.getTenantId();
        //获取参数的中文
        List<DataDictionaryDetailViewDto> dictDetailList = detailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCodeList(CollUtil.toList(SelectDataSource.ORDER_BATCH.getCode(),
                        SelectDataSource.DEVELOPMENT_PHASE.getCode(), SelectDataSource.QUARTER.getCode(),
                        SelectDataSource.ORDER_PROPERTIES.getCode(), SelectDataSource.SALES_TYPE.getCode()))
                .build());
        if (CollUtil.isEmpty(dictDetailList)) {
            throw new CheckedException("获取字典数据错误，请联系管理员");
        }
        //季度
        DataDictionaryDetailViewDto quarter = useDictMapGetData(dictDetailList, SelectDataSource.QUARTER.getCode(), orderSyncAddDto.getQuarter());
        if (ObjectUtil.isEmpty(quarter)) {
            throw new CheckedException("季度匹配失败，无法同步数据");
        }
        //阶段
        DataDictionaryDetailViewDto stage = useDictMapGetData(dictDetailList, SelectDataSource.DEVELOPMENT_PHASE.getCode(), orderSyncAddDto.getStage());
        if (ObjectUtil.isEmpty(stage)) {
            throw new CheckedException("阶段匹配失败，无法同步数据");
        }
        //订单批次
        DataDictionaryDetailViewDto orderBatch = useDictMapGetData(dictDetailList, SelectDataSource.ORDER_BATCH.getCode(), orderSyncAddDto.getOrderBatch());
        if (Optional.ofNullable(orderBatch).isEmpty()) {
            throw new CheckedException("订单批次匹配失败，无法同步数据");
        }

        //获取品牌参数
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(orderSyncAddDto.getBrandId());
        if (dataBrandViewDto == null) {
            throw new CheckedException("品牌匹配失败，无法同步数据");
        }
        if (StringUtils.isEmpty(dataBrandViewDto.getEscmBrandName())) {
            throw new CheckedException("没有维护escm品牌，无法同步数据");
        }


        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        // 订单批次:正式订单,最终订单,初始订单,预下单
        List<String> orderCateList = Arrays.asList("ZSDD", "40", "CSDD", "YXD");

        //调用同步接口
        List<ThirdAiscOrderDto> orderInfoList;
        // 正式订单,最终订单,初始订单,预下单 逻辑
        if (orderCateList.contains(orderSyncAddDto.getOrderBatch())) {
            orderInfoList = getThirdAiscOrderDtos(orderSyncAddDto, quarter, stage, dictCodeList);
        } else {
            orderInfoList = thirdAiscClient.getOrderInfo(ThirdAiscQueryOrderParam.builder()
                    .season(quarter.getDictName())
                    .stage(stage.getDictName())
                    .styleNo(orderSyncAddDto.getModelCode())
                    .build());
        }
        if (orderInfoList == null || orderInfoList.isEmpty()) {
            throw new CheckedException("获取不到订单数据");
        }
        if (StringUtils.isNotBlank(orderSyncAddDto.getModelCode())) {
            //跟据款号过滤订单
            orderInfoList = orderInfoList.stream()
                    .filter(order -> order.getLarStyleNo().equals(orderSyncAddDto.getModelCode()))
                    .collect(Collectors.toList());
            if (orderInfoList.isEmpty()) {
                throw new CheckedException("获取不到订单数据");
            }
        }

        ModelSyncLog syncLog = ModelSyncLog.builder()
                .brandId(dataBrandViewDto.getId())
                .brandName(dataBrandViewDto.getBrandName())
                .quarterDictionaryDetailCode(quarter.getDictCode())
                .quarterDictionaryDetailName(quarter.getDictName())
                .stageDictionaryDetailCode(stage.getDictCode())
                .stageDictionaryDetailName(stage.getDictName())
                .orderBatchDictionaryDetailCode(orderBatch.getDictCode())
                .orderBatchDictionaryDetailName(orderBatch.getDictName())
                .syncType(ModelSyncType.ORDER.getCode())
                .build();
        //数据落地
        if (orderSyncAddDto.getUpdateFlag() == null || !orderSyncAddDto.getUpdateFlag()) {
            resolveAndSaveOrderInfoByAisc(orderInfoList, orderBatch,
                    getDictMap(dictDetailList, SelectDataSource.ORDER_PROPERTIES.getCode()),
                    getDictMap(dictDetailList, SelectDataSource.SALES_TYPE.getCode()),
                    orderSyncAddDto.getStage(), orderSyncAddDto.getQuarter(), syncLog, orderSyncAddDto, tenantId);
        } else {
            resolveAndUpdateOrderInfoByAisc(orderInfoList, orderBatch,
                    getDictMap(dictDetailList, SelectDataSource.ORDER_PROPERTIES.getCode()),
                    orderSyncAddDto.getStage(), orderSyncAddDto.getQuarter(), syncLog, tenantId);
        }

        return true;
    }

    @Override
    @Transactional
    public String syncOrderInfoByZZMes(ThirdZZMesQueryOrderParam postVo) {
        if (StringUtils.isNotBlank(postVo.getStageDictionaryDetailCode())) {
            //获取参数的中文
            DataDictionaryDetailViewDto dictDetai = detailClient.queryByModel(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                    .dictCode(postVo.getStageDictionaryDetailCode())
                    .build());
            if (ObjectUtil.isNull(dictDetai)) {
                throw new CheckedException("阶段匹配失败，无法同步数据:" + postVo.getStageDictionaryDetailCode());
            }
            postVo.setStageDictionaryDetailName(dictDetai.getDictName());
        }

        List<ThirdZZMesPlanOrderDto> orderInfoList = thirdZZMesClient.getOrderInfo(postVo);
        if (CollUtil.isEmpty(orderInfoList)) {
            return "没有获取到赞助订单数据";
        }
        //赞助只有同安
        String tenantId = TenantEnum.TONGAN.getCode();
        //汇总订单的款号
        List<String> modelCodeList = orderInfoList.stream()
                .map(ThirdZZMesPlanOrderDto::getStyleNo)
                .filter(StrUtil::isNotBlank).distinct().toList();
        //款式
        Map<String, String> oldArticleAndSuitJoint = new HashMap<>();
        Map<String, ModelViewDto> modelMap = getModelViewDtoMap(tenantId, modelCodeList, oldArticleAndSuitJoint);
        //获取品牌参数
        DataBrandViewDto dataBrand = dataBrandClient.queryByModel(DataBrandQueryDto.builder()
                .tenantId(tenantId)
                .eqBrandName("赞助").build());
        if (dataBrand == null) {
            return "找不到品牌：赞助，请联系管理员";
        }
        List<DataDictionaryDetailViewDto> dictDetailList = detailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCodeList(CollUtil.toList(SelectDataSource.ORDER_BATCH.getCode(),
                        SelectDataSource.DEVELOPMENT_PHASE.getCode(), SelectDataSource.QUARTER.getCode(),
                        SelectDataSource.ORDER_PROPERTIES.getCode(), SelectDataSource.SALES_TYPE.getCode())).build());
        if (CollUtil.isEmpty(dictDetailList)) {
            return "获取字典数据错误，请联系管理员";
        }
        StringBuilder errMessage = new StringBuilder();
        errMessage.append("共需同步订单：").append(orderInfoList.size()).append("条\n");
        List<OrderAddDto> saveOrderList = new ArrayList<>();
        List<OrderColorPriceAddDto> priceOrderList = new ArrayList<>();
        List<OrderDetailsAddDto> orderDetailList = new ArrayList<>();
        for (ThirdZZMesPlanOrderDto planOrderDto : orderInfoList) {
            //赞助mes同步订单处理逻辑
            ZZMesSyncHandleOrderLogical(planOrderDto, errMessage, dictDetailList, modelMap, tenantId, saveOrderList, oldArticleAndSuitJoint, priceOrderList, orderDetailList);
        }

        orderSaveAddLogical(tenantId, saveOrderList, priceOrderList, orderDetailList);
        return errMessage.toString();
    }

    /**
     * 赞助mes同步订单处理逻辑
     * @param planOrderDto
     * @param errMessage
     * @param dictDetailList
     * @param modelMap
     * @param tenantId
     * @param saveOrderList
     * @param oldArticleAndSuitJoint
     * @param priceOrderList
     * @param orderDetailList
     */
    private void ZZMesSyncHandleOrderLogical(ThirdZZMesPlanOrderDto planOrderDto, StringBuilder errMessage, List<DataDictionaryDetailViewDto> dictDetailList, Map<String, ModelViewDto> modelMap, String tenantId, List<OrderAddDto> saveOrderList, Map<String, String> oldArticleAndSuitJoint, List<OrderColorPriceAddDto> priceOrderList, List<OrderDetailsAddDto> orderDetailList) {
        errMessage.append("开始同步：").append(planOrderDto.getStyleNo());
        //季度
        DataDictionaryDetailViewDto quarter = useDictMapByNameGetData(dictDetailList,
                SelectDataSource.QUARTER.getCode(), planOrderDto.getQuarter());
        if (ObjectUtil.isEmpty(quarter)) {
            errMessage.append(":季度匹配失败:").append(planOrderDto.getQuarter()).append("\n");
            return;
        }
        //阶段
        DataDictionaryDetailViewDto stage = useDictMapByNameGetData(dictDetailList,
                SelectDataSource.DEVELOPMENT_PHASE.getCode(), planOrderDto.getStageNm());
        if (ObjectUtil.isEmpty(stage)) {
            errMessage.append(":阶段匹配失败:").append(planOrderDto.getStageNm()).append("\n");
            return;
        }
        //订单批次
        DataDictionaryDetailViewDto orderBatch = useDictMapByNameGetData(dictDetailList,
                SelectDataSource.ORDER_BATCH.getCode(), planOrderDto.getOrderBatch());
        if (ObjectUtil.isEmpty(orderBatch)) {
            errMessage.append(":订单批次匹配失败，无法同步数据,值：").append(planOrderDto.getOrderBatch()).append("\n");
            return;
        }
        //获取款式
        ModelViewDto modelViewDto = modelMap.get(planOrderDto.getStyleNo() + "-" + quarter.getDictCode() + "-" + stage.getDictCode());
        if (modelViewDto == null) {
            errMessage.append(":无法匹配到对应款式").append("\n");
            return;
        }
        //订单属性
        DataDictionaryDetailViewDto OrderAttribute = useDictMapByNameGetData(dictDetailList,
                SelectDataSource.ORDER_PROPERTIES.getCode(), planOrderDto.getOrderPropertyName());
        if (ObjectUtil.isEmpty(OrderAttribute)) {
            errMessage.append(":订单属性匹配失败，无法同步数据，值：").append(planOrderDto.getOrderPropertyName()).append("\n");
            return;
        }
//            long count = biz.count(new LambdaQueryWrapper<>(Order.class).eq(Order::getStyleId, modelViewDto.getId()));
//            if (count > 0) {
//                errMessage.append(planOrderDto.getStyleNo()).append(":已存在订单").append("\n");
//                continue;
//            }

        OrderAddDto tmpOrderAddDto = getOrderAddDtoByZZMES(planOrderDto, modelViewDto, quarter, orderBatch, OrderAttribute, tenantId);
        //写入主表
        saveOrderList.add(tmpOrderAddDto);
        //拼装颜色表并写入
        for (ThirdZZMesPlanOrderDetailDto detailDto : planOrderDto.getDetailList()) {
            OrderColorPriceAddDto tmpPriceAddDto = new OrderColorPriceAddDto();
            tmpPriceAddDto.setEscmId(String.valueOf(detailDto.getId()));
            tmpPriceAddDto.setOrderId(tmpOrderAddDto.getId());
            tmpPriceAddDto.setStyleId(tmpOrderAddDto.getStyleId());
            tmpPriceAddDto.setArticleNo(detailDto.getArticleNo());
            tmpPriceAddDto.setPoNumber(detailDto.getPurOrderNo());
            tmpPriceAddDto.setLineItem(detailDto.getPurOrderLineNo());
            tmpPriceAddDto.setContractNo(planOrderDto.getContractNo());
            tmpPriceAddDto.setFobPrice(detailDto.getTaxPrice());
            int totalQuantity = detailDto.getSizeList().stream()
                    .mapToInt(ThirdZZMesPlanOrderSizeDetailDto::getQuantity)
                    .sum();
            tmpPriceAddDto.setAccurateQuantity((long) totalQuantity);
            tmpPriceAddDto.setSumQuantity((long) totalQuantity);
            //套装货号标识
            tmpPriceAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpPriceAddDto.getArticleNo(), tmpPriceAddDto.getArticleNo()));
            tmpPriceAddDto.setColour(detailDto.getColorNm());
            priceOrderList.add(tmpPriceAddDto);
            for (ThirdZZMesPlanOrderSizeDetailDto sizeDetailDto : detailDto.getSizeList()) {
                if (sizeDetailDto.getQuantity() != null && StrUtil.isNotBlank(sizeDetailDto.getSize())) {
                    OrderDetailsAddDto tmpDetailAddDto = new OrderDetailsAddDto();
                    tmpDetailAddDto.setOrderId(tmpOrderAddDto.getId());
                    tmpDetailAddDto.setEscmId(String.valueOf(sizeDetailDto.getId()));
                    tmpDetailAddDto.setStyleId(tmpOrderAddDto.getStyleId());
                    tmpDetailAddDto.setArticleNo(tmpPriceAddDto.getArticleNo());
                    //套装货号标识
                    tmpDetailAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpDetailAddDto.getArticleNo(), tmpPriceAddDto.getArticleNo()));
                    tmpDetailAddDto.setColour(tmpPriceAddDto.getColour());
                    //特体
                    if (StringUtils.isNotBlank(sizeDetailDto.getSizeSpec())) {
                        tmpDetailAddDto.setMeasures(sizeDetailDto.getSizeSpec());
                    } else {
                        tmpDetailAddDto.setMeasures(sizeDetailDto.getSize());
                    }
                    tmpDetailAddDto.setNumber(Long.valueOf(sizeDetailDto.getQuantity()));
                    orderDetailList.add(tmpDetailAddDto);
                }
            }

        }
        errMessage.append("同步：").append(planOrderDto.getStyleNo()).append(" 完成\n");
    }

    private OrderAddDto getOrderAddDtoByZZMES(ThirdZZMesPlanOrderDto planOrderDto, ModelViewDto modelViewDto,
                                              DataDictionaryDetailViewDto quarter, DataDictionaryDetailViewDto orderBatch,
                                              DataDictionaryDetailViewDto OrderAttribute, String tenantId) {


        OrderBatchEnum officialOrderBatch = OrderBatchEnum.OFFICIAL_ORDER;
        DataDictionaryDetailViewDto orderBatchDict = ObjectUtil.equals("大货", orderBatch.getDictName()) ?
                DataDictionaryDetailViewDto.builder()
                        .dictCode(officialOrderBatch.getCode())
                        .dictName(officialOrderBatch.getName())
                        .build() : orderBatch;

        String sourceId = String.valueOf(planOrderDto.getId());
        List<Order> orders = biz.queryList(OrderQueryDto.builder().escmId(sourceId).build());

        OrderAddDto tmpOrderAddDto = new OrderAddDto();
        if (CollUtil.isNotEmpty(orders)) {
            tmpOrderAddDto.setId(orders.get(0).getId());
        } else {
            tmpOrderAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        }
        tmpOrderAddDto.setStyleId(modelViewDto.getId());

        tmpOrderAddDto.setOrderNumber(commonLogic.getOrderNumber(quarter.getDictCode()));
        tmpOrderAddDto.setSourceNumber(planOrderDto.getId().toString());
        tmpOrderAddDto.setEscmId(sourceId);
        //下单时间
        Instant instant = Instant.ofEpochMilli(planOrderDto.getOrderDate());
        tmpOrderAddDto.setOrderTime(instant.atZone(ZoneId.systemDefault()).toLocalDate());
        tmpOrderAddDto.setSource(Source.ZZMES.getCode());
        //订单批次
        tmpOrderAddDto.setOrderBatch(orderBatchDict.getDictCode());
        tmpOrderAddDto.setOrderBatchName(orderBatchDict.getDictName());
        //订单属性
        tmpOrderAddDto.setOrderAttribute(OrderAttribute.getDictCode());
        tmpOrderAddDto.setOrderAttributeName(OrderAttribute.getDictName());
        //客户
        DataCustomerViewDto dataCustomerViewDto = customerClient.queryByModel(DataCustomerQueryDto.builder()
                .tenantId(tenantId)
                .eqCode(planOrderDto.getCustomerNo()).build());
        if (dataCustomerViewDto != null) {
            tmpOrderAddDto.setCustomerId(dataCustomerViewDto.getId());
            tmpOrderAddDto.setCustomerName(dataCustomerViewDto.getName());
        }
        //客户参考
        tmpOrderAddDto.setCustomerExample(planOrderDto.getCustomerRefer());
        //单位
        tmpOrderAddDto.setOrderUnit(planOrderDto.getDetailList().get(0).getUnitNo());
        tmpOrderAddDto.setOrderUnitName(planOrderDto.getDetailList().get(0).getUnitNm());
        List<DataCountryViewDto> countryViewDtos = dataCountryClient.queryList(DataCountryQueryDto.builder().eqCode(planOrderDto.getCountryCode()).build());
        if (CollUtil.isNotEmpty(countryViewDtos)) {
            DataCountryViewDto countryViewDto = countryViewDtos.get(0);
            tmpOrderAddDto.setCountryId(countryViewDto.getId());
            tmpOrderAddDto.setCountryCode(countryViewDto.getCode());
            tmpOrderAddDto.setCountryName(countryViewDto.getName());
        } else {
            throw new CheckedException("找不到国家数据，编号：" + planOrderDto.getCountryCode());
        }
        //需求合同交期
        LocalDate deliveryTime = LocalDate.ofInstant(Instant.ofEpochMilli(planOrderDto.getDetailList().get(0).getDeliveryDate()), ZoneId.systemDefault());
        tmpOrderAddDto.setDeliveryTime(deliveryTime);
        tmpOrderAddDto.setLarStyleNo(planOrderDto.getStyleNo());
        tmpOrderAddDto.setSapNo(planOrderDto.getSapNo());
        tmpOrderAddDto.setTotalQuantity(planOrderDto.getTotalQuantity());
        tmpOrderAddDto.setContractNo(planOrderDto.getContractNo());
        //赛事
        tmpOrderAddDto.setGame(planOrderDto.getSeriesNm());
        return tmpOrderAddDto;
    }

    /**
     * 针对 正式订单,最终订单,初始订单,预下单批次 订单同步逻辑
     *
     * @param orderSyncAddDto 请求参数
     * @param quarter         季度
     * @param stage           阶段
     * @param dictCodeList    pdm阶段code列表
     * @return {@link List }<{@link ThirdAiscOrderDto }>
     * @author lifuhao
     * @date 2025/04/15 10:49:55
     */
    private List<ThirdAiscOrderDto> getThirdAiscOrderDtos(OrderSyncAddDto orderSyncAddDto, DataDictionaryDetailViewDto quarter, DataDictionaryDetailViewDto stage, List<String> dictCodeList) {
        // 批次转换
        String orderCate = getOrderCate(orderSyncAddDto);

        if (StrUtil.isBlank(orderCate)) {
            throw new CheckedException("正式订单,最终订单,初始订单,预下单批次匹配失败，无法同步数据");
        }

        List<ThirdAiscOrderDto> orderInfoList;
        if ("ZSDD".equals(orderSyncAddDto.getOrderBatch()) && "06".equals(orderSyncAddDto.getStage())) {
            // 正式订单（ZSDD） + 大货阶段  （06） 走 AT-1048
            orderInfoList = thirdAiscClient.getOrderInfo(ThirdAiscQueryOrderParam.builder()
                    .season(quarter.getDictName())
                    .stage(stage.getDictName())
                    .styleNo(orderSyncAddDto.getModelCode())
                    .orderCata("20")
                    .build());
        } else if (("ZSDD".equals(orderSyncAddDto.getOrderBatch()) || "40".equals(orderSyncAddDto.getOrderBatch()))
                && !dictCodeList.contains(stage.getDictCode()) && !"06".equals(orderSyncAddDto.getStage())) {
            // 快反: 正式订单（ZSDD）/最终订单（40) + 非开发管理的阶段和非06阶段  走 AT-1120
            orderInfoList = thirdAiscClient.getFinalOrderInfo(ThirdAiscQueryOrderParam.builder()
                    .season(quarter.getDictName())
                    .orderCata(orderCate)
                    .styleNo(orderSyncAddDto.getModelCode())
                    .orderName(stage.getDictName())
                    .build());
        } else if (("40".equals(orderSyncAddDto.getOrderBatch()) && "06".equals(orderSyncAddDto.getStage()))
                || "CSDD".equals(orderSyncAddDto.getOrderBatch()) || "YXD".equals(orderSyncAddDto.getOrderBatch())) {
            // 期货: 其他批次 + 所有阶段(最终阶段是->06阶段)和最终订单 + 06阶段  走 AT-1120
            orderInfoList = thirdAiscClient.getFinalOrderInfo(ThirdAiscQueryOrderParam.builder()
                    .season(quarter.getDictName())
                    .orderCata(orderCate)
                    .styleNo(orderSyncAddDto.getModelCode())
                    .orderName(quarter.getDictName() + "期货")
                    .build());
        } else {
            orderInfoList = new ArrayList<>();
        }
        return orderInfoList;
    }

    private static String getOrderCate(OrderSyncAddDto orderSyncAddDto) {
        String orderCate = null;
        if ("ZSDD".equals(orderSyncAddDto.getOrderBatch())) {
            orderCate = "20";
        } else if ("40".equals(orderSyncAddDto.getOrderBatch())) {
            orderCate = "40";
        } else if ("CSDD".equals(orderSyncAddDto.getOrderBatch())) {
            orderCate = "50";
        } else if ("YXD".equals(orderSyncAddDto.getOrderBatch())) {
            orderCate = "60";
        }
        return orderCate;
    }

    /**
     * 解析并保存订单信息
     *
     * @param orderInfoList      订单信息列表
     * @param orderBatch         订单批次键值对
     * @param orderPropertiesMap 订单属性键值对
     * @param salesTypeMap       销售类型键值对
     */
    private void resolveAndSaveOrderInfoByAisc(List<ThirdAiscOrderDto> orderInfoList,
                                               DataDictionaryDetailViewDto orderBatch,
                                               Map<String, String> orderPropertiesMap,
                                               Map<String, String> salesTypeMap,
                                               String stage, String season,
                                               ModelSyncLog syncLog, OrderSyncAddDto orderSyncAddDto, String tenantId) {
        if (StringUtils.isNotBlank(orderSyncAddDto.getModelCode())) {
            //跟据款号过滤订单
            orderInfoList = orderInfoList.stream()
                    .filter(order -> order.getLarStyleNo().equals(orderSyncAddDto.getModelCode()))
                    .collect(Collectors.toList());
        }
        if (orderInfoList == null || orderInfoList.isEmpty()) {
            throw new CheckedException("获取不到订单数据");
        }
        //收货仓
        List<DataReceiveWarehouseViewDto> warehouseViewDtoList = getWarehouseViewDtoList(orderInfoList);
        //款式
        List<String> modelCodeList = orderInfoList.stream().map(ThirdAiscOrderDto::getLarStyleNo).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        Map<String, String> oldArticleAndSuitJoint = new HashMap<>();
        if (CollUtil.isNotEmpty(modelCodeList)) {
            modelMap = getModelViewDtoMap(modelCodeList, oldArticleAndSuitJoint);
        }

        // 计量单位
        Map<String, String> unitMap = getUnitMap(orderInfoList);

        StringBuilder errMessage = new StringBuilder();
        int skipCount = 0;
        List<OrderAddDto> saveOrderList = new ArrayList<>();
        List<OrderColorPriceAddDto> priceOrderList = new ArrayList<>();
        List<OrderDetailsAddDto> orderDetailList = new ArrayList<>();
        if (CollUtil.isNotEmpty(orderInfoList)) {


            // 获取品牌基码逻辑
            Map<String, List<DataBrandViewDto>> dataBrandViewDtoMap = new HashMap<>();
            Map<String, List<DataSizeViewDto>> dataSizeViewDtoMap = new HashMap<>();
            handleGetBrandAndSize(orderInfoList, dataBrandViewDtoMap, dataSizeViewDtoMap);

            for (ThirdAiscOrderDto thirdDto : orderInfoList) {
                //获取款式
                ModelViewDto modelViewDto = modelMap.get(thirdDto.getLarStyleNo() + "-" + season + "-" + stage);
                if (modelViewDto == null) {
                    errMessage.append(thirdDto.getLarStyleNo()).append(":无法匹配到对应款式").append("\n");
                    continue;
                }
                long count = biz.count(new LambdaQueryWrapper<>(Order.class).eq(Order::getStyleId, modelViewDto.getId())
                        .eq(Order::getOrderBatch, orderBatch.getDictCode()));
                if (count > 0) {
                    skipCount++;
                    errMessage.append(thirdDto.getLarStyleNo()).append(":已存在订单").append("\n");
                    continue;
                }

                OrderAddDto tmpOrderAddDto = getOrderAddDto(orderBatch, season, thirdDto, modelViewDto, warehouseViewDtoList, unitMap, orderPropertiesMap);
                //写入主表
                saveOrderList.add(tmpOrderAddDto);
                //拼装颜色表并写入
                OrderColorPriceAddDto tmpPriceAddDto = getOrderColorPriceAddDto(thirdDto, tmpOrderAddDto, oldArticleAndSuitJoint);
//                priceBiz.add(tmpPriceAddDto);
                priceOrderList.add(tmpPriceAddDto);
                List<OrderDetailsAddDto> detailAddDtoList = new ArrayList<>();
                //解析并保存订单信息处理订单明细逻辑
                boolean isSuit = isIsSuitAndHandleDetailNumber(thirdDto, tmpOrderAddDto, tmpPriceAddDto, oldArticleAndSuitJoint, detailAddDtoList,true);
                handleDetailsNumByOrderBatch(orderBatch, thirdDto, isSuit, dataBrandViewDtoMap, dataSizeViewDtoMap, tmpOrderAddDto, tmpPriceAddDto, oldArticleAndSuitJoint, detailAddDtoList,false);

                if (CollUtil.isNotEmpty(detailAddDtoList)) {
                    orderDetailList.addAll(detailAddDtoList);
                }


            }
        }

        //订单新增和同步逻辑
        handleOrderSaveAndSyncLogical(tenantId, saveOrderList, priceOrderList, orderDetailList);

        handleSyncLog(skipCount, errMessage, orderInfoList.size(), syncLog);
    }


    /**
     * 订单新增和同步逻辑
     * @param tenantId
     * @param saveOrderList
     * @param priceOrderList
     * @param orderDetailList
     */
    private void handleOrderSaveAndSyncLogical(String tenantId, List<OrderAddDto> saveOrderList, List<OrderColorPriceAddDto> priceOrderList, List<OrderDetailsAddDto> orderDetailList) {
        List<Order> orderList = null;
        List<OrderColorPrice> orderColorPrices = null;
        List<OrderDetails> orderDetails = null;
        if (CollUtil.isNotEmpty(saveOrderList)) {
            orderList = biz.batchAdd(saveOrderList);
        }
        if (CollUtil.isNotEmpty(priceOrderList)) {
            orderColorPrices = priceBiz.batchAdd(priceOrderList);
        }
        if (CollUtil.isNotEmpty(orderDetailList)) {
            orderDetails = detailsBiz.batchAdd(orderDetailList);
        }

        //写入订单变更记录
        if (CollUtil.isNotEmpty(orderList)) {
            for (Order order : orderList) {
                OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);
                if (CollUtil.isNotEmpty(orderColorPrices)) {
                    List<OrderColorPrice> tmpPriceList = orderColorPrices.stream().filter(i -> i.getOrderId().equals(orderViewDto.getId())).toList();
                    orderViewDto.setPriceList(OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(tmpPriceList));
                }
                if (CollUtil.isNotEmpty(orderDetails)) {
                    List<OrderDetails> tmpDetailList = orderDetails.stream().filter(i -> i.getOrderId().equals(orderViewDto.getId())).toList();
                    orderViewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(tmpDetailList));
                }
                salesOrderHisService.createSalesOrderHis(orderViewDto);
            }
        }


        if (!TenantEnum.TONGAN.getCode().equals(tenantId)) {
            //写入采购订单
            if (CollUtil.isNotEmpty(orderList)) {
                procurementOrderService.batchAddProcurementOrder(orderList, orderDetails);
            }
            //单独同步订单到待排数据
            if (CollUtil.isNotEmpty(saveOrderList)) {
                List<String> orderIdList = saveOrderList.stream().map(OrderAddDto::getId).toList();
                waitOrderPoolService.syncWaitOrderPoolByOrderIdList(orderIdList);
            }
        }

        // 生成工序分析
        if (TenantEnum.CHANGTING.getCode().equals(LoginHelper.getTenantId())) {
            addAnalyList(orderList);
        }
    }


    private void addAnalyList(List<Order> orderList) {
        if (CollUtil.isEmpty(orderList)) {
            return;
        }
        List<String> modelIdList = orderList.stream().filter(s -> StrUtil.isNotBlank(s.getStyleId())).map(Order::getStyleId).distinct().toList();
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).notStageDictionaryDetailCodeList(dictCodeList).build());
        if (CollUtil.isEmpty(models)) {
            return;
        }
        List<ModelAnalysis> modelAnalysisList = modelAnalysisBiz.queryList(ModelAnalysisQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelAnalysisList)) {
            List<String> modelAnalysisIdList = modelAnalysisList.stream().map(ModelAnalysis::getModelId).distinct().toList();
            List<Model> addModelIdList = models.stream().filter(s -> !modelAnalysisIdList.contains(s.getId())).toList();
            // 过滤出没有生成过工序分析的款式
            if (CollUtil.isNotEmpty(addModelIdList)) {
                for (Model s : addModelIdList) {
                    modelAnalysisService.createAnalysisToOrder(ModelAnalysisAddDto.builder().modelId(s.getId()).build());
                }
            }
        } else {
            if (CollUtil.isNotEmpty(models)) {
                for (Model s : models) {
                    modelAnalysisService.createAnalysisToOrder(ModelAnalysisAddDto.builder().modelId(s.getId()).build());
                }
            }
        }
    }

    /**
     * 获取单位信息
     *
     * @param unitList 单位列表
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getUnitStringMap(List<String> unitList) {
        List<DataUnitViewDto> unitViewDtoList = unitClient.queryUnitList(DataUnitQueryDto.builder().nameList(unitList).build());
        if (CollUtil.isEmpty(unitViewDtoList)) {
            return new HashMap<>();
        }
        return unitViewDtoList.stream().collect(Collectors.toMap(DataUnitViewDto::getName, DataUnitViewDto::getId, (k1, k2) -> k1));
    }

    /**
     * 获取订单价格信息
     *
     * @param thirdDto               订单信息
     * @param tmpOrderAddDto         订单信息
     * @param oldArticleAndSuitJoint 旧货号与套装货号标识
     * @return {@link OrderColorPriceAddDto }
     */
    private OrderColorPriceAddDto getOrderColorPriceAddDto(ThirdAiscOrderDto thirdDto, OrderAddDto tmpOrderAddDto, Map<String, String> oldArticleAndSuitJoint) {
        String orderPriceId = IdUtil.getSnowflakeNextIdStr();
        OrderColorPriceAddDto tmpPriceAddDto = new OrderColorPriceAddDto();
        tmpPriceAddDto.setEscmId(tmpOrderAddDto.getEscmId());
        tmpPriceAddDto.setId(orderPriceId);
        tmpPriceAddDto.setOrderId(tmpOrderAddDto.getId());
        tmpPriceAddDto.setStyleId(tmpOrderAddDto.getStyleId());
        tmpPriceAddDto.setStyleNum(thirdDto.getSourceSkcCode());
        tmpPriceAddDto.setOrderAssignedColor(thirdDto.getOrderColor());
        tmpPriceAddDto.setContractNo(thirdDto.getContractNo());
        tmpPriceAddDto.setEstimatedQuantity(thirdDto.getEstimateQty() != null ? Long.valueOf(thirdDto.getEstimateQty()) : 0);
        tmpPriceAddDto.setAccurateQuantity(thirdDto.getQty() != null ? Long.valueOf(thirdDto.getQty()) : 0);
        tmpPriceAddDto.setSumQuantity(tmpPriceAddDto.getAccurateQuantity());
        tmpPriceAddDto.setSalesRequirementId(thirdDto.getSaleOrderNo());
        tmpPriceAddDto.setSalesRequirementLineNum(thirdDto.getSaleOrderRowNo());
        tmpPriceAddDto.setPoNumber(thirdDto.getPoNo());
        tmpPriceAddDto.setLineItem(thirdDto.getPoRowNo());
        tmpPriceAddDto.setMaterial(thirdDto.getFabricName());
        tmpPriceAddDto.setFabricConfirmation(thirdDto.getFabricReadyDate());
        tmpPriceAddDto.setMaterialConfirmation(thirdDto.getMaterialReadyDate());
        tmpPriceAddDto.setSupplierProcurementEntity(thirdDto.getSupplierSubject());
        tmpPriceAddDto.setSupplierProcurementCode(thirdDto.getSupplierSubjectCode());
        tmpPriceAddDto.setProcurementEntity(thirdDto.getBrandSubject());
        tmpPriceAddDto.setProcurementEntityCode(thirdDto.getBrandSubjectCode());


        //需求合同交期
        if (StrUtil.isNotBlank(thirdDto.getConfirmContractDate())) {
            LocalDate parse = LocalDate.parse(thirdDto.getConfirmContractDate());
            tmpPriceAddDto.setRequiredDeliveryDate(parse.atStartOfDay());
        }

        if (StrUtil.isNotBlank(thirdDto.getSupplyRequireDate())) {
            tmpPriceAddDto.setScmRequiredContractDate(LocalDate.parse(thirdDto.getSupplyRequireDate()).atStartOfDay());
        }


        List<String> brandNameList = CollUtil.toList("斐乐童装", "斐乐儿童", "斐乐", "斐乐大货", "斐乐成人");
        if (brandNameList.contains(thirdDto.getBrand())) {
            tmpPriceAddDto.setArticleNo(thirdDto.getLarStyleNum().replace("-", ""));
        } else {
            tmpPriceAddDto.setArticleNo(thirdDto.getLarStyleNum());
        }
        //套装货号标识
        tmpPriceAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpPriceAddDto.getArticleNo(), tmpPriceAddDto.getArticleNo()));
        tmpPriceAddDto.setColour(thirdDto.getColorName());
        return tmpPriceAddDto;
    }

    /**
     * 解析并保存订单信息
     *
     * @param orderInfoList      订单信息列表
     * @param orderBatch         订单批次键值对
     * @param orderPropertiesMap 订单属性键值对
     */
    private void resolveAndUpdateOrderInfoByAisc(List<ThirdAiscOrderDto> orderInfoList,
                                                 DataDictionaryDetailViewDto orderBatch,
                                                 Map<String, String> orderPropertiesMap,
                                                 String stage, String season,
                                                 ModelSyncLog syncLog, String tenantId) {

        //收货仓
        List<DataReceiveWarehouseViewDto> warehouseViewDtoList = getWarehouseViewDtoList(orderInfoList);
        //款式
        List<String> modelCodeList = orderInfoList.stream().map(ThirdAiscOrderDto::getLarStyleNo).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        Map<String, String> oldArticleAndSuitJoint = new HashMap<>();
        if (CollUtil.isNotEmpty(modelCodeList)) {
            modelMap = getModelViewDtoMap(modelCodeList, oldArticleAndSuitJoint);
        }
        // 获取单位
        Map<String, String> unitMap = getUnitMap(orderInfoList);

        StringBuilder errMessage = new StringBuilder();
        int skipCount = 0;
        List<OrderAddDto> saveOrderList = new ArrayList<>();
        List<OrderColorPriceAddDto> priceOrderList = new ArrayList<>();
        List<OrderDetailsAddDto> orderDetailList = new ArrayList<>();
        if (CollUtil.isNotEmpty(orderInfoList)) {
            // 获取品牌基码逻辑
            Map<String, List<DataBrandViewDto>> dataBrandViewDtoMap = new HashMap<>();
            Map<String, List<DataSizeViewDto>> dataSizeViewDtoMap = new HashMap<>();
            handleGetBrandAndSize(orderInfoList, dataBrandViewDtoMap, dataSizeViewDtoMap);

            for (ThirdAiscOrderDto thirdDto : orderInfoList) {
                //获取款式
                ModelViewDto modelViewDto = modelMap.get(thirdDto.getLarStyleNo() + "-" + season + "-" + stage);
                if (modelViewDto == null) {
                    errMessage.append(thirdDto.getLarStyleNo()).append(":无法匹配到对应款式").append("\n");
                    continue;
                }

                OrderAddDto tmpOrderAddDto = getOrderAddDto(orderBatch, season, thirdDto, modelViewDto, warehouseViewDtoList, unitMap, orderPropertiesMap);
                //写入主表
                saveOrderList.add(tmpOrderAddDto);
                //拼装颜色表并写入
                OrderColorPriceAddDto tmpPriceAddDto = getOrderColorPriceAddDto(thirdDto, tmpOrderAddDto, oldArticleAndSuitJoint);
//                priceBiz.add(tmpPriceAddDto);
                priceOrderList.add(tmpPriceAddDto);
                List<OrderDetailsAddDto> detailAddDtoList = new ArrayList<>();
                //处理订单明细数量
                boolean isSuit = isIsSuitAndHandleDetailNumber(thirdDto, tmpOrderAddDto, tmpPriceAddDto, oldArticleAndSuitJoint, detailAddDtoList,false);
                //处理订单详情逻辑，根据订单批次不同处理
                handleDetailsNumByOrderBatch(orderBatch, thirdDto, isSuit, dataBrandViewDtoMap, dataSizeViewDtoMap, tmpOrderAddDto, tmpPriceAddDto, oldArticleAndSuitJoint, detailAddDtoList,true);

                if (CollUtil.isNotEmpty(detailAddDtoList)) {
                    orderDetailList.addAll(detailAddDtoList);
                }


            }
        }
        //订单处理完之后，批量处理新增
        orderSaveAddLogical(tenantId, saveOrderList, priceOrderList, orderDetailList);
        //处理同步日志
        handleSyncLog(skipCount, errMessage, orderInfoList.size(), syncLog);
    }

    private void orderSaveAddLogical(String tenantId, List<OrderAddDto> saveOrderList, List<OrderColorPriceAddDto> priceOrderList, List<OrderDetailsAddDto> orderDetailList) {
        List<OrderDetails> orderDetails = null;
        List<String> orderIdList = new ArrayList<>();
        List<Order> batchUpdateOrderList = new ArrayList<>();
        if (CollUtil.isNotEmpty(saveOrderList)) {
            for (OrderAddDto orderAddDto : saveOrderList) {
                List<Order> orders = biz.queryList(OrderQueryDto.builder().escmId(orderAddDto.getEscmId()).build());
                if (CollUtil.isNotEmpty(orders)) {
                    Order order = OrderMapper.INSTANCE.addDto2Entity(orderAddDto);
                    order.setId(orders.get(0).getId());
                    biz.updateById(order);
                    batchUpdateOrderList.add(order);
                } else {
                    String orderId = biz.add(orderAddDto);
                    orderIdList.add(orderId);
                }
            }
        }
        if (CollUtil.isNotEmpty(priceOrderList)) {
            //处理新增销售订单颜色金额表信息
            handleBatchAddColorPrice(priceOrderList);
        }

        if (CollUtil.isNotEmpty(orderDetailList)) {
            //处理新增销售订单详情表信息
            handleBatchAddOrderDetail(orderDetailList);
        }
        //新增变更记录
        if (CollUtil.isNotEmpty(orderIdList)) {
            List<Order> orders = biz.queryList(OrderQueryDto.builder().idList(orderIdList).build());
            for (Order order : orders) {
                OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);
                salesOrderHisService.createSalesOrderHis(orderViewDto);

            }
        }

        //更新变更记录
        if (CollUtil.isNotEmpty(batchUpdateOrderList)) {
            for (Order order : batchUpdateOrderList) {
                OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);
                salesOrderHisService.createSalesOrderHis(orderViewDto);
            }
        }

        //订单加数逻辑
//        if (TenantEnum.TONGAN.getCode().equals(tenantId)) {
//            orderAddQuantityService.addOrderAddQuantity(orderList, orderColorPrices);
//        }
        if (!TenantEnum.TONGAN.getCode().equals(tenantId)) {
            //单独同步订单到待排数据
            if (CollUtil.isNotEmpty(saveOrderList)) {
                List<String> tmpOrderIdList = saveOrderList.stream().map(OrderAddDto::getId).toList();
                waitOrderPoolService.syncWaitOrderPoolByOrderIdList(tmpOrderIdList);
            }
        }
    }

    /**
     * 处理新增销售订单详情表信息
     * @param orderDetailList
     */
    private void handleBatchAddOrderDetail(List<OrderDetailsAddDto> orderDetailList) {
        List<String> allEscmIdList = orderDetailList.stream().map(OrderDetailsAddDto::getEscmId).filter(StrUtil::isNotBlank).distinct().toList();
        List<OrderDetails> existOrderDetal = detailsBiz.queryList(OrderDetailsQueryDto.builder().escmIdList(allEscmIdList).build());
        Map<String, OrderDetails> detailMap = null;
        if (CollUtil.isNotEmpty(existOrderDetal)) {
            detailMap = existOrderDetal.stream().collect(Collectors.toMap(i -> i.getEscmId() + i.getArticleNoSuitJoint() + i.getMeasures(), Function.identity()));
        }
        List<OrderDetails> batchDetailUpdateList = new ArrayList<>();
        List<OrderDetailsAddDto> batchDetailAddList = new ArrayList<>();
        for (OrderDetailsAddDto orderDetailsAddDto : orderDetailList) {
            if (CollUtil.isNotEmpty(detailMap) && detailMap.containsKey(orderDetailsAddDto.getEscmId() + orderDetailsAddDto.getArticleNoSuitJoint() + orderDetailsAddDto.getMeasures())) {
                OrderDetails tmpDetail = detailMap.get(orderDetailsAddDto.getEscmId() + orderDetailsAddDto.getArticleNoSuitJoint() + orderDetailsAddDto.getMeasures());
                tmpDetail.setNumber(orderDetailsAddDto.getNumber());
                batchDetailUpdateList.add(tmpDetail);
            } else {
                batchDetailAddList.add(orderDetailsAddDto);
            }
        }
        if (CollUtil.isNotEmpty(batchDetailUpdateList)) {
            detailsBiz.updateBatchById(batchDetailUpdateList);
        }
        if (CollUtil.isNotEmpty(batchDetailAddList)) {
            detailsBiz.batchAdd(orderDetailList);
        }
    }

    /**
     * 处理新增销售订单颜色金额表信息
     * @param priceOrderList
     */
    private void handleBatchAddColorPrice(List<OrderColorPriceAddDto> priceOrderList) {
        List<String> allEscmIdList = priceOrderList.stream().map(OrderColorPriceAddDto::getEscmId).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, OrderColorPrice> existPriceMap = new HashMap<>();
        if (CollUtil.isNotEmpty(allEscmIdList)) {
            List<OrderColorPrice> tmpPriceList = priceBiz.queryList(
                    OrderColorPriceQueryDto.builder().escmIdList(allEscmIdList).build());
            existPriceMap = tmpPriceList.stream()
                    .filter(i -> StrUtil.isNotBlank(i.getEscmId()))
                    .collect(Collectors.toMap(OrderColorPrice::getEscmId, Function.identity(), (a, b) -> a));
        }

        List<OrderColorPriceAddDto> realBatchAddList = new ArrayList<>();
        List<OrderColorPrice> updateOrderPriceList = new ArrayList<>();

        for (OrderColorPriceAddDto orderColorPriceAddDto : priceOrderList) {
            OrderColorPrice existingPrice = existPriceMap.get(orderColorPriceAddDto.getEscmId());
            if (existingPrice == null) {
                realBatchAddList.add(orderColorPriceAddDto);
            } else {
                orderColorPriceAddDto.setId(existingPrice.getId());
                orderColorPriceAddDto.setOrderId(existingPrice.getOrderId());
                updateOrderPriceList.add(OrderColorPriceMapper.INSTANCE.addDto2Entity(orderColorPriceAddDto));
            }
        }

        // 批量操作
        if (CollUtil.isNotEmpty(realBatchAddList)) {
            priceBiz.batchAdd(realBatchAddList);
        }

        if (CollUtil.isNotEmpty(updateOrderPriceList)) {
            priceBiz.updateBatchById(updateOrderPriceList);
        }
    }

    /**
     * 处理订单详情逻辑，根据订单批次不同处理
     * @param orderBatch
     * @param thirdDto
     * @param isSuit
     * @param dataBrandViewDtoMap
     * @param dataSizeViewDtoMap
     * @param tmpOrderAddDto
     * @param tmpPriceAddDto
     * @param oldArticleAndSuitJoint
     * @param detailAddDtoList
     */
    private static void handleDetailsNumByOrderBatch(DataDictionaryDetailViewDto orderBatch, ThirdAiscOrderDto thirdDto, boolean isSuit,
                                                     Map<String, List<DataBrandViewDto>> dataBrandViewDtoMap,
                                                     Map<String, List<DataSizeViewDto>> dataSizeViewDtoMap,
                                                     OrderAddDto tmpOrderAddDto, OrderColorPriceAddDto tmpPriceAddDto,
                                                     Map<String, String> oldArticleAndSuitJoint,
                                                     List<OrderDetailsAddDto> detailAddDtoList, Boolean escmIdSetFlag) {
        // 如果尺码为空或者
        boolean isSuitOrder = (CollUtil.isEmpty(thirdDto.getJinDuDetail()) || !isSuit) &&
                ("初始订单".equals(orderBatch.getDictName()) || "最终订单".equals(orderBatch.getDictName()) || "预下单".equals(orderBatch.getDictName()));
        if (isSuitOrder) {
            if (dataBrandViewDtoMap.containsKey(thirdDto.getBrand())) {
                DataBrandViewDto dataBrandViewDto = dataBrandViewDtoMap.get(thirdDto.getBrand()).get(0);
                if (dataSizeViewDtoMap.containsKey(dataBrandViewDto.getSizeTypeCode())) {
                    List<DataSizeViewDto> dataSizeViewDtos = dataSizeViewDtoMap.get(dataBrandViewDto.getSizeTypeCode());
                    if (CollUtil.isNotEmpty(dataSizeViewDtos)) {
                        for (DataSizeViewDto dataSizeViewDto : dataSizeViewDtos) {
                            OrderDetailsAddDto tmpDetailAddDto = new OrderDetailsAddDto();

                            //这个判断不知道怎么回事，之前写的就这样
                            if (escmIdSetFlag != null && escmIdSetFlag){
                                tmpDetailAddDto.setEscmId(thirdDto.getEscmId());
                            }
                            tmpDetailAddDto.setOrderId(tmpOrderAddDto.getId());
                            tmpDetailAddDto.setStyleId(tmpOrderAddDto.getStyleId());
                            tmpDetailAddDto.setArticleNo(tmpPriceAddDto.getArticleNo());
                            //套装货号标识
                            tmpDetailAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpDetailAddDto.getArticleNo(), tmpPriceAddDto.getArticleNo()));
                            tmpDetailAddDto.setColour(tmpPriceAddDto.getColour());
                            tmpDetailAddDto.setMeasures(dataSizeViewDto.getName());
                            tmpDetailAddDto.setNumber(tmpOrderAddDto.getTotalQuantity() != null ? Long.valueOf(tmpOrderAddDto.getTotalQuantity()) : 0L);
                            detailAddDtoList.add(tmpDetailAddDto);
                        }
                    }
                }
            }
        }
    }

    /**
     * 处理订单明细数量
     * @param thirdDto
     * @param tmpOrderAddDto
     * @param tmpPriceAddDto
     * @param oldArticleAndSuitJoint
     * @param detailAddDtoList
     * @return
     */
    private static boolean isIsSuitAndHandleDetailNumber(ThirdAiscOrderDto thirdDto, OrderAddDto tmpOrderAddDto, OrderColorPriceAddDto tmpPriceAddDto, Map<String, String> oldArticleAndSuitJoint, List<OrderDetailsAddDto> detailAddDtoList,Boolean escmIdSizeGetFlag) {
        boolean isSuit = false; // 是否尺码 这个有些订单会传jinDuDetail 里面有值 但是没有尺码的数据 所有要这个要过滤下
        if (CollUtil.isNotEmpty(thirdDto.getJinDuDetail())) {
            for (ThirdAiscOrderSizeDto sizeDto : thirdDto.getJinDuDetail()) {
                if (sizeDto.getQty() != null && StrUtil.isNotBlank(sizeDto.getSizeCaption())) {
                    if (sizeDto.getQty() != 0) {
                        OrderDetailsAddDto tmpDetailAddDto = new OrderDetailsAddDto();
                        if (!escmIdSizeGetFlag){
                            tmpDetailAddDto.setEscmId(thirdDto.getEscmId());
                        }else {
                            tmpDetailAddDto.setEscmId(sizeDto.getEscmId());
                        }
                        tmpDetailAddDto.setOrderId(tmpOrderAddDto.getId());
                        tmpDetailAddDto.setStyleId(tmpOrderAddDto.getStyleId());
                        tmpDetailAddDto.setArticleNo(tmpPriceAddDto.getArticleNo());
                        //套装货号标识
                        tmpDetailAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpDetailAddDto.getArticleNo(), tmpPriceAddDto.getArticleNo()));
                        tmpDetailAddDto.setColour(tmpPriceAddDto.getColour());
                        tmpDetailAddDto.setMeasures(sizeDto.getSizeCaption());
                        tmpDetailAddDto.setNumber(Long.valueOf(sizeDto.getQty()));
                        detailAddDtoList.add(tmpDetailAddDto);
                        isSuit = true;
                    }
                }
            }
        }
        return isSuit;
    }

    /**
     * 获取品牌基码逻辑
     * @param orderInfoList
     * @param dataBrandViewDtoMap
     * @param dataSizeViewDtoMap
     */
    private void handleGetBrandAndSize(List<ThirdAiscOrderDto> orderInfoList, Map<String, List<DataBrandViewDto>> dataBrandViewDtoMap, Map<String, List<DataSizeViewDto>> dataSizeViewDtoMap) {
        List<String> brandList = orderInfoList.stream().filter(s -> StrUtil.isNotBlank(s.getLarStyleNo())).map(ThirdAiscOrderDto::getBrand).distinct().toList();
        if (CollUtil.isNotEmpty(brandList)) {
            List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().brandNameList(brandList).build());
            if (CollUtil.isNotEmpty(dataBrandViewDtos)) {
                dataBrandViewDtoMap.putAll(dataBrandViewDtos.stream().filter(s -> StrUtil.isNotBlank(s.getBrandName())).collect(Collectors.groupingBy(DataBrandViewDto::getBrandName)));
                List<String> sizeTypeList = dataBrandViewDtos.stream().filter(s -> StrUtil.isNotBlank(s.getSizeTypeCode())).map(DataBrandViewDto::getSizeTypeCode).distinct().toList();
                if (CollUtil.isNotEmpty(sizeTypeList)) {
                    List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().basicSizeFlag(1).sizeTypeList(sizeTypeList).build());
                    if (CollUtil.isNotEmpty(dataSizeViewDtos)) {
                        dataSizeViewDtoMap.putAll(dataSizeViewDtos.stream().filter(s -> StrUtil.isNotBlank(s.getSizeType())).collect(Collectors.groupingBy(DataSizeViewDto::getSizeType)));
                    }
                }
            }
        }
    }

    private Map<String, String> getUnitMap(List<ThirdAiscOrderDto> orderInfoList) {
        List<String> orderUnitList = orderInfoList.stream().map(ThirdAiscOrderDto::getOrderUnit).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, String> unitMap = new HashMap<>();
        if (CollUtil.isNotEmpty(orderUnitList)) {
            unitMap = getUnitStringMap(orderUnitList);
        }
        return unitMap;
    }

    private List<DataReceiveWarehouseViewDto> getWarehouseViewDtoList(List<ThirdAiscOrderDto> orderInfoList) {
        List<String> wareHouseNameList = orderInfoList.stream().map(ThirdAiscOrderDto::getWareHouse).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataReceiveWarehouseViewDto> warehouseViewDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(wareHouseNameList)) {
            warehouseViewDtoList = warehouseClient.queryList(DataReceiveWarehouseQueryDto.builder().nameList(wareHouseNameList).build());
        }
        return warehouseViewDtoList;
    }

    private OrderAddDto getOrderAddDto(DataDictionaryDetailViewDto orderBatch, String season, ThirdAiscOrderDto thirdDto,
                                       ModelViewDto modelViewDto, List<DataReceiveWarehouseViewDto> warehouseViewDtoList,
                                       Map<String, String> unitMap, Map<String, String> orderPropertiesMap) {

        OrderBatchEnum officialOrderBatch = OrderBatchEnum.OFFICIAL_ORDER;
        DataDictionaryDetailViewDto orderBatchDict = ObjectUtil.equals("大货", orderBatch.getDictName()) ?
                DataDictionaryDetailViewDto.builder()
                        .dictCode(officialOrderBatch.getCode())
                        .dictName(officialOrderBatch.getName())
                        .build() : orderBatch;

        OrderAddDto tmpOrderAddDto = new OrderAddDto();
        tmpOrderAddDto.setStyleId(modelViewDto.getId());
        tmpOrderAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        tmpOrderAddDto.setOrderNumber(commonLogic.getOrderNumber(season));
        tmpOrderAddDto.setSourceNumber(thirdDto.getOrderPo());
        tmpOrderAddDto.setEscmId(thirdDto.getEscmId());
        tmpOrderAddDto.setDevelopmentStyleNo(StrUtil.isNotBlank(thirdDto.getSourceMatCode()) ? thirdDto.getSourceMatCode() : modelViewDto.getModelCode());
        tmpOrderAddDto.setItemName(thirdDto.getStyleName());
        tmpOrderAddDto.setOrderName(thirdDto.getOrderName());
        tmpOrderAddDto.setQuickResponseType(thirdDto.getReType());
        tmpOrderAddDto.setSapBusinessType(thirdDto.getSapBusType());
        tmpOrderAddDto.setOrderUnitName(thirdDto.getOrderUnit());
        tmpOrderAddDto.setOrderUnit(unitMap.getOrDefault(thirdDto.getOrderUnit(), ""));
        tmpOrderAddDto.setPlanBusinessCategory(thirdDto.getPlanBusCata());

        //订单属性
        if (CollUtil.isNotEmpty(orderPropertiesMap)) {
            orderPropertiesMap.forEach((code, name) -> {
                tmpOrderAddDto.setOrderAttributeName(thirdDto.getOrderAttrib());
                if (name.equals(thirdDto.getOrderAttrib())) {
                    tmpOrderAddDto.setOrderAttribute(code);
                    tmpOrderAddDto.setOrderAttributeName(name);
                }
            });
        }


        //收货仓
        if (CollUtil.isNotEmpty(warehouseViewDtoList)) {
            for (DataReceiveWarehouseViewDto viewDto : warehouseViewDtoList) {
                tmpOrderAddDto.setWarehouseName(thirdDto.getWareHouse());
                if (viewDto.getName().equals(thirdDto.getWareHouse())) {
                    tmpOrderAddDto.setWarehouseId(viewDto.getId());
                    tmpOrderAddDto.setWarehouseName(viewDto.getName());
                }
            }
        }
        //需求合同交期
        if (StrUtil.isNotBlank(thirdDto.getConfirmContractDate())) {
            LocalDate parse = LocalDate.parse(thirdDto.getConfirmContractDate());
            tmpOrderAddDto.setDeliveryTime(LocalDate.parse(thirdDto.getConfirmContractDate()));
            tmpOrderAddDto.setConfirmContractDate(parse.atStartOfDay());
        }
        tmpOrderAddDto.setOrderTime(getAiscDate(thirdDto.getETime()));
        tmpOrderAddDto.setSource(Source.AISC.getCode());
        //订单批次
        tmpOrderAddDto.setOrderBatch(orderBatchDict.getDictCode());
        tmpOrderAddDto.setOrderBatchName(orderBatchDict.getDictName());
        handleCountryData(thirdDto, tmpOrderAddDto);
        //之后为冗余字段
        //备注
        //tmpOrderAddDto.setMemo(thirdDto.getMemo());
        tmpOrderAddDto.setLarStyleNo(thirdDto.getLarStyleNo());
        if (thirdDto.getTotalQuantity() != null && thirdDto.getTotalQuantity() > 0) {
            tmpOrderAddDto.setTotalQuantity(thirdDto.getTotalQuantity());
        } else if (thirdDto.getEstimateQty() != null && thirdDto.getEstimateQty() > 0) {
            tmpOrderAddDto.setTotalQuantity(thirdDto.getEstimateQty());
        }
        return tmpOrderAddDto;
    }

    private static LocalDate getAiscDate(String time) {
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        //下单时间
        if (StrUtil.isNotBlank(time)) {
            int index = time.indexOf("T");
            if (index > 0) {
                return LocalDate.parse(time.substring(0, time.indexOf("T")));
            } else {
                return LocalDateTime.parse(time, df).toLocalDate();
            }
        }
        return null;
    }

    private void handleCountryData(ThirdAiscOrderDto thirdDto, OrderAddDto tmpOrderAddDto) {
        //国家
        List<String> countryCodeList = Arrays.asList(
                "CN0", "CN1", "CN2", "CN3", "CN4", "CN5"
        );
        if (StringUtils.isBlank(thirdDto.getCountryCode()) ||
                countryCodeList.contains(thirdDto.getCountryCode())) {
            thirdDto.setCountryCode("CN");
        }
        List<DataCountryViewDto> countryViewDtos = dataCountryClient.queryList(DataCountryQueryDto.builder().eqCode(thirdDto.getCountryCode()).build());
        if (CollUtil.isNotEmpty(countryViewDtos)) {
            DataCountryViewDto countryViewDto = countryViewDtos.get(0);
            tmpOrderAddDto.setCountryId(countryViewDto.getId());
            tmpOrderAddDto.setCountryCode(countryViewDto.getCode());
            tmpOrderAddDto.setCountryName(countryViewDto.getName());
        } else {
            throw new CheckedException("找不到国家数据，编号：" + thirdDto.getCountryCode());
        }
    }

    private Map<String, ModelViewDto> getModelViewDtoMap(List<String> modelCodeList, Map<String, String> oldArticleAndSuitJoint) {
        Map<String, ModelViewDto> modelMap;
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
//        List<String> dictCodeList = new ArrayList<>();
//        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
//        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
//            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
//        }

        List<ModelViewDto> modelViewDtoList = modelService.queryModelSimpleList(ModelQueryDto.builder().isReproduceTimes(false).modelCodeList(modelCodeList).build());
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            //同步款式套装标识数据
            modelViewDtoList.forEach(modelView -> modelBomService.splitSuitModelArticle(modelView.getId()));

            //新增根据款号，季度，阶段去重，方式重复导致异常。
            List<ModelViewDto> modelViewDtoListDistinct = modelViewDtoList.stream().collect(Collectors.collectingAndThen(
                    Collectors.toCollection(() -> new TreeSet<>(
                            Comparator.comparing(p -> p.getModelCode() + "-" + p.getQuarterDictionaryDetailCode() + "-" + p.getStageDictionaryDetailCode()))), ArrayList::new));
            modelMap = modelViewDtoListDistinct.stream().collect(Collectors.toMap(i -> i.getModelCode() + "-" + i.getQuarterDictionaryDetailCode() + "-" + i.getStageDictionaryDetailCode(), Function.identity()));


            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtoList.stream().map(ModelViewDto::getId).toList()).build());
            getOldArticleAndSuitJoint(oldArticleAndSuitJoint, modelColourGroups);
        } else {
            throw new CheckedException("款式数据不存在");
        }
        return modelMap;
    }

    private Map<String, ModelViewDto> getModelViewDtoMap(String tenantId, List<String> modelCodeList, Map<String, String> oldArticleAndSuitJoint) {
        Map<String, ModelViewDto> modelMap;
        List<ModelViewDto> modelViewDtoList = modelService.queryModelSimpleList(ModelQueryDto.builder()
                .tenantId(tenantId)
                .isReproduceTimes(false)
                .modelCodeList(modelCodeList).build());
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            //同步款式套装标识数据
            modelViewDtoList.forEach(modelView -> modelBomService.splitSuitModelArticle(modelView.getId()));

            //新增根据款号，季度，阶段去重，方式重复导致异常。
            List<ModelViewDto> modelViewDtoListDistinct = modelViewDtoList.stream().collect(Collectors.collectingAndThen(
                    Collectors.toCollection(() -> new TreeSet<>(
                            Comparator.comparing(p -> p.getModelCode() + "-" + p.getQuarterDictionaryDetailCode() + "-" + p.getStageDictionaryDetailCode()))), ArrayList::new));
            modelMap = modelViewDtoListDistinct.stream().collect(Collectors.toMap(i -> i.getModelCode() + "-" + i.getQuarterDictionaryDetailCode() + "-" + i.getStageDictionaryDetailCode(), Function.identity()));


            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                    .modelIdList(modelViewDtoList.stream().map(ModelViewDto::getId).toList()).build());
            getOldArticleAndSuitJoint(oldArticleAndSuitJoint, modelColourGroups);
        } else {
            throw new CheckedException("款式数据不存在");
        }
        return modelMap;
    }

    private void getOldArticleAndSuitJoint(Map<String, String> oldArticleAndSuitJoint, List<ModelColourGroup> modelColourGroups) {
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            Map<String, Set<String>> setMap = modelColourGroups.stream().filter(s -> StrUtil.isNotBlank(s.getOldArticleNo())).collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo, Collectors.mapping(ModelColourGroup::getColourArticleNo, Collectors.toSet())));
            setMap.forEach((oldArticleNo, colourSet) -> oldArticleAndSuitJoint.put(oldArticleNo, String.join(",", colourSet)));
        }
    }


    /**
     * 批量导入订单
     *
     * @param file 文件
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void importExcel(MultipartFile file) {
        InputStream fileInputStream;
        try {
            fileInputStream = file.getInputStream();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }
        ImportParams params = new ImportParams();
        params.setStartSheetIndex(1);
        params.setTitleRows(1);
        params.setHeadRows(4);
        params.setStartRows(3);
        List<Map<String, Object>> excelMap;
        try {
            excelMap = ExcelImportUtil.importExcel(fileInputStream, Map.class, params);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }
        if (CollUtil.isEmpty(excelMap)) {
            throw new ServiceException("表格内无数据, 请查验");
        }
        resolveMapAndSave(excelMap);
    }

    @Override
    public void exportOrder(OrderQueryDto queryOrderDto, HttpServletResponse response) {
        //只能单品牌导出
        if (StrUtil.isBlank(queryOrderDto.getBrandId())) {
            throw new ServiceException("请传入品牌条件,只能是单品牌查询导出");
        }
        //1、查询订单基础信息
        if (!initQuery(queryOrderDto)) {
            throw new ServiceException("查询不到订单信息");
        }
        List<Order> orders = biz.queryList(queryOrderDto);
        if (CollUtil.isEmpty(orders)) {
            throw new ServiceException("查询不到订单信息");
        }
        String brand = "";
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(queryOrderDto.getBrandId());
        if (ObjectUtil.isNotEmpty(dataBrandViewDto)) {
            brand = dataBrandViewDto.getBrandName();
        }

        //获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        //查询订单号
        List<String> orderIdList = orders.stream().map(Order::getId).toList();

        Map<String, Model> modelMap = new HashMap<>();
        List<String> modelIdList = orders.stream().map(Order::getStyleId).distinct().toList();
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelList)) {
            modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }

        //尺码
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelSizeList)) {
            headList.add(new ExcelExportEntity("款号", "modelCode"));
            headList.add(new ExcelExportEntity("货号", "articleNo"));
            headList.add(new ExcelExportEntity("工厂", "developDictionaryDetailName"));
            headList.add(new ExcelExportEntity("客户", "customerName"));
            headList.add(new ExcelExportEntity("阶段", "stageDictionaryDetailName"));
            headList.add(new ExcelExportEntity("订单批次", "orderBatchName"));
            headList.add(new ExcelExportEntity("品牌", "brandName"));
            headList.add(new ExcelExportEntity("国家", "countryName"));
            headList.add(new ExcelExportEntity("季度", "quarterDictionaryDetailName"));
            headList.add(new ExcelExportEntity("交货日期", "deliveryTime"));
            headList.add(new ExcelExportEntity("订单属性", "orderAttributeName"));
            headList.add(new ExcelExportEntity("单价", "price"));
            headList.add(new ExcelExportEntity("销售单位", "orderUnitName"));

            List<String> sizeList = modelSizeList.stream().map(ModelSize::getDataSizeName).distinct().toList();
            for (String size : sizeList) {
                headList.add(new ExcelExportEntity(size, size));
            }
        }

        //2、查询订单金额信息
        List<OrderColorPrice> colorPrices = priceBiz.queryList(OrderColorPriceQueryDto.builder().orderIdList(orderIdList).build());
        Map<String, OrderColorPrice> colorPricesOrderIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(colorPrices)) {
            colorPricesOrderIdMap = colorPrices.stream().collect(Collectors.toMap(OrderColorPrice::getOrderId, Function.identity(), (k1, k2) -> k2));
        }

        //3、查询订单详细信息
        Map<String, List<OrderDetails>> orderDetailsGroupMap = new HashMap<>();
        List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
        if (CollUtil.isNotEmpty(orderDetails)) {
            orderDetailsGroupMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
        }

        //处理集合数据
        List<Map<String, Object>> datas = handleData(orders, modelMap, colorPricesOrderIdMap, orderDetailsGroupMap);

        try {
            ExportParams exportParams = new ExportParams("销售订单导出", "销售订单导出");
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            // 设置响应头
            String fileName = brand + "_销售订单导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ex) {
            }

        }
    }

    /**
     * 根据订单id 查询订单及款式信息
     *
     * @param id
     * @return
     */
    @Override
    public ModelAndOrderViewDto queryOrderAndModelById(String id) {
        Order order = biz.queryById(id);
        if (Objects.isNull(order)) {
            return null;
        }
        ModelAndOrderViewDto modelAndOrderViewDto = new ModelAndOrderViewDto();

        if (StrUtil.isNotBlank(order.getStyleId())) {
            Model model = modelBiz.queryById(order.getStyleId());

            // 响应数据初始化
            viewOrderAndModel(order, model, modelAndOrderViewDto);
        } else {
            // 响应数据初始化
            viewOrderAndModel(order, null, modelAndOrderViewDto);
        }
        return modelAndOrderViewDto;
    }

    /**
     * 将订单同步到sap
     *
     * @param orderQueryDto 订单查询dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean syncOrderToSap(OrderQueryDto orderQueryDto) {
        if (CollUtil.isEmpty(orderQueryDto.getIdList())) {
            throw new CheckedException("请选择订单");
        }
        //获取所有订单信息
        List<Order> orders = biz.queryList(OrderQueryDto.builder().idList(orderQueryDto.getIdList()).build());
        Map<String, Order> orderMap = null;
        Map<String, Model> modelMap = null;
        if (CollUtil.isNotEmpty(orders)) {
            orderMap = orders.stream().collect(Collectors.toMap(Order::getId, Function.identity()));
            List<String> modelIdList = orders.stream().map(Order::getStyleId).distinct().toList();
            if (CollUtil.isNotEmpty(modelIdList)) {
                List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
                if (CollUtil.isNotEmpty(models)) {
                    modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
                }
            }
        }
        // 获取单位信息
        Map<String, DataUnitViewDto> dataUnitViewDtoMap = new HashMap<>();
        List<DataUnitViewDto> dataUnitViewDtos = unitClient.queryUnitList(DataUnitQueryDto.builder().build());
        if (CollUtil.isNotEmpty(dataUnitViewDtos)) {
            dataUnitViewDtoMap = dataUnitViewDtos.stream().collect(Collectors.toMap(DataUnitViewDto::getId, Function.identity()));
        }
        Map<String, DataCustomerViewDto> customerMap = getCustomerMap(orders);
        //获取所有色组信息
        List<OrderColorPrice> orderColorPrices = priceBiz.queryList(OrderColorPriceQueryDto.builder().orderIdList(orderQueryDto.getIdList()).build());
        //获取所有尺码信息
        List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderQueryDto.getIdList()).build());
        Map<String, List<OrderDetails>> detailMap = null;
        if (CollUtil.isNotEmpty(orderDetails)) {
            detailMap = orderDetails.stream().collect(Collectors.groupingBy(i -> i.getOrderId() + "-" + i.getArticleNo()));
        }
        checkOrderData(orders, modelMap);

        List<ThirdSapSyncOrderParam> paramList = getThirdSapSyncOrderParams(orderColorPrices, orderMap, customerMap, modelMap, detailMap, dataUnitViewDtoMap);
        if (CollUtil.isNotEmpty(paramList)) {
            List<ThirdSapSyncOrderDto> returnList = thirdSapClient.syncOrder(paramList);
            if (CollUtil.isEmpty(returnList)) {
                throw new CheckedException("同步订单失败");
            }
            Map<String, ThirdSapSyncOrderDto> returnMap = returnList.stream().collect(Collectors.toMap(i -> i.getMesVbeln() + "-" + i.getMesVbelp(), Function.identity()));
            //将回写数据落库
            List<OrderColorPrice> updateList = getOrderColorPrices(orderColorPrices, orderMap, returnMap);
            if (CollUtil.isNotEmpty(updateList)) {
                priceBiz.updateBatchById(updateList);
            }
        }
        return true;
    }

    /**
     * 订单批量审核
     *
     * @param auditBatchVo 订单批量审核VO
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void orderAuditBatch(OrderAuditBatchVo auditBatchVo) {
        if (auditBatchVo.getAuditFlag() == null) {
            throw new CheckedException("审核标识不能为空");
        }
        //1.获取所有订单信息
        List<Order> orders = biz.queryList(OrderQueryDto.builder().idList(auditBatchVo.getIdList()).build());
        if (CollUtil.isEmpty(orders)) {
            throw new CheckedException("销售订单信息不存在");
        }
        //订单审核状态校验
        List<Order> checkAuditFlagList = orders.stream().filter(i -> auditBatchVo.getAuditFlag().equals(i.getAuditStatus())).toList();
        if (CollUtil.isNotEmpty(checkAuditFlagList)) {
            if (auditBatchVo.getAuditFlag()) {
                throw new CheckedException("存在已审核的单据:" + checkAuditFlagList.stream().map(Order::getOrderNumber).toList() + " 请重新选择后提交");
            }
            throw new CheckedException("存在未审核的单据:" + checkAuditFlagList.stream().map(Order::getOrderNumber).toList() + " 请重新选择后提交");
        }

        //2.遍历订单信息，设置审核状态和审核人信息
        if (!auditBatchVo.getAuditFlag()) {
            // 校验裁剪指令单 如果已经创建 就不允许反审
            this.verifyInstructSettingOrders(orders);

            orders.forEach(order -> {
                //反审动作
                order.setAuditStatus(Boolean.FALSE);
                order.setProductNumber(null);
                order.setAuditor(null);
                order.setAuditName(null);
                order.setAuditTime(null);
            });

            orders.forEach(order -> this.removeProductOrderForAuditBack(order.getId()));
        }


        //3.批量更新订单信息
        biz.updateBatchById(orders);

        //4. 订单审核后生成生产订单
        if (auditBatchVo.getAuditFlag()) {
            List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(auditBatchVo.getIdList()).build());
            if (CollUtil.isEmpty(orderDetails)) {
                throw new ServiceException("请先维护所选销售订单的尺码明细");
            }
            Map<String, List<OrderDetails>> detailMap = orderDetails.stream()
                    .filter(f -> ObjUtil.isNotNull(f.getOrderId()) && ObjUtil.isNotNull(f.getMeasures()) && ObjUtil.isNotNull(f.getNumber()))
                    .collect(Collectors.groupingBy(OrderDetails::getOrderId));
            for (Order order : orders) {
                if (!detailMap.containsKey(order.getId())) {
                    throw new ServiceException(StrUtil.format("请先维护销售订单【{}】的尺码明细", order.getOrderNumber()));
                }
            }

            productionOrderService.updateProductionOrder(orders);
        }

        //5.记录审批记录
        orderAuditHisService.addAuditRecord(auditBatchVo.getIdList(), auditBatchVo.getAuditFlag());
    }

    // 校验裁剪指令单
    private void verifyInstructSettingOrders(List<Order> orders) {
        List<String> productOrderId = orders.stream().map(Order::getId).toList();
        List<OrderProductionLink> productionOrder = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder().orderIdList(productOrderId).build());
        if (CollUtil.isEmpty(productionOrder)) {
            return;
        }

        List<String> productionOrderIdList = productionOrder.stream().map(OrderProductionLink::getProductionOrderId).filter(Objects::nonNull).distinct().toList();
        if (CollUtil.isEmpty(productionOrderIdList)) {
            return;
        }

        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().productionOrderIdList(productionOrderIdList).build());
        if (CollUtil.isNotEmpty(instructSettingOrders)) {
            throw new CheckedException("下游开始裁剪，禁止反审核");
        }
    }

    @Override
    public void getEscmId(OrderGetEscmIdPostVo postVo) {
        //获取参数的中文
        List<DataDictionaryDetailViewDto> dictDetailList = detailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCodeList(CollUtil.toList(SelectDataSource.ORDER_BATCH.getCode(),
                SelectDataSource.DEVELOPMENT_PHASE.getCode(), SelectDataSource.QUARTER.getCode(),
                SelectDataSource.ORDER_PROPERTIES.getCode(), SelectDataSource.SALES_TYPE.getCode())).build());
        if (CollUtil.isEmpty(dictDetailList)) {
            throw new CheckedException("获取字典数据错误，请联系管理员");
        }
        //季度
        DataDictionaryDetailViewDto quarter = useDictMapGetData(dictDetailList, SelectDataSource.QUARTER.getCode(), postVo.getQuarter());
        if (ObjectUtil.isEmpty(quarter)) {
            throw new CheckedException("季度匹配失败，无法同步数据");
        }
        //阶段
        DataDictionaryDetailViewDto stage = useDictMapGetData(dictDetailList, SelectDataSource.DEVELOPMENT_PHASE.getCode(), postVo.getStage());
        if (ObjectUtil.isEmpty(stage)) {
            throw new CheckedException("阶段匹配失败，无法同步数据");
        }
        //调用同步接口
        List<ThirdEscmBulkGarmentProgressDetailsDto> detailsDtoList;
        detailsDtoList = thirdEScmClient.getBulkGarmentProgressDetails(ThirdEscmBulkGarmentProgressDetailQueryDto.builder()
                .Season(quarter.getDictName())
                .Stage(stage.getDictName())
                .StyleNo(postVo.getModelCode())
                .build());
        if (detailsDtoList == null || detailsDtoList.isEmpty()) {
            throw new CheckedException("获取不到大货成衣进度详情");
        }

        List<String> saleNumberList = detailsDtoList.stream().map(ThirdEscmBulkGarmentProgressDetailsDto::getSaleNumber).distinct().toList();
        List<String> packageSaleList = detailsDtoList.stream().map(ThirdEscmBulkGarmentProgressDetailsDto::getPackageSale).distinct().toList();

        List<Order> orders = biz.queryList(OrderQueryDto.builder().saleNumList(saleNumberList).salePackageList(packageSaleList).build());
        if (CollUtil.isEmpty(orders)) {
            throw new CheckedException("未找到对应的销售订单");
        }
        List<String> orderIdList = orders.stream().map(Order::getId).distinct().toList();
        Map<String, List<OrderColorPrice>> colorMap = null;
        Map<String, List<OrderDetails>> detailMap = null;
        List<Order> batchOrderUpdateList = new ArrayList<>();
        List<OrderColorPrice> batchColorUpdateList = new ArrayList<>();
        List<OrderDetails> batchDetailsList = new ArrayList<>();
        Map<String, Order> orderMap = orders.stream().collect(Collectors.toMap(i -> i.getSaleNum() + i.getSalePackage() + i.getOrderBatchName(), Function.identity(), (key1, key2) -> key1));
        //获取订单颜色表
        List<OrderColorPrice> orderColorPriceList = priceBiz.queryList(OrderColorPriceQueryDto.builder().orderIdList(orderIdList).build());
        if (CollUtil.isNotEmpty(orderColorPriceList)) {
            colorMap = orderColorPriceList.stream().collect(Collectors.groupingBy(OrderColorPrice::getOrderId));
        }
        //获取尺码表
        List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
        if (CollUtil.isNotEmpty(orderDetails)) {
            detailMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
        }
        for (ThirdEscmBulkGarmentProgressDetailsDto progressDetailsDto : detailsDtoList) {
            //获取escm源id并更新到订单中
            getEscmIdUpdateDetail(progressDetailsDto, orderMap, batchOrderUpdateList, colorMap, batchColorUpdateList, detailMap, batchDetailsList);
        }
        if (CollUtil.isNotEmpty(batchOrderUpdateList)) {
            biz.updateBatchById(batchOrderUpdateList);
        }
        if (CollUtil.isNotEmpty(batchColorUpdateList)) {
            priceBiz.updateBatchById(batchColorUpdateList);
        }
        if (CollUtil.isNotEmpty(batchDetailsList)) {
            detailsBiz.updateBatchById(batchDetailsList);
        }


    }

    private static void getEscmIdUpdateDetail(ThirdEscmBulkGarmentProgressDetailsDto progressDetailsDto, Map<String, Order> orderMap, List<Order> batchOrderUpdateList, Map<String, List<OrderColorPrice>> colorMap, List<OrderColorPrice> batchColorUpdateList, Map<String, List<OrderDetails>> detailMap, List<OrderDetails> batchDetailsList) {
        if (CollUtil.isNotEmpty(orderMap) && orderMap.containsKey(progressDetailsDto.getSaleNumber() + progressDetailsDto.getPackageSale() + progressDetailsDto.getOrderBatch())) {
            Order order = orderMap.get(progressDetailsDto.getSaleNumber() + progressDetailsDto.getPackageSale());
            if (StrUtil.isNotBlank(order.getEscmId())) {
                return;
            }
            order.setEscmId(progressDetailsDto.getEscmId());
            batchOrderUpdateList.add(order);

            if (CollUtil.isNotEmpty(colorMap) && colorMap.containsKey(order.getId())) {
                List<OrderColorPrice> orderColorPrices = colorMap.get(order.getId());
                for (OrderColorPrice orderColorPrice : orderColorPrices) {
                    orderColorPrice.setEscmId(progressDetailsDto.getEscmId());
                    batchColorUpdateList.add(orderColorPrice);
                }
            }

            //订单详情新增数据处理
            escmIdUpdateDetailBatchDetailsListAdd(progressDetailsDto, detailMap, batchDetailsList, order);

        }
    }

    /**
     * 订单详情新增数据处理
     * @param progressDetailsDto
     * @param detailMap
     * @param batchDetailsList
     * @param order
     */
    private static void escmIdUpdateDetailBatchDetailsListAdd(ThirdEscmBulkGarmentProgressDetailsDto progressDetailsDto, Map<String, List<OrderDetails>> detailMap, List<OrderDetails> batchDetailsList, Order order) {
        if (CollUtil.isNotEmpty(progressDetailsDto.getJinDuDetail())) {
            List<OrderDetails> tmpDetailList = null;
            if (CollUtil.isNotEmpty(detailMap) && detailMap.containsKey(order.getId())) {
                tmpDetailList = detailMap.get(order.getId());
            }
            for (ThirdEscmJinDuDetailDto jinduDto : progressDetailsDto.getJinDuDetail()) {
                if (StrUtil.isBlank(jinduDto.getStyleNum())) {
                    continue;
                }
                jinduDto.setStyleNum(StrUtil.removeAll(jinduDto.getStyleNum(), '-'));
                if (CollUtil.isNotEmpty(tmpDetailList)) {
                    List<OrderDetails> checkDetailList = tmpDetailList.stream().filter(i -> i.getMeasures().equals(jinduDto.getSizeCaption()) && i.getArticleNoSuitJoint().equals(jinduDto.getStyleNum())).toList();
                    if (CollUtil.isNotEmpty(checkDetailList)) {
                        for (OrderDetails details : checkDetailList) {
                            details.setEscmId(jinduDto.getEscmId());
                            batchDetailsList.add(details);
                        }
                    }
                }
            }
        }
    }

    private static List<OrderColorPrice> getOrderColorPrices(List<OrderColorPrice> orderColorPrices, Map<String, Order> orderMap, Map<String, ThirdSapSyncOrderDto> returnMap) {
        List<OrderColorPrice> updateList = new ArrayList<>();
        for (OrderColorPrice price : orderColorPrices) {
            if (CollUtil.isNotEmpty(orderMap) && orderMap.containsKey(price.getOrderId())) {
                Order tmpOrder = orderMap.get(price.getOrderId());
                if (CollUtil.isNotEmpty(returnMap) && returnMap.containsKey(tmpOrder.getOrderNumber() + "-" + price.getArticleNo().charAt(price.getArticleNo().length() - 1))) {
                    ThirdSapSyncOrderDto tmpThird = returnMap.get(tmpOrder.getOrderNumber() + "-" + price.getArticleNo().charAt(price.getArticleNo().length() - 1));
                    price.setUplid(tmpThird.getUplid());
                    price.setLineId(tmpThird.getLineid());
                    price.setVbeln(tmpThird.getVbeln());
                    price.setPosnr(tmpThird.getPosnr());
                    updateList.add(price);
                }
            }
        }
        return updateList;
    }

    private Map<String, DataCustomerViewDto> getCustomerMap(List<Order> orders) {
        Map<String, DataCustomerViewDto> customerMap = null;
        if (CollUtil.isNotEmpty(orders)) {
            //客户与送达方
            List<String> allCustomerId = new ArrayList<>(orders.stream().map(Order::getCustomerId).distinct().toList());
            allCustomerId.addAll(orders.stream().map(Order::getServiceCustomerId).distinct().toList());
            if (CollUtil.isNotEmpty(allCustomerId)) {
                List<DataCustomerViewDto> customerList = customerClient.queryList(DataCustomerQueryDto.builder().idList(allCustomerId).build());
                if (CollUtil.isNotEmpty(customerList)) {
                    customerMap = customerList.stream().collect(Collectors.toMap(DataCustomerViewDto::getId, Function.identity()));
                }
            }
        }
        return customerMap;
    }

    private List<ThirdSapSyncOrderParam> getThirdSapSyncOrderParams(List<OrderColorPrice> orderColorPrices, Map<String, Order> orderMap, Map<String, DataCustomerViewDto> customerMap,
                                                                    Map<String, Model> modelMap, Map<String, List<OrderDetails>> detailMap, Map<String, DataUnitViewDto> dataUnitViewDtoMap) {
        List<ThirdSapSyncOrderParam> paramList = new ArrayList<>();
        if (CollUtil.isEmpty(orderColorPrices)) {
            return paramList;
        }
        for (OrderColorPrice orderColorPrice : orderColorPrices) {
            ThirdSapSyncOrderParam tmpParam = new ThirdSapSyncOrderParam();
            if (CollUtil.isNotEmpty(orderMap) && orderMap.containsKey(orderColorPrice.getOrderId())) {
                fillOrderData(orderMap, customerMap, orderColorPrice, tmpParam, dataUnitViewDtoMap);
            }
            if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(orderColorPrice.getStyleId())) {
                handleModelData(modelMap, orderColorPrice, tmpParam);
            }

            if (CollUtil.isNotEmpty(detailMap) && detailMap.containsKey(orderColorPrice.getOrderId() + "-" + orderColorPrice.getArticleNo())) {
                fillDetailData(detailMap, orderColorPrice, tmpParam);
            }
            tmpParam.setMatnr(orderColorPrice.getArticleNo());
            tmpParam.setMesVbelp(String.valueOf(orderColorPrice.getArticleNo().charAt(orderColorPrice.getArticleNo().length() - 1)));
            tmpParam.setFshMgAt1(orderColorPrice.getArticleNo());
            tmpParam.setAuart(OrderType.Z021.getCode());
            tmpParam.setWerks(LoginHelper.getTenantId());
            tmpParam.setVtweg(String.valueOf(10));
            tmpParam.setSpart(SpartType.SPART_FZ.getCode());
            tmpParam.setUmson("");
            //非免费行项目，必须填写，固定为Z001
            tmpParam.setKschl("Z001");
            tmpParam.setWaers("CNY");

            // 获取基础信息配置里面的数据
            List<BasicInfoConfigDto> basicInfoConfigDtos = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.SAPDATA.getCode());
            if (CollUtil.isNotEmpty(basicInfoConfigDtos)) {
                basicInfoConfigDtos.stream().filter(i -> LoginHelper.getTenantId().equals(i.getName()))
                        .findFirst()
                        .ifPresent(basicInfoConfigDto -> tmpParam.setVkorg(basicInfoConfigDto.getExdStr1()));
            }

            // 存在sap销售订单号 则走更新 否则走新增
            if (StrUtil.isNotBlank(orderColorPrice.getVbeln()) || StrUtil.isNotBlank(orderColorPrice.getPosnr())) {
                tmpParam.setVbelnCr(orderColorPrice.getVbeln());
                tmpParam.setPosnrCr(orderColorPrice.getPosnr());
                tmpParam.setType("U");
            } else {
                tmpParam.setType("I");
            }

            tmpParam.setKbetr(orderColorPrice.getPrice() == null ? BigDecimal.ZERO.toPlainString() : orderColorPrice.getPrice().toPlainString());
            paramList.add(tmpParam);
        }
        return paramList;
    }

    private void handleModelData(Map<String, Model> modelMap, OrderColorPrice orderColorPrice, ThirdSapSyncOrderParam tmpParam) {
        Model tmpModel = modelMap.get(orderColorPrice.getStyleId());
        tmpParam.setFshMgAt1(tmpModel.getModelCode());
        tmpParam.setZstage(tmpModel.getStageDictionaryDetailCode());
        tmpParam.setKvgr2(KvgrBrandType.getNameByCode(commonLogic.brandToSapBrand(tmpModel.getBrandName())));
        tmpParam.setKvgr22(KvgrSizeType.getNameByCode(commonLogic.brandToBrandSize(tmpModel.getBrandName())));
        if (StrUtil.isNotBlank(tmpModel.getStageDictionaryDetailName())) {
            if (tmpModel.getStageDictionaryDetailName().contains("补单")) {
                tmpParam.setKvgr1(KvgrOrderType.KVGRORDER_BDDD.getCode());
            } else if (tmpModel.getStageDictionaryDetailName().contains("补款")) {
                tmpParam.setKvgr1(KvgrOrderType.KVGRORDER_BKDD.getCode());
            } else {
                tmpParam.setKvgr1(KvgrOrderType.KVGRORDER_DHDD.getCode());
            }
        }
    }

    private void fillDetailData(Map<String, List<OrderDetails>> detailMap, OrderColorPrice orderColorPrice, ThirdSapSyncOrderParam tmpParam) {
        List<OrderDetails> tmpOrderDetails = detailMap.get(orderColorPrice.getOrderId() + "-" + orderColorPrice.getArticleNo());
        if (CollUtil.isNotEmpty(tmpOrderDetails)) {
            tmpParam.setKwmeng(String.valueOf(tmpOrderDetails.stream().mapToLong(OrderDetails::getNumber).sum()));
            for (OrderDetails orderDetail : tmpOrderDetails) {
                //获取属性
                String title = commonLogic.brandSizeToSapSizeTitle(tmpParam.getKvgr22(), orderDetail.getMeasures());
                if (StrUtil.isNotBlank(title)) {
                    title = StrUtil.upperFirst(title.toLowerCase());
                    ReflectUtil.invoke(tmpParam, "set" + title, String.valueOf(orderDetail.getNumber()));
                }
            }
        }
    }

    private static void fillOrderData(Map<String, Order> orderMap, Map<String, DataCustomerViewDto> customerMap,
                                      OrderColorPrice orderColorPrice, ThirdSapSyncOrderParam tmpParam, Map<String, DataUnitViewDto> dataUnitViewDtoMap) {
        Order order = orderMap.get(orderColorPrice.getOrderId());
        tmpParam.setMesVbeln(order.getOrderNumber());
        tmpParam.setZnation(order.getCountryCode());
        tmpParam.setBstnk(order.getCustomerExample());
        tmpParam.setIhrezE(order.getOrderBatchName());
        if (StrUtil.isNotBlank(order.getOrderBatchName())) {
            if ("预下单".equals(order.getOrderBatchName())) {
                tmpParam.setKvgr3(KvgrBatchType.KVGR_BATCH_YDD.getCode());
            } else if ("初始订单".equals(order.getOrderBatchName())) {
                tmpParam.setKvgr3(KvgrBatchType.KVGR_BATCH_CDD.getCode());
            } else if ("正式订单".equals(order.getOrderBatchName())) {
                tmpParam.setKvgr3(KvgrBatchType.KVGR_BATCH_ZZD.getCode());
            }
        }
//        tmpParam.setKvgr1(order.getOrderBatch());
//        tmpParam.setVrkme(order.getOrderUnitName());
        if (dataUnitViewDtoMap.containsKey(order.getOrderUnit())) {
            DataUnitViewDto dataUnitViewDto = dataUnitViewDtoMap.get(order.getOrderUnit());
            tmpParam.setVrkme(dataUnitViewDto.getCode());
        }
        tmpParam.setAudat(LocalDateTimeUtil.format(order.getCreateTime().toLocalDate(), "yyyyMMdd"));
        if (order.getDeliveryTime() != null) {
            tmpParam.setEdatu(LocalDateTimeUtil.format(order.getDeliveryTime(), "yyyyMMdd"));
        }
        if (CollUtil.isNotEmpty(customerMap) && customerMap.containsKey(order.getCustomerId())) {
            tmpParam.setKunnr(customerMap.get(order.getCustomerId()).getCode());
        }
        if (CollUtil.isNotEmpty(customerMap) && customerMap.containsKey(order.getServiceCustomerId())) {
            tmpParam.setKunwe(customerMap.get(order.getServiceCustomerId()).getCode());
        }
    }

    private static void checkOrderData(List<Order> orders, Map<String, Model> modelMap) {
        List<String> checkList = new ArrayList<>();
        if (CollUtil.isNotEmpty(orders)) {
            for (Order order : orders) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(order.getStyleId())) {
                    Model tmpModel = modelMap.get(order.getStyleId());
                    if ("小笑牛".equals(tmpModel.getBrandName()) || "迪桑特-大货".equals(tmpModel.getBrandName())) {
                        checkList.add(order.getOrderNumber());
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(checkList)) {
            throw new CheckedException("品牌小笑牛、迪桑特-大货业务已取消，不能同步到sap，请检查以下订单：" + String.join(",", checkList));
        }
    }


    @Override
    public PageInfo<OrderViewDto> transferModelCode(OrderQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }
        if (StrUtil.isNotBlank(queryDto.getTransferArticleNo())) {
            String[] transferArticleNo = queryDto.getTransferArticleNo().split("_");
            queryDto.setId(transferArticleNo[2]);
        }

        PageInfo<OrderViewDto> pageInfo = biz.queryOrderPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        checkCanBeModify(pageInfo.getList(), Boolean.FALSE);
        Set<String> modelCodeSet = new HashSet<>();
        List<OrderViewDto> orderViewDtos = pageInfo.getList()
                .stream().filter(i -> StrUtil.isNotBlank(i.getModelCode()) && modelCodeSet.add(i.getModelCode())).collect(Collectors.toList());

//        for (OrderViewDto orderViewDto : orderViewDtos) {
//            //orderViewDto.getOrderNumber()+"_"+
//            orderViewDto.setModelCode(orderViewDto.getModelCode());
//        }


        return new PageInfo<>(orderViewDtos);
    }


    /**
     * MRP计算款式信息数据初始化
     *
     * @param order
     * @param model
     */
    private void viewOrderAndModel(Order order, Model model, ModelAndOrderViewDto modelAndOrderViewDto) {

        if (model != null) {
            modelAndOrderViewDto.setModelId(model.getId());
            modelAndOrderViewDto.setModelCode(model.getModelCode());
            modelAndOrderViewDto.setStyleClassifyName(model.getStyleClassifyName());
            modelAndOrderViewDto.setBrandName(model.getBrandName());
            modelAndOrderViewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
            modelAndOrderViewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            modelAndOrderViewDto.setKnitWovenDictionaryDetailName(model.getKnitWovenDictionaryDetailName());
            modelAndOrderViewDto.setBusinessPieceName(model.getBusinessPieceName());
            modelAndOrderViewDto.setSeriesName(model.getSeriesName());
            modelAndOrderViewDto.setTopicName(model.getTopicName());
            modelAndOrderViewDto.setStoryPack(model.getStoryPack());
            modelAndOrderViewDto.setListTime(model.getListTime());

            //款式图片记录
            List<WorkFile> workFileList = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode()).eqLinkId(model.getId()).build());
            if (CollUtil.isNotEmpty(workFileList)) {
                List<String> workFileUrlList = workFileList.stream().map(WorkFile::getUrl).toList();
                modelAndOrderViewDto.setImgUrlList(workFileUrlList);
            }

        }
        modelAndOrderViewDto.setOrderUnit(order.getOrderUnit());
        modelAndOrderViewDto.setTotalQuantity(order.getTotalQuantity());
        modelAndOrderViewDto.setSaleType(order.getSaleType());
        modelAndOrderViewDto.setOrderAttribute(order.getOrderAttribute());
        modelAndOrderViewDto.setWarehouseName(order.getWarehouseName());
        modelAndOrderViewDto.setLarFactory(order.getLarFactory());
        modelAndOrderViewDto.setCountryName(order.getCountryName());
        modelAndOrderViewDto.setCountryCode(order.getCountryCode());
        modelAndOrderViewDto.setCustomerName(order.getCustomerName());
        modelAndOrderViewDto.setServiceCustomerName(order.getServiceCustomerName());
        modelAndOrderViewDto.setCustomerExample(order.getCustomerExample());
        modelAndOrderViewDto.setSource(order.getSource());
        modelAndOrderViewDto.setOrderTime(order.getOrderTime());
        modelAndOrderViewDto.setOpenDate(order.getOpenDate());
        modelAndOrderViewDto.setConfirmContractDate(order.getConfirmContractDate());
        modelAndOrderViewDto.setFreeFlag(order.getFreeFlag() ? "是" : "否");
        modelAndOrderViewDto.setOrderType(order.getOrderBatchName());
    }

    private List<Map<String, Object>> handleData(List<Order> orders, Map<String, Model> modelMap, Map<String, OrderColorPrice> colorPricesOrderIdMap, Map<String, List<OrderDetails>> orderDetailsGroupMap) {
        //循环处理订单数据
        //先填充对应的尺码类型
        List<Map<String, Object>> datas = new LinkedList<>();

        for (Order order : orders) {

            HashMap<String, Object> hashMap = new HashMap<>();

            //款号
            if (CollUtil.isNotEmpty(modelMap)) {
                Model model = modelMap.get(order.getStyleId());
                //款号
                String modelCode = model.getModelCode();
                hashMap.put("modelCode", modelCode);
                //季度
                String quarterDictionaryDetailName = model.getQuarterDictionaryDetailName();
                hashMap.put("quarterDictionaryDetailName", quarterDictionaryDetailName);

                //阶段
                String stageDictionaryDetailName = model.getStageDictionaryDetailName();
                hashMap.put("stageDictionaryDetailName", stageDictionaryDetailName);

                //品牌
                String brandName = model.getBrandName();
                hashMap.put("brandName", brandName);

                //工厂
                String developDictionaryDetailName = model.getDevelopDictionaryDetailName();
                hashMap.put("developDictionaryDetailName", developDictionaryDetailName);
            }


            //货号单价
            //订单id
            String orderId = order.getId();
            OrderColorPrice orderColorPrice = colorPricesOrderIdMap.get(orderId);
            if (ObjectUtil.isNotEmpty(orderColorPrice)) {
                //货号
                String articleNo = orderColorPrice.getArticleNo();
                hashMap.put("articleNo", articleNo);

                //单价
                BigDecimal price = orderColorPrice.getPrice();
                hashMap.put("price", price);
            }


            //订单属性
            String orderAttributeName = order.getOrderAttributeName();
            hashMap.put("orderAttributeName", orderAttributeName);

            //订单批次
            String orderBatchName = order.getOrderBatchName();
            hashMap.put("orderBatchName", orderBatchName);

            //销售单位
            String orderUnitName = order.getOrderUnitName();
            hashMap.put("orderUnitName", orderUnitName);

            //国家
            String countryName = order.getCountryName();
            hashMap.put("countryName", countryName);

            //交货日期
            LocalDate deliveryTime = order.getDeliveryTime();
            hashMap.put("deliveryTime", deliveryTime == null ? "" : deliveryTime.toString());


            //客户
            String customerName = order.getCustomerName();
            hashMap.put("customerName", customerName);


            //订单明细
            List<OrderDetails> orderDetailsList = orderDetailsGroupMap.get(orderId);
            if (CollUtil.isNotEmpty(orderDetailsList)) {
                for (OrderDetails details : orderDetailsList) {
                    //尺码
                    String measures = details.getMeasures();
                    //数量
                    Long number = details.getNumber();

                    hashMap.put(measures, number);
                }
            }
            datas.add(hashMap);
        }
        return datas;
    }

    /**
     * 解析键值对，并保存
     *
     * @param excelMap excel地图
     */
    private void resolveMapAndSave(List<Map<String, Object>> excelMap) {
        List<OrderAddDto> addList = new ArrayList<>();
        List<OrderColorPriceAddDto> priceAddList = new ArrayList<>();
        List<OrderDetailsAddDto> detailAddList = new ArrayList<>();

//        this.verifyImportOrder(excelMap);

        List<String> modelCodeList = excelMap.stream().map(i -> Convert.toStr(i.get("款号"))).distinct().toList();
        List<ModelViewDto> modelViewDtoList = modelService.queryModelSimpleList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
        if (CollUtil.isEmpty(modelViewDtoList)) {
            throw new ServiceException("未通过款号查询到款式信息");
        }
        List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).collect(Collectors.toList());
        //同步款式套装标识数据
        modelViewDtoList.forEach(modelView -> modelBomService.splitSuitModelArticle(modelView.getId()));
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            throw new ServiceException("未通过款号查询到色组信息");
        }
//        Map<String, String> modelColourGroupMap = modelColourGroupList.stream().collect(Collectors.toMap(item -> item.getModelId() + item.getColourArticleNo(), ModelColourGroup::getColourDetails));
        Map<String, String> modelColourGroupMap = modelColourGroupList.stream().collect(Collectors.toMap(item -> item.getModelId() + item.getOldArticleNo(), ModelColourGroup::getColourDetails, (k1, k2) -> k1));
        Map<String, String> oldArticleAndSuitJoint = new HashMap<>();
        getOldArticleAndSuitJoint(oldArticleAndSuitJoint, modelColourGroupList);


        Map<String, List<ModelSize>> sizeMap = new HashMap<>();
        Map<String, ModelViewDto> modelMap = modelViewDtoList.stream().collect(Collectors.toMap(i -> i.getModelCode() + "-" + i.getStageDictionaryDetailCode() + "-" + i.getQuarterDictionaryDetailName(), Function.identity()));
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelSizeList)) {
                sizeMap = modelSizeList.stream().collect(Collectors.groupingBy(ModelSize::getModelId));
            }
        }
        //获取国家的键值对
        List<String> countryNameList = excelMap.stream().map(i -> Convert.toStr(i.get("国家"))).filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
        List<DataCountryViewDto> countryList = null;
        if (CollUtil.isNotEmpty(countryNameList)) {
            List<String> countryCodeList = countryNameList.stream().map(i -> i.split("#")[0]).collect(Collectors.toList());
            countryList = dataCountryClient.queryList(DataCountryQueryDto.builder().codeList(countryCodeList).build());
        }
        //获取订单批次的键值对
        List<DataDictionaryDetailViewDto> orderBatchList = detailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.ORDER_BATCH.getCode()).build());
        //获取订单属性的键值对
        List<DataDictionaryDetailViewDto> orderPropertiesList = detailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.ORDER_PROPERTIES.getCode()).build());
        //获取单位的键值对
        List<DataUnitViewDto> dataUnitList = unitClient.queryUnitList(DataUnitQueryDto.builder().build());
        Map<String, String> unitMap = dataUnitList.stream().collect(Collectors.toMap(DataUnitViewDto::getCode, DataUnitViewDto::getName));

        for (Map<String, Object> objMap : excelMap) {
            ModelViewDto modelViewDto = checkData(excelMap, objMap, modelMap);

            OrderAddDto tmpOrderAdd = getOrderAddDto(objMap, modelViewDto, orderPropertiesList, orderBatchList, countryList, unitMap);
            addList.add(tmpOrderAdd);

            OrderColorPriceAddDto tmpColorPriceAdd = getOrderColorPriceAddDto(objMap, tmpOrderAdd, oldArticleAndSuitJoint, modelColourGroupMap, modelViewDto);
            priceAddList.add(tmpColorPriceAdd);

            if (CollUtil.isNotEmpty(sizeMap)) {
                detailAddList.addAll(getOrderDetailsAddDto(objMap, sizeMap, tmpOrderAdd, tmpColorPriceAdd, oldArticleAndSuitJoint));
            }


        }
        if (CollUtil.isNotEmpty(addList)) {
            biz.batchAdd(addList);
        }
        if (CollUtil.isNotEmpty(priceAddList)) {
            priceBiz.batchAdd(priceAddList);
        }
        if (CollUtil.isNotEmpty(detailAddList)) {
            detailsBiz.batchAdd(detailAddList);
        }

        //写入采购订单
        if (CollUtil.isNotEmpty(addList)) {
            List<Order> orders = OrderMapper.INSTANCE.addDtoList2Entity(addList);
            List<OrderDetails> orderDetails = OrderDetailsMapper.INSTANCE.addDtoList2Entity(detailAddList);
            procurementOrderService.batchAddProcurementOrder(orders, orderDetails);
            // 同步工序分析
            addAnalyList(orders);
        }

        //单独同步订单到待排数据
        if (CollUtil.isNotEmpty(addList)) {
            List<String> orderIdList = addList.stream().map(OrderAddDto::getId).toList();
            waitOrderPoolService.syncWaitOrderPoolByOrderIdList(orderIdList);
        }
    }

    //没使用到就不要了
//
//    private void verifyImportOrder(List<Map<String, Object>> excelMap) {
//        int importCount = excelMap.size();
//
//        List<String> modelCodeList = excelMap.stream().map(i -> Convert.toStr(i.get("款号"))).distinct().toList();
//        if (CollUtil.isEmpty(modelCodeList) || modelCodeList.size() != importCount) {
//            throw new ServiceException("款号不能为空");
//        }
//
//        // 季度不能为空
//        List<String> quarterList = excelMap.stream().map(i -> Convert.toStr(i.get("季度")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(quarterList) || quarterList.size() != importCount) {
//            throw new ServiceException("季度不能为空");
//        }
//
//        // 阶段不能为空
//        List<String> stageList = excelMap.stream().map(i -> Convert.toStr(i.get("阶段")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(stageList) || stageList.size() != importCount) {
//            throw new ServiceException("阶段不能为空");
//        }
//
//        // 订单属性不能为空
//        List<String> orderPropertiesList = excelMap.stream().map(i -> Convert.toStr(i.get("订单属性")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(orderPropertiesList) || orderPropertiesList.size() != importCount) {
//            throw new ServiceException("订单属性不能为空");
//        }
//
//        // 销售类型不能为空
//        List<String> salesTypeList = excelMap.stream().map(i -> Convert.toStr(i.get("销售类型")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(salesTypeList) || salesTypeList.size() != importCount) {
//            throw new ServiceException("销售类型不能为空");
//        }
//
//        // 订单批次不能为空
//        List<String> orderBatchList = excelMap.stream().map(i -> Convert.toStr(i.get("订单批次")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(orderBatchList) || orderBatchList.size() != importCount) {
//            throw new ServiceException("订单批次不能为空");
//        }
//
//        // 客户名称不能为空
//        List<String> customerNameList = excelMap.stream().map(i -> Convert.toStr(i.get("客户名称")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(customerNameList) || customerNameList.size() != importCount) {
//            throw new ServiceException("客户名称不能为空");
//        }
//
//        // 销售国家不能为空
//        List<String> countryNameList = excelMap.stream().map(i -> Convert.toStr(i.get("销售国家")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(countryNameList) || countryNameList.size() != importCount) {
//            throw new ServiceException("销售国家不能为空");
//        }
//
//        // 计量单位不能为空
//        List<String> unitList = excelMap.stream().map(i -> Convert.toStr(i.get("计量单位")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(unitList) || unitList.size() != importCount) {
//            throw new ServiceException("计量单位不能为空");
//        }
//
//        // 合同交期不能为空
//        List<String> contractDeliveryDateList = excelMap.stream().map(i -> Convert.toStr(i.get("合同交期")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(contractDeliveryDateList) || contractDeliveryDateList.size() != importCount) {
//            throw new ServiceException("合同交期不能为空");
//        }
//
//        // 货号不能为空
//        List<String> articleNoList = excelMap.stream().map(i -> Convert.toStr(i.get("货号")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(articleNoList) || articleNoList.size() != importCount) {
//            throw new ServiceException("货号不能为空");
//        }
//
//        // 零售价不能为空
//        List<String> retailPriceList = excelMap.stream().map(i -> Convert.toStr(i.get("零售价")))
//                .filter(j -> !"null".equals(j) && StrUtil.isNotBlank(j)).distinct().toList();
//        if (CollUtil.isEmpty(retailPriceList) || retailPriceList.size() != importCount) {
//            throw new ServiceException("零售价不能为空");
//        }
//    }

    private List<OrderDetailsAddDto> getOrderDetailsAddDto(Map<String, Object> objMap, Map<String, List<ModelSize>> sizeMap, OrderAddDto tmpOrderAdd, OrderColorPriceAddDto tmpColorPriceAdd, Map<String, String> oldArticleAndSuitJoint) {
        List<ModelSize> modelSizes = sizeMap.get(tmpOrderAdd.getStyleId());
        if (CollUtil.isEmpty(modelSizes)) {
            throw new ServiceException("相应款式没有添加尺码，请查验");
        }
        List<OrderDetailsAddDto> detailAddList = new ArrayList<>();
        // 解析对应的尺码所在行来获取尺码
        Map<String, Long> sizeNumMap = analysisSize(objMap);
        for (ModelSize modelSize : modelSizes) {
            if (sizeNumMap.containsKey(modelSize.getDataSizeName())) {
                OrderDetailsAddDto tmpDetailAdd = new OrderDetailsAddDto();
                tmpDetailAdd.setOrderId(tmpOrderAdd.getId());
                tmpDetailAdd.setStyleId(tmpOrderAdd.getStyleId());
                tmpDetailAdd.setArticleNo(tmpColorPriceAdd.getArticleNo());

                //套装标识货号
                tmpDetailAdd.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpDetailAdd.getArticleNo(), tmpDetailAdd.getArticleNo()));
                tmpDetailAdd.setColour(tmpColorPriceAdd.getColour());
                tmpDetailAdd.setMeasures(modelSize.getDataSizeName());
                tmpDetailAdd.setNumber(sizeNumMap.get(modelSize.getDataSizeName()));
                detailAddList.add(tmpDetailAdd);
            }
        }
        return detailAddList;
    }

    private static OrderColorPriceAddDto getOrderColorPriceAddDto(Map<String, Object> objMap, OrderAddDto tmpOrderAdd, Map<String, String> oldArticleAndSuitJoint, Map<String, String> modelColourGroupMap, ModelViewDto modelViewDto) {
        OrderColorPriceAddDto tmpColorPriceAdd = new OrderColorPriceAddDto();
        String orderPriceId = IdUtil.getSnowflakeNextIdStr();
        tmpColorPriceAdd.setId(orderPriceId);
        tmpColorPriceAdd.setOrderId(tmpOrderAdd.getId());
        tmpColorPriceAdd.setStyleId(tmpOrderAdd.getStyleId());
        tmpColorPriceAdd.setArticleNo(Convert.toStr(objMap.get("货号")));
        //套装标识货号
        tmpColorPriceAdd.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpColorPriceAdd.getArticleNo(), tmpColorPriceAdd.getArticleNo()));
        String colour = modelColourGroupMap.get(modelViewDto.getId() + objMap.get("货号"));
        tmpColorPriceAdd.setColour(colour);
        if (objMap.get("单价") != null) {
            tmpColorPriceAdd.setPrice(new BigDecimal(String.valueOf(objMap.get("单价"))));
        }
        return tmpColorPriceAdd;
    }

    private OrderAddDto getOrderAddDto(Map<String, Object> objMap, ModelViewDto modelViewDto, List<DataDictionaryDetailViewDto> orderPropertiesList, List<DataDictionaryDetailViewDto> orderBatchList, List<DataCountryViewDto> countryList, Map<String, String> unitMap) {
        OrderAddDto tmpOrderAdd = new OrderAddDto();
        tmpOrderAdd.setId(IdUtil.getSnowflakeNextIdStr());
        tmpOrderAdd.setOrderNumber(commonLogic.getOrderNumber(Convert.toStr(objMap.get("季度"))));
        tmpOrderAdd.setStyleId(modelViewDto.getId());
        //订单属性
        if (CollUtil.isNotEmpty(orderPropertiesList)) {
            String orderProperties = Convert.toStr(objMap.get("订单属性"));
            if (!orderPropertiesList.stream().anyMatch(item -> item.getDictName().equals(orderProperties))) {
                throw new ServiceException("未查询到" + orderProperties + "相应的订单属性");
            }
            for (DataDictionaryDetailViewDto detailViewDto : orderPropertiesList) {
                if (detailViewDto.getDictName().equals(orderProperties)) {
                    tmpOrderAdd.setOrderAttribute(detailViewDto.getDictCode());
                    tmpOrderAdd.setOrderAttributeName(detailViewDto.getDictName());
                }
            }
        }
        // 批次

        if (CollUtil.isNotEmpty(orderBatchList)) {
            for (DataDictionaryDetailViewDto detailViewDto : orderBatchList) {
                if (detailViewDto.getDictCode().equals(Convert.toStr(objMap.get("订单批次")).split("#")[0])) {
                    tmpOrderAdd.setOrderBatch(detailViewDto.getDictCode());
                    tmpOrderAdd.setOrderBatchName(detailViewDto.getDictName());
                }
            }
        }
        tmpOrderAdd.setCustomerId(defaultCustomerId);
        tmpOrderAdd.setCustomerName(defaultCustomerName);
        tmpOrderAdd.setServiceCustomerId(defaultCustomerId);
        tmpOrderAdd.setServiceCustomerName(defaultCustomerName);
        if (StrUtil.isNotBlank(Convert.toStr(objMap.get("国家"))) && !"null".equals(Convert.toStr(objMap.get("国家"))) && CollUtil.isNotEmpty(countryList)) {
            for (DataCountryViewDto dataCountryViewDto : countryList) {
                if (dataCountryViewDto.getCode().equals(Convert.toStr(objMap.get("国家")).split("#")[0])) {
                    tmpOrderAdd.setCountryId(dataCountryViewDto.getId());
                    tmpOrderAdd.setCountryCode(dataCountryViewDto.getCode());
                    tmpOrderAdd.setCountryName(dataCountryViewDto.getName());
                    break;
                }
            }
        } else {
            tmpOrderAdd.setCountryId(defaultCountryId);
            tmpOrderAdd.setCountryCode(defaultCountryCode);
            tmpOrderAdd.setCountryName(defaultCountryName);
        }
        /** 新模板没有这些信息
         tmpOrderAdd.setSourceNumber(String.valueOf(objMap.get("销售需求订单号")));
         tmpOrderAdd.setOrderTime(LocalDateTimeUtil.parseDate(StrUtil.toStringOrNull(objMap.get("下单日期"))));
         tmpOrderAdd.setPoNum(String.valueOf(objMap.get("采购订单号")));
         tmpOrderAdd.setPoPackage(String.valueOf(objMap.get("采购订单行号")));
         tmpOrderAdd.setSaleNum(String.valueOf(objMap.get("销售需求订单号")));
         tmpOrderAdd.setLarStyleNo(String.valueOf(objMap.get("大货款号")));
         tmpOrderAdd.setLarFactory(String.valueOf(objMap.get("大货成衣厂")));
         tmpOrderAdd.setTotalQuantity(StrUtil.isNotBlank(objMap.get("合计数量"))?Integer.valueOf(objMap.get("合计数量")):0);
         tmpOrderAdd.setProspectQuantity(StrUtil.isNotBlank(objMap.get("模糊数量"))?Integer.valueOf(objMap.get("模糊数量")):0);
         tmpOrderAdd.setContractNo(String.valueOf(objMap.get("合同号")));*/
        if (StrUtil.isNotBlank(Convert.toStr(objMap.get("销售单位")))) {
            String unitCode = Convert.toStr(objMap.get("销售单位")).split("#")[0];
            String unitName = unitMap.get(unitCode);
            if (StrUtil.isNotBlank(unitName)) {
                tmpOrderAdd.setOrderUnit(unitCode);
                tmpOrderAdd.setOrderUnitName(unitName);
            }
        }
        tmpOrderAdd.setDeliveryTime(LocalDateTimeUtil.parseDate(StrUtil.toStringOrNull(objMap.get("交货日期")), "yyyyMMdd"));
        tmpOrderAdd.setSource(Source.INSERT.getCode());
        return tmpOrderAdd;
    }

    private static ModelViewDto checkData(List<Map<String, Object>> excelMap, Map<String, Object> objMap, Map<String, ModelViewDto> modelMap) {
        if (StrUtil.isBlank(Convert.toStr(objMap.get("款号")))) {
            throw new ServiceException("导入数据：第" + excelMap.indexOf(objMap) + 9 + "行，款号为空");
        }
        if (StrUtil.isBlank(Convert.toStr(objMap.get("阶段")))) {
            throw new ServiceException("导入数据：第" + excelMap.indexOf(objMap) + 9 + "行，阶段为空");
        }
        if (StrUtil.isBlank(Convert.toStr(objMap.get("季度")))) {
            throw new ServiceException("导入数据：第" + excelMap.indexOf(objMap) + 9 + "行，季度为空");
        }
        if (StrUtil.isBlank(Convert.toStr(objMap.get("订单属性")))) {
            throw new ServiceException("导入数据：第" + excelMap.indexOf(objMap) + 9 + "行，订单属性为空");
        }
        if (StrUtil.isBlank(Convert.toStr(objMap.get("销售单位")))) {
            throw new ServiceException("导入数据：第" + excelMap.indexOf(objMap) + 9 + "行，销售单位为空");
        }
        if (StrUtil.isBlank(Convert.toStr(objMap.get("订单批次")))) {
            throw new ServiceException("导入数据：第" + excelMap.indexOf(objMap) + 9 + "行，订单批次为空");
        }
        //款式匹配
        ModelViewDto modelViewDto = modelMap.get(Convert.toStr(objMap.get("款号")) + "-" + Convert.toStr(objMap.get("阶段")).split("#")[0] + "-" + Convert.toStr(objMap.get("季度")));
        if (modelViewDto == null) {
            throw new ServiceException("无法通过款号、阶段、季度匹配到现有款式");
        }
        return modelViewDto;
    }


    /**
     * @describe 解析对应的尺码所在行来获取尺码
     * @author sxm
     * @date 2024/1/18 16:53
     **/
    private Map<String, Long> analysisSize(Map<String, Object> objMap) {
        // 根据表头获取 所选订单类型
        String orderTypeKey = "安踏大货_安踏/fila童装_斐乐大货_赞助";
        String orderType = Convert.toStr(objMap.get(orderTypeKey));
        if (StrUtil.isBlank(orderType)) {
            throw new ServiceException("订单类型不能为空");
        }
        Integer index = OrderTypeExcelTemplate.getByCode(orderType.split("#")[0]);
        if (index == null) {
            throw new ServiceException("订单类型错误");
        }

        Map<String, Long> sizeNumMap = new HashMap<>();

        for (String size : objMap.keySet()) {
            // 只有尺码列和订单类型列是跨行的表头，所以会包含下划线，此处排除掉
            if (!size.contains("_") || size.equals(orderTypeKey)) {
                continue;
            }
            // 排除数量未填写和为0的数据
            if (objMap.get(size) == null) {
                continue;
            }
            if ("null".equals(Convert.toStr(objMap.get(size)))) {
                continue;
            }
            if (Convert.toLong(objMap.get(size)) == 0) {
                continue;
            }
            String headSize;
            if (NumberUtil.isNumber(size.split("_")[index])) {
                headSize = Convert.toStr(Convert.toInt(size.split("_")[index]));
            } else {
                headSize = size.split("_")[index];
            }
            sizeNumMap.put(headSize, Convert.toLong(objMap.get(size)));
        }
        return sizeNumMap;
    }


    /**
     * 解析并保存订单信息
     *
     * @param orderInfoList      订单信息列表
     * @param orderBatch         订单批次键值对
     * @param orderPropertiesMap 订单属性键值对
     * @param salesTypeMap       销售类型键值对
     */
    private void resolveAndSaveOrderInfo(List<ThirdEScmOrderDto> orderInfoList,
                                         DataDictionaryDetailViewDto orderBatch,
                                         Map<String, String> orderPropertiesMap,
                                         Map<String, String> salesTypeMap,
                                         String stage, String season,
                                         ModelSyncLog syncLog, OrderSyncAddDto orderSyncAddDto, String tenantId) {
        if (StringUtils.isNotBlank(orderSyncAddDto.getModelCode())) {
            //跟据款号过滤订单
            orderInfoList = orderInfoList.stream()
                    .filter(order -> order.getLarStyleNo().equals(orderSyncAddDto.getModelCode()))
                    .collect(Collectors.toList());
        }
        if (orderInfoList == null || orderInfoList.isEmpty()) {
            throw new CheckedException("获取不到订单数据");
        }
        //收货仓
        List<String> wareHouseNameList = orderInfoList.stream().map(ThirdEScmOrderDto::getWareHouse).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataReceiveWarehouseViewDto> warehouseViewDtoList = 
                CollUtil.isNotEmpty(wareHouseNameList) ? warehouseClient.queryList(DataReceiveWarehouseQueryDto.builder().nameList(wareHouseNameList).build()) : null;
        //款式
        List<String> modelCodeList = orderInfoList.stream().map(ThirdEScmOrderDto::getLarStyleNo).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        Map<String, List<String>> modelSizeMap = new HashMap<>();
        HashMap<String, String> oldArticleAndSuitJoint = new HashMap<>();
        if (CollUtil.isNotEmpty(modelCodeList)) {

            // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
//            List<String> dictCodeList = new ArrayList<>();
//            List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
//            if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
//                dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
//            }

            List<ModelViewDto> modelViewDtoList = modelService.queryModelSimpleList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
            if (CollUtil.isNotEmpty(modelViewDtoList)) {
                //同步款式套装标识数据
                modelViewDtoList.forEach(modelView -> modelBomService.splitSuitModelArticle(modelView.getId()));
                //新增根据款号，季度，阶段去重，方式重复导致异常。
                List<ModelViewDto> modelViewDtoListDistinct = modelViewDtoList.stream().collect(Collectors.collectingAndThen(
                        Collectors.toCollection(() -> new TreeSet<>(
                                Comparator.comparing(p -> p.getModelCode() + "-" + p.getQuarterDictionaryDetailCode() + "-" + p.getStageDictionaryDetailCode()))), ArrayList::new));
                List<String> modelIdList = modelViewDtoListDistinct.stream().map(ModelViewDto::getId).toList();
                List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
                if (CollUtil.isNotEmpty(modelSizes)) {
                    modelSizeMap = modelSizes.stream().collect(Collectors.groupingBy(ModelSize::getModelId, Collectors.mapping(ModelSize::getDataSizeName, Collectors.toList())));
                }
                modelMap = modelViewDtoListDistinct.stream().collect(Collectors.toMap(i -> i.getModelCode() + "-" + i.getQuarterDictionaryDetailCode() + "-" + i.getStageDictionaryDetailCode(), Function.identity()));


                //套装标识货号
                List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtoList.stream().map(ModelViewDto::getId).toList()).build());
                getOldArticleAndSuitJoint(oldArticleAndSuitJoint, modelColourGroups);

            }

        }

        StringBuilder errMessage = new StringBuilder();
        int skipCount = 0;
        int matchCount = 0;
        List<OrderAddDto> saveOrderList = new ArrayList<>();
        List<OrderColorPriceAddDto> priceOrderList = new ArrayList<>();
        List<OrderDetailsAddDto> orderDetailList = new ArrayList<>();

        // 订单数据处理
        skipCount = processOrderData(orderInfoList, orderBatch, orderPropertiesMap, salesTypeMap, stage, season, modelMap,
                matchCount, errMessage, skipCount, warehouseViewDtoList, saveOrderList, oldArticleAndSuitJoint, priceOrderList,
                modelSizeMap, orderDetailList);

        //订单新增和同步逻辑
        handleOrderSaveAndSyncLogical(tenantId, saveOrderList, priceOrderList, orderDetailList);

        handleSyncLog(skipCount, errMessage, orderInfoList.size(), syncLog);
    }

    /**
     * 订单数据处理
     * @param orderInfoList
     * @param orderBatch
     * @param orderPropertiesMap
     * @param salesTypeMap
     * @param stage
     * @param season
     * @param modelMap
     * @param matchCount
     * @param errMessage
     * @param skipCount
     * @param warehouseViewDtoList
     * @param saveOrderList
     * @param oldArticleAndSuitJoint
     * @param priceOrderList
     * @param modelSizeMap
     * @param orderDetailList
     * @return
     */
    private int processOrderData(List<ThirdEScmOrderDto> orderInfoList, DataDictionaryDetailViewDto orderBatch,
                                 Map<String, String> orderPropertiesMap, Map<String, String> salesTypeMap, String stage,
                                 String season, Map<String, ModelViewDto> modelMap, int matchCount, StringBuilder errMessage,
                                 int skipCount, List<DataReceiveWarehouseViewDto> warehouseViewDtoList, List<OrderAddDto> saveOrderList,
                                 HashMap<String, String> oldArticleAndSuitJoint, List<OrderColorPriceAddDto> priceOrderList,
                                 Map<String, List<String>> modelSizeMap, List<OrderDetailsAddDto> orderDetailList) {
        if (CollUtil.isNotEmpty(orderInfoList)) {
            for (ThirdEScmOrderDto thirdDto : orderInfoList) {
                //获取款式
                ModelViewDto modelViewDto = modelMap.get(thirdDto.getLarStyleNo() + "-" + season + "-" + stage);
                if (modelViewDto == null) {
                    matchCount++;
                    errMessage.append(thirdDto.getLarStyleNo()).append(":无法匹配到对应款式").append("\n");
                    continue;
                }
                long count = biz.count(new LambdaQueryWrapper<>(Order.class)
                        .eq(Order::getStyleId, modelViewDto.getId()).eq(Order::getOrderBatch, orderBatch.getDictCode()));
                if (count > 0) {
                    skipCount++;
                    errMessage.append(thirdDto.getLarStyleNo()).append(":已存在订单").append("\n");
                    continue;
                }

                OrderAddDto tmpOrderAddDto = getOrderAddDto(orderBatch, orderPropertiesMap, salesTypeMap, season, thirdDto, modelViewDto, warehouseViewDtoList);
                saveOrderList.add(tmpOrderAddDto);
                //拼装颜色表并写入
                String orderPriceId = IdUtil.getSnowflakeNextIdStr();
                OrderColorPriceAddDto tmpPriceAddDto = getOrderColorPriceAddDto(thirdDto, orderPriceId, tmpOrderAddDto, oldArticleAndSuitJoint);
                priceOrderList.add(tmpPriceAddDto);
                List<OrderDetailsAddDto> detailAddDtoList = getOrderDetailsAddDtos(thirdDto, tmpOrderAddDto, tmpPriceAddDto, oldArticleAndSuitJoint, modelSizeMap, modelViewDto);
                orderDetailList.addAll(detailAddDtoList);
                //            if (CollUtil.isNotEmpty(detailAddDtoList)) {
//                    VOUtil.fillCreateList(detailAddDtoList);
                //如果是非本地测试，基础字段会自动写入，因此以上自动写入的代码先注释掉，如果公共字段写入存在问题，则打开本注释以下的语句
//                    LoginUser loginUser;
//                    try {
//                        loginUser = LoginHelper.getLoginUser();
//                    } catch (Exception e) {
//                        loginUser = new LoginUser();
//                        loginUser.setNickname("系统管理员");
//                        loginUser.setUserId("admin");
//                        loginUser.setUsername("admin");
//                    }
//                    for (OrderDetailsAddDto orderDetailsAddDto : detailAddDtoList) {
//                        orderDetailsAddDto.setCreator(loginUser.getUserId());
//                        orderDetailsAddDto.setCreateName(loginUser.getNickname());
//                        orderDetailsAddDto.setUpdater(loginUser.getUserId());
//                        orderDetailsAddDto.setUpdateName(loginUser.getNickname());
//                    }
//                    detailsBiz.batchAdd(detailAddDtoList);
                // orderDetailList.addAll(detailAddDtoList);
                // }
                // }
            }
            if (orderInfoList.size() == matchCount) {
                throw new ServiceException("未匹配到任何款式");
            }
        }
        return skipCount;
    }

    /**
     * 解析并保存订单信息
     *
     * @param orderInfoList      订单信息列表
     * @param orderBatch         订单批次键值对
     * @param orderPropertiesMap 订单属性键值对
     * @param salesTypeMap       销售类型键值对
     */
    private void resolveAndModifyOrderInfo(List<ThirdEScmOrderDto> orderInfoList,
                                           DataDictionaryDetailViewDto orderBatch,
                                           Map<String, String> orderPropertiesMap,
                                           Map<String, String> salesTypeMap,
                                           String stage, String season,
                                           ModelSyncLog syncLog, OrderSyncAddDto orderSyncAddDto, String tenantId) {
        if (StringUtils.isNotBlank(orderSyncAddDto.getModelCode())) {
            //跟据款号过滤订单
            orderInfoList = orderInfoList.stream()
                    .filter(order -> order.getLarStyleNo().equals(orderSyncAddDto.getModelCode()))
                    .collect(Collectors.toList());
        }
        if (orderInfoList == null || orderInfoList.isEmpty()) {
            throw new CheckedException("获取不到订单数据");
        }
        //收货仓
        List<String> wareHouseNameList = orderInfoList.stream().map(ThirdEScmOrderDto::getWareHouse).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataReceiveWarehouseViewDto> warehouseViewDtoList = null;
        if (CollUtil.isNotEmpty(wareHouseNameList)) {
            warehouseViewDtoList = warehouseClient.queryList(DataReceiveWarehouseQueryDto.builder().nameList(wareHouseNameList).build());
        }
        //款式
        List<String> modelCodeList = orderInfoList.stream().map(ThirdEScmOrderDto::getLarStyleNo).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        Map<String, List<String>> modelSizeMap = new HashMap<>();
        HashMap<String, String> oldArticleAndSuitJoint = new HashMap<>();
        if (CollUtil.isNotEmpty(modelCodeList)) {

            // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
//            List<String> dictCodeList = new ArrayList<>();
//            List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
//            if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
//                dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
//            }

            List<ModelViewDto> modelViewDtoList = modelService.queryModelSimpleList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
            if (CollUtil.isNotEmpty(modelViewDtoList)) {
                //同步款式套装标识数据
                modelViewDtoList.forEach(modelView -> modelBomService.splitSuitModelArticle(modelView.getId()));
                //新增根据款号，季度，阶段去重，方式重复导致异常。
                List<ModelViewDto> modelViewDtoListDistinct = modelViewDtoList.stream().collect(Collectors.collectingAndThen(
                        Collectors.toCollection(() -> new TreeSet<>(
                                Comparator.comparing(p -> p.getModelCode() + "-" + p.getQuarterDictionaryDetailCode() + "-" + p.getStageDictionaryDetailCode()))), ArrayList::new));
                List<String> modelIdList = modelViewDtoListDistinct.stream().map(ModelViewDto::getId).toList();
                List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
                if (CollUtil.isNotEmpty(modelSizes)) {
                    modelSizeMap = modelSizes.stream().collect(Collectors.groupingBy(ModelSize::getModelId, Collectors.mapping(ModelSize::getDataSizeName, Collectors.toList())));
                }
                modelMap = modelViewDtoListDistinct.stream().collect(Collectors.toMap(i -> i.getModelCode() + "-" + i.getQuarterDictionaryDetailCode() + "-" + i.getStageDictionaryDetailCode(), Function.identity()));


                //套装标识货号
                List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtoList.stream().map(ModelViewDto::getId).toList()).build());
                getOldArticleAndSuitJoint(oldArticleAndSuitJoint, modelColourGroups);

            }

        }

        StringBuilder errMessage = new StringBuilder();
        int skipCount = 0;
        List<OrderAddDto> saveOrderList = new ArrayList<>();
        List<OrderColorPriceAddDto> priceOrderList = new ArrayList<>();
        List<OrderDetailsAddDto> orderDetailList = new ArrayList<>();
        List<Order> batchUpdateList = new ArrayList<>();
        List<OrderColorPrice> batchUpdatePriceList = new ArrayList<>();
        List<OrderDetails> batchUpateDetailList = new ArrayList<>();
        if (CollUtil.isNotEmpty(orderInfoList)) {
            for (ThirdEScmOrderDto thirdDto : orderInfoList) {
                //获取款式
                ModelViewDto modelViewDto = modelMap.get(thirdDto.getLarStyleNo() + "-" + season + "-" + stage);
                if (modelViewDto == null) {
                    errMessage.append(thirdDto.getLarStyleNo()).append(":无法匹配到对应款式").append("\n");
                    continue;
                }
                List<Order> orders = biz.queryList(OrderQueryDto.builder().styleId(modelViewDto.getId()).saleNum(thirdDto.getSaleNum()).salePackage(thirdDto.getSalePackage()).build());
                if (CollUtil.isNotEmpty(orders)) {
                    //做更新操作
                    modifyOrderInfo(orders.get(0), orderBatch, orderPropertiesMap, salesTypeMap, season, thirdDto, modelViewDto, warehouseViewDtoList);
                    batchUpdateList.add(orders.get(0));
                    //查询对应的货号明细表
                    List<OrderColorPrice> orderColorPrices = priceBiz.queryList(OrderColorPriceQueryDto.builder().orderId(orders.get(0).getId()).build());
                    OrderColorPrice orderColorPrice = modifyOrderColorPriceList(orderColorPrices, thirdDto, oldArticleAndSuitJoint);
                    if (orderColorPrice != null) {
                        batchUpdatePriceList.add(orderColorPrice);
                    }
                    //查询对应的明细表
                    List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderId(orders.get(0).getId()).build());
                    modifyOrderDetail(orderDetails, orderColorPrice, thirdDto, oldArticleAndSuitJoint, modelSizeMap);
                } else {
                    OrderAddDto tmpOrderAddDto = getOrderAddDto(orderBatch, orderPropertiesMap, salesTypeMap, season, thirdDto, modelViewDto, warehouseViewDtoList);
                    saveOrderList.add(tmpOrderAddDto);
                    //拼装颜色表并写入
                    String orderPriceId = IdUtil.getSnowflakeNextIdStr();
                    OrderColorPriceAddDto tmpPriceAddDto = getOrderColorPriceAddDto(thirdDto, orderPriceId, tmpOrderAddDto, oldArticleAndSuitJoint);
                    priceOrderList.add(tmpPriceAddDto);
                    List<OrderDetailsAddDto> detailAddDtoList = getOrderDetailsAddDtos(thirdDto, tmpOrderAddDto, tmpPriceAddDto, oldArticleAndSuitJoint, modelSizeMap, modelViewDto);
                    orderDetailList.addAll(detailAddDtoList);
                }
            }
        }
        //订单新增和同步逻辑
        handleOrderSaveAndSyncLogical(tenantId, saveOrderList, priceOrderList, orderDetailList);
        //订单同步更新逻辑
        handleOrderUpdateSyncLogical(batchUpdateList, batchUpdatePriceList, batchUpateDetailList);

        handleSyncLog(skipCount, errMessage, orderInfoList.size(), syncLog);
    }

    /**
     * 订单同步更新逻辑
     * @param batchUpdateList
     * @param batchUpdatePriceList
     * @param batchUpateDetailList
     */
    private void handleOrderUpdateSyncLogical(List<Order> batchUpdateList, List<OrderColorPrice> batchUpdatePriceList, List<OrderDetails> batchUpateDetailList) {
        if (CollUtil.isNotEmpty(batchUpdateList)) {
            biz.updateBatchById(batchUpdateList);
        }
        if (CollUtil.isNotEmpty(batchUpdatePriceList)) {
            priceBiz.updateBatchById(batchUpdatePriceList);
        }
        if (CollUtil.isNotEmpty(batchUpateDetailList)) {
            detailsBiz.updateBatchById(batchUpateDetailList);
        }

        //写入更新变更记录
        if (CollUtil.isNotEmpty(batchUpdateList)) {
            for (Order order : batchUpdateList) {
                OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);
                if (CollUtil.isNotEmpty(batchUpdatePriceList)) {
                    List<OrderColorPrice> tmpPriceList = batchUpdatePriceList.stream().filter(i -> i.getOrderId().equals(orderViewDto.getId())).toList();
                    orderViewDto.setPriceList(OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(tmpPriceList));
                }
                if (CollUtil.isNotEmpty(batchUpateDetailList)) {
                    List<OrderDetails> tmpDetailList = batchUpateDetailList.stream().filter(i -> i.getOrderId().equals(orderViewDto.getId())).toList();
                    orderViewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(tmpDetailList));
                }
                salesOrderHisService.createSalesOrderHis(orderViewDto);
            }
        }
    }


    private void modifyOrderInfo(Order order, DataDictionaryDetailViewDto orderBatch, Map<String, String> orderPropertiesMap, Map<String, String> salesTypeMap, String season, ThirdEScmOrderDto thirdDto, ModelViewDto modelViewDto, List<DataReceiveWarehouseViewDto> warehouseViewDtoList) {

        order.setSourceNumber(thirdDto.getSaleNum());

        //订单属性
        if (CollUtil.isNotEmpty(orderPropertiesMap)) {
            orderPropertiesMap.forEach((code, name) -> {
                if (name.equals(thirdDto.getSeasonalProp())) {
                    order.setOrderAttribute(code);
                    order.setOrderAttributeName(name);
                }
            });
        }
        //销售类型
        if (CollUtil.isNotEmpty(salesTypeMap)) {
            salesTypeMap.forEach((code, name) -> {
                if (name.equals(thirdDto.getChooseType())) {
                    order.setSaleType(code);
                    order.setSaleTypeName(name);
                }
            });
        }
        //收货仓
        if (CollUtil.isNotEmpty(warehouseViewDtoList)) {
            for (DataReceiveWarehouseViewDto viewDto : warehouseViewDtoList) {
                order.setWarehouseName(thirdDto.getWareHouse());
                if (viewDto.getName().equals(thirdDto.getWareHouse())) {
                    order.setWarehouseId(viewDto.getId());
                    order.setWarehouseName(viewDto.getName());
                }
            }
        }
        //需求合同交期
        if (StrUtil.isNotBlank(thirdDto.getNeedContractDate())) {
            order.setDeliveryTime(LocalDate.parse(thirdDto.getNeedContractDate().substring(0, thirdDto.getNeedContractDate().indexOf("T"))));
        }
        //下单时间
        if (StrUtil.isNotBlank(thirdDto.getOrderDate())) {
            order.setOrderTime(LocalDate.parse(thirdDto.getOrderDate().substring(0, thirdDto.getOrderDate().indexOf("T"))));
        }
        //开放日期
        if (StrUtil.isNotBlank(thirdDto.getOpenDate())) {
            order.setOpenDate(LocalDateTime.parse(thirdDto.getOpenDate()));
        }
        //备注
        order.setMemo(thirdDto.getMemo());
        order.setSource(Source.ESCM.getCode());
        //订单批次
        order.setOrderBatch(orderBatch.getDictCode());
        order.setOrderBatchName(orderBatch.getDictName());
        //国家
        List<DataCountryViewDto> countryViewDtos = getDataCountryViewDtos(thirdDto);
        if (CollUtil.isNotEmpty(countryViewDtos)) {
            DataCountryViewDto countryViewDto = countryViewDtos.get(0);
            order.setCountryId(countryViewDto.getId());
            order.setCountryCode(countryViewDto.getCode());
            order.setCountryName(countryViewDto.getName());
        } else {
            throw new CheckedException("找不到国家数据，编号：" + thirdDto.getCountryRegionCode());
        }
        //之后为冗余字段
        order.setPoNum(thirdDto.getPoNum());
        order.setPoPackage(thirdDto.getPoPackage());
        order.setSaleNum(thirdDto.getSaleNum());
        order.setSalePackage(thirdDto.getSalePackage());
        order.setLarStyleNo(thirdDto.getLarStyleNo());
        order.setLarFactory(thirdDto.getLarFactory());
        order.setTotalQuantity(thirdDto.getTotalQuantity());
        order.setProspectQuantity(thirdDto.getProspectQuantity());
        order.setPreQty(thirdDto.getPreQty());
        order.setContractNo(thirdDto.getContractNo());
        order.setCheckContract(thirdDto.getCheckContract());
        order.setCheckContractUser(thirdDto.getCheckContractUser());
        order.setSubSeries(thirdDto.getNextSeries());
        order.setLaunchWave(thirdDto.getListBand());
        order.setSeasonalType(thirdDto.getSeasonalProp());
        order.setDevelopmentStyleNo(StrUtil.isNotBlank(thirdDto.getStyleNo()) ? thirdDto.getStyleNo() : modelViewDto.getModelCode());
        order.setCheckContractDate(initTime(thirdDto.getCheckContractDate()));
        order.setConfirmContractDate(initTime(thirdDto.getConfirmContractDate()));
    }


    private OrderColorPrice modifyOrderColorPriceList(List<OrderColorPrice> priceList, ThirdEScmOrderDto thirdDto, HashMap<String, String> oldArticleAndSuitJoint) {

        List<String> brandNameList = CollUtil.toList("斐乐童装", "斐乐儿童", "斐乐", "斐乐大货", "斐乐成人");
        String tmpArticleNo = "";
        String articleNoHasJoint = "";
        if (brandNameList.contains(thirdDto.getBrand())) {
            tmpArticleNo = thirdDto.getLarStyleNum().replace("-", "");
        } else {
            tmpArticleNo = thirdDto.getLarStyleNum();
        }

        //套装货号标识
        articleNoHasJoint = oldArticleAndSuitJoint.getOrDefault(tmpArticleNo, tmpArticleNo);
        String finalArticleNoHasJoint = articleNoHasJoint;
        OrderColorPrice orderColorPrice = priceList.stream().filter(i -> i.getArticleNoSuitJoint().equals(finalArticleNoHasJoint)).findFirst().orElse(null);
        if (orderColorPrice == null) {
            return null;
        }

        orderColorPrice.setColour(thirdDto.getColorName());
        if (StrUtil.isNotBlank(thirdDto.getSalePrice())) {
            orderColorPrice.setPrice(new BigDecimal(thirdDto.getSalePrice()));
        }

        orderColorPrice.setContractNo(thirdDto.getContractNo());
        orderColorPrice.setPreOrderQuantity(thirdDto.getPreQty() == null ? 0 : Long.valueOf(thirdDto.getPreQty()));
        orderColorPrice.setAccurateQuantity(thirdDto.getTotalQuantity() == null ? 0 : Long.valueOf(thirdDto.getTotalQuantity()));
        orderColorPrice.setSumQuantity(thirdDto.getTotalQuantity() == null ? 0 : Long.valueOf(thirdDto.getTotalQuantity()));
        orderColorPrice.setResponsibleParty(thirdDto.getResponsibleParty());
        orderColorPrice.setReasonCategory(thirdDto.getReasonClassification());
        orderColorPrice.setSecondarySupplier(thirdDto.getSecSupplierName());
        orderColorPrice.setSecondOptionMaterialQuantity(StrUtil.isNotBlank(thirdDto.getTwoStageNum()) ? Integer.parseInt(thirdDto.getTwoStageNum()) : null);
        orderColorPrice.setSalesRequirementId(thirdDto.getSaleNum());
        orderColorPrice.setSalesRequirementLineNum(thirdDto.getSalePackage());
        orderColorPrice.setPoNumber(thirdDto.getPoNum());
        orderColorPrice.setLineItem(thirdDto.getPoPackage());
        orderColorPrice.setFilasam(thirdDto.getBomSam() == null ? "" : String.valueOf(thirdDto.getBomSam()));
        orderColorPrice.setFilaGarmentProductionCycle(thirdDto.getFilaMakeTime() == null ? "" : String.valueOf(thirdDto.getFilaMakeTime()));
        orderColorPrice.setFilaProductionCycle(thirdDto.getMakeTime() == null ? "" : String.valueOf(thirdDto.getMakeTime()));
        orderColorPrice.setStyleNum(thirdDto.getStyleNum());
        orderColorPrice.setSpecialProcess(thirdDto.getSepProName());

        datePriceInitialization(thirdDto, orderColorPrice);
        return orderColorPrice;
    }


    private void modifyOrderDetail(List<OrderDetails> details, OrderColorPrice price, ThirdEScmOrderDto thirdDto, HashMap<String, String> oldArticleAndSuitJoint, Map<String, List<String>> modelSizeMap) {
        List<OrderDetailsAddDto> detailAddDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(thirdDto.getSizeList())) {
            for (ThirdEScmOrderSizeDto sizeDto : thirdDto.getSizeList()) {
                if (sizeDto.getSizeQuantity() != 0) {
                    OrderDetailsAddDto tmpDetailAddDto = new OrderDetailsAddDto();
                    tmpDetailAddDto.setOrderId(price.getOrderId());
                    tmpDetailAddDto.setStyleId(price.getStyleId());
                    tmpDetailAddDto.setArticleNo(price.getArticleNo());
                    //套装货号标识
                    tmpDetailAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpDetailAddDto.getArticleNo(), tmpDetailAddDto.getArticleNo()));
                    tmpDetailAddDto.setColour(price.getColour());
                    //尺码进行特殊化处理
                    if (sizeDto.getSizeName().contains("/")) {
                        //针对150/155暂时先做特殊化处理。注掉的代码为正式逻辑，无法排查报错到底是什么问题。
//                                tmpDetailAddDto.setMeasures(sizeDto.getSizeName().split("/")[0]);
                        if (CollUtil.isEmpty(modelSizeMap)) {
                            throw new CheckedException("款式获取不到对应尺码");
                        }
                        List<String> modelSizeList = modelSizeMap.get(price.getStyleId());
                        if (CollUtil.isEmpty(modelSizeList)) {
                            throw new CheckedException("款式获取不到对应尺码");
                        }
                        for (String sizeName : sizeDto.getSizeName().split("/")) {
                            if (modelSizeList.contains(sizeName)) {
                                tmpDetailAddDto.setMeasures(sizeName);
                                break;
                            }
                        }
                        if (StrUtil.isBlank(tmpDetailAddDto.getMeasures())) {
                            throw new CheckedException("从订单获取的尺码在款式尺码表中不匹配");
                        }
                    } else {
                        tmpDetailAddDto.setMeasures(sizeDto.getSizeName());
                    }
                    tmpDetailAddDto.setNumber(Long.valueOf(sizeDto.getSizeQuantity()));
                    detailAddDtoList.add(tmpDetailAddDto);
                }
            }
        }
        //这里对addList 做键值对处理
        Map<String, OrderDetailsAddDto> detailMap = null;
        if (CollUtil.isNotEmpty(detailAddDtoList)) {
            detailMap = detailAddDtoList.stream().collect(Collectors.toMap(i -> i.getArticleNoSuitJoint() + i.getMeasures(), Function.identity()));
        }
        if (CollUtil.isNotEmpty(details)) {
            for (OrderDetails detail : details) {
                if (CollUtil.isNotEmpty(detailMap) && detailMap.containsKey(detail.getArticleNoSuitJoint() + detail.getMeasures())) {
                    detail.setNumber(detailMap.get(detail.getArticleNoSuitJoint() + detail.getMeasures()).getNumber());
                } else {
                    detail.setNumber(0L);
                }
            }
        }
    }


    private void handleSyncLog(int skipCount, StringBuilder errMessage, int orderInfoList, ModelSyncLog syncLog) {
        if (skipCount > 0) {
            errMessage.insert(0, "已存在订单：").append(skipCount).append("个\n");
        }
        if (!errMessage.isEmpty()) {
            errMessage.insert(0, "同步订单数：").append(orderInfoList).append("个\n");
        } else {
            errMessage.append("同步成功,订单数:").append(orderInfoList).append("个\n");
        }
        syncLog.setMessage(errMessage.toString());
        modelSyncLogDao.insert(syncLog);
    }

    private static List<OrderDetailsAddDto> getOrderDetailsAddDtos(ThirdEScmOrderDto thirdDto, OrderAddDto tmpOrderAddDto, OrderColorPriceAddDto tmpPriceAddDto, HashMap<String, String> oldArticleAndSuitJoint, Map<String, List<String>> modelSizeMap, ModelViewDto modelViewDto) {
        List<OrderDetailsAddDto> detailAddDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(thirdDto.getSizeList())) {
            for (ThirdEScmOrderSizeDto sizeDto : thirdDto.getSizeList()) {
                if (sizeDto.getSizeQuantity() != 0) {
                    OrderDetailsAddDto tmpDetailAddDto = getOrderDetailsAddDto(sizeDto, tmpOrderAddDto, tmpPriceAddDto, oldArticleAndSuitJoint, modelSizeMap, modelViewDto);
                    detailAddDtoList.add(tmpDetailAddDto);
                }
            }
        }
        return detailAddDtoList;
    }

    private static OrderColorPriceAddDto getOrderColorPriceAddDto(ThirdEScmOrderDto thirdDto, String orderPriceId, OrderAddDto tmpOrderAddDto, HashMap<String, String> oldArticleAndSuitJoint) {
        OrderColorPriceAddDto tmpPriceAddDto = new OrderColorPriceAddDto();
        tmpPriceAddDto.setId(orderPriceId);
        tmpPriceAddDto.setOrderId(tmpOrderAddDto.getId());
        tmpPriceAddDto.setStyleId(tmpOrderAddDto.getStyleId());
        tmpPriceAddDto.setContractNo(thirdDto.getContractNo());
        tmpPriceAddDto.setPreOrderQuantity(thirdDto.getPreQty() == null ? 0 : Long.valueOf(thirdDto.getPreQty()));
        tmpPriceAddDto.setAccurateQuantity(thirdDto.getTotalQuantity() == null ? 0 : Long.valueOf(thirdDto.getTotalQuantity()));
        tmpPriceAddDto.setSumQuantity(thirdDto.getTotalQuantity() == null ? 0 : Long.valueOf(thirdDto.getTotalQuantity()));
        tmpPriceAddDto.setResponsibleParty(thirdDto.getResponsibleParty());
        tmpPriceAddDto.setReasonCategory(thirdDto.getReasonClassification());
        tmpPriceAddDto.setSecondarySupplier(thirdDto.getSecSupplierName());
        tmpPriceAddDto.setSecondOptionMaterialQuantity(StrUtil.isNotBlank(thirdDto.getTwoStageNum()) ? Integer.parseInt(thirdDto.getTwoStageNum()) : null);
        tmpPriceAddDto.setSalesRequirementId(thirdDto.getSaleNum());
        tmpPriceAddDto.setSalesRequirementLineNum(thirdDto.getSalePackage());
        tmpPriceAddDto.setPoNumber(thirdDto.getPoNum());
        tmpPriceAddDto.setLineItem(thirdDto.getPoPackage());
        tmpPriceAddDto.setFilasam(thirdDto.getBomSam() == null ? "" : String.valueOf(thirdDto.getBomSam()));
        tmpPriceAddDto.setFilaGarmentProductionCycle(thirdDto.getFilaMakeTime() == null ? "" : String.valueOf(thirdDto.getFilaMakeTime()));
        tmpPriceAddDto.setFilaProductionCycle(thirdDto.getMakeTime() == null ? "" : String.valueOf(thirdDto.getMakeTime()));
        tmpPriceAddDto.setStyleNum(thirdDto.getStyleNum());
        tmpPriceAddDto.setSpecialProcess(thirdDto.getSepProName());
        tmpPriceAddDto.setBottleneck(thirdDto.getBottleneck());

        dateInitialization(thirdDto, tmpPriceAddDto);

        List<String> brandNameList = CollUtil.toList("斐乐童装", "斐乐儿童", "斐乐", "斐乐大货", "斐乐成人");
        if (brandNameList.contains(thirdDto.getBrand())) {
            tmpPriceAddDto.setArticleNo(thirdDto.getLarStyleNum().replace("-", ""));
        } else {
            tmpPriceAddDto.setArticleNo(thirdDto.getLarStyleNum());
        }
        //套装货号标识
        tmpPriceAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpPriceAddDto.getArticleNo(), tmpPriceAddDto.getArticleNo()));
        tmpPriceAddDto.setColour(thirdDto.getColorName());
        if (StrUtil.isNotBlank(thirdDto.getSalePrice())) {
            tmpPriceAddDto.setPrice(new BigDecimal(thirdDto.getSalePrice()));
        }
//                priceBiz.add(tmpPriceAddDto);
        return tmpPriceAddDto;
    }

    /**
     * 订单信息初始化
     *
     * @param thirdDto       订单信息
     * @param tmpPriceAddDto 订单价格信息
     */
    private static void dateInitialization(ThirdEScmOrderDto thirdDto, OrderColorPriceAddDto tmpPriceAddDto) {
        // 材料要求配套期
        if (StrUtil.isNotBlank(thirdDto.getRequireMatchingDate())) {
            tmpPriceAddDto.setMaterialRequirementMatchingPeriod(parseDateString(thirdDto.getRequireMatchingDate()));
        }
        // 材料配交货期
        if (StrUtil.isNotBlank(thirdDto.getMatMatchDate())) {
            tmpPriceAddDto.setMaterialDeliveryPeriod(parseDateString(thirdDto.getMatMatchDate()));
        }
        // 成衣厂复材料期
        if (StrUtil.isNotBlank(thirdDto.getFabricFacDate())) {
            tmpPriceAddDto.setGarmentFactoryMaterialConfirmationPeriod(parseDateString(thirdDto.getFabricFacDate()));
        }
        // 成衣厂复期
        if (StrUtil.isNotBlank(thirdDto.getClothesFacDate())) {
            tmpPriceAddDto.setGarmentFactoryConfirmationPeriod(parseDateString(thirdDto.getClothesFacDate()));
        }

        // 要求合同交期
        if (StrUtil.isNotBlank(thirdDto.getNeedContractDate())) {
            tmpPriceAddDto.setRequiredContractPeriod(parseDateString(thirdDto.getNeedContractDate()));
        }
    }


    /**
     * 订单信息初始化
     *
     * @param thirdDto 订单信息
     * @param tmpPrice 订单价格信息
     */
    private void datePriceInitialization(ThirdEScmOrderDto thirdDto, OrderColorPrice tmpPrice) {
        // 材料要求配套期
        if (StrUtil.isNotBlank(thirdDto.getRequireMatchingDate())) {
            tmpPrice.setMaterialRequirementMatchingPeriod(parseDateString(thirdDto.getRequireMatchingDate()));
        }
        // 材料配交货期
        if (StrUtil.isNotBlank(thirdDto.getMatMatchDate())) {
            tmpPrice.setMaterialDeliveryPeriod(parseDateString(thirdDto.getMatMatchDate()));
        }
        // 成衣厂复材料期
        if (StrUtil.isNotBlank(thirdDto.getFabricFacDate())) {
            tmpPrice.setGarmentFactoryMaterialConfirmationPeriod(parseDateString(thirdDto.getFabricFacDate()));
        }
        // 成衣厂复期
        if (StrUtil.isNotBlank(thirdDto.getClothesFacDate())) {
            tmpPrice.setGarmentFactoryConfirmationPeriod(parseDateString(thirdDto.getClothesFacDate()));
        }

        // 要求合同交期
        if (StrUtil.isNotBlank(thirdDto.getNeedContractDate())) {
            tmpPrice.setRequiredContractPeriod(parseDateString(thirdDto.getNeedContractDate()));
        }
    }


    /**
     * 日期字符串转换成日期
     *
     * @param dateStr 日期
     * @return {@link LocalDate }
     */
    private static LocalDate parseDateString(String dateStr) {
        if (StrUtil.isBlank(dateStr)) {
            return null;
        }
        int index = dateStr.indexOf("T");
        if (index > 0) {
            return LocalDate.parse(dateStr.substring(0, index));
        }
        return LocalDate.parse(dateStr);
    }

    private static OrderDetailsAddDto getOrderDetailsAddDto(ThirdEScmOrderSizeDto sizeDto, OrderAddDto tmpOrderAddDto, OrderColorPriceAddDto tmpPriceAddDto, HashMap<String, String> oldArticleAndSuitJoint, Map<String, List<String>> modelSizeMap, ModelViewDto modelViewDto) {
        OrderDetailsAddDto tmpDetailAddDto = new OrderDetailsAddDto();
        tmpDetailAddDto.setOrderId(tmpOrderAddDto.getId());
        tmpDetailAddDto.setStyleId(tmpOrderAddDto.getStyleId());
        tmpDetailAddDto.setArticleNo(tmpPriceAddDto.getArticleNo());
        //套装货号标识
        tmpDetailAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpDetailAddDto.getArticleNo(), tmpDetailAddDto.getArticleNo()));
        tmpDetailAddDto.setColour(tmpPriceAddDto.getColour());
        //尺码进行特殊化处理
        if (sizeDto.getSizeName().contains("/")) {
            //针对150/155暂时先做特殊化处理。注掉的代码为正式逻辑，无法排查报错到底是什么问题。
//                                tmpDetailAddDto.setMeasures(sizeDto.getSizeName().split("/")[0]);
            String modelCode = modelViewDto.getModelCode();
            if (CollUtil.isEmpty(modelSizeMap)) {
                throw new CheckedException("款式：" + modelCode + "获取不到对应尺码");
            }
            List<String> modelSizeList = modelSizeMap.get(tmpOrderAddDto.getStyleId());
            if (CollUtil.isEmpty(modelSizeList)) {
                throw new CheckedException("款式：" + modelCode + "获取不到对应尺码");
            }
            for (String sizeName : sizeDto.getSizeName().split("/")) {
                if (modelSizeList.contains(sizeName)) {
                    tmpDetailAddDto.setMeasures(sizeName);
                    break;
                }
            }
            if (StrUtil.isBlank(tmpDetailAddDto.getMeasures())) {
                throw new CheckedException("从订单获取的尺码在款式尺码表中不匹配");
            }
        } else {
            tmpDetailAddDto.setMeasures(sizeDto.getSizeName());
        }
        tmpDetailAddDto.setNumber(Long.valueOf(sizeDto.getSizeQuantity()));
        return tmpDetailAddDto;
    }

    private OrderAddDto getOrderAddDto(DataDictionaryDetailViewDto orderBatch, Map<String, String> orderPropertiesMap, Map<String, String> salesTypeMap, String season, ThirdEScmOrderDto thirdDto, ModelViewDto modelViewDto, List<DataReceiveWarehouseViewDto> warehouseViewDtoList) {

        OrderBatchEnum officialOrderBatch = OrderBatchEnum.OFFICIAL_ORDER;
        DataDictionaryDetailViewDto orderBatchDict = ObjectUtil.equals("大货", orderBatch.getDictName()) ?
                DataDictionaryDetailViewDto.builder()
                        .dictCode(officialOrderBatch.getCode())
                        .dictName(officialOrderBatch.getName())
                        .build() : orderBatch;

        OrderAddDto tmpOrderAddDto = new OrderAddDto();
        tmpOrderAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        tmpOrderAddDto.setStyleId(modelViewDto.getId());
        tmpOrderAddDto.setOrderNumber(commonLogic.getOrderNumber(season));
        tmpOrderAddDto.setSourceNumber(thirdDto.getSaleNum());


        //订单属性
        if (CollUtil.isNotEmpty(orderPropertiesMap)) {
            orderPropertiesMap.forEach((code, name) -> {
                if (name.equals(thirdDto.getSeasonalProp())) {
                    tmpOrderAddDto.setOrderAttribute(code);
                    tmpOrderAddDto.setOrderAttributeName(name);
                }
            });
        }
        //销售类型
        if (CollUtil.isNotEmpty(salesTypeMap)) {
            salesTypeMap.forEach((code, name) -> {
                if (name.equals(thirdDto.getChooseType())) {
                    tmpOrderAddDto.setSaleType(code);
                    tmpOrderAddDto.setSaleTypeName(name);
                }
            });
        }
        //收货仓
        if (CollUtil.isNotEmpty(warehouseViewDtoList)) {
            for (DataReceiveWarehouseViewDto viewDto : warehouseViewDtoList) {
                tmpOrderAddDto.setWarehouseName(thirdDto.getWareHouse());
                if (viewDto.getName().equals(thirdDto.getWareHouse())) {
                    tmpOrderAddDto.setWarehouseId(viewDto.getId());
                    tmpOrderAddDto.setWarehouseName(viewDto.getName());
                }
            }
        }
        //需求合同交期
        if (StrUtil.isNotBlank(thirdDto.getNeedContractDate())) {
            tmpOrderAddDto.setDeliveryTime(LocalDate.parse(thirdDto.getNeedContractDate().substring(0, thirdDto.getNeedContractDate().indexOf("T"))));
        }
        //下单时间
        if (StrUtil.isNotBlank(thirdDto.getOrderDate())) {
            tmpOrderAddDto.setOrderTime(LocalDate.parse(thirdDto.getOrderDate().substring(0, thirdDto.getOrderDate().indexOf("T"))));
        }
        //开放日期
        if (StrUtil.isNotBlank(thirdDto.getOpenDate())) {
            tmpOrderAddDto.setOpenDate(LocalDateTime.parse(thirdDto.getOpenDate()));
        }
        //备注
        tmpOrderAddDto.setMemo(thirdDto.getMemo());
        tmpOrderAddDto.setSource(Source.ESCM.getCode());
        //订单批次
        tmpOrderAddDto.setOrderBatch(orderBatchDict.getDictCode());
        tmpOrderAddDto.setOrderBatchName(orderBatchDict.getDictName());
        //国家
        List<DataCountryViewDto> countryViewDtos = getDataCountryViewDtos(thirdDto);
        if (CollUtil.isNotEmpty(countryViewDtos)) {
            DataCountryViewDto countryViewDto = countryViewDtos.get(0);
            tmpOrderAddDto.setCountryId(countryViewDto.getId());
            tmpOrderAddDto.setCountryCode(countryViewDto.getCode());
            tmpOrderAddDto.setCountryName(countryViewDto.getName());
        } else {
            throw new CheckedException("找不到国家数据，编号：" + thirdDto.getCountryRegionCode());
        }
        //之后为冗余字段
        tmpOrderAddDto.setPoNum(thirdDto.getPoNum());
        tmpOrderAddDto.setPoPackage(thirdDto.getPoPackage());
        tmpOrderAddDto.setSaleNum(thirdDto.getSaleNum());
        tmpOrderAddDto.setSalePackage(thirdDto.getSalePackage());
        tmpOrderAddDto.setLarStyleNo(thirdDto.getLarStyleNo());
        tmpOrderAddDto.setDevelopmentStyleNo(StrUtil.isNotBlank(thirdDto.getStyleNo()) ? thirdDto.getStyleNo() : modelViewDto.getModelCode());
        tmpOrderAddDto.setLarFactory(thirdDto.getLarFactory());
        tmpOrderAddDto.setTotalQuantity(thirdDto.getTotalQuantity());
        tmpOrderAddDto.setProspectQuantity(thirdDto.getProspectQuantity());
        tmpOrderAddDto.setPreQty(thirdDto.getPreQty());
        tmpOrderAddDto.setContractNo(thirdDto.getContractNo());
        tmpOrderAddDto.setCheckContract(thirdDto.getCheckContract());
        tmpOrderAddDto.setCheckContractUser(thirdDto.getCheckContractUser());
        tmpOrderAddDto.setSubSeries(thirdDto.getNextSeries());
        tmpOrderAddDto.setLaunchWave(thirdDto.getListBand());
        tmpOrderAddDto.setSeasonalType(thirdDto.getSeasonalProp());
        tmpOrderAddDto.setCheckContractDate(initTime(thirdDto.getCheckContractDate()));
        tmpOrderAddDto.setConfirmContractDate(initTime(thirdDto.getConfirmContractDate()));
        return tmpOrderAddDto;
    }

    private List<DataCountryViewDto> getDataCountryViewDtos(ThirdEScmOrderDto thirdDto) {
        List<String> countryCodes = Arrays.asList("CN0", "CN1", "CN2", "CN3", "CN4", "CN5");
        if (StringUtils.isBlank(thirdDto.getCountryRegionCode())
                || countryCodes.contains(thirdDto.getCountryRegionCode())) {
            thirdDto.setCountryRegionCode("CN");
        }
        List<DataCountryViewDto> countryViewDtos = dataCountryClient.queryList(DataCountryQueryDto.builder().eqCode(thirdDto.getCountryRegionCode()).build());
        return countryViewDtos;
    }


    /**
     * 初始化时间格式
     *
     * @param time 时间
     * @return {@link String}
     */
    private LocalDateTime initTime(String time) {
        if (StrUtil.isBlank(time)) {
            return null;
        }
        String returnTime;
        if (!time.contains(".")) {
            returnTime = time.replace("T", " ");
        } else {
            returnTime = time.replace("T", " ").substring(0, time.indexOf('.'));
        }
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(returnTime, df);
    }

    /**
     * 通过字典MAP获取指定key对应的数据
     *
     * @param dictDetailList dict详细列表
     * @param selectCode     选择代码
     * @param paramCode      param代码
     * @return {@link DataDictionaryDetailViewDto}
     */
    private DataDictionaryDetailViewDto useDictMapGetData(List<DataDictionaryDetailViewDto> dictDetailList, String selectCode, String paramCode) {
        return dictDetailList.stream().filter(i -> i.getDictionaryCode().equals(selectCode) && i.getDictCode().equals(paramCode))
                .findFirst().orElse(null);
    }

    /**
     * 通过字典MAP获取指定key对应的数据
     *
     * @param dictDetailList dict详细列表
     * @param selectCode     选择代码
     * @param paramName      param名称
     * @return {@link DataDictionaryDetailViewDto}
     */
    private DataDictionaryDetailViewDto useDictMapByNameGetData(List<DataDictionaryDetailViewDto> dictDetailList, String selectCode, String paramName) {
        return dictDetailList.stream().filter(i -> i.getDictionaryCode().equals(selectCode) && i.getDictName().equals(paramName))
                .findFirst().orElse(null);
    }

    /**
     * 获取dict地图
     *
     * @param dictDetailList dict详细列表
     * @param selectCode     选择代码
     * @return {@link Map}<{@link String}, {@link String}>
     */
    private Map<String, String> getDictMap(List<DataDictionaryDetailViewDto> dictDetailList, String selectCode) {
        Map<String, String> dictMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dictDetailList)) {
            dictMap = dictDetailList.stream().filter(i -> selectCode.equals(i.getDictionaryCode())).collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
        }
        return dictMap;
    }

    /**
     * 初始化查询
     *
     * @param queryDto 查询dto
     */
    @Override
    public boolean initQuery(OrderQueryDto queryDto) {

        if (StrUtil.isNotBlank(queryDto.getBrandId()) || StrUtil.isNotBlank(queryDto.getStage()) ||
                StrUtil.isNotBlank(queryDto.getQuarter()) || StrUtil.isNotBlank(queryDto.getModelCode())
                || StrUtil.isNotBlank(queryDto.getSeriesId())) {
            List<ModelViewDto> modelViewDtoList = modelService.queryModelList(ModelQueryDto.builder().eqBrandId(queryDto.getBrandId())
                    .eqStageDictionaryDetailCode(queryDto.getStage())
                    .eqQuarterDictionaryDetailCode(queryDto.getQuarter())
                    .likeModelCode(queryDto.getModelCode())
                    .styleClassifyName(queryDto.getStyleClassifyName())
                    .seriesId(queryDto.getSeriesId())
                    .build());
            if (CollUtil.isEmpty(modelViewDtoList)) {
                return false;
            }
            queryDto.setStyleIdList(modelViewDtoList.stream().map(ModelViewDto::getId).filter(StrUtil::isNotBlank).distinct().toList());
        }


        return true;
    }

    /**
     * 通过生产订单查询订单列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderViewDto }>
     */
    @Override
    public List<OrderViewDto> queryListByProductionOrder(OrderQueryDto queryDto) {
        ProductionOrder productionOrder = productionOrderBiz.queryById(queryDto.getProductionOrderId());
        if (productionOrder == null) {
            return null;
        }
        List<Order> orderList = commonLogic.getOrderList(productionOrder.getId());
        List<OrderViewDto> dtoList = OrderMapper.INSTANCE.entityList2ViewDtoList(orderList);
        initListResult(dtoList);
        return dtoList;
    }


    /**
     * 初始化列表查询结果
     *
     * @param dtoList dto列表
     */
    private void initListResult(List<OrderViewDto> dtoList) {
        if (CollUtil.isNotEmpty(dtoList)) {
            //款式主键
            List<String> styleIdList = dtoList.stream().map(OrderViewDto::getStyleId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, ModelViewDto> modelMap = new HashMap<>();
            if (CollUtil.isNotEmpty(styleIdList)) {
                List<ModelViewDto> modelViewDtoList = modelService.queryModelList(ModelQueryDto.builder().idList(styleIdList).build());
                if (CollUtil.isNotEmpty(modelViewDtoList)) {
                    modelMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
                }
            }


            //订单主键及键值对
            Map<String, List<OrderDetails>> detailMap = new HashMap<>();
            List<String> idList = dtoList.stream().map(OrderViewDto::getId).filter(StrUtil::isNotBlank).distinct().toList();
            if (CollUtil.isNotEmpty(idList)) {
                List<OrderDetails> orderDetailList = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(idList).build());
                if (CollUtil.isNotEmpty(orderDetailList)) {
                    detailMap = orderDetailList.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
                }
            }

            for (OrderViewDto orderViewDto : dtoList) {
                orderViewDto.setSourceName(Source.getNameByCode(orderViewDto.getSource()));
                if (CollUtil.isNotEmpty(modelMap) && StrUtil.isNotBlank(orderViewDto.getStyleId())) {
                    ModelViewDto model = modelMap.get(orderViewDto.getStyleId());
                    if (model != null) {
                        orderViewDto.setBrandName(model.getBrandName());
                        orderViewDto.setModelCode(model.getModelCode());
                        orderViewDto.setTopicName(model.getTopicName());
                        orderViewDto.setStoryPack(model.getStoryPack());
                        orderViewDto.setStyleClassifyName(model.getStyleClassifyName());
                        orderViewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                        orderViewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                        orderViewDto.setKnitWovenDictionaryDetailName(model.getKnitWovenDictionaryDetailName());
                        orderViewDto.setSeriesName(model.getSeriesName());
                        orderViewDto.setBusinessPieceName(model.getBusinessPieceName());
                        orderViewDto.setImgUrlList(model.getImgUrlList());
                        orderViewDto.setDevelopmentStyleNo(Optional.ofNullable(orderViewDto.getDevelopmentStyleNo()).filter(StrUtil::isNotBlank).orElse(model.getModelCode()));
                    }
                }

                //是否免费(前端回显使用)
                if (orderViewDto.getFreeFlag()) {
                    orderViewDto.setFreeFlagName("是");
                } else {
                    orderViewDto.setFreeFlagName("否");
                }

                //短出数默认写0
                orderViewDto.setShortage(0);

                //写入订单数量
                if (CollUtil.isNotEmpty(detailMap)) {
                    List<OrderDetails> orderDetails = detailMap.get(orderViewDto.getId());
                    if (CollUtil.isNotEmpty(orderDetails)) {
                        orderViewDto.setOrderQuality(orderDetails.stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetails::getNumber).sum());
                    }
                }

                //审核状态(前端回显使用)
                if (orderViewDto.getAuditStatus()) {
                    orderViewDto.setAuditStatusName("已审核");
                } else {
                    orderViewDto.setAuditStatusName("待审核");
                }
            }

        }
    }


    /**
     * 初始化对象查询结果
     *
     * @param orderViewDto 订单视图dto
     */
    private void initVoResult(OrderViewDto orderViewDto) {
        if (orderViewDto != null) {
            ModelViewDto modelViewDto = modelService.queryById(orderViewDto.getStyleId());
            if (modelViewDto != null) {
                orderViewDto.setModelList(CollUtil.toList(modelViewDto));
                orderViewDto.setModelCode(modelViewDto.getModelCode());
                orderViewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                orderViewDto.setBrandName(modelViewDto.getBrandName());
                orderViewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                orderViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                orderViewDto.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
                orderViewDto.setBusinessPieceName(modelViewDto.getBusinessPieceName());
                orderViewDto.setSeriesName(modelViewDto.getSeriesName());
                orderViewDto.setTopicName(modelViewDto.getTopicName());
                orderViewDto.setStoryPack(modelViewDto.getStoryPack());
                orderViewDto.setImgUrlList(modelViewDto.getImgUrlList());
            }
            //写入订单数量
            List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderId(orderViewDto.getId()).build());
            if (CollUtil.isNotEmpty(orderDetails)) {
                orderViewDto.setOrderQuality(orderDetails.stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetails::getNumber).sum());
            }
            //客户信息 todo 客户国家信息来源取值为自己选的，字段变了
//            if (StrUtil.isNotBlank(orderViewDto.getCustomerId())) {
//                DataCustomerViewDto dataCustomerViewDto = customerClient.queryById(orderViewDto.getCustomerId());
//                if (dataCustomerViewDto != null) {
//                    orderViewDto.setCustomerCountryCode(dataCustomerViewDto.getCountryCode());
//                    orderViewDto.setCustomerCountryName(dataCustomerViewDto.getCountryName());
//                }
//            }

            //来源名称
            orderViewDto.setSourceName(Source.getNameByCode(orderViewDto.getSource()));
            //拼接编辑动态表格
            orderViewDto.setTrendsTable(commonLogic.mixTrendsTable(orderViewDto.getStyleId(), orderViewDto.getId(), Boolean.TRUE));
        }
    }


    /**
     * 删除订单详情信息
     *
     * @param orderId 订单id
     */
    private void removeOrderDetail(String orderId) {
        priceBiz.remove(new QueryWrapper<OrderColorPrice>().lambda().eq(OrderColorPrice::getOrderId, orderId));
        detailsBiz.remove(new QueryWrapper<OrderDetails>().lambda().eq(OrderDetails::getOrderId, orderId));
    }


    /**
     * 初始化添加对象的中文回显
     *
     * @param addDto 添加dto
     */
    private void initAddDto(OrderAddDto addDto) {
        //初始化订单属性
        addDto.setOrderAttributeName(getDictName(addDto.getOrderAttribute(), SelectDataSource.ORDER_PROPERTIES.getCode()));
        //初始化销售类型
        addDto.setSaleTypeName(getDictName(addDto.getSaleType(), SelectDataSource.SALES_TYPE.getCode()));
        //获取订单类型
        addDto.setOrderBatchName(getDictName(addDto.getOrderBatch(), SelectDataSource.ORDER_BATCH.getCode()));
        //初始化收货仓
        addDto.setWarehouseName(getWareHouse(addDto.getWarehouseId()));
        //初始化计量单位
        addDto.setOrderUnitName(getOrderUnitName(addDto.getOrderUnit()));
        //获取客商档案的映射map
        Map<String, DataCustomerViewDto> customerMap = customerClient.queryMapByIds(CollUtil.toList(addDto.getCustomerId(), addDto.getServiceCustomerId()));
        if (CollUtil.isNotEmpty(customerMap)) {
            //设置客户与送达方
            getCustomerNameAndCountry(addDto, customerMap);
        }

        if (StrUtil.isBlank(addDto.getCountryId())) {
            throw new ServiceException("销售国家必填");
        }
        //国家赋值
        DataCountryViewDto dataCountryViewDto = dataCountryClient.queryById(addDto.getCountryId());
        if (ObjectUtil.isEmpty(dataCountryViewDto)) {
            throw new ServiceException("销售国家为选择为空数据");
        }
        addDto.setCountryId(dataCountryViewDto.getId());
        addDto.setCountryCode(dataCountryViewDto.getCode());
        addDto.setCountryName(dataCountryViewDto.getName());
    }

    /**
     * 初始化编辑对象的的中文回显
     *
     * @param modifyDto 修改dto
     */
    private void initModifyDto(Order before, OrderModifyDto modifyDto) {
        if (!ObjectUtil.equal(before.getOrderAttribute(), modifyDto.getOrderAttribute())) {
            modifyDto.setOrderAttributeName(getDictName(modifyDto.getOrderAttribute(), SelectDataSource.ORDER_PROPERTIES.getCode()));
        }
        if (!ObjectUtil.equal(before.getSaleType(), modifyDto.getSaleType())) {
            modifyDto.setSaleTypeName(getDictName(modifyDto.getSaleType(), SelectDataSource.SALES_TYPE.getCode()));
        }
        if (!ObjectUtil.equal(before.getOrderBatch(), modifyDto.getOrderBatch())) {
            modifyDto.setOrderBatchName(getDictName(modifyDto.getOrderBatch(), SelectDataSource.ORDER_BATCH.getCode()));
        }
        if (!ObjectUtil.equal(before.getWarehouseId(), modifyDto.getWarehouseId())) {
            modifyDto.setWarehouseName(getWareHouse(modifyDto.getWarehouseId()));
        }

        if (!ObjectUtil.equal(before.getOrderUnit(), modifyDto.getOrderUnit())) {
            modifyDto.setOrderUnitName(getOrderUnitName(modifyDto.getOrderUnit()));
        }
        List<String> customerId = new ArrayList<>();
        if (!ObjectUtil.equal(before.getCustomerId(), modifyDto.getCustomerId())) {
            customerId.add(modifyDto.getCustomerId());
        }
        if (!ObjectUtil.equal(before.getServiceCustomerId(), modifyDto.getServiceCustomerId())) {
            customerId.add(modifyDto.getServiceCustomerId());
        }
        if (CollUtil.isNotEmpty(customerId)) {
            Map<String, DataCustomerViewDto> customerMap = customerClient.queryMapByIds(customerId);
            if (CollUtil.isNotEmpty(customerMap)) {
                //获取客户名称
                DataCustomerViewDto dataCustomerViewDto = customerMap.get(modifyDto.getCustomerId());
                if (dataCustomerViewDto != null) {
                    modifyDto.setCustomerName(dataCustomerViewDto.getName());
                    //todo 注:现在国家的概念直接走新增，或者escm那边同步过来，不走客商的国家 这个注释存在一段时间，稳点一下后面删除
//                    modifyDto.setCustomerCountryId(dataCustomerViewDto.getCountryId());
//                    modifyDto.setCustomerCountryCode(dataCustomerViewDto.getCountryCode());
//                    modifyDto.setCustomerCountryName(dataCustomerViewDto.getCountryName());
                }

                //获取送达方
                DataCustomerViewDto serviceCustomer = customerMap.get(modifyDto.getServiceCustomerId());
                if (serviceCustomer != null) {
                    modifyDto.setServiceCustomerName(serviceCustomer.getName());
                }
            }
        }
        if (StrUtil.isBlank(modifyDto.getCountryId())) {
            throw new ServiceException("销售国家必填");
        }
        //国家赋值
        DataCountryViewDto dataCountryViewDto = dataCountryClient.queryById(modifyDto.getCountryId());
        if (ObjectUtil.isEmpty(dataCountryViewDto)) {
            throw new ServiceException("销售国家为选择为空数据");
        }
        modifyDto.setCountryId(dataCountryViewDto.getId());
        modifyDto.setCountryCode(dataCountryViewDto.getCode());
        modifyDto.setCountryName(dataCountryViewDto.getName());
    }

    /**
     * 获取客户名称
     *
     * @param addDto      新增对象
     * @param customerMap 客户键值对
     * @return {@link String}
     */
    private void getCustomerNameAndCountry(OrderAddDto addDto, Map<String, DataCustomerViewDto> customerMap) {
        if (StrUtil.isNotBlank(addDto.getCustomerId())) {
            DataCustomerViewDto dataCustomerViewDto = customerMap.get(addDto.getCustomerId());
            if (dataCustomerViewDto != null) {
                addDto.setCustomerId(dataCustomerViewDto.getId());
                addDto.setCustomerName(dataCustomerViewDto.getName());
                //todo  注:现在国家的概念直接走新增，或者escm那边同步过来，不走客商的国家 这个注释存在一段时间，稳点一下后面删除
//                addDto.setCustomerCountryId(dataCustomerViewDto.getCountryId());
//                addDto.setCustomerCountryCode(dataCustomerViewDto.getCountryCode());
//                addDto.setCustomerCountryName(dataCustomerViewDto.getCountryName());
            }
        }
        if (StrUtil.isNotBlank(addDto.getServiceCustomerId())) {
            DataCustomerViewDto dataCustomerViewDto = customerMap.get(addDto.getServiceCustomerId());
            if (dataCustomerViewDto != null) {
                addDto.setServiceCustomerName(dataCustomerViewDto.getName());
            }
        }
    }


    /**
     * 通过字典代码来回显字典名称
     *
     * @param dictCode dict码
     * @return {@link String}
     */
    private String getDictName(String dictDetailCode, String dictCode) {
        if (StrUtil.isNotBlank(dictDetailCode)) {
            DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(dictCode)
                    .dictCode(dictDetailCode)
                    .build();

            DataDictionaryDetailViewDto detailViewDto = detailClient.queryByModel(dictionaryDetailQueryDto);
            if (detailViewDto != null) {
                return detailViewDto.getDictName();
            }
        }
        return null;
    }

    /**
     * 获得收货仓中文回显字段
     *
     * @param wareHouse 仓库
     * @return {@link String}
     */
    private String getWareHouse(String wareHouse) {
        if (StrUtil.isNotBlank(wareHouse)) {
            DataReceiveWarehouseViewDto warehouseViewDto = warehouseClient.queryById(wareHouse);
            if (warehouseViewDto != null) {
                return warehouseViewDto.getName();
            }
        }
        return null;
    }

    /**
     * 获取订单单位名称
     *
     * @param orderUnit 订单单位
     * @return {@link String}
     */
    private String getOrderUnitName(String orderUnit) {
        if (StrUtil.isNotBlank(orderUnit)) {
            DataUnitViewDto dataUnitViewDto = unitClient.queryById(orderUnit);
            if (dataUnitViewDto != null) {
                return dataUnitViewDto.getName();
            }
        }
        return null;
    }


    /**
     * 动态表格的数据进行保存
     *
     * @param orderId        订单id
     * @param styleId        款式主键
     * @param trendsTableObj 动态表格
     */
    private void saveTrendTable(Object trendsTableObj, String styleId, String orderId) {
        List<OrderColorPriceAddDto> priceList = new ArrayList<>();
        List<OrderDetailsAddDto> detailList = new ArrayList<>();
        JSONObject trendsTable = JSONUtil.parseObj(trendsTableObj);
        //新增判断
        if (trendsTable.isEmpty()) {
            throw new ServiceException("数据异常，颜色尺码数据均为空值");
        }
        //解析表头，得到键值对
        JSONArray columns = trendsTable.getJSONArray("columns");
        Map<String, String> sizeMap = new HashMap<>();
        for (int i = 3; i < columns.size(); i++) {
            JSONObject tmpSizeObj = columns.getJSONObject(i);
            if (tmpSizeObj != null) {
                String dataIndex = tmpSizeObj.getStr("dataIndex");
                if (StrUtil.isNotBlank(dataIndex) && !Objects.equals(dataIndex, "total")) {
                    sizeMap.put(tmpSizeObj.getStr("dataIndex"), tmpSizeObj.getStr("title"));
                }
            }
        }
        //写入数据
        JSONArray dataSource = trendsTable.getJSONArray("dataSource");
        if (CollUtil.isEmpty(dataSource)) {
            return;
        }

        //查询货号(将货号 和 货号标识拼接映射)
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(styleId).build());

        Map<String, String> oldArticleAndSuitJoint = new HashMap<>();
        getOldArticleAndSuitJoint(oldArticleAndSuitJoint, modelColourGroups);

        for (int i = 0; i < dataSource.size(); i++) {
            JSONObject tmpDataSourceObj = dataSource.getJSONObject(i);
            String articleNo = tmpDataSourceObj.getStr("articleNo");
            if (StrUtil.equals(articleNo, "合计")) {
                continue;
            }
            OrderColorPriceAddDto tmpPriceAddDto = getOrderColorPriceAddDto(styleId, orderId, tmpDataSourceObj);
            priceList.add(tmpPriceAddDto);

            for (String sizeKey : sizeMap.keySet()) {
                if (!tmpDataSourceObj.containsKey(sizeKey)) {
                    continue;
                }
                if (StrUtil.isNotBlank(tmpDataSourceObj.getStr(sizeKey)) && tmpDataSourceObj.getLong(sizeKey) == 0L) {
                    continue;
                }
                OrderDetailsAddDto tmpDetailAddDto = new OrderDetailsAddDto();
                tmpDetailAddDto.setOrderId(orderId);
                tmpDetailAddDto.setStyleId(styleId);
                tmpDetailAddDto.setArticleNo(tmpDataSourceObj.getStr("articleNo"));
                //套装货号标识
                tmpDetailAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(tmpDetailAddDto.getArticleNo(), tmpDetailAddDto.getArticleNo()));
                tmpDetailAddDto.setColour(tmpDataSourceObj.getStr("color"));
                tmpDetailAddDto.setMeasures(sizeMap.get(sizeKey));
                tmpDetailAddDto.setNumber(Optional.ofNullable(tmpDataSourceObj.getLong(sizeKey)).orElse(0L));
                detailList.add(tmpDetailAddDto);
            }
        }
        if (CollUtil.isNotEmpty(priceList)) {
            priceBiz.batchAdd(priceList);
        }
        if (CollUtil.isNotEmpty(detailList)) {
            detailsBiz.batchAdd(detailList);
        }
    }

    private static OrderColorPriceAddDto getOrderColorPriceAddDto(String styleId, String orderId, JSONObject tmpDataSourceObj) {
        OrderColorPriceAddDto tmpPriceAddDto = new OrderColorPriceAddDto();

        //写入颜色价格对象
        tmpPriceAddDto.setOrderId(orderId);
        tmpPriceAddDto.setStyleId(styleId);
        tmpPriceAddDto.setTaxRate(new BigDecimal(TaxRate.TAX_RATE_13.getCode()));
        tmpPriceAddDto.setArticleNo(tmpDataSourceObj.getStr("articleNo"));
        //套装货号标识
        tmpPriceAddDto.setArticleNoSuitJoint(tmpDataSourceObj.getStr(tmpPriceAddDto.getArticleNo(), tmpPriceAddDto.getArticleNo()));
        tmpPriceAddDto.setColour(tmpDataSourceObj.getStr("color"));
        if (StrUtil.isNotBlank(tmpDataSourceObj.getStr("amount"))) {
            BigDecimal amount = new BigDecimal(tmpDataSourceObj.getStr("amount"));
            if (amount.compareTo(new BigDecimal("10000")) >= 0) {
                throw new ServiceException("货号" + tmpPriceAddDto.getArticleNo() + "设置金额超过最大限制");
            }
            tmpPriceAddDto.setPrice(amount);
        }
        return tmpPriceAddDto;
    }


    /**
     * 创建历史记录
     *
     * @param orderId 订单ID
     */
    private void createHis(String orderId) {
        //获取当前的销售订单及明细并调用his表方法
        Order order = biz.queryById(orderId);
        OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);

        List<OrderColorPrice> orderColorPrices = priceBiz.queryList(OrderColorPriceQueryDto.builder().eqOrderId(orderId).build());
        List<OrderColorPriceViewDto> priceList = OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(orderColorPrices);
        orderViewDto.setPriceList(priceList);

        List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().eqOrderId(orderId).build());
        List<OrderDetailsViewDto> detailsList = OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetails);
        orderViewDto.setDetailList(detailsList);

        salesOrderHisService.createSalesOrderHis(orderViewDto);
    }
}
