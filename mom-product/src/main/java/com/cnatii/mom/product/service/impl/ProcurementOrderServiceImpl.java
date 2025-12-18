package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.ApprovalStatusEnum;
import com.cnatii.mom.common.enums.product.ProcurementOrderBtnStausEnum;
import com.cnatii.mom.common.enums.product.WorkFileNode;
import com.cnatii.mom.common.product.dto.add.ProcurementArticleAddDto;
import com.cnatii.mom.common.product.dto.add.ProcurementOrderAddDto;
import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.product.dto.view.ProcurementOrderViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.ModelService;
import com.cnatii.mom.product.service.ProcurementOrderService;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 采购销售订单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
public class ProcurementOrderServiceImpl implements ProcurementOrderService {

    @Resource
    private ProcurementOrderBiz biz;

    @Resource
    private ProcurementArticleBiz procurementArticleBiz;

    @Resource
    private PurchaseDetailRateBiz purchaseDetailRateBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private OrderBiz orderBiz;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private PurchaseOrderDetailService purchaseOrderDetailService;

    @Resource
    private PurchaseRequestBiz purchaseRequestBiz;

    @Resource
    private PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private DataBrandClient dataBrandClient;

    /**
     * 创建采购订单
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createProcurementOrder(ProcurementOrderQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getModelId())) {
            throw new CheckedException("款式主键不能为空");
        }
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().styleId(queryDto.getModelId()).build());
        List<OrderDetails> orderDetails = null;
        if (CollUtil.isNotEmpty(orders)) {
            List<String> orderIdList = orders.stream().map(Order::getId).toList();
            orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
        }
        return this.batchAddProcurementOrder(orders, orderDetails);
    }

    /**
     * 批量添加采购订单
     *
     * @param orderList 订单id列表
     * @return {@link Boolean}
     */
    @Override
    public Boolean batchAddProcurementOrder(List<Order> orderList, List<OrderDetails> orderDetails) {
        if (CollUtil.isEmpty(orderList) || CollUtil.isEmpty(orderDetails)) {
            return true;
        }
        //获取订单列表
        List<String> modelIdList = orderList.stream().map(Order::getStyleId).distinct().toList();
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            Map<String, Model> modelMap = null;
            if (CollUtil.isNotEmpty(models)) {
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }

            List<ProcurementOrderAddDto> batchAddList = new ArrayList<>();
            List<ProcurementArticleAddDto> batchArticleAddList = new ArrayList<>();
            List<Order> batchUpdateOrderList = new ArrayList<>();
            Map<String, Model> finalModelMap = modelMap;
            orderList.stream().collect(Collectors.groupingBy(Order::getStyleId)).forEach((modelId, tmpModelList) -> {
                tmpModelList.stream().collect(Collectors.groupingBy(Order::getCountryCode)).forEach((countryCode, tmpCountryList) -> {
                    //写入主表信息
                    ProcurementOrderAddDto tmpAddDto = new ProcurementOrderAddDto();
                    if (CollUtil.isNotEmpty(finalModelMap)) {
                        Model model = finalModelMap.get(modelId);
                        if (model != null) {
                            tmpAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                            tmpAddDto.setModelId(model.getId());
                            tmpAddDto.setModelCode(model.getModelCode());
                            tmpAddDto.setBrandId(model.getBrandId());
                            tmpAddDto.setBrandName(model.getBrandName());
                            tmpAddDto.setStyleClassifyId(model.getStyleClassifyId());
                            tmpAddDto.setStyleClassifyName(model.getStyleClassifyName());
                            tmpAddDto.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
                            tmpAddDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                            tmpAddDto.setStageDictionaryDetailCode(model.getStageDictionaryDetailCode());
                            tmpAddDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                            tmpAddDto.setSelectParam(model.getModelCode() + "-" + model.getStyleClassifyName());
                        }
                        tmpAddDto.setCountryCode(countryCode);
                        tmpAddDto.setCountryName(tmpCountryList.get(0).getCountryName());
                        tmpAddDto.setApprovalStatus(ApprovalStatusEnum.TO_BE_SUBMITTED.getCode());
                        batchAddList.add(tmpAddDto);
                        //写入货号表信息
                        List<String> tmpOrderIdList = tmpCountryList.stream().map(Order::getId).toList();
                        orderDetails.stream().filter(i -> tmpOrderIdList.contains(i.getOrderId()))
                                .collect(Collectors.groupingBy(OrderDetails::getArticleNo)).forEach((articleNo, tmpDetailList) -> {
                                    ProcurementArticleAddDto tmpArticleDto = new ProcurementArticleAddDto();
                                    tmpArticleDto.setModelId(tmpAddDto.getModelId());
                                    tmpArticleDto.setModelCode(tmpAddDto.getModelCode());
                                    tmpArticleDto.setArticleNo(articleNo);
                                    tmpArticleDto.setProcurementOrderId(tmpAddDto.getId());
                                    tmpArticleDto.setAccurateQuantity(tmpDetailList.stream().mapToLong(d -> d.getNumber() == null ? 0L : d.getNumber()).sum());
                                    tmpArticleDto.setPreOrderQuantity(0L);
                                    tmpArticleDto.setChangeQuantity(0L);
                                    batchArticleAddList.add(tmpArticleDto);
                                });
                        //待采购主键回填
                        for (Order order : tmpCountryList) {
                            order.setProcurementOrderId(tmpAddDto.getId());
                        }
                        batchUpdateOrderList.addAll(tmpCountryList);
                    }
                });
            });
            //批量插入主表数据
            if (CollUtil.isNotEmpty(batchAddList)) {
                biz.batchAdd(batchAddList);
            }
            //批量插入货号表数据
            if (CollUtil.isNotEmpty(batchArticleAddList)) {
                procurementArticleBiz.batchAdd(batchArticleAddList);
            }
            //待采购订单主键回填
            if (CollUtil.isNotEmpty(batchUpdateOrderList)) {
                orderBiz.updateBatchById(batchUpdateOrderList);
            }

            return true;
        } else {
            return false;
        }
    }

    /**
     * 添加采购订单
     *
     * @param orderId 订单id
     * @return {@link ProcurementOrder}
     */
    @Override
    public ProcurementOrder addProcurementOrder(String orderId) {
        //1. 获取订单信息
        Order order = orderBiz.queryById(orderId);
        //2. 获取款式信息
        Model model = modelBiz.queryById(order.getStyleId());

        ProcurementOrderAddDto addDto = new ProcurementOrderAddDto();
        addDto.setModelId(model.getId());
        addDto.setModelCode(model.getModelCode());
        addDto.setBrandId(model.getBrandId());
        addDto.setBrandName(model.getBrandName());
        addDto.setStyleClassifyId(model.getStyleClassifyId());
        addDto.setStyleClassifyName(model.getStyleClassifyName());
        addDto.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
        addDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
        addDto.setStageDictionaryDetailCode(model.getStageDictionaryDetailCode());
        addDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
        addDto.setCountryCode(order.getCountryCode());
        addDto.setCountryName(order.getCountryName());
        addDto.setApprovalStatus(ApprovalStatusEnum.TO_BE_SUBMITTED.getCode());
        addDto.setSelectParam(model.getModelCode() + "-" + model.getStyleClassifyName());
        //插入销售订单主表信息
        ProcurementOrder orderInfo = biz.add(addDto);
        //插入销售订单货号表信息
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderId(orderId).build());
        List<ProcurementArticleAddDto> addList = new ArrayList<>();
        if (CollUtil.isNotEmpty(orderDetails)) {
            orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getArticleNo)).forEach((articleNo, detailList) -> {
                ProcurementArticleAddDto tmpAdd = new ProcurementArticleAddDto();
                tmpAdd.setModelId(orderInfo.getModelId());
                tmpAdd.setModelCode(orderInfo.getModelCode());
                tmpAdd.setArticleNo(articleNo);
                tmpAdd.setProcurementOrderId(orderInfo.getId());
                tmpAdd.setAccurateQuantity(detailList.stream().mapToLong(d -> d.getNumber() == null ? 0L : d.getNumber()).sum());
                addList.add(tmpAdd);
            });
        }
        if (CollUtil.isNotEmpty(addList)) {
            procurementArticleBiz.batchAdd(addList);
        }

        return orderInfo;
    }

    /**
     * 采购销售订单查询  (分页)
     *
     * @param queryProcurementOrderDto 查询采购订单dto
     * @return {@link PageInfo}<{@link OrderViewDto}>
     */
    @Override
    public PageInfo<ProcurementOrderViewDto> queryProcurementOrderPage(ProcurementOrderQueryDto queryProcurementOrderDto) {

        PageInfo<ProcurementOrderViewDto> pageInfo = biz.queryOrderPage(queryProcurementOrderDto);

        if (pageInfo == null) {
            return null;
        }

        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 查询待采订单页面
     *
     * @param queryProcurementOrderDto 查询采购订单dto
     * @return {@link PageInfo}<{@link JSONObject}>
     */
    @Override
    public PageInfo<JSONObject> queryOrderPage(ProcurementOrderQueryDto queryProcurementOrderDto) {
        PageInfo<ProcurementOrderViewDto> pageInfo = this.queryProcurementOrderPage(queryProcurementOrderDto);
        if (pageInfo == null) {
            return null;
        }
        PageInfo<JSONObject> returnPage = new PageInfo<>();
        returnPage.setPageNum(pageInfo.getPageNum());
        returnPage.setPages(pageInfo.getPages());
        returnPage.setTotal(pageInfo.getTotal());
        returnPage.setPageSize(pageInfo.getPageSize());
        returnPage.setList(initConfig(pageInfo.getList()));
        return returnPage;
    }

    /**
     * 采购订单作废
     *
     * @param queryProcurementOrderDto 查询采购订单数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/01 16:56:20
     */
    @Override
    public Boolean procurementOrderDelete(ProcurementOrderQueryDto queryProcurementOrderDto) {
        if (StrUtil.isBlank(queryProcurementOrderDto.getId())) {
            throw new ServiceException("主键不能为空");
        }
        ProcurementOrder procurementOrder = biz.queryById(queryProcurementOrderDto.getId());
        // 审批已经通过 不能作废
        if (ApprovalStatusEnum.PASS.getCode().equals(procurementOrder.getApprovalStatus())){
            throw new ServiceException("审批已经通过，不能作废");
        }
        procurementOrder.setApprovalStatus(ApprovalStatusEnum.DELETE.getCode());

        // 删除相关联信息
        extractDelete(queryProcurementOrderDto);

        biz.updateById(procurementOrder);
        return Boolean.TRUE;
    }

    /**
     * 提取删除
     *
     * @param queryProcurementOrderDto 查询采购订单数据
     * @author lifuhao
     * @date 2024/08/01 19:31:37
     */
    private void extractDelete(ProcurementOrderQueryDto queryProcurementOrderDto) {
        // 删除物料明细
        purchaseOrderDetailBiz.remove(new QueryWrapper<PurchaseOrderDetail>().lambda().eq(PurchaseOrderDetail::getProcurementOrderId, queryProcurementOrderDto.getId()));
        // 删除采购订单货号表信息
//        procurementArticleBiz.remove(new QueryWrapper<ProcurementArticle>().lambda().eq(ProcurementArticle::getProcurementOrderId, queryProcurementOrderDto.getId()));
        // 删除采购订单详情料率表
        purchaseDetailRateBiz.remove(new QueryWrapper<PurchaseDetailRate>().lambda().eq(PurchaseDetailRate::getProcurementOrderId, queryProcurementOrderDto.getId()));
        // 删除采购申请单
        purchaseRequestBiz.remove(new QueryWrapper<PurchaseRequest>().lambda().eq(PurchaseRequest::getProcurementOrderId, queryProcurementOrderDto.getId()));
    }

    /**
     * 订单重新配置
     *
     * @param queryProcurementOrderDto 查询采购订单数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/01 19:17:09
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean orderReconfiguration(ProcurementOrderQueryDto queryProcurementOrderDto) {
        if (StrUtil.isBlank(queryProcurementOrderDto.getId())){
            return Boolean.FALSE;
        }
         ProcurementOrder procurementOrder = biz.queryById(queryProcurementOrderDto.getId());
        // 按照 当前待采销售订单 款+国家+季度+品牌+阶段   去查询销售订单
        List<Model> modelViewDtoList = modelBiz.queryList(ModelQueryDto.builder().eqBrandId(procurementOrder.getBrandId())
                .eqStageDictionaryDetailCode(procurementOrder.getStageDictionaryDetailCode())
                .eqQuarterDictionaryDetailCode(procurementOrder.getQuarterDictionaryDetailCode())
                .modelCode(procurementOrder.getModelCode())
                .styleClassifyName(procurementOrder.getStyleClassifyName()).build());
        if (CollUtil.isEmpty(modelViewDtoList)) {
            return false;
        }
        List<String> styleIdList = modelViewDtoList.stream().map(Model::getId).filter(StrUtil::isNotBlank).distinct().toList();
        OrderQueryDto queryDto = new OrderQueryDto();
        queryDto.setStyleIdList(styleIdList);
        queryDto.setProcurementOrderId(queryProcurementOrderDto.getId());
        queryDto.setDelFlag(Boolean.FALSE);

        List<Order> orderList = orderBiz.queryList(queryDto);

        if (CollUtil.isEmpty(orderList)){
            throw new ServiceException("待采销售订单对应的销售订单已经全部删除 重构失败");
        }

//        List<String> orderIdList = orderList.stream().map(Order::getId).toList();
//        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());

        //写入货号表信息
        List<Order> batchUpdateOrderList = new ArrayList<>();
//        List<ProcurementArticleAddDto> batchArticleAddList = new ArrayList<>();
//        List<String> tmpOrderIdList = orderList.stream().map(Order::getId).toList();
//        orderDetails.stream().filter(i -> tmpOrderIdList.contains(i.getOrderId()))
//                .collect(Collectors.groupingBy(OrderDetails::getArticleNo)).forEach((articleNo, tmpDetailList) -> {
//                    ProcurementArticleAddDto tmpArticleDto = new ProcurementArticleAddDto();
//                    tmpArticleDto.setModelId(procurementOrder.getModelId());
//                    tmpArticleDto.setModelCode(procurementOrder.getModelCode());
//                    tmpArticleDto.setArticleNo(articleNo);
//                    tmpArticleDto.setProcurementOrderId(procurementOrder.getId());
//                    tmpArticleDto.setAccurateQuantity(tmpDetailList.stream().mapToLong(OrderDetails::getNumber).sum());
//                    tmpArticleDto.setPreOrderQuantity(0L);
//                    tmpArticleDto.setChangeQuantity(0L);
//                    batchArticleAddList.add(tmpArticleDto);
//                });

        //待采购主键回填
        for (Order order : orderList) {
            order.setProcurementOrderId(queryProcurementOrderDto.getId());
        }
        batchUpdateOrderList.addAll(orderList);

//        if (CollUtil.isNotEmpty(batchArticleAddList)){
//            procurementArticleBiz.batchAdd(batchArticleAddList);
//        }
        if (CollUtil.isNotEmpty(batchUpdateOrderList)){
            orderBiz.updateBatchById(batchUpdateOrderList);
        }
        procurementOrder.setApprovalStatus(ApprovalStatusEnum.TO_BE_SUBMITTED.getCode());
        biz.updateById(procurementOrder);

        // 同步ESCM的bom信息
        PurchaseOrderDetailAddDto purchaseOrderDetailAddDto = new PurchaseOrderDetailAddDto();
        purchaseOrderDetailAddDto.setProcurementOrderIdList(Arrays.asList(queryProcurementOrderDto.getId()));
        purchaseOrderDetailService.syncFabric(purchaseOrderDetailAddDto);

        return Boolean.TRUE;
    }

    /**
     * 初始化配置字段
     *
     * @param list 列表
     * @return {@link List}<{@link JSONObject}>
     */
    private List<JSONObject> initConfig(List<ProcurementOrderViewDto> list) {
        List<JSONObject> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(list)) {
            for (ProcurementOrderViewDto viewDto : list) {
                JSONObject tmpObj = JSONUtil.parseObj(viewDto);
                if (ApprovalStatusEnum.TO_BE_SUBMITTED.getCode().equals(viewDto.getApprovalStatus())) {
                    getConfigObj(tmpObj, "#0074fc");
                }
                if (ApprovalStatusEnum.PENDING_APPROVAL.getCode().equals(viewDto.getApprovalStatus())) {
                    getConfigObj(tmpObj, "#F59A23");
                }
                if (ApprovalStatusEnum.REJECT.getCode().equals(viewDto.getApprovalStatus())) {
                    getConfigObj(tmpObj, "#D9001B");
                }
                if (ApprovalStatusEnum.PASS.getCode().equals(viewDto.getApprovalStatus())) {
                    getConfigObj(tmpObj, "#70B603");
                }
                if (ApprovalStatusEnum.CANCEL.getCode().equals(viewDto.getApprovalStatus())) {
                    getConfigObj(tmpObj, "#7F7F7F");
                }
                returnList.add(tmpObj);
            }
        }
        return returnList;
    }

    /**
     * 组装配置对象
     *
     * @param tmpObj tmp对象
     * @param color  颜色
     */
    private static void getConfigObj(JSONObject tmpObj, String color) {
        JSONObject configObj = JSONUtil.createObj();
        JSONObject style = JSONUtil.createObj();
        style.set("color", color);
        configObj.set("style", style);
        tmpObj.set("approvalStatusName_cellConfig", configObj);
    }


    /**
     * 初始化列表查询结果
     *
     * @param resultList 结果列表
     */
    private void initListResult(List<ProcurementOrderViewDto> resultList) {
        if (CollUtil.isNotEmpty(resultList)) {
            ParamMap result = getParamMap(resultList);


            for (ProcurementOrderViewDto viewDto : resultList) {
                if (result.dataBrandViewDtoMap().containsKey(viewDto.getBrandId())){
                    viewDto.setBrandName(result.dataBrandViewDtoMap().get(viewDto.getBrandId()).getBrandName());
                }
                //写入成衣厂
                if(result.orderMap().containsKey(viewDto.getId())){
                    List<Order> orderList = result.orderMap().get(viewDto.getId());
                    if (CollUtil.isNotEmpty(orderList)){
                        viewDto.setDevelopDictionaryDetailName(orderList.get(0).getLarFactory());
                    }
                }

                //写入订单数量
                if (CollUtil.isNotEmpty(result.articleMap())) {
                    List<ProcurementArticle> procurementArticles = result.articleMap().get(viewDto.getId());
                    if (CollUtil.isNotEmpty(procurementArticles)) {
                        viewDto.setOrderQuality(procurementArticles.stream().mapToLong(ProcurementArticle::getAccurateQuantity).sum());
                    }
                }
                //写入款式图
                if (CollUtil.isNotEmpty(result.fileMap())) {
                    List<WorkFile> fileList = result.fileMap().get(viewDto.getModelId());
                    if (CollUtil.isNotEmpty(fileList)) {
                        viewDto.setImgUrlList(fileList.stream().map(WorkFile::getUrl).toList());
                    }
                }
                //写入状态中文
                viewDto.setApprovalStatusName(ApprovalStatusEnum.getNameByCode(viewDto.getApprovalStatus()));

                //写入按钮是否展示  按钮是否可用(0:显示编辑,作废按钮 1:显示编辑 2.重构 3:无按钮)
                setBtnsStatus(viewDto);
            }
        }
    }

    private void setBtnsStatus(ProcurementOrderViewDto viewDto) {
        if (ApprovalStatusEnum.TO_BE_SUBMITTED.getCode().equals(viewDto.getApprovalStatus())
        ||ApprovalStatusEnum.PENDING_APPROVAL.getCode().equals(viewDto.getApprovalStatus())
        ||ApprovalStatusEnum.REJECT.getCode().equals(viewDto.getApprovalStatus())){
            viewDto.setBtnsStatus(ProcurementOrderBtnStausEnum.ZERO.getCode());
        }
        if (ApprovalStatusEnum.PASS.getCode().equals(viewDto.getApprovalStatus())){
            viewDto.setBtnsStatus(ProcurementOrderBtnStausEnum.ONE.getCode());
        }
        if (ApprovalStatusEnum.DELETE.getCode().equals(viewDto.getApprovalStatus())){
            viewDto.setBtnsStatus(ProcurementOrderBtnStausEnum.TWO.getCode());
        }
        if (ApprovalStatusEnum.CANCEL.getCode().equals(viewDto.getApprovalStatus())){
            viewDto.setBtnsStatus(ProcurementOrderBtnStausEnum.THREE.getCode());
        }
    }

    private ParamMap getParamMap(List<ProcurementOrderViewDto> resultList) {
        //订单键值对
        List<String> procurementIdList = resultList.stream().map(ProcurementOrderViewDto::getId).distinct().toList();
        Map<String, List<ProcurementArticle>> articleMap = null;
        if (CollUtil.isNotEmpty(procurementIdList)) {
            List<ProcurementArticle> procurementArticles = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder().procurementOrderIdList(procurementIdList).build());
            if (CollUtil.isNotEmpty(procurementArticles)) {
                articleMap = procurementArticles.stream().collect(Collectors.groupingBy(ProcurementArticle::getProcurementOrderId));
            }
        }
        //款式键值对
        List<String> modelIdList = resultList.stream().map(ProcurementOrderViewDto::getModelId).distinct().toList();
        Map<String, List<WorkFile>> fileMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<WorkFile> fileList = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(WorkFileNode.MODEL.getCode())
                    .eqFileType(FileType.IMAGE.getCode()).linkIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(fileList)) {
                fileMap = fileList.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
            }
        }
        // 销售订单键值对
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().procurementOrderIdList(procurementIdList).build());
        Map<String, List<Order>> orderMap = new HashMap<>();
        if (CollUtil.isNotEmpty(orders)){
            orderMap = orders.stream().collect(Collectors.groupingBy(Order::getProcurementOrderId));
        }

        Map<String, DataBrandViewDto> dataBrandViewDtoMap = new HashMap<>();
        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isNotEmpty(dataBrandViewDtos)){
            dataBrandViewDtoMap = dataBrandViewDtos.stream().collect(Collectors.toMap(DataBrandViewDto::getId, Function.identity()));
        }
        ParamMap result = new ParamMap(articleMap, fileMap, orderMap, dataBrandViewDtoMap);
        return result;
    }

    private record ParamMap(Map<String, List<ProcurementArticle>> articleMap, Map<String, List<WorkFile>> fileMap, Map<String, List<Order>> orderMap, Map<String, DataBrandViewDto> dataBrandViewDtoMap) {
    }
}
