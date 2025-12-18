package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.InstructFormMarkerPropClient;
import com.cnatii.mom.common.crop.client.MatingKittingProgressClient;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.product.dto.add.InstructCropAddDto;
import com.cnatii.mom.common.product.dto.add.InstructSettingOrderAddDto;
import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructCropModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.OrderMapper;
import com.cnatii.mom.product.service.InstructCropService;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.InstructCropQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪指令单主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Service
@AllArgsConstructor
public class InstructCropServiceImpl implements InstructCropService {

    private final InstructCropBiz instructCropBiz;
    private final InstructSettingOrderBiz instructSettingOrderBiz;
    private final MarkerPropBiz markerPropBiz;
    private final MarkerPropBedBiz markerPropBedBiz;
    private final MarkerPropBedNumBiz markerPropBedNumBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelBiz modelBiz;
    private final ModelSizeBiz modelSizeBiz;
    private final ModelPartBiz modelPartBiz;
    private final OrderBiz orderBiz;
    private final OrderDetailsBiz orderDetailsBiz;
    private final ProductionOrderBiz productionOrderBiz;
    private final OrderAddQuantityBiz orderAddQuantityBiz;



    @Resource
    private DataSizeClient dataSizeClient;

    @Resource
    private InstructFormMarkerPropClient instructFormMarkerPropClient;
    @Resource
    private MatingKittingProgressClient matingKittingProgressClient;
    @Resource
    private MarkerPropArticleNoMergeBiz markerPropArticleNoMergeBiz;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;


    @Override
    public PageInfo<InstructCropViewDto> queryInstructCropPage(InstructCropQueryDto queryInstructCropDto) {

        //款式模糊查询
        if (StrUtil.isNotBlank(queryInstructCropDto.getModelCode())){
            //因为后面款式code可能要精准匹配，modelCode就不能加模糊注解
            queryInstructCropDto.setLikeModelCode(queryInstructCropDto.getModelCode());
            queryInstructCropDto.setModelCode(null);
        }

        PageInfo<InstructCropViewDto> pageInfo = instructCropBiz.queryInstructCropPage(queryInstructCropDto);
        if (pageInfo == null){
            return null;
        }

        List<InstructCropViewDto> viewDtos = pageInfo.getList();
        //查询裁剪治指令单id列表
        List<String> cropIdList = viewDtos.stream().map(InstructCropViewDto::getId).toList();

        //查询下单数
        Map<String, List<InstructSettingOrder>> settingOrderGroup;
        List<InstructSettingOrder> settingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().productInstructCropIdList(cropIdList).build());
        if (CollUtil.isNotEmpty(settingOrders)){
            settingOrderGroup = settingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getProductInstructCropId));
        }else {
            settingOrderGroup = new HashMap<>();
        }

        //查看角色校验展示按钮(包含 生管 按钮特殊处理)
        int productionControlStatusNum = isProductionControlStatus() ? 1 : 0;

        //遍历处理数据
        for (InstructCropViewDto viewDto : viewDtos) {
            //裁剪指令单状态
            viewDto.setCropStatusName(ProductInstructCropStatus.getNameByValue(viewDto.getCropStatus()));
            //裁剪类型
            viewDto.setInstructCropTypeName(ProductInstructCropType.getNameByValue(viewDto.getInstructCropType()));
            //下单数
            List<InstructSettingOrder> settingOrderList = settingOrderGroup.get(viewDto.getId());
            if (CollUtil.isNotEmpty(settingOrderList)){
                int settingOrderSum = settingOrderList.stream().mapToInt(InstructSettingOrder::getSumNum).sum();
                viewDto.setSettingOrderNum(settingOrderSum);
            }
            //唛架配套数 todo

            //按钮状态
            //1-编辑 删除 确认唛架
            //2-编辑 删除 下发裁剪
            //3-查看 取消裁剪
            if (viewDto.getCropStatus().equals(ProductInstructCropStatus.WAIT_MARKER.getValue())){
                viewDto.setBtnsStatus(1);
            }else if (viewDto.getCropStatus().equals(ProductInstructCropStatus.WAIT_PUSH.getValue())){
                viewDto.setBtnsStatus(2);
            }else {
                viewDto.setBtnsStatus(3);
            }
            //生管按钮状态
            viewDto.setProductionControlStatus(productionControlStatusNum);
        }


        return pageInfo;
    }

    private boolean isProductionControlStatus() {
        String userId = LoginHelper.getUserId();
        List<AccountUserRoleViewDto> roleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().userId(userId).build());
        boolean productionControlStatus = roleViewDtos.stream().anyMatch(f -> f.getRoleName() != null && f.getRoleName().contains("生管"));
        return productionControlStatus;
    }

    /**
     * 删除裁剪指令单
     *
     * @param id 裁剪指令单id
     * @return 删除结果
     */
    @Override
    public Boolean delete(String id) {


        //查询是否有下发的数据，已下发不可删除
        long count = markerPropBiz.count(new LambdaQueryWrapper<MarkerProp>()
                .select(MarkerProp::getId)
                .eq(MarkerProp::getCropDetailStatus,ProductInstructCropStatus.COMPLETE_PUSH.getValue())
                .eq(MarkerProp::getProductInstructCropId, id));
        if (count > 0){
            throw new ServiceException("改裁剪指令单有已下发的唛架,不可删除");
        }

        //删除裁剪指令单
        Boolean deleteCrop = instructCropBiz.delete(id);
        //删除具体订单数据
        instructSettingOrderBiz.remove(new LambdaQueryWrapper<InstructSettingOrder>().eq(InstructSettingOrder::getProductInstructCropId, id));
        //删除唛架数据
        markerPropBiz.remove(new LambdaQueryWrapper<MarkerProp>().eq(MarkerProp::getProductInstructCropId, id));
        //删除唛架床次
        markerPropBedBiz.remove(new LambdaQueryWrapper<MarkerPropBed>().eq(MarkerPropBed::getProductInstructCropId, id));
        //删除唛架床次明细
        markerPropBedNumBiz.remove(new LambdaQueryWrapper<MarkerPropBedNum>().eq(MarkerPropBedNum::getProductInstructCropId, id));
        return deleteCrop;
    }

    /**
     * 取消裁剪指令单
     *
     * @param modifyDto 裁剪指令单修改参数
     * @return 取消结果
     */
    @Override
    public Boolean cancelCrop(InstructCropModifyDto modifyDto) {

        String cropId = modifyDto.getId();
        //校验主键
        if (StrUtil.isBlank(cropId)){
            throw new ServiceException("主键id未传");
        }
        //查询裁剪指令单
        InstructCrop instructCrop = instructCropBiz.queryById(modifyDto.getId());
        if (!instructCrop.getCropStatus().equals(ProductInstructCropStatus.COMPLETE_PUSH.getValue())){
            throw new ServiceException("不是已下发的不能取消裁剪");
        }

        //查询裁剪任务是否有拉布数据
        List<InstructFormMarkerPropViewDto> markerPropViewDtoList = instructFormMarkerPropClient.queryList(InstructFormMarkerPropQueryDto.builder().productInstructCropId(cropId).build());
        if (CollUtil.isNotEmpty(markerPropViewDtoList)){
            //任意一个任务不满足(非待拉布) 不允许删除
            boolean anyMatch = markerPropViewDtoList.stream().anyMatch(markerPropView -> !markerPropView.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue()));
            if (anyMatch){
                throw new ServiceException("已有任务拉布过,不支持球取消裁剪");
            }else {
                Boolean deleteFlag = instructFormMarkerPropClient.delete(InstructFormMarkerPropModifyDto.builder().productInstructCropId(cropId).build());
            }
        }

        //修改裁剪指令状态
        boolean returnFlag;
        //更新裁剪指令单下发状态(更新未待下发)
        returnFlag = instructCropBiz.updateById(InstructCrop.builder().id(cropId).cropStatus(ProductInstructCropStatus.WAIT_PUSH.getValue()).build());

        //更新唛架下发状态
        LambdaUpdateWrapper<MarkerProp> updateWrapper = new LambdaUpdateWrapper<MarkerProp>()
                .set(MarkerProp::getCropDetailStatus, ProductInstructCropStatus.WAIT_PUSH.getValue())
                .eq(MarkerProp::getProductInstructCropId, cropId);
        returnFlag = markerPropBiz.update(updateWrapper);


        LambdaUpdateWrapper<MarkerPropBed> updateWrapperBed = new LambdaUpdateWrapper<MarkerPropBed>()
                .set(MarkerPropBed::getCropPushStatus, Boolean.FALSE)
                .eq(MarkerPropBed::getProductInstructCropId, cropId);
        markerPropBedBiz.update(updateWrapperBed);

        return returnFlag;
    }

    /**
     * 查询裁剪指令单(货号数据)
     *
     * @param cropQueryDto 裁剪指令单参数
     * @return 裁剪指令单主表列表
     */
    @Override
    public InstructCropGetNewVo queryArticleList(InstructCropQueryDto cropQueryDto) {

        //校验传参
        if (StrUtil.isBlank(cropQueryDto.getId())){
            throw new ServiceException("裁剪指令单主键不能为空:id");
        }
        InstructCrop instructCrop = instructCropBiz.queryById(cropQueryDto.getId());
        if (instructCrop == null){
            throw new ServiceException("裁剪指令单主键查询不到数据");
        }

        //转换数据
        InstructCropGetNewVo instructCropGetNewVo = BeanUtil.copyProperties(instructCrop, InstructCropGetNewVo.class);

//        markerPropArticleNoMergeBiz.queryList(MarkerPropArticleNoMergeQueryDto.builder().productInstructCropId(cropQueryDto.getId()).build());

        //查询货号数据
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(instructCrop.getModelId()).build());
        List<String> articleNoList = new ArrayList<>();
        List<CommonSelectDto> commonSelectDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            Map<String, List<ModelColourGroup>> articleNoGroup = modelColourGroups.stream().sorted(Comparator.comparing(ModelColourGroup::getOldArticleNo)).collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo,LinkedHashMap::new, Collectors.toList()));
            articleNoList.addAll(articleNoGroup.keySet().stream().sorted().toList());
            for (Map.Entry<String, List<ModelColourGroup>> articleNoEntry : articleNoGroup.entrySet()) {
                ModelColourGroup modelColourGroup = articleNoEntry.getValue().get(0);
                CommonSelectDto tmpDto = new CommonSelectDto();
                tmpDto.setCode(modelColourGroup.getOldArticleNo());
                tmpDto.setName(modelColourGroup.getColourDetails());
                commonSelectDtoList.add(tmpDto);
            }
            List<MarkerPropArticleNoMerge> propArticleNoMerges = markerPropArticleNoMergeBiz.queryList(MarkerPropArticleNoMergeQueryDto.builder().neArticleNoList(articleNoList).productInstructCropId(cropQueryDto.getId()).build());
            if (CollUtil.isNotEmpty(propArticleNoMerges)){
                propArticleNoMerges.forEach(propArticleNoMerge -> {
                    CommonSelectDto tmpDto = new CommonSelectDto();
                    tmpDto.setCode(propArticleNoMerge.getArticleNo());
                    tmpDto.setName(propArticleNoMerge.getColor());
                    commonSelectDtoList.add(tmpDto);
                    articleNoList.add(propArticleNoMerge.getArticleNo());
                });
            }
        }
        //货号赋值
        instructCropGetNewVo.setArticleNoList(articleNoList);
        instructCropGetNewVo.setSelectList(commonSelectDtoList);

        return instructCropGetNewVo;
    }

    /**
     * 查询裁剪指令单订单数量
     *
     * @param cropQueryDto 查询参数
     * @return 裁剪指令单订单数据
     */
    @Override
    public InstructCropGetNewVo taQueryOrderInfoList(InstructCropQueryDto cropQueryDto) {

        //如果没有主键id 则校验生产单主键、裁剪类型
        if (StrUtil.isBlank(cropQueryDto.getId())){
            //新增查看数据
            return addGetInstructCropGetNewVo(cropQueryDto);
        }else {
            //更新查看数据
            return updateGetInstructCropGetNewVo(cropQueryDto);
        }
    }

    /**
     * 保存裁剪指令单订单数据
     *
     * @param cropGetNewVo 裁剪指令单订单数据
     * @return 保存结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean taSaveInstructFormOrderInfo(InstructCropGetNewVo cropGetNewVo) {

        //裁剪指令单主键
        String id = cropGetNewVo.getId();
        //生产订单主键
        String productionOrderId = cropGetNewVo.getProductionOrderId();
        if (StrUtil.isBlank(productionOrderId)){
            throw new ServiceException("裁剪指令单关联生产订单主键不能为空:productionOrderId");
        }
        //裁剪指令单保存的订单数据
        List<OrderInfoVo> orderInfoList = cropGetNewVo.getOrderInfoList();
        if (CollUtil.isEmpty(orderInfoList)){
            throw new ServiceException("裁剪指令单订单数据不能为空:orderInfoList");
        }
        //款式校验
        String modelId = cropGetNewVo.getModelId();
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("裁剪指令单款式主键数据不能为空:modelId");
        }
        //裁剪类型不能为空
        Integer instructCropType = cropGetNewVo.getInstructCropType();
        if (instructCropType == null){
            throw new ServiceException("裁剪指令单裁剪类型不能为空:instructCropType");
        }

        //查询生产订单关联的订单信息(解析订单保存信息)
        List<OrderInfoVo> addOrderInfoVoList = cropGetNewVo.getOrderInfoList();

        //新增指令单订单数据
        List<MarkerPropArticleNoMergeAddDto> markerPropArticleNoAddDtos = new ArrayList<>();

        //批量保存数据解析
        List<InstructSettingOrderAddDto> settingOrderAddDtos = getAddAndUpdateInstructSettingOrderAddDtos(addOrderInfoVoList, modelId, productionOrderId,markerPropArticleNoAddDtos);

        //获取是否是编辑的数据
        if (StrUtil.isBlank(id)){
            //新增过来的数据
            //初始新增裁剪指令单数据
            handleInitAddInstructCropAdd(cropGetNewVo, settingOrderAddDtos,markerPropArticleNoAddDtos);


        }else {
            //编辑数据
            handleUpdateInstructCropDetail(instructCropType, id, settingOrderAddDtos, productionOrderId);

            //修改或者新增裁剪指令单货号数据
            handleUpdateAndAddPropArticleNo(id, markerPropArticleNoAddDtos);
        }

        return true;
    }

    private void handleUpdateAndAddPropArticleNo(String id, List<MarkerPropArticleNoMergeAddDto> markerPropArticleNoAddDtos) {
        List<MarkerPropArticleNoMerge> propArticleNoMerges = markerPropArticleNoMergeBiz.queryList(MarkerPropArticleNoMergeQueryDto.builder().productInstructCropId(id).build());
        Map<String, MarkerPropArticleNoMerge> propArticleNoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(propArticleNoMerges)){
            propArticleNoMap.putAll(propArticleNoMerges.stream().collect(Collectors.toMap(MarkerPropArticleNoMerge::getArticleNo,Function.identity(), (old, newValue) -> old)));
        }
        markerPropArticleNoAddDtos.forEach(markerPropArticleNoMerge -> {
            MarkerPropArticleNoMerge propArticleNoMerge = propArticleNoMap.get(markerPropArticleNoMerge.getArticleNo());
            if (propArticleNoMerge != null){
                propArticleNoMerge.setWorkshopType(markerPropArticleNoMerge.getWorkshopType());
                markerPropArticleNoMergeBiz.updateById(propArticleNoMerge);
            }else {
                markerPropArticleNoMergeBiz.add(markerPropArticleNoMerge);
            }
        });
    }

    /**
     *   1、过滤销售订单(查询生产订单)
     *   2、查询其他批次的订单(防止被使用)
     *   3、逻辑补充: (如：1、初下单被使用部分  2、正式订单被使用部分   3、下次选择初下单的时候，需要减去部分被使用的正式订单)
     *   4、当前行订单总数
     *   5、可裁剪总数(1、当前行已使用的裁剪数  + 其他批次被使用的批次订单数据)
     *   6、(当前行的加裁数、补裁数、培训样数)
     *   7、查询生产订单关联销售订单
     *   8、可裁数量(当前订单数 - > 历史已裁数)
     * @param queryVo
     * @return
     */
    @Override
    public List<ProductionBindOrderGetVo> queryProductionBindOrderList(InstructCropQueryVo queryVo) {
        //校验参数
        if (StrUtil.isBlank(queryVo.getModelCode())){
            throw new ServiceException("款式条件未传:modelCode");
        }

        //查询生产单款式
        List<ProductionOrder> productionOrders = productionOrderBiz.queryList(ProductionOrderQueryDto.builder().suitModelCode(queryVo.getModelCode()).build());
        if (CollUtil.isEmpty(productionOrders)){
            throw new ServiceException("查询不到生产单");
        }

        List<String> modelIdList = productionOrders.stream().map(ProductionOrder::getModelId).distinct().toList();
        //查询是否有款式
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isEmpty(models)){
            throw new ServiceException("传入过来的款式不存在");
        }
        Map<String, Model> modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));


        //查询已审核销售订单数据
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().auditStatus(Boolean.TRUE).styleIdList(modelIdList).build());
        if (CollUtil.isEmpty(orders)){
            throw new ServiceException("查询不到已审核的订单数据");
        }
        List<OrderViewDto> orderViewDtos = OrderMapper.INSTANCE.entityList2ViewDtoList(orders);

        List<String> productionNumberList = productionOrders.stream().map(ProductionOrder::getProductionNumber).distinct().toList();

        //获取订单信息
        return getProductionBindOrderGetVos(orderViewDtos, modelMap,productionNumberList);
    }

    /**
     * 获取生产绑定订单数据
     * @param orderViewDtos
     * @param modelMap
     * @return
     */
    private List<ProductionBindOrderGetVo> getProductionBindOrderGetVos( List<OrderViewDto> orderViewDtos, Map<String, Model> modelMap,List<String> productionNumberList) {
        //查询订单明细
        Map<String, List<OrderDetails>> orderIdNumberGroup;
        List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderViewDtos.stream().map(OrderViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(orderDetailsList)){
            orderIdNumberGroup = orderDetailsList.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
        }else {
            orderIdNumberGroup = new HashMap<>();
        }

        //查询生产单号
        Map<String, String> productionNumberToIdMap;
//        List<String> productNumberList = orderViewDtos.stream().map(OrderViewDto::getProductNumber).toList();
//        List<String> productNumberList = orderViewDtos
//                .stream()
//                .map(m -> Arrays.stream(m.getProductNumber().split(",")).toList())
//                .flatMap(Collection::stream)
//                .toList();

        List<ProductionOrder> productionOrders = productionOrderBiz.queryList(ProductionOrderQueryDto.builder().productionNumberList(productionNumberList).build());
        if (CollUtil.isNotEmpty(productionOrders)){
            productionNumberToIdMap = productionOrders.stream().collect(Collectors.toMap(ProductionOrder::getProductionNumber, ProductionOrder::getId, (k1, k2) -> k2));
        }else {
            productionNumberToIdMap = new HashMap<>();
        }

        //生产单加裁数量(按照销售单特定规则加裁数据)
        Map<String, Long> productNumberAndOrderAddQuantityGroupMap;
        //加裁订单按照货号+尺码合计
        Map<String, Long> articleNoAndMeasuresAndOrderAddQuantityGroupMap;

        List<OrderAddQuantity> orderAddQuantities = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder().productionOrderNumberList(productionNumberList).build());
        if (CollUtil.isNotEmpty(orderAddQuantities)){
            productNumberAndOrderAddQuantityGroupMap = orderAddQuantities.stream().collect(Collectors.groupingBy(OrderAddQuantity::getProductionOrderNumber, Collectors.summingLong(OrderAddQuantity::getNumber)));
            articleNoAndMeasuresAndOrderAddQuantityGroupMap = orderAddQuantities.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures(), Collectors.summingLong(OrderAddQuantity::getNumber)));
        }else {
            productNumberAndOrderAddQuantityGroupMap = new HashMap<>();
            articleNoAndMeasuresAndOrderAddQuantityGroupMap = new HashMap<>();
        }

        //可裁数量、加裁数量、培训样数量、补裁数量设置
        //过滤出需要匹配的 款+国家
        Map<String, List<InstructCrop>> productionNumberAndCountryMap;
        //查询裁剪指令单下所有的订单数
        Map<String, List<InstructSettingOrder>> settingOrderGroupByCropIdMap;
        List<InstructCrop> instructCropList = instructCropBiz.queryList(InstructCropQueryDto.builder().modelIdList(orderViewDtos.stream().map(OrderViewDto::getStyleId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(instructCropList)){
            //过滤出需要匹配的 款+国家
            productionNumberAndCountryMap = instructCropList.stream().collect(Collectors.groupingBy(g -> g.getProductionNumber() + "_" + g.getCountryName()));
            //查询裁剪指令单数据过来
            List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().productInstructCropIdList(instructCropList.stream().map(InstructCrop::getId).toList()).build());
            //分组处理数据
            if (CollUtil.isNotEmpty(instructSettingOrders)){
                settingOrderGroupByCropIdMap = instructSettingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getProductInstructCropId));
            }else {
                settingOrderGroupByCropIdMap = new HashMap<>();
            }
        }else {
            productionNumberAndCountryMap = new HashMap<>();
            settingOrderGroupByCropIdMap = new HashMap<>();
        }



        List<ProductionBindOrderGetVo> orderGetVoArrayList = new ArrayList<>();
               //拆分之后
        List<OrderViewDto> orderViewDtosSplit = orderViewDtos.stream().map(m -> {
            List<String> list = Arrays.stream(m.getProductNumber().split(",")).toList();
            List<OrderViewDto> dtoArrayList = new ArrayList<>();
            list.forEach(productNumber -> {
                if (productionNumberList.contains(productNumber)){
                    OrderViewDto orderViewDto = BeanUtil.copyProperties(m, OrderViewDto.class);
                    orderViewDto.setProductNumber(productNumber);
                    dtoArrayList.add(orderViewDto);
                }
            });
            return dtoArrayList;
        }).flatMap(Collection::stream).toList();
        //按照生产单+国家分组
        Map<String, List<OrderViewDto>> orderGroup = orderViewDtosSplit.stream().collect(Collectors.groupingBy(g -> g.getProductNumber() + "_" + g.getCountryName()));

        orderGroup.forEach((productNumberAndCountryNameKey, orderList) -> {

            ProductionBindOrderGetVo bindOrderGetVo = ProductionBindOrderGetVo.builder().build();
            orderGetVoArrayList.add(bindOrderGetVo);

            //一个批次对应多个订单
            Map<String, List<OrderViewDto>> orderBatchNameGroup = orderList.stream().collect(Collectors.groupingBy(OrderViewDto::getOrderBatchName));
            List<Map.Entry<String, List<OrderViewDto>>> viewDtosMap = orderBatchNameGroup
                    .entrySet()
                    .stream()
                    .sorted(Comparator.comparing(m -> OrderBatchEnum.getSortByName(m.getKey()))).toList();

            //取最后的订单批次
//            List<OrderViewDto> viewDtos = orderList.stream().sorted(Comparator.comparing(m -> OrderBatchEnum.getSortByName(m.getOrderBatchName()))).toList();
            List<OrderViewDto> viewDtos = viewDtosMap.get(viewDtosMap.size()-1).getValue();
            OrderViewDto orderViewDto = viewDtos.get(0);
            bindOrderGetVo.setOrderIdList(viewDtos.stream().map(OrderViewDto::getId).toList());

            //款式数据设置
            Model model = modelMap.get(orderViewDto.getStyleId());
            if(model != null){
                bindOrderGetVo.setModelCode(model.getModelCode());
                bindOrderGetVo.setBrandId(model.getBrandId());
                bindOrderGetVo.setBrandName(orderViewDto.getBrandName());
                bindOrderGetVo.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
                bindOrderGetVo.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                bindOrderGetVo.setStageDictionaryDetailCode(model.getStageDictionaryDetailCode());
                bindOrderGetVo.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                bindOrderGetVo.setStyleClassifyId(model.getStyleClassifyId());
                bindOrderGetVo.setStyleClassifyName(model.getStyleClassifyName());
            }
            //列表主键展示
            bindOrderGetVo.setKey(orderViewDto.getOrderBatch()+"_"+orderViewDto.getProductNumber());
            //随机给一个
            bindOrderGetVo.setId(IdUtil.getSnowflakeNextIdStr());
            bindOrderGetVo.setModelId(orderViewDto.getStyleId());

            //订单批次赋值
            bindOrderGetVo.setOrderBatch(orderViewDto.getOrderBatch());
            bindOrderGetVo.setOrderBatchName(orderViewDto.getOrderBatchName());
            bindOrderGetVo.setCountryId(orderViewDto.getCountryId());
            bindOrderGetVo.setCountryCode(orderViewDto.getCountryCode());
            bindOrderGetVo.setCountryName(orderViewDto.getCountryName());
            bindOrderGetVo.setOrderBatchName(orderViewDto.getOrderBatchName());
            bindOrderGetVo.setOrderBatchName(orderViewDto.getOrderBatchName());
            bindOrderGetVo.setProductionOrderId(productionNumberToIdMap.get(orderViewDto.getProductNumber()));
            bindOrderGetVo.setProductionNumber(orderViewDto.getProductNumber());
            //订单总数
            Map<String, Long> articleNoAndMeasuresNumMap;
            //订单明细
            List<OrderDetails> orderDetails = new ArrayList<>();
            viewDtos.forEach(m -> {
                List<OrderDetails> orderDetailsVoList = orderIdNumberGroup.get(m.getId());
                if (CollUtil.isNotEmpty(orderDetailsVoList)){
                    orderDetails.addAll(orderDetailsVoList);
                }
            });

            //处理订单
            if (CollUtil.isEmpty(orderDetails)){
                bindOrderGetVo.setTotalOrderQuantity(0L);
                articleNoAndMeasuresNumMap = new HashMap<>();
            }else {
                //有订单数据的
                long sum = orderDetails.stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetails::getNumber).sum();
                bindOrderGetVo.setTotalOrderQuantity(sum);
                articleNoAndMeasuresNumMap = orderDetails.stream()
                        .filter(f -> f.getNumber() != null)
                        .collect(Collectors.groupingBy(m -> m.getArticleNo() + "_" + m.getMeasures(), Collectors.summingLong(OrderDetails::getNumber)));
                //将生产单加裁数量赋值给对应的销售单对应的尺码数量
                articleNoAndMeasuresNumMap.forEach((articleNoAndMeasures, number) -> {
                    //
                    if (articleNoAndMeasuresAndOrderAddQuantityGroupMap.containsKey(articleNoAndMeasures)){
                        number = number + articleNoAndMeasuresAndOrderAddQuantityGroupMap.get(articleNoAndMeasures);
                        articleNoAndMeasuresNumMap.put(articleNoAndMeasures, number);
                    }
                });
            }

            //订单加裁数量
            bindOrderGetVo.setTotalOrderCutNum(0L);
            if (bindOrderGetVo.getOrderBatchName().equals(OrderBatchEnum.OFFICIAL_ORDER.getName())){
                //仅正式订单有加裁数
                bindOrderGetVo.setTotalOrderCutNum(productNumberAndOrderAddQuantityGroupMap.getOrDefault(bindOrderGetVo.getProductionNumber(),0L));
            }

            //设置订单裁剪数量
            handleOrderCropNum(productNumberAndCountryNameKey, productionNumberAndCountryMap, bindOrderGetVo, settingOrderGroupByCropIdMap, articleNoAndMeasuresNumMap,articleNoAndMeasuresAndOrderAddQuantityGroupMap);
        });
        return orderGetVoArrayList;
    }

    /**
     * 处理裁剪订单数量
     * @param productNumberAndCountryNameKey
     * @param productionNumberAndCountryMap
     * @param bindOrderGetVo
     * @param settingOrderGroupByCropIdMap
     * @param articleNoAndMeasuresNumMap
     */
    private static void handleOrderCropNum(String productNumberAndCountryNameKey, Map<String, List<InstructCrop>> productionNumberAndCountryMap,
                                           ProductionBindOrderGetVo bindOrderGetVo,
                                           Map<String, List<InstructSettingOrder>> settingOrderGroupByCropIdMap,
                                           Map<String, Long> articleNoAndMeasuresNumMap,
                                           Map<String, Long> articleNoAndMeasuresAndOrderAddQuantityGroupMap) {
        //加裁、补裁、培训样、可裁数设置
        List<InstructCrop> instructCrops = productionNumberAndCountryMap.get(productNumberAndCountryNameKey);
        if (CollUtil.isEmpty(instructCrops)){
            //裁剪订单加裁数
            bindOrderGetVo.setTotalCutNum(0L);
            //补裁数
            bindOrderGetVo.setTotalRestockCropNum(0L);
            //培训样数
            bindOrderGetVo.setTotalTrainNum(0L);
            //可裁剪数 = 订单数 + 加裁数
            bindOrderGetVo.setAllowCropNum(bindOrderGetVo.getTotalOrderQuantity() + bindOrderGetVo.getTotalOrderCutNum());
        }else {

            //使用字段数据汇总
            AtomicInteger totalCutNum = new AtomicInteger(0);
            AtomicInteger totalRestockCropNum = new AtomicInteger(0);
            AtomicInteger totalTrainNum = new AtomicInteger(0);


            //遍历裁剪是因为防止多个批次已选，导致数据不准确
            instructCrops.forEach(crop -> {
                //裁剪订单设置(将销售订单数量 - 已下单数量)
                List<InstructSettingOrder> settingOrderList = settingOrderGroupByCropIdMap.get(crop.getId());
                if (CollUtil.isNotEmpty(settingOrderList)){

                    settingOrderList.forEach(order -> {
                        //裁剪订单加裁
                        if (order.getCutNum() != null){
                            totalCutNum.addAndGet(order.getCutNum());
                        }
                        //补裁
                        if (order.getRestockCropNum() != null){
                            totalRestockCropNum.addAndGet(order.getRestockCropNum());
                        }
                        //培训样
                        if (order.getTrainNum() != null){
                            totalTrainNum.addAndGet(order.getTrainNum());
                        }

                        //可裁订单数据计算(已有 - 已裁 = 可裁)
                        if (articleNoAndMeasuresNumMap.containsKey(order.getArticleNo() + "_" + order.getMeasures())){

                            Long orderDetailNum = articleNoAndMeasuresNumMap.get(order.getArticleNo() + "_" + order.getMeasures());
                            //订单数 - 已裁数 + 生产单加裁数
                            long alreadyCutNum = orderDetailNum - (order.getOrderNum() == null ? 0 : order.getOrderNum() );


                            //如果是默认加加裁的，则需要减去已加裁的数量
                            if (articleNoAndMeasuresAndOrderAddQuantityGroupMap.containsKey(order.getArticleNo() + "_" + order.getMeasures())
                                    && order.getCutNum() != null){
                                alreadyCutNum = alreadyCutNum - order.getCutNum();
                            }

                            if (alreadyCutNum <= 0){
                                //不需要这个尺码数量作为可裁了
                                articleNoAndMeasuresNumMap.remove(order.getArticleNo() + "_" + order.getMeasures());
                            }else {
                                //设置剩余可裁数据
                                articleNoAndMeasuresNumMap.put(order.getArticleNo() + "_" + order.getMeasures(), alreadyCutNum);
                            }
                        }
                    });
                }
            });
            //裁剪订单加裁数
            bindOrderGetVo.setTotalCutNum((long)totalCutNum.get());
            //补裁数
            bindOrderGetVo.setTotalRestockCropNum((long)totalRestockCropNum.get());
            //培训样数
            bindOrderGetVo.setTotalTrainNum((long)totalTrainNum.get());
            //可裁数设置 (将当前订单数 - 已使用订单数  (需具体到尺码))
            if (CollUtil.isNotEmpty(articleNoAndMeasuresNumMap)){
                //可裁数量
                long allowCropNum = articleNoAndMeasuresNumMap.values().stream().mapToLong(Long::longValue).sum();
                bindOrderGetVo.setAllowCropNum(allowCropNum);
            }else {
                bindOrderGetVo.setAllowCropNum(0L);
            }
        }
    }

    /**
     * 编辑裁剪指令单数据
     */
    private void handleUpdateInstructCropDetail(Integer instructCropType, String id, List<InstructSettingOrderAddDto> settingOrderAddDtos, String productionOrderId) {


        InstructCrop instructCrop = instructCropBiz.queryById(id);
        if (instructCrop == null){
            throw new ServiceException("查询裁剪指令单数据为空:id");
        }

        //查询历史的裁剪指令单数据
        //如果是销售订单类型，查询订单明细、历史已裁数据
        //货号以及尺码汇总数量
        Map<String, Long> articleNoAndMeasureNumMap = new HashMap<>();
        //历史订单数据
        Map<String, Long> historyArticleNoAndMeasureNumMap = getHistoryArticleNoAndMeasureNumMap(instructCropType, instructCrop, articleNoAndMeasureNumMap);

        //查询当前订单已保存数据
        //如果是销售单裁剪，这里要将 订单数量和加裁数量做一个区分
        Map<String, Long> orderMeasursGroupMap = new HashMap<>();
        //裁剪指令单订单id映射设置
        Map<String, String> instructSettingOrderIdMap = getSettingOrderIdMap(instructCrop, orderMeasursGroupMap);

        //配套进度订单更新数据
        List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();

        //新增
        List<InstructSettingOrderAddDto> addOrderAddDtos = new ArrayList<>();
        //更新
        List<InstructSettingOrder> updateOrders = new ArrayList<>();
        //遍历订单信息处理校验
        for (InstructSettingOrderAddDto settingOrderAddDto : settingOrderAddDtos) {

            //指令单id设置
            settingOrderAddDto.setProductInstructCropId(id);
            //生产订单设置
            settingOrderAddDto.setProductionOrderId(productionOrderId);

            //如果是销售单裁剪类型，校验订单数是否有超出
            if (instructCrop.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
                //订单数不能大于可裁剪数据
                //总数
                Long orderMeasureNumTotal = articleNoAndMeasureNumMap.getOrDefault(settingOrderAddDto.getArticleNo() + "_" + settingOrderAddDto.getMeasures(),0L);
                //历史裁剪数量
                Long historyOrderNum = historyArticleNoAndMeasureNumMap.getOrDefault(settingOrderAddDto.getArticleNo() + "_" + settingOrderAddDto.getMeasures(),0L);
                //已保存过的数据
                Long historySaveOrderNum = orderMeasursGroupMap.getOrDefault(settingOrderAddDto.getArticleNo() + "_" + settingOrderAddDto.getMeasures(), 0L);

                //可裁减数量  (总数 - 历史裁剪 + 当前订单已保存过的订单数量)
                long allowCount = orderMeasureNumTotal - historyOrderNum + historySaveOrderNum;
                //校验订单数量是否大于加裁数量 （订单数量是不允许大于加裁数量的）
                if (allowCount < settingOrderAddDto.getOrderNum()){
                    throw new ServiceException("订单批次:"+instructCrop.getOrderBatchName()
                            + ",国家:"+instructCrop.getCountryName()
                            + ",裁剪指令单订单数据超出可裁减数量,货号:"
                            +settingOrderAddDto.getArticleNo()
                            +",尺码:"+settingOrderAddDto.getMeasures()
                            +",订单数量:"+settingOrderAddDto.getOrderNum()+",可裁减数量:"+allowCount);
                }
                //订单总数
                settingOrderAddDto.setSumNum(settingOrderAddDto.getOrderNum() + settingOrderAddDto.getCutNum());
            }else if (settingOrderAddDto.getSumNum() == null && settingOrderAddDto.getRestockCropNum() != null &&  settingOrderAddDto.getRestockCropNum() > 0){
                settingOrderAddDto.setSumNum(settingOrderAddDto.getRestockCropNum());
            }else if (settingOrderAddDto.getSumNum() == null && settingOrderAddDto.getTrainNum() != null &&  settingOrderAddDto.getTrainNum() > 0){
                settingOrderAddDto.setSumNum(settingOrderAddDto.getTrainNum());
            }

            //指令单订单id
            String instructSettingOrderId = instructSettingOrderIdMap.get(settingOrderAddDto.getArticleNo() + "_" + settingOrderAddDto.getMeasures());
            if (StrUtil.isNotBlank(instructSettingOrderId)){
                //更新操作
                InstructSettingOrder settingOrder = BeanUtil.copyProperties(settingOrderAddDto, InstructSettingOrder.class);
                settingOrder.setId(instructSettingOrderId);
                updateOrders.add(settingOrder);
            }else {
                //新增操作
                addOrderAddDtos.add(settingOrderAddDto);
            }

            //插入配套进度订单
            progressModifyDtos.add(MatingKittingProgressModifyDto
                    .builder()
                    .modelId(instructCrop.getModelId())
                    .modelCode(instructCrop.getModelCode())
                    .articleNo(settingOrderAddDto.getArticleNo())
                    .measures(settingOrderAddDto.getMeasures())
                    .styleClassifyName(instructCrop.getStyleClassifyName())
                    .countryId(instructCrop.getCountryId())
                    .countryCode(instructCrop.getCountryCode())
                    .countryName(instructCrop.getCountryName())
                    .productInstructCropId(instructCrop.getId())
                    .productInstructCropCode(instructCrop.getInstructCropCode())
                    .orderNum(settingOrderAddDto.getOrderNum())
                    .build());
        }

        //裁剪指令单订单
        if (CollUtil.isNotEmpty(addOrderAddDtos)){
            instructSettingOrderBiz.batchAdd(addOrderAddDtos);
        }
        //裁剪指令单订单更新
        if (CollUtil.isNotEmpty(updateOrders)){
            instructSettingOrderBiz.updateBatchById(updateOrders);
        }
        //更新怕配套进度订单数据
        if (CollUtil.isNotEmpty(progressModifyDtos)){
            matingKittingProgressClient.batchModifyOrderNum(progressModifyDtos);
        }
    }

    private Map<String, Long> getHistoryArticleNoAndMeasureNumMap(Integer instructCropType, InstructCrop instructCrop, Map<String, Long> articleNoAndMeasureNumMap) {
        //订单加裁剩余数量
        Map<String, Long> cutArticleNoAndMeasureNumMap = new HashMap<>();
        Map<String, Long> historyArticleNoAndMeasureNumMap = new HashMap<>();
        if (instructCropType.equals(ProductInstructCropType.ORDER.getValue())){
            //查询订单尺码数量
            List<Order> orders = orderBiz.queryList(OrderQueryDto.builder()
                    .styleId(instructCrop.getModelId())
                    .auditStatus(Boolean.TRUE)
                    .orderBatch(instructCrop.getOrderBatch())
                    .countryName(instructCrop.getCountryName())
                    .build());
            if (CollUtil.isNotEmpty(orders)){
                handleQueryArticleNoAndMeasureNumMap(instructCrop.getProductionNumber(),orders  , articleNoAndMeasureNumMap, historyArticleNoAndMeasureNumMap,cutArticleNoAndMeasureNumMap);
            }
        }
        return historyArticleNoAndMeasureNumMap;
    }

    private Map<String, String> getSettingOrderIdMap(InstructCrop instructCrop, Map<String, Long> orderMeasursGroupMap) {
        Map<String, String> instructSettingOrderIdMap = new HashMap<>();

        InstructSettingOrderQueryDto settingOrderQueryDto = InstructSettingOrderQueryDto.builder().productInstructCropId(instructCrop.getId()).build();
        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(settingOrderQueryDto);
        if (CollUtil.isNotEmpty(instructSettingOrders)) {
            //保存过的数据订单数据(仅针对销售单类型)
            if (instructCrop.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
                Map<String,Long> orderMeasursMap = instructSettingOrders.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures(),Collectors.summingLong(InstructSettingOrder::getOrderNum)));
                orderMeasursGroupMap.putAll(orderMeasursMap);
            }
            //裁剪指令单id设置
            Map<String, String> idMap = instructSettingOrders.stream().collect(Collectors.toMap(g -> g.getArticleNo() + "_" + g.getMeasures(), InstructSettingOrder::getId, (k1, k2) -> k1));
            instructSettingOrderIdMap.putAll(idMap);
        }
        return instructSettingOrderIdMap;
    }

    /**
     * 初始新增裁剪指令单数据
     * @param cropGetNewVo
     * @param settingOrderAddDtos
     */
    private void handleInitAddInstructCropAdd(InstructCropGetNewVo cropGetNewVo, List<InstructSettingOrderAddDto> settingOrderAddDtos,List<MarkerPropArticleNoMergeAddDto> markerPropArticleNoAddDtos) {

        //查询统计
        int taskCodeCount =  instructCropBiz.totalCount(InstructCropQueryDto
                .builder()
                .startCreateTime(LocalDateTime.of(LocalDate.from(LocalDateTime.now()),LocalDateTime.MIN.toLocalTime()))
                .endCreateTime(LocalDateTime.of(LocalDate.from(LocalDateTime.now()),LocalDateTime.MAX.toLocalTime()))
                .build()) + 1;
        //前缀拼接
        String taskCodePrefix  = "CZ" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        //查询生成计划
        ProductionOrder productionOrder = productionOrderBiz.queryById(cropGetNewVo.getProductionOrderId());

        //查询款式
        Model model = modelBiz.queryById(cropGetNewVo.getModelId());
        //新增裁剪指令单数据
        InstructCropAddDto instructCropAddDto = InstructCropAddDto.builder()
                .id(IdUtil.getSnowflakeNextIdStr())
                .instructCropCode(taskCodePrefix + String.format("%04d", taskCodeCount))
                .modelId(cropGetNewVo.getModelId())
                .modelCode(cropGetNewVo.getModelCode())
                .brandId(model.getBrandId())
                .brandName(model.getBrandName())
                .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                .styleClassifyId(model.getStyleClassifyId())
                .styleClassifyName(model.getStyleClassifyName())
                .instructCropType(cropGetNewVo.getInstructCropType())
                .orderBatch(cropGetNewVo.getOrderBatch())
                .orderBatchName(cropGetNewVo.getOrderBatchName())
                .countryId(cropGetNewVo.getCountryId())
                .countryCode(cropGetNewVo.getCountryCode())
                .countryName(cropGetNewVo.getCountryName())
                .cropStatus(ProductInstructCropStatus.WAIT_MARKER.getValue())
                .productionOrderId(cropGetNewVo.getProductionOrderId())
                .productionNumber(cropGetNewVo.getProductionNumber())
                .suitModelCode(productionOrder.getSuitModelCode())
                .suit(productionOrder.getSuit())
                .build();

        instructCropBiz.add(instructCropAddDto);


        //查询历史的裁剪指令单数据
        //如果是销售订单类型，查询订单明细、历史已裁数据
        //订单加裁剩余数量
        Map<String, Long> cutArticleNoAndMeasureNumMap = new HashMap<>();
        //货号以及尺码汇总数量
        Map<String, Long> articleNoAndMeasureNumMap = new HashMap<>();
        //历史订单数据
        Map<String, Long> historyArticleNoAndMeasureNumMap = new HashMap<>();
        if (cropGetNewVo.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
            //查询订单尺码数量
            List<Order> orders = orderBiz.queryList(OrderQueryDto.builder()
                    .auditStatus(Boolean.TRUE)
                    .styleId(instructCropAddDto.getModelId())
                    .orderBatch(instructCropAddDto.getOrderBatch())
                    .countryName(instructCropAddDto.getCountryName())
                    .build());
            if (CollUtil.isNotEmpty(orders)){
                handleQueryArticleNoAndMeasureNumMap(instructCropAddDto.getProductionNumber(), orders  , articleNoAndMeasureNumMap, historyArticleNoAndMeasureNumMap,cutArticleNoAndMeasureNumMap);
            }
        }


        //配套进度订单
        List<MatingKittingProgressAddDto> matingKittingProgressAddDtos = new ArrayList<>();
        //新增指令单订单数据
        List<InstructSettingOrderAddDto> addOrderAddDtos = new ArrayList<>();



        //批量处理订单新增数据
        handleOrderAddList(cropGetNewVo, settingOrderAddDtos, instructCropAddDto, articleNoAndMeasureNumMap, historyArticleNoAndMeasureNumMap, addOrderAddDtos, matingKittingProgressAddDtos);
        //裁剪指令单订单
        if (CollUtil.isNotEmpty(addOrderAddDtos)){
            instructSettingOrderBiz.batchAdd(addOrderAddDtos);
        }
        //配套进度
        if (CollUtil.isNotEmpty(matingKittingProgressAddDtos)){
            matingKittingProgressClient.batchAdd(matingKittingProgressAddDtos);
        }

        //新增裁剪指令单货号数据
        if (CollUtil.isNotEmpty(markerPropArticleNoAddDtos)){
            markerPropArticleNoAddDtos.forEach(markerPropArticleNoAddDto ->{
                markerPropArticleNoAddDto.setProductInstructCropId(instructCropAddDto.getId());
            });
            markerPropArticleNoMergeBiz.batchAdd(markerPropArticleNoAddDtos);
        }
    }

    private void handleOrderAddList(InstructCropGetNewVo cropGetNewVo, List<InstructSettingOrderAddDto> settingOrderAddDtos, InstructCropAddDto instructCropAddDto, Map<String, Long> articleNoAndMeasureNumMap, Map<String, Long> historyArticleNoAndMeasureNumMap, List<InstructSettingOrderAddDto> addOrderAddDtos, List<MatingKittingProgressAddDto> matingKittingProgressAddDtos) {
        //遍历订单信息处理校验
        for (InstructSettingOrderAddDto settingOrderAddDto : settingOrderAddDtos) {
            //指令单id设置
            settingOrderAddDto.setProductInstructCropId(instructCropAddDto.getId());
            //生产订单设置
            settingOrderAddDto.setProductionOrderId(cropGetNewVo.getProductionOrderId());

            //如果是销售单裁剪类型，校验订单数是否有超出
            if (settingOrderAddDto.getSumNum() == null && cropGetNewVo.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
                //订单总数
                settingOrderAddDto.setSumNum(settingOrderAddDto.getOrderNum() + settingOrderAddDto.getCutNum());

                //校验是否超出裁剪
                //总数
                Long orderMeasureNumTotal = articleNoAndMeasureNumMap.getOrDefault(settingOrderAddDto.getArticleNo() + "_" + settingOrderAddDto.getMeasures(),0L);
                //历史裁剪数量
                Long historyOrderNum = historyArticleNoAndMeasureNumMap.getOrDefault(settingOrderAddDto.getArticleNo() + "_" + settingOrderAddDto.getMeasures(),0L);
                if (orderMeasureNumTotal - historyOrderNum < settingOrderAddDto.getOrderNum()){
                    throw new ServiceException("可裁剪数量小于订单数量,刷新重试:"+settingOrderAddDto.getArticleNo() + "_" + settingOrderAddDto.getMeasures());
                }

            }else if (settingOrderAddDto.getSumNum() == null && settingOrderAddDto.getRestockCropNum() != null &&  settingOrderAddDto.getRestockCropNum() > 0){
                settingOrderAddDto.setSumNum(settingOrderAddDto.getRestockCropNum());
            }else if (settingOrderAddDto.getSumNum() == null && settingOrderAddDto.getTrainNum() != null &&  settingOrderAddDto.getTrainNum() > 0){
                settingOrderAddDto.setSumNum(settingOrderAddDto.getTrainNum());
            }
            //新增操作
            addOrderAddDtos.add(settingOrderAddDto);

            //查询裁片是否外发
            boolean dispatchStatus = Boolean.FALSE;
            List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(instructCropAddDto.getModelId()).suit(instructCropAddDto.getSuit()).build());
            if (CollUtil.isNotEmpty(modelParts)){
                List<ModelPart> partList = modelParts.stream().filter(f -> StrUtil.isNotBlank(f.getCustomerId())).toList();
                dispatchStatus = CollUtil.isNotEmpty(partList);
            }
            //插入配套进度订单
            matingKittingProgressAddDtos.add(MatingKittingProgressAddDto
                    .builder()
                    .modelId(instructCropAddDto.getModelId())
                    .modelCode(instructCropAddDto.getModelCode())
                    .articleNo(settingOrderAddDto.getArticleNo())
                    .measures(settingOrderAddDto.getMeasures())
                    .styleClassifyName(instructCropAddDto.getStyleClassifyName())
                    .brandId(instructCropAddDto.getBrandId())
                    .quarterDictionaryDetailCode(instructCropAddDto.getQuarterDictionaryDetailCode())
                    .countryId(instructCropAddDto.getCountryId())
                    .countryCode(instructCropAddDto.getCountryCode())
                    .countryName(instructCropAddDto.getCountryName())
                    .productInstructCropId(instructCropAddDto.getId())
                    .productInstructCropCode(instructCropAddDto.getInstructCropCode())
                    .orderNum(settingOrderAddDto.getOrderNum())
                    .dispatchStatus(dispatchStatus)
                    .cropReportRecordStatus(Boolean.TRUE)
                    .suit(instructCropAddDto.getSuit())
                    .suitModelCode(instructCropAddDto.getSuitModelCode())
                    .build());
        }
    }

    private List<InstructSettingOrderAddDto> getAddAndUpdateInstructSettingOrderAddDtos(List<OrderInfoVo> addOrderInfoVoList, String modelId, String productionOrderId,List<MarkerPropArticleNoMergeAddDto> markerPropArticleNoAddDtos) {

        //货号
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());
        Map<String, ModelColourGroup> colourGroupMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity(),(k1,k2)->k2));
        //款式
        Model model = modelBiz.queryById(modelId);


        List<InstructSettingOrderAddDto> settingOrderAddDtos = new ArrayList<>();
        for (OrderInfoVo orderInfoNode : addOrderInfoVoList) {

            //获取货号
            String articleNo = orderInfoNode.getArticleNo();
            //尺码拿出来--- >   当前的货号的订单尺码
//            List<String> measuresList = new ArrayList<>();
            HashMap<String, InstructSettingOrderAddDto> measuresAddOrderMap = new HashMap<>();
            List<Header> columns = orderInfoNode.getColumns();
            for (Header column : columns) {
                String dataIndex = column.getDataIndex();
                //过滤 -- > 1、尺码 和 合计  /   2、拿出其余尺码出来如 : S L  X
                if ("size".equals(dataIndex) || "total".equals(dataIndex)) {
                    continue;
                }
                //新建对象
                InstructSettingOrderAddDto orderAddDto = InstructSettingOrderAddDto.builder().build();
                orderAddDto.setArticleNo(articleNo);
                orderAddDto.setModelId(modelId);
                orderAddDto.setMeasures(dataIndex);
                orderAddDto.setProductionOrderId(productionOrderId);
                settingOrderAddDtos.add(orderAddDto);
                //设置键值对，后面获取数据源好拆分
                measuresAddOrderMap.put(dataIndex, orderAddDto);
            }

            //数据源设置
            List<DataSource> dataSourceArrayNode = orderInfoNode.getDataSource();
            for (DataSource dataSource : dataSourceArrayNode) {
                //对应的订单类型 (订单数量|加裁数量|补裁数量 等)
                String size = dataSource.getSize();
                //尺码数量信息 遍历尺码信息
                List<Column> columnArrayNode = dataSource.getColumn();
                for (Column column : columnArrayNode) {
                    //
                    String measures = column.getMeasures();
                    //过滤 -- > 尺码 或 合计
                    if ("size".equals(measures) || "total".equals(measures)) {
                        continue;
                    }
                    //如果为空默认为0
                    if (column.getCount() == null){
                        column.setCount(0L);
                    }
                    int count = column.getCount().intValue();
                    if (count < 0){
                        throw new ServiceException(size+"不能小于0");
                    }
                    InstructSettingOrderAddDto settingOrderAddDto = measuresAddOrderMap.get(measures);
                    if (size.equals(DynamicList.ORDERNUMBER.getValue())){
                        //订单数量
                        settingOrderAddDto.setOrderNum(count);
                    }else if (size.equals(DynamicList.CUTNUM.getValue())){
                        //加裁数量
                        settingOrderAddDto.setCutNum(count);
                    }else if (size.equals(DynamicList.TRAINNUM.getValue())){
                        //培训样数量
                        settingOrderAddDto.setTrainNum(count);
                        //培训样数量合计直接去培训眼数量
                        settingOrderAddDto.setSumNum(count);
                    }else if (size.equals(DynamicList.RESTOCKCROP.getValue())){
                        //补裁数量
                        settingOrderAddDto.setRestockCropNum(count);
                        //补裁剪数量合计直接去培训眼数量
                        settingOrderAddDto.setSumNum(count);
                    }
                }
            }


            //处理唛架货号新增
            handleMarkerPropArticleNoAdd(modelId, markerPropArticleNoAddDtos, orderInfoNode, colourGroupMap, articleNo, model);

        }
        return settingOrderAddDtos;
    }

    private static void handleMarkerPropArticleNoAdd(String modelId, List<MarkerPropArticleNoMergeAddDto> markerPropArticleNoAddDtos, OrderInfoVo orderInfoNode, Map<String, ModelColourGroup> colourGroupMap, String articleNo, Model model) {
        ModelColourGroup modelColourGroup = colourGroupMap.get(articleNo);
        //车间判断
        if (orderInfoNode.getWorkshopType() == null){

            Integer workshopType = InstructCropWorkshopType.OUTDOORS.getCode();
            if (model.getBrandName().equals("赞助") || (model.getBrandName().equals("安踏") && model.getBusinessPieceName().equals("冠军业务"))){
                //户外车间
                workshopType = InstructCropWorkshopType.OUTDOORS.getCode();
            }else {
                //大货车间
                workshopType = InstructCropWorkshopType.FEDEX.getCode();
            }

            markerPropArticleNoAddDtos.add(MarkerPropArticleNoMergeAddDto
                    .builder()
                    .articleNo(orderInfoNode.getArticleNo())
                    .styleId(modelId)
                    .color(modelColourGroup.getColourDetails())
                    .colorGroupId(modelColourGroup.getId())
                    .workshopType(workshopType)
                    .build());
        }else {
            //自动判断车间
            MarkerPropArticleNoMergeAddDto mergeAddDto = MarkerPropArticleNoMergeAddDto
                    .builder()
                    .articleNo(orderInfoNode.getArticleNo())
                    .styleId(modelId)
                    .color(modelColourGroup.getColourDetails())
                    .colorGroupId(modelColourGroup.getId())
                    .workshopType(orderInfoNode.getWorkshopType())
                    .build();
            markerPropArticleNoAddDtos.add(mergeAddDto);
        }
    }

    /**
     * 更新查看数据
     * @param cropQueryDto
     * @return
     */
    private InstructCropGetNewVo updateGetInstructCropGetNewVo(InstructCropQueryDto cropQueryDto) {
        //查询指令单数据
        InstructCrop instructCrop = instructCropBiz.queryById(cropQueryDto.getId());
        if (instructCrop == null){
            throw new ServiceException("根据主键查询不到指令单数据:id");
        }

        String modelId = instructCrop.getModelId();
        //查询款式
        Model model = modelBiz.queryById(modelId);
        //查询款式绑定的尺码
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelSizes)){
            throw new ServiceException("该款式查询不到款式尺码数据");
        }
        List<String> measures = new ArrayList<>(modelSizes.stream().map(ModelSize::getDataSizeName).distinct().toList());
        //表头(通用表头)
        List<Header> columns = getHeaderList(modelSizes, new ArrayList<>(measures));
        //查询款式绑定货号
        List<ModelColourGroup> modelColourGroups = getModelColourGroupList(modelId);


        //订单加裁剩余数量
        Map<String, Long> cutArticleNoAndMeasureNumMap = new HashMap<>();
        //如果是销售订单类型，查询订单明细、历史已裁数据
        //货号以及尺码汇总数量
        Map<String, Long> articleNoAndMeasureNumMap = new HashMap<>();
        //历史订单数据
        Map<String, Long> historyArticleNoAndMeasureNumMap = new HashMap<>();

        //查询订单尺码数量
        //查询该批次的订单数据
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder()
                .styleId(instructCrop.getModelId())
                .orderBatch(instructCrop.getOrderBatch())
                .countryId(instructCrop.getCountryId())
                .countryName(instructCrop.getCountryName())
                .likeProductNumber(instructCrop.getProductionNumber())
                .build());
        if (instructCrop.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue()) && CollUtil.isNotEmpty(orders)){
            //查询订单尺码数量
            //查询该批次的订单数据
            handleQueryArticleNoAndMeasureNumMap(instructCrop.getProductionNumber(),orders, articleNoAndMeasureNumMap, historyArticleNoAndMeasureNumMap,cutArticleNoAndMeasureNumMap);
        }

        //查询当前订单已保存数据
        Map<String, Long> currentArticleNoAndMeasureNumMap = new HashMap<>();
        //如果是销售单裁剪，这里要将 订单数量和加裁数量做一个区分
        Map<String, List<InstructSettingOrder>> orderMeasursGroupMap = new HashMap<>();
        InstructSettingOrderQueryDto settingOrderQueryDto = InstructSettingOrderQueryDto.builder().productInstructCropId(instructCrop.getId()).build();
        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(settingOrderQueryDto);
        if (CollUtil.isNotEmpty(instructSettingOrders)) {
            Map<String,Long> map = instructSettingOrders.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures(), Collectors.summingLong(InstructSettingOrder::getSumNum)));
            currentArticleNoAndMeasureNumMap.putAll(map);

            //查询销售单类型数据下面做特殊处理
            if (instructCrop.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
               Map<String,List<InstructSettingOrder>> orderMeasursMap = instructSettingOrders.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures()));
               orderMeasursGroupMap.putAll(orderMeasursMap);
            }
        }

        Map<String, MarkerPropArticleNoMerge> articleNoMergeHashMap = new HashMap<>();
        List<MarkerPropArticleNoMerge> propArticleNoMerges = markerPropArticleNoMergeBiz.queryList(MarkerPropArticleNoMergeQueryDto.builder().productInstructCropId(instructCrop.getId()).build());
        if (CollUtil.isNotEmpty(propArticleNoMerges)){
            articleNoMergeHashMap.putAll(propArticleNoMerges.stream().collect(Collectors.toMap(MarkerPropArticleNoMerge::getArticleNo, Function.identity(), (old, now) -> old)));
        }

        //返回数据
        List<OrderInfoVo> orderInfoVoArrayList = new ArrayList<>();
        for (ModelColourGroup modelColourGroup : modelColourGroups) {

            //获取订单信息
            OrderInfoVo orderInfoVo = new OrderInfoVo();
            orderInfoVoArrayList.add(orderInfoVo);
            //货号展示(货号(颜色))
            orderInfoVo.setTitle(modelColourGroup.getColourArticleNo() + "/" + modelColourGroup.getColourDetails());
            orderInfoVo.setArticleNo(modelColourGroup.getColourArticleNo());
            //表头
            orderInfoVo.setColumns(columns);

            //车间设置
            MarkerPropArticleNoMerge propArticleNoMerge = articleNoMergeHashMap.get(modelColourGroup.getColourArticleNo());
            if (propArticleNoMerge != null){
                orderInfoVo.setWorkshopType(propArticleNoMerge.getWorkshopType());
                orderInfoVo.setWorkshopTypeName(InstructCropWorkshopType.getNameByCode(propArticleNoMerge.getWorkshopType()));
            }
            //数据源
            List<DataSource> dataSources = new ArrayList<>();
            orderInfoVo.setDataSource(dataSources);

            //处理返回列数据
            //按照类型获取行数据
            if (instructCrop.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
                //销售订单类型设置处理数据
                //订单数量
                List<Column> columnsList1 = new ArrayList<>(measures.size());
                //加裁数量
                List<Column> columnsList2 = new ArrayList<>(measures.size());
                //合计数据
                List<Column> columnsList3 = new ArrayList<>(measures.size());

                //遍历尺码数据处理
                measures.forEach(measure -> {
                    //查询历史数据
                    List<InstructSettingOrder> settingOrderList = orderMeasursGroupMap.get(modelColourGroup.getColourArticleNo() + "_" + measure);
                    if (CollUtil.isNotEmpty(settingOrderList)){
                        InstructSettingOrder settingOrder = settingOrderList.get(0);
                        //订单数量
                        //总数
                        Long orderMeasureNumTotal = articleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + measure, 0L);
                        //历史数量
                        Long historyOrderNum = historyArticleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + measure, 0L);
                        //可裁减数量  (总数 - 历史裁剪 + 当前订单裁剪数量)
                        Long allowCount = orderMeasureNumTotal - historyOrderNum + settingOrder.getOrderNum();
                        //订单信息
                        Column column1 = Column.builder().measures(measure).totalCount(orderMeasureNumTotal).allowCount(allowCount).count(settingOrder.getOrderNum().longValue()).build();
                        columnsList1.add(column1);
                        //加裁数量
                        Column column2 = Column.builder().measures(measure).count(settingOrder.getCutNum() == null ? 0 : settingOrder.getCutNum().longValue()).build();
                        columnsList2.add(column2);
                        //合计数据
                        Column column3 = Column.builder().measures(measure).count(column1.getCount() + column2.getCount()).build();
                        columnsList3.add(column3);
                    }else {
                        //可能是新增的尺码，这里不需要条件
                        //总数
                        Long orderMeasureNumTotal = articleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + measure, 0L);
                        //历史数量
                        Long historyOrderNum = historyArticleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + measure, 0L);
                        //可裁减数量
                        Long allowCount = orderMeasureNumTotal - historyOrderNum;
                        //新增返回数据
                        //订单数据
                        columnsList1.add(Column.builder().measures(measure).totalCount(orderMeasureNumTotal).allowCount(allowCount).count(0L).build());
                        //加裁数据
                        columnsList2.add(Column.builder().measures(measure).count(0L).build());
                        //合计数据
                        columnsList3.add(Column.builder().measures(measure).count(0L).build());
                    }
                });

                //订单数量
                DataSource dataSource1 = DataSource.builder().build();
                dataSource1.setEditable(Boolean.TRUE);
                dataSource1.setColumn(columnsList1);
                dataSource1.setSize(DynamicList.ORDERNUMBER.getValue());
                dataSource1.setTotal(columnsList1.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource1);

                //加裁数量
                DataSource dataSource2 = DataSource.builder().build();
                dataSource2.setEditable(Boolean.TRUE);
                dataSource2.setColumn(columnsList2);
                dataSource2.setSize(DynamicList.CUTNUM.getValue());
                dataSource2.setTotal(columnsList2.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource2);

                //合计数量
                DataSource dataSource3 = DataSource.builder().build();
                dataSource3.setEditable(Boolean.FALSE);
                dataSource3.setColumn(columnsList3);
                dataSource3.setSize(DynamicList.SUMNUM.getValue());
                dataSource3.setTotal(columnsList3.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource3);

            }else if (instructCrop.getInstructCropType().equals(ProductInstructCropType.RESTOCK_CROP.getValue())){
                //补裁
                handleDataSource(modelColourGroup, measures,  DynamicList.RESTOCKCROP.getValue(), dataSources,currentArticleNoAndMeasureNumMap);
            }else if (instructCrop.getInstructCropType().equals(ProductInstructCropType.TRAIN.getValue())){
                //培训样
                handleDataSource(modelColourGroup, measures, DynamicList.TRAINNUM.getValue(), dataSources,currentArticleNoAndMeasureNumMap);
            }
        }


        //返回数据处理
        InstructCropGetNewVo instructCropGetNewVo = InstructCropGetNewVo.builder().build();
        instructCropGetNewVo.setId(instructCrop.getId());
        instructCropGetNewVo.setOrderInfoList(orderInfoVoArrayList);
        instructCropGetNewVo.setProductionOrderId(instructCrop.getProductionOrderId());
        instructCropGetNewVo.setInstructCropType(instructCrop.getInstructCropType());
        instructCropGetNewVo.setInstructCropTypeName(ProductInstructCropType.getNameByValue(instructCrop.getInstructCropType()));
        //批次
        instructCropGetNewVo.setOrderBatch(instructCrop.getOrderBatch());
        instructCropGetNewVo.setOrderBatchName(instructCrop.getOrderBatchName());
        //款式数据
        instructCropGetNewVo.setModelCode(model.getModelCode());
        instructCropGetNewVo.setModelId(model.getId());

        //编辑查询订单列表数据
        if (CollUtil.isNotEmpty(orders)){
            List<OrderViewDto> orderViewDtos = OrderMapper.INSTANCE.entityList2ViewDtoList(orders);
            HashMap<String, Model> modelHashMap = new HashMap<>(1);
            modelHashMap.put(model.getId(), model);
            List<ProductionBindOrderGetVo> bindOrderGetVos = getProductionBindOrderGetVos( orderViewDtos, modelHashMap,List.of(instructCrop.getProductionNumber()));
            instructCropGetNewVo.setProductionBindOrderList(bindOrderGetVos);
        }

        return instructCropGetNewVo;
    }

    /**
     * 新增查询订单列表
     * @param cropQueryDto
     * @return
     */
    private InstructCropGetNewVo addGetInstructCropGetNewVo(InstructCropQueryDto cropQueryDto) {
        //校验生产单主键、裁剪类型
        if (CollUtil.isEmpty(cropQueryDto.getOrderIdList()) || cropQueryDto.getInstructCropType() == null || StrUtil.isBlank(cropQueryDto.getProductionNumber())){
            throw new ServiceException("初始进来新增裁剪指令单订单数量,销售单主键不可为空,裁剪类型不可为空,生产单编号不可为空:orderIdList、instructCropType、productionNumber");
        }
        //查询生产单关联对应的数据
        //查询销售订单数据
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().idList(cropQueryDto.getOrderIdList()).build());
        if (orders == null){
            throw new ServiceException("销售单主键主键查询数据为空:orderId");
        }
        //查询生产单
        ProductionOrder productionOrder = productionOrderBiz.queryByModel(ProductionOrderQueryDto.builder().productionNumber(cropQueryDto.getProductionNumber()).build());
        if (productionOrder == null){
            throw new ServiceException("选择的销售单查询不到生产单信息");
        }

        Order order = orders.get(0);
        //款式id
        String modelId = order.getStyleId();
        Model model = modelBiz.queryById(modelId);
        //查询款式绑定的尺码
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelSizes)){
            throw new ServiceException("该款式单查询不到款式尺码数据");
        }
        List<String> measures = new ArrayList<>(modelSizes.stream().map(ModelSize::getDataSizeName).distinct().toList());
        //表头(通用表头)
        List<Header> columns = getHeaderList(modelSizes, new ArrayList<>(measures));
        //查询款式绑定货号
        List<ModelColourGroup> modelColourGroups = getModelColourGroupList(modelId);
        //如果是销售订单类型，查询订单明细、历史已裁数据

        //订单加裁剩余数量
        Map<String, Long> cutArticleNoAndMeasureNumMap = new HashMap<>();
        //货号以及尺码汇总数量
        Map<String, Long> articleNoAndMeasureNumMap = new HashMap<>();
        //历史订单数据
        Map<String, Long> historyArticleNoAndMeasureNumMap = new HashMap<>();
        if (cropQueryDto.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
            //查询订单尺码数量
            handleQueryArticleNoAndMeasureNumMap(productionOrder.getProductionNumber(),
                    orders,
                    articleNoAndMeasureNumMap,
                    historyArticleNoAndMeasureNumMap,
                    cutArticleNoAndMeasureNumMap);
        }

        //默认大货车间
        int workshopType = InstructCropWorkshopType.OUTDOORS.getCode();

        if (model.getBrandName().equals("赞助") || (model.getBrandName().equals("安踏") && model.getBusinessPieceName().equals("冠军业务"))){
            //户外车间
            workshopType = InstructCropWorkshopType.OUTDOORS.getCode();
        }else {
            //大货车间
            workshopType = InstructCropWorkshopType.FEDEX.getCode();
        }

        //返回数据
        List<OrderInfoVo> orderInfoVoArrayList = new ArrayList<>();
        for (ModelColourGroup modelColourGroup : modelColourGroups) {

            //获取订单信息
            OrderInfoVo orderInfoVo = new OrderInfoVo();
            orderInfoVoArrayList.add(orderInfoVo);
            //货号展示(货号(颜色))
            orderInfoVo.setTitle(modelColourGroup.getColourArticleNo() + "/" + modelColourGroup.getColourDetails());
            //表头
            orderInfoVo.setColumns(columns);
            orderInfoVo.setArticleNo(modelColourGroup.getColourArticleNo());
            //数据源
            List<DataSource> dataSources = new ArrayList<>();
            orderInfoVo.setDataSource(dataSources);

            //车间
            orderInfoVo.setWorkshopType(workshopType);
            orderInfoVo.setWorkshopTypeName(InstructCropWorkshopType.getNameByCode(workshopType));

            //处理返回列数据
            handleDataSourcesList(cropQueryDto, modelColourGroup, measures, articleNoAndMeasureNumMap,
                    historyArticleNoAndMeasureNumMap, dataSources,cutArticleNoAndMeasureNumMap);
        }

        InstructCropGetNewVo instructCropGetNewVo = InstructCropGetNewVo.builder().build();
        instructCropGetNewVo.setOrderInfoList(orderInfoVoArrayList);
        //款式相关数据设置
        instructCropGetNewVo.setBrandId(model.getBrandId());
        instructCropGetNewVo.setBrandName(model.getBrandName());
        instructCropGetNewVo.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
        instructCropGetNewVo.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
        instructCropGetNewVo.setStageDictionaryDetailCode(model.getStageDictionaryDetailCode());
        instructCropGetNewVo.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
        instructCropGetNewVo.setStyleClassifyId(model.getStyleClassifyId());
        instructCropGetNewVo.setStyleClassifyName(model.getStyleClassifyName());
        //生产单
        instructCropGetNewVo.setProductionOrderId(productionOrder.getId());
        instructCropGetNewVo.setProductionNumber(productionOrder.getProductionNumber());
        //裁剪类型
        instructCropGetNewVo.setInstructCropType(cropQueryDto.getInstructCropType());
        instructCropGetNewVo.setInstructCropTypeName(ProductInstructCropType.getNameByValue(cropQueryDto.getInstructCropType()));
        //批次
        instructCropGetNewVo.setOrderBatch(order.getOrderBatch());
        instructCropGetNewVo.setOrderBatchName(order.getOrderBatchName());
        //国家
        instructCropGetNewVo.setCountryId(order.getCountryId());
        instructCropGetNewVo.setCountryCode(order.getCountryCode());
        instructCropGetNewVo.setCountryName(order.getCountryName());
        //款式
        instructCropGetNewVo.setModelCode(model.getModelCode());
        instructCropGetNewVo.setModelId(model.getId());
        return instructCropGetNewVo;
    }

    /**
     * 查询款式绑定货号
     * @param modelId
     * @return
     */
    private List<ModelColourGroup> getModelColourGroupList(String modelId) {
        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().modelId(modelId).build();
        colourGroupQueryDto.setSortColumn("+sort");
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(colourGroupQueryDto);
        if (CollUtil.isEmpty(modelColourGroups)){
            throw new ServiceException("查询不到款式货号数据数据");
        }
        return modelColourGroups;
    }

    /**
     * 裁剪指令单订单 表头(通用表头)
     * @param modelSizes
     * @param measures
     * @return
     */
    private List<Header> getHeaderList(List<ModelSize> modelSizes, List<String> measures) {
        List<Header> columns = new ArrayList<>();
        columns.add(Header.builder().title("尺码").dataIndex("size").build());
        //处理表头
        //需要按照基础数据的尺码顺序排序
        List<DataSizeViewDto> dataSizeViewDtoList = getDataSizeViewDtos(modelSizes.get(0).getSizeDictionaryDetailCode());
        dataSizeViewDtoList.forEach(f -> {
            //尺码名称   (基础数据尺码名称)
            String name = f.getName();
            if (measures.contains(name)) {
                Header header = Header.builder().title(name).dataIndex(name).build();
                columns.add(header);
                measures.remove(name);
            }
        });
        columns.add(Header.builder().title("合计").dataIndex("total").build());

        return columns;
    }


    /**
     * 处理返回列数据
     * @param cropQueryDto
     * @param modelColourGroup
     * @param measures
     * @param articleNoAndMeasureNumMap
     * @param historyArticleNoAndMeasureNumMap
     * @param dataSources
     */
    private static void handleDataSourcesList(InstructCropQueryDto cropQueryDto,
                                              ModelColourGroup modelColourGroup,
                                              List<String> measures,
                                              Map<String, Long> articleNoAndMeasureNumMap,
                                              Map<String, Long> historyArticleNoAndMeasureNumMap,
                                              List<DataSource> dataSources,
                                              Map<String, Long> cutArticleNoAndMeasureNumMap) {
        //按照类型获取行数据
        if (cropQueryDto.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())){
            //销售订单
            //订单数量
            List<Column> columnsList1 = new ArrayList<>(measures.size());
            //加裁数量
            List<Column> columnsList2 = new ArrayList<>(measures.size());
            //合计数量
            List<Column> columnsList3 = new ArrayList<>(measures.size());
            //尺码数据
            measures.forEach(measure -> {
                //查询订单明细数量
                //总数
                Long orderMeasureNumTotal = articleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + measure, 0L);
                //历史数量
                Long historyOrderNum = historyArticleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + measure, 0L);
                //可裁减数量
                //裁剪数量
                Long allowCount = orderMeasureNumTotal - historyOrderNum;
                //新增返回数据
                columnsList1.add( Column.builder().measures(measure).totalCount(orderMeasureNumTotal).allowCount(allowCount).count(allowCount).build());
                //剩余加裁数量处理
                columnsList2.add( Column.builder().measures(measure).count(cutArticleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + measure, 0L)).build());
                columnsList3.add( Column.builder().measures(measure).count(allowCount).build());
            });

            //订单数量
            DataSource dataSource1 = DataSource.builder().build();
            dataSource1.setEditable(Boolean.TRUE);
            dataSource1.setColumn(columnsList1);
            dataSource1.setSize(DynamicList.ORDERNUMBER.getValue());
            dataSource1.setTotal(columnsList1.stream().mapToLong(Column::getCount).sum());
            dataSources.add(dataSource1);
            //加裁数量
            DataSource dataSource2 = DataSource.builder().build();
            dataSource2.setEditable(Boolean.TRUE);
            dataSource2.setColumn(columnsList2);
            dataSource2.setSize(DynamicList.CUTNUM.getValue());
            dataSource2.setTotal(columnsList2.stream().mapToLong(Column::getCount).sum());
            dataSources.add(dataSource2);
            //合计数量
            DataSource dataSource3 = DataSource.builder().build();
            dataSource3.setEditable(Boolean.FALSE);
            dataSource3.setColumn(columnsList3);
            dataSource3.setSize(DynamicList.SUMNUM.getValue());
            dataSource3.setTotal(columnsList3.stream().mapToLong(Column::getCount).sum());
            dataSources.add(dataSource3);
        }else if (cropQueryDto.getInstructCropType().equals(ProductInstructCropType.RESTOCK_CROP.getValue())){
            //补裁
            handleDataSource(modelColourGroup,measures, DynamicList.RESTOCKCROP.getValue(), dataSources,new HashMap<String,Long>());
        }else if (cropQueryDto.getInstructCropType().equals(ProductInstructCropType.TRAIN.getValue())){
            //培训样
            handleDataSource(modelColourGroup,measures, DynamicList.TRAINNUM.getValue(), dataSources,new HashMap<String,Long>());
        }
    }

    private static void handleDataSource(ModelColourGroup modelColourGroup,List<String> measures, String sizeValue, List<DataSource> dataSources,Map<String, Long> currentArticleNoAndMeasureNumMap) {
        List<Column> columnsList = new ArrayList<>(measures.size());
        //尺码数据
        measures.forEach(m -> {
            Long count = currentArticleNoAndMeasureNumMap.getOrDefault(modelColourGroup.getColourArticleNo() + "_" + m, 0L);
            columnsList.add(Column.builder().measures(m).count(count).build());
        });

        DataSource dataSource = DataSource.builder().build();
        dataSource.setEditable(Boolean.TRUE);
        dataSource.setColumn(columnsList);
        dataSource.setSize(sizeValue);
        dataSource.setTotal(columnsList.stream().mapToLong(Column::getCount).sum());
        dataSources.add(dataSource);
    }

    /**
     * 查询订单可编辑数量
     * @param orders
     * @param articleNoAndMeasureNumMap
     * @param historyArticleNoAndMeasureNumMap
     */
    private void handleQueryArticleNoAndMeasureNumMap(String productionNumber,List<Order> orders,
                                                      Map<String, Long> articleNoAndMeasureNumMap,
                                                      Map<String, Long> historyArticleNoAndMeasureNumMap,
                                                      Map<String, Long> cutArticleNoAndMeasureNumMap) {

        //根据销售单查询订单明细数据
        List<OrderDetails> orderDetails = orderDetailsBiz
                .queryList(OrderDetailsQueryDto.builder().orderIdList(orders.stream().map(Order::getId).toList()).build());
        if (CollUtil.isEmpty(orderDetails)){
            throw new ServiceException("查询不到销售订单明细");
        }
        //查询该销售单可裁剪的数据
        Map<String, Long> totalArticleNoAndMeasureNumMap = orderDetails.stream()
                .filter(f -> f.getNumber() != null)
                .collect(Collectors
                        .groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures(), Collectors.summingLong(OrderDetails::getNumber)));
        articleNoAndMeasureNumMap.putAll(totalArticleNoAndMeasureNumMap);

        Order order = orders.get(0);
        //如果是正式订单，查询加裁数据 (将加裁数据+订单数据)
        if (order.getOrderBatchName().equals(OrderBatchEnum.OFFICIAL_ORDER.getName())){
            //查询生产单加裁数量
            List<OrderAddQuantity> orderAddQuantities = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder().productionOrderNumber(productionNumber).build());
            //加裁订单按照货号+尺码合计
            if (CollUtil.isNotEmpty(orderAddQuantities)){
                Map<String, Long>  articleNoAndMeasuresAndOrderAddQuantityGroupMap = orderAddQuantities.stream()
                        .collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures(), Collectors.summingLong(OrderAddQuantity::getNumber)));
                cutArticleNoAndMeasureNumMap.putAll(articleNoAndMeasuresAndOrderAddQuantityGroupMap);

//                totalArticleNoAndMeasureNumMap.forEach((articleNoAndMeasure, count) -> {
//                    Long orderAddQuantity = articleNoAndMeasuresAndOrderAddQuantityGroupMap.getOrDefault(articleNoAndMeasure, 0L);
//                    cutArticleNoAndMeasureNumMap.put(articleNoAndMeasure, count + orderAddQuantity);
//                });
            }
        }

        //根据款查询历史裁剪数量
        //1、先查询裁剪指令单
        List<InstructCrop> instructCropList = instructCropBiz.queryList(InstructCropQueryDto.builder()
                .modelId(order.getStyleId())
                .countryId(order.getCountryId())
                .countryName(order.getCountryName())
                .productionNumber(productionNumber)
                .build());
        if (CollUtil.isNotEmpty(instructCropList)){
            //2、查询裁剪指令单关联订单信息
            InstructSettingOrderQueryDto settingOrderQueryDto = InstructSettingOrderQueryDto.builder().productInstructCropIdList(instructCropList.stream().map(InstructCrop::getId).distinct().toList()).build();
            List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(settingOrderQueryDto);
            //处理历史裁剪的尺码信息
            if (CollUtil.isNotEmpty(instructSettingOrders)) {
                Map<String,Long> map = instructSettingOrders.stream().peek(m -> {
                    //因为这里没有判断裁剪指令单的类型,所以这里如果加裁为空的时候直接减去加裁数量
                    if (m.getCutNum() != null){
                        m.setSumNum( m.getSumNum() - m.getCutNum());
                    }                    
                }).collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures(), Collectors.summingLong(InstructSettingOrder::getSumNum)));
                historyArticleNoAndMeasureNumMap.putAll(map);


                //处理减去历史的加裁数量
                instructSettingOrders.forEach(f ->{
                    if (cutArticleNoAndMeasureNumMap.containsKey(f.getArticleNo() + "_" + f.getMeasures()) && f.getCutNum() != null){
                        long cutNum = cutArticleNoAndMeasureNumMap.get(f.getArticleNo() + "_" + f.getMeasures()) - f.getCutNum();
                        if (cutNum <= 0){
                            cutArticleNoAndMeasureNumMap.remove(f.getArticleNo() + "_" + f.getMeasures());
                        }else {
                            cutArticleNoAndMeasureNumMap.put(f.getArticleNo() + "_" + f.getMeasures(), cutNum);
                        }
                    }
                });
            }
        }
    }

    /**
     * 获取对应尺码类型的尺码数据
     * @param sizeType
     * @return
     */
    private List<DataSizeViewDto> getDataSizeViewDtos(String sizeType) {
        DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
        sizeQueryDto.setSortColumn("+sort");
        sizeQueryDto.setSizeType(sizeType);
        //全部查询，对应类型的尺码
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);
        if (CollUtil.isEmpty(dataSizeViewDtoList)){
            throw new ServiceException("未找到尺码类型下的尺码信息");
        }
        return dataSizeViewDtoList;
    }


}
