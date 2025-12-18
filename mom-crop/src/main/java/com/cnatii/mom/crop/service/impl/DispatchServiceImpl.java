package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.crop.dto.add.CropDispatchAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropDispatchModifyDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.entity.vo.ChildrenDTO;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.crop.CraftDictionaryDetailCodeStatus;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.crop.biz.CropInstructFormBiz;
import com.cnatii.mom.crop.biz.DispatchBiz;
import com.cnatii.mom.crop.biz.InstructFormMarkerPropBiz;
import com.cnatii.mom.crop.biz.InstructFormPrintBiz;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.mapper.DispatchMapper;
import com.cnatii.mom.crop.service.DispatchService;
import com.cnatii.mom.crop.service.MatingKittingProgressService;
import com.cnatii.mom.crop.vo.output.DispatchListSummaryVo;
import com.cnatii.mom.crop.vo.output.DispatchMsgGetVo;
import com.cnatii.mom.crop.vo.poi.EasyPoiDispatch;
import com.cnatii.mom.crop.vo.query.DispatchQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 裁片收发 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Service
public class DispatchServiceImpl implements DispatchService {
    @Resource
    private DispatchBiz biz;
    @Resource
    private DataWorkshopClient workshopClient;
    @Resource
    private ProductCropPlanClient productCropPlanClient;

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;
    @Resource
    private CropInstructFormBiz cropInstructFormBiz;

    @Resource
    private ProductModelPartClient modelPartClient;

    @Resource
    private InstructSettingSortClient instructSettingSortClient;

    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;

    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private ProductModelPartClient productModelPartClient;
    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ProductModelBomClient productModelBomClient;
    @Resource
    private InstructCropClient instructCropClient;

    @Resource
    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    @Resource
    private MatingKittingProgressService matingKittingProgressService;
    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private AccountRoleClient roleClient;

    @Override
    public List<MatingStatisticViewDto> matingStatistic(MatingStatisticQueryDto queryDto) {
        List<MatingStatisticViewDto> list = new ArrayList<>();
        List<Dispatch> matingStatisticViewDtos = biz.list(new LambdaQueryWrapper<Dispatch>()
                .gt(Dispatch::getReceiveTime, queryDto.getStartCreateTime())
                .le(Dispatch::getReceiveTime, queryDto.getEndCreateTime()));
        if (CollectionUtil.isEmpty(matingStatisticViewDtos)) {
            return list;
        }
        //目前外发默认都是外发印绣花工段
        DataWorkshopViewDto dataWorkshopViewDto = workshopClient.queryByCode(WorkshopCodeEnum.WFYXH.getCode());
        if (dataWorkshopViewDto == null) {
            throw new ServiceException("数据异常:找不到外发印绣花工段");
        }
        for (List<Dispatch> value : matingStatisticViewDtos.stream().collect(Collectors
                //款号+租户+指令单号
                .groupingBy(s -> s.getModelId() + "-" + s.getInstructFormPrintId())).values()) {
            InstructFormPrint printViewDto = instructFormPrintBiz.queryByModel(InstructFormPrintQueryDto.builder()
                    .id(value.get(0).getInstructFormPrintId()).build());
            ProductCropPlanViewDto cropPlan = productCropPlanClient.queryByModel(ProductCropPlanQueryDto.builder()
                    .eqModelId(value.get(0).getModelId())
                    .cropCode(printViewDto.getCropCode())
                    .build());

            for (Dispatch data : value) {
                list.add(MatingStatisticViewDto.builder()
                        .modelCode(data.getModelCode())
                        .modelId(data.getModelId())
                        .instructFormCode(cropPlan.getInstructFormCode())
                        .instructFormId(cropPlan.getInstructFormId())
                        .number(data.getReceiveNumber())
                        .workshopId(dataWorkshopViewDto.getId())
                        .workshopCode(dataWorkshopViewDto.getCode())
                        .workshopName(dataWorkshopViewDto.getName())
                        .printId(data.getInstructFormPrintId())
                        .articleNo(data.getArticleNo())
                        .color(data.getColor())
                        .size(data.getMeasures())
                        .nextId(data.getNextId())
                        .modelPartId(data.getModelPartId())
                        .modelPartName(data.getModelPartName())
                        .partCode(data.getPartCode())
                        .tenantId(data.getTenantId())
                        .processCode("")
                        .processId("")
                        .processName("")
                        .build());
            }
        }
        return list;
    }


    @Override
    public Boolean add(CropDispatchAddDto addDto) {
        List<DispatchMsgGetVo> dispatchMsgGetVos = checkData(List.of(addDto));
        if (CollUtil.isNotEmpty(dispatchMsgGetVos)) {
            throw new CheckedException(dispatchMsgGetVos.get(0).getContent());
        }
        return biz.add(addDto);
    }

    /**
     * 裁片批量批量外发
     *
     * @param addDtos 生成vo
     * @return 新增结果
     */
    @Override
    public List<DispatchMsgGetVo> batchAdd(List<CropDispatchAddDto> addDtos) {
        List<DispatchMsgGetVo> dispatchMsgGetVos = checkData(addDtos);
        // 批量裁片外发保存
        if (CollUtil.isEmpty(dispatchMsgGetVos)) {

            //插入外发数据
            if (addDtos.get(0).getInstructFormMarkerPropId() == null) {
                List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(addDtos.stream().map(CropDispatchAddDto::getInstructFormPrintId).distinct().toList()).build());
                Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));
                for (CropDispatchAddDto addDto : addDtos) {
                    addDto.setInstructFormMarkerPropId(instructFormPrintMap.get(addDto.getInstructFormPrintId()).getCropInstructFormMarkerPropId());
                    addDto.setProductInstructCropId(instructFormPrintMap.get(addDto.getInstructFormPrintId()).getProductInstructCropId());
                }
            }

            biz.batchAdd(addDtos);

            if (StrUtil.isNotBlank(addDtos.get(0).getProductInstructCropId())) {

                updateSyncMatingKittingProgress(addDtos);
            }
        }
        return dispatchMsgGetVos;
    }

    private void updateSyncMatingKittingProgress(List<CropDispatchAddDto> addDtos) {


        addDtos =  addDtos.stream().map(m -> {
            List<CropDispatchAddDto> adds = new ArrayList<>();
            String[] articleNoList = m.getArticleNo().split("/");
            for (String articleNo : articleNoList) {
                CropDispatchAddDto add = BeanUtil.copyProperties(m, CropDispatchAddDto.class);
                add.setArticleNo(articleNo);
                adds.add(add);
            }
            return adds;
        }).flatMap(Collection::stream).toList();


        //修改数据
        List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();
        //款+裁剪指令单 id
        Map<String, List<CropDispatchAddDto>> modelIdAndCropIdGroup = addDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getProductInstructCropId()));
        modelIdAndCropIdGroup.forEach((key, list) -> {
            String modelId = list.get(0).getModelId();

//            String productInstructCropId = list.get(0).getInstructFormMarkerPropId();
            InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(list.get(0).getInstructFormMarkerPropId());

            //1、查询款式裁片看有多少裁片需要外发
            List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder().modelId(modelId).suit(markerProp.getSuit()).build());
            List<ModelPartViewDto> filterPartList = modelPartViewDtos.stream().filter(f -> StrUtil.isNotBlank(f.getCraftDictionaryDetailCode()) || StrUtil.isNotBlank(f.getCustomerName())).toList();


            //为了防止多色合裁的情况，这里使用货号进行分组
            Map<String, List<CropDispatchAddDto>> articleNoGroup = list.stream().collect(Collectors.groupingBy(CropDispatchAddDto::getArticleNo));


            if (CollUtil.isNotEmpty(filterPartList)){


                List<String> filterPartIdList = filterPartList.stream().map(ModelPartViewDto::getId).toList();


                //按照不同货号进行配套齐套处理
                articleNoGroup.forEach((articleNo, value) -> {
                    //2、校验该裁剪指令单下，对应的货号裁片是否全部外发了
                    List<Dispatch> dispatches = biz.queryList(CropDispatchQueryDto.builder().modelId(modelId)
                            .productInstructCropId(list.get(0).getProductInstructCropId())
                            .articleNo(articleNo)
                            .deliveryStatus(Boolean.TRUE).build());


                    //对应款号、季度、货号、国家、尺码的所有需要外发部件外发报工数最小值
                    Map<String, List<Dispatch>> articleNoAndMeasuresGroup = dispatches.stream().collect(Collectors.groupingBy(g -> g.getMeasures()));
                    //遍历对应的尺码，更新配套进度表数据
                    articleNoAndMeasuresGroup.forEach((articleNoAndMeasures, dispatchList) -> {

                        Map<String, Integer> partIdGroup = dispatchList.stream().collect(Collectors.groupingBy(Dispatch::getModelPartId, Collectors.summingInt(Dispatch::getDeliveryNumber)));
                        Set<String> modelPartIdSet = partIdGroup.keySet();
                        if (modelPartIdSet.containsAll(filterPartIdList)){
                            //取最小数量
                            int minNum = partIdGroup.values().stream().min(Integer::compareTo).orElse(0);
                            //更新外发数量
                            //3、全部外发之后，发送配套进度表
                            MatingKittingProgressModifyDto progressModifyDto = MatingKittingProgressModifyDto
                                    .builder()
                                    .productInstructCropId(markerProp.getProductInstructCropId())
                                    .productInstructCropCode(markerProp.getProductInstructCropCode())
                                    .articleNo(articleNo)
                                    .measures(dispatchList.get(0).getMeasures())
                                    .dispatchOutNum(minNum)
                                    .dispatchStatus(Boolean.TRUE)
                                    .modelId(markerProp.getModelId())
                                    .build();
                            progressModifyDtos.add(progressModifyDto);
                        }
                    });

                });




                //如果时套装,判断一下是否有合裁数据
//                if (StrUtil.isNotBlank(markerProp.getSuit())){
//                    //查询款式是否有套装合裁
//                    List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder()
//                            .modelId(markerProp.getModelId())
//                            .articleNo(markerProp.getArticleNo())
//                            .suitType(markerProp.getSuit()).build());
//                    List<ModelBomViewDto> modelBomViewDtos = bomViewDtoList.stream()
//                            .filter(f -> StrUtil.isNotBlank(f.getPartCode())
//                                    &&  (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()))
//                            .filter(f -> {
//                        if (f.getSuitType().split(",").length > 1) {
//                            return true;
//                        }
//                        return false;
//                    }).toList();
//
//                    if (CollUtil.isNotEmpty(modelBomViewDtos)){
//                        List<String> mergeSuitPartCode = modelBomViewDtos.stream().map(ModelBomViewDto::getPartCode).toList();
//                        List<String> mergeSuitPartIdList = filterPartList.stream().filter(f -> mergeSuitPartCode.contains(f.getPartCode())).map(ModelPartViewDto::getId).toList();
//                        if (CollUtil.isNotEmpty(mergeSuitPartIdList)){
//                            //查询其他裁剪指令单的裁片验片
//                            //查询其他的套装生产单号 todo (其他生产单待定 )
//                            //todo  ---------------------------------------------------------------
//                            // --------------------------------------------
//                            String otherProductionNumber = "productionNumber";
//                            List<InstructCropViewDto> instructCrops = instructCropClient.queryList(InstructCropQueryDto.builder().productionNumber(otherProductionNumber).build());
//
//                            List<Dispatch> dispatchList = biz.queryList(CropDispatchQueryDto.builder()
//                                    .modelId(markerProp.getModelId())
//                                    .productInstructCropIdList(instructCrops.stream().map(InstructCropViewDto::getId).toList())
//                                    .modelPartIdList(mergeSuitPartIdList)
//                                    .deliveryStatus(Boolean.TRUE)
//                                    .build());
//
//                            if (CollUtil.isNotEmpty(dispatchList)){
//                                dispatches.addAll(dispatchList);
//                            }
//                        }
//                    }
//                }

//
//                //对应款号、季度、货号、国家、尺码的所有需要外发部件外发报工数最小值
//                Map<String, List<Dispatch>> articleNoAndMeasuresGroup = dispatches.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures()));
//                //遍历对应的尺码，更新配套进度表数据
//                articleNoAndMeasuresGroup.forEach((articleNoAndMeasures, dispatchList) -> {
//
//                    Map<String, Integer> partIdGroup = dispatchList.stream().collect(Collectors.groupingBy(Dispatch::getModelPartId, Collectors.summingInt(Dispatch::getDeliveryNumber)));
//                    Set<String> modelPartIdSet = partIdGroup.keySet();
//                    if (modelPartIdSet.containsAll(filterPartIdList)){
//                        //取最小数量
//                        int minNum = partIdGroup.values().stream().min(Integer::compareTo).orElse(0);
//                        //更新外发数量
//                        //3、全部外发之后，发送配套进度表
//                        MatingKittingProgressModifyDto progressModifyDto = MatingKittingProgressModifyDto
//                                .builder()
//                                .productInstructCropId(markerProp.getProductInstructCropId())
//                                .productInstructCropCode(markerProp.getProductInstructCropCode())
//                                .articleNo(list.get(0).getArticleNo())
//                                .measures(dispatchList.get(0).getMeasures())
//                                .dispatchOutNum(minNum)
//                                .dispatchStatus(Boolean.TRUE)
//                                .modelId(markerProp.getModelId())
//                                .build();
//                        progressModifyDtos.add(progressModifyDto);
//                    }
//                });
            }
            //批量修改数量
            if (CollUtil.isNotEmpty(progressModifyDtos)){
                matingKittingProgressService.batchModifyNum(progressModifyDtos);
            }
        });
    }

    /**
     * 批量裁片回收
     */
    @Override
    public Boolean batchUpdate(List<CropDispatchModifyDto> modifyDtos) {
        // 推送消息
        pushDTMessage(modifyDtos);
        return biz.batchUpdate(modifyDtos);
    }



//    /**
//     * 异步推送消息
//     * @param modifyDtos
//     */
//    @Async("asyncTaskExecutor")
//    public void pushDTMessage(List<CropDispatchModifyDto> modifyDtos) {
//        pushDTMessage(modifyDtos);
//    }

    /**
     * 推送消息
     * @param modifyDtos
     */
    private void pushDTMessage(List<CropDispatchModifyDto> modifyDtos) {
        // 根据 货号 + 裁片名称 + 加工工艺 查询是否有回收记录 如果没有 则说明是第一个回收 需要发送消息通知IQC角色用户
        List<String> idList = modifyDtos.stream().map(CropDispatchModifyDto::getId).distinct().toList();
        if (CollUtil.isEmpty(idList)){
            return;
        }
        List<Dispatch> dispatchList = biz.queryList(CropDispatchQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(dispatchList)){
            return;
        }
        // 工艺code
        List<String> craftDictionaryDetailCodeList = dispatchList.stream().map(Dispatch::getCraftDictionaryDetailCode).filter(Objects::nonNull).distinct().toList();
        // 货号
        List<String> articleNoList = dispatchList.stream().map(Dispatch::getArticleNo).filter(Objects::nonNull).distinct().toList();
        // 部件id
        List<String> modelPartIdList = dispatchList.stream().map(Dispatch::getModelPartId).filter(Objects::nonNull).distinct().toList();
        List<Dispatch> dispatches = biz.queryList(CropDispatchQueryDto.builder().craftDictionaryDetailCodeList(craftDictionaryDetailCodeList).articleNoList(articleNoList)
                .modelPartIdList(modelPartIdList).receiveStatus(Boolean.TRUE).build());
        Map<String, List<Dispatch>> receiveGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(dispatches)) {
            receiveGroup = dispatches.stream().collect(Collectors.groupingBy(s -> s.getArticleNo() + "_" + s.getModelPartId() + "_" + s.getCraftDictionaryDetailCode()));
        }

        List<AccountRoleViewDto> accountRoleViewDtos = roleClient.queryList(AccountRoleQueryDto.builder().name(RoleEnum.IQC.getName()).build());
        if (CollUtil.isEmpty(accountRoleViewDtos)) {
            return;
        }
        //获取消息接收人
        List<String> recipientList;
        List<AccountUserRoleViewDto> accountUserRoleViewDtos = accountUserRoleClient
                .queryList(AccountUserRoleQueryDto.builder().roleIdList(accountRoleViewDtos.stream().map(AccountRoleViewDto::getId).distinct().toList()).build());
        if (CollUtil.isEmpty(accountUserRoleViewDtos)) {
            return;
        }
        recipientList = accountUserRoleViewDtos.stream().map(AccountUserRoleViewDto::getUserId).distinct().toList();
        Map<String, List<Dispatch>> cropDispatchGroup = dispatchList.stream()
                .collect(Collectors.groupingBy(s -> s.getArticleNo() + "_" + s.getModelPartId() + "_" + s.getCraftDictionaryDetailCode()));

        List<MessageAddDto> messageList = new ArrayList<>();
        Map<String, List<Dispatch>> finalReceiveGroup = receiveGroup;
        List<String> finalRecipientList = recipientList;
        cropDispatchGroup.forEach((key, value) -> {
            Dispatch dispatch = value.get(0);
            if (!finalReceiveGroup.containsKey(key)) {
                // 说明没有回收过 第一次回收，发送消息通知IQC角色用户
                MessageAddDto stationMail = MessageAddDto.builder()
                        .tenantId(LoginHelper.getTenantId())
                        .msgType(MsgType.WARNING.getCode())
                        .topic("印绣花首次回收")
                        .content("【印绣花首次回收】货号: " + dispatch.getArticleNo() + " - 裁片: " + dispatch.getModelPartName() + " - " + dispatch.getCraftDictionaryDetailName() + "（加工工艺）已首次回收，请及时安排质检")
                        .status(0)
                        .channelList(CollUtil.toList(Channel.DING_TALK.getCode()))
                        .build();
                stationMail.setRecipientList(finalRecipientList);
                messageList.add(stationMail);
            }
        });
        if (CollUtil.isNotEmpty(messageList)) {
            messageClient.batchAddMessage(messageList);
        }
    }


    /**
     * 裁片外发数据校验
     *
     * @param addDto 生成vo
     * @return 校验结果
     */
    @Override
    public RestResult<Object> check(CropDispatchAddDto addDto) {


        List<DispatchMsgGetVo> dispatchMsgGetVos = checkData(Collections.singletonList(addDto));

        // 批量裁片外发保存
        if (CollUtil.isEmpty(dispatchMsgGetVos)) {

            String instructFormPrintId = addDto.getInstructFormPrintId();
            InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(instructFormPrintId);
            if (ObjectUtil.isEmpty(instructFormPrint)){
                throw new ServiceException("扫码菲票不存在");
            }

            //兼容新逻辑(裁片外发)
            if (StrUtil.isNotBlank(instructFormPrint.getCropInstructFormMarkerPropId())){
                //新逻辑，裁片外发不需要校验工艺
                return RestResult.success("校验成功");
            }
            if (StrUtil.isBlank(addDto.getCraftDictionaryDetailCode())) {
                return RestResult.fail("请选择外发工艺");
            }
            String craftDictionaryDetailCode = addDto.getCraftDictionaryDetailCode();

            String workshop = "";
            String workshopName = "";
            if (craftDictionaryDetailCode.equals(CraftDictionaryDetailCodeStatus.YH.getValueName())) {
                workshop = WorkshopCodeEnum.WFYXH.getCode();
                workshopName = WorkshopCodeEnum.WFYXH.getName();
            } else if (craftDictionaryDetailCode.equals(CraftDictionaryDetailCodeStatus.XH.getValueName())) {
                workshopName = WorkshopCodeEnum.WFXH.getName();
                workshop = WorkshopCodeEnum.WFXH.getCode();
                workshopName = WorkshopCodeEnum.WFXH.getName();
            } else if (craftDictionaryDetailCode.equals(CraftDictionaryDetailCodeStatus.TH.getValueName())) {
                workshopName = WorkshopCodeEnum.TH.getName();
                workshop = WorkshopCodeEnum.TH.getCode();
                workshopName = WorkshopCodeEnum.TH.getName();
            } else if (craftDictionaryDetailCode.equals(CraftDictionaryDetailCodeStatus.QJCK.getValueName())) {
                workshopName = WorkshopCodeEnum.QJCK.getName();
                workshop = WorkshopCodeEnum.QJCK.getCode();
                workshopName = WorkshopCodeEnum.QJCK.getName();
            }else if (craftDictionaryDetailCode.equals(CraftDictionaryDetailCodeStatus.TH1.getValueName())) {
                workshop = WorkshopCodeEnum.TH1.getCode();
                workshopName = WorkshopCodeEnum.TH1.getName();
            }else {
                throw new ServiceException("裁片外发工艺只有印花、绣花、烫画、激/切胶冲孔、贴合");
            }

            DataWorkshopViewDto dataWorkshopViewDto = workshopClient.queryByCode(workshop);
            if (ObjectUtil.isEmpty(dataWorkshopViewDto)){
                throw new ServiceException("找不到工段"+workshopName+",工段编码:"+workshop);
            }

            if(StrUtil.isBlank(instructFormPrint.getFlowDirection())
                    || StrUtil.isBlank(dataWorkshopViewDto.getNameAbbreviation())
                    || !instructFormPrint.getFlowDirection().contains(dataWorkshopViewDto.getNameAbbreviation())){
                return RestResult.success(DispatchMsgGetVo.builder().instructFormPrintId(instructFormPrintId).content("外发工艺与加工方案不符,请确认").build());
            }

            return RestResult.success(dispatchMsgGetVos);
        }
        return RestResult.fail(dispatchMsgGetVos.iterator().next());
    }

    /**
     * 裁片收发统计导出
     *
     * @param queryDispatchDto
     * @param response
     */
    @Override
    public void exportDispatch(CropDispatchQueryDto queryDispatchDto, HttpServletResponse response) {

        queryTimeEncapsulation(queryDispatchDto);
        // 分组查询条件
        initQueryWrapper(queryDispatchDto);

        List<Dispatch> dispatches = biz.queryList(queryDispatchDto);
        if (CollUtil.isEmpty(dispatches)) {
            throw new ServiceException("当前条件未查询到需要导出的数据");
        }

        List<EasyPoiDispatch> easyPoiDispatchList = BeanUtil.copyToList(dispatches, EasyPoiDispatch.class);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        //处理一下时间
        for (int i = 0; i < easyPoiDispatchList.size(); i++) {
            EasyPoiDispatch item = easyPoiDispatchList.get(i);
            item.setSerialNumber(i + 1);

            if (item.getDeliveryTime() != null) {
                String deliveryStr = item.getDeliveryTime().format(formatter);
                item.setDeliveryTimeStr(deliveryStr);
            }
            if (item.getReceiveTime() != null) {
                String receiveTimeStr = item.getReceiveTime().format(formatter);
                item.setReceiveTimeStr(receiveTimeStr);
            }
        }

        ExcelUtil.exportExcel(easyPoiDispatchList, "裁片收发导出", EasyPoiDispatch.class, response);
    }

    private static void initQueryWrapper(CropDispatchQueryDto queryDispatchDto) {
        queryDispatchDto.setSelectColumns(Arrays.asList("craft_dictionary_detail_code","craft_dictionary_detail_name","customer_id","customer_name","model_code","article_no","color","measures","next_id","bed_number","part_code","model_part_name","GROUP_CONCAT(DISTINCT id) as id"
                ,"receive_time","delivery_time","SUM(receive_number) as receive_number","SUM(delivery_number) as delivery_number","SUM(number) as number","create_name","create_time","update_name","update_time","receiver","deliveryer"));
        queryDispatchDto.setGroupByColumns(Arrays.asList("craft_dictionary_detail_code","craft_dictionary_detail_name","customer_id","customer_name","model_code","article_no","color","measures",
                "next_id","bed_number","part_code","model_part_name","receive_time","delivery_time","create_name","create_time","update_name","update_time","receiver","deliveryer"));
        queryDispatchDto.setSortColumn("-createTime");
    }

    /**
     * 查询列表汇总统计
     *
     * @param queryDispatchDto
     * @return
     */
    @Override
    public DispatchListSummaryVo queryListSummary(CropDispatchQueryDto queryDispatchDto) {
        return biz.queryListSummary(queryDispatchDto);
    }

    @Override
    public DynamicTableTitleVo queryDetailTableTitleByDispatch(DispatchQueryVo queryDispatchVo) {

        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(true)
                .rowKey(queryDispatchVo.getModelId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("拉布机").dataIndex("spreaderName").build());
        columnsList.add(ColumnsDTO.builder().title("款号").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("尺码").dataIndex("measures").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("serialNumber").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号件数").dataIndex("totalQuality").build());
        columnsList.add(ColumnsDTO.builder().title("已配件数").dataIndex("quality").build());
        List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(queryDispatchVo.getModelId())
                .build());
        for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {

            List<ChildrenDTO> children = new ArrayList<>();


            children.add(ChildrenDTO.builder()
                    .dataIndex(modelPartViewDto.getPartCode() + modelPartViewDto.getId() + "deliveryNumber")
                    .title("外发件数")
                    .build());
            children.add(ChildrenDTO.builder()
                    .dataIndex(modelPartViewDto.getPartCode() + modelPartViewDto.getId() + "receiveNumber")
                    .title("收回件数")
                    .build());

            columnsList.add(ColumnsDTO.builder()
                    .title(modelPartViewDto.getPartName() + "(" + modelPartViewDto.getPartCode() + ")")
                    .dataIndex(modelPartViewDto.getPartCode() + modelPartViewDto.getId()).children(children)
                    .build());
        }
        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    @Override
    public List<Object> queryDetailByDispatch(DispatchQueryVo queryDispatchVo) {

        List<Dispatch> dispatchList = biz.queryList(DispatchMapper.INSTANCE.queryVo2Dto(queryDispatchVo));
        if (CollUtil.isEmpty(dispatchList)) {
            return null;
        }

        //处理数据
        List<Object> reList = new ArrayList<>();
        //合计对象
        Map<String, Object> totalMap = new LinkedHashMap<>();
        totalMap.put("spreaderName", "合并");
        ObjectNode jsonNodes = JsonUtils.createJson();
        jsonNodes.put("colSpan", 6);
        totalMap.put("spreaderName_cellconfig", jsonNodes);

        //跟据顺序号分组
        for (List<Dispatch> value : dispatchList.stream().collect(Collectors
                .groupingBy(Dispatch::getNextId, LinkedHashMap::new, Collectors.toList())).values()) {
            Dispatch fire = value.get(0);
            Map<String, String> map = new HashMap<String, String>();
            reList.add(map);
            //拉布机
            map.put("spreaderName", "拉布机1");
            //款号
            map.put("modelCode", fire.getModelCode());
            //货号
            map.put("articleNo", fire.getArticleNo());
            //尺码
            map.put("measures", fire.getMeasures());
            //顺序号
            map.put("serialNumber", fire.getNextId().toString());

            //验片数量
            map.put("totalQuality", fire.getNumber().toString());

            for (Dispatch data : value) {

                map.put(data.getPartCode() + data.getModelPartId() + "deliveryNumber", data.getDeliveryNumber() + "件");
                map.put(data.getPartCode() + data.getModelPartId() + "receiveNumber", data.getReceiveNumber() + "件");

                //合计数量统计
                Object numDeliveryNumberObj = totalMap.get(data.getPartCode() + data.getModelPartId() + "deliveryNumber");
                Object numReceiveNumberObj = totalMap.get(data.getPartCode() + data.getModelPartId() + "receiveNumber");
                if (ObjectUtil.isNotEmpty(numDeliveryNumberObj)) {
                    int num = Integer.parseInt(numDeliveryNumberObj.toString());
                    int totalNum = data.getNumber() + num;
                    totalMap.put(data.getPartCode() + data.getModelPartId() + "deliveryNumber", totalNum);
                } else {
                    totalMap.put(data.getPartCode() + data.getModelPartId() + "deliveryNumber", data.getNumber());
                }
                if (ObjectUtil.isNotEmpty(numReceiveNumberObj)) {
                    int num = Integer.parseInt(numReceiveNumberObj.toString());
                    int totalNum = data.getNumber() + num;
                    totalMap.put(data.getPartCode() + data.getModelPartId() + "receiveNumber", totalNum);
                } else {
                    totalMap.put(data.getPartCode() + data.getModelPartId() + "receiveNumber", data.getNumber());
                }
            }
        }

        //合计数量
        reList.add(totalMap);

        return reList;

    }

    @Resource
    private ProductModelWorkshopCourseClient modelWorkshopCourseClient;

    /**
     * 印绣花明细表-报表
     *
     * @param dispatchQueryDto
     * @return
     */
    @Override
    public PageInfo<ObjectNode> queryDispatchReportList(CropDispatchQueryDto dispatchQueryDto,ObjectNode mergeNode) {

        if (StrUtil.isBlank(dispatchQueryDto.getModelId())
                || (CollUtil.isEmpty(dispatchQueryDto.getCraftDictionaryDetailCodeList()))
                && StrUtil.isBlank(dispatchQueryDto.getCraftDictionaryDetailCode())) {
            throw new ServiceException("款号和工艺必填");
        }

        //兼容老的接口，后面删除
        if (StrUtil.isNotBlank(dispatchQueryDto.getCraftDictionaryDetailCode())) {
            dispatchQueryDto.setCraftDictionaryDetailCodeList(Collections.singletonList(dispatchQueryDto.getCraftDictionaryDetailCode()));
        }

        //查询款式
//        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().eqModelCode(dispatchQueryDto.getModelCode()).build());
//        if (CollUtil.isEmpty(modelViewDtoList)) {
//            throw new ServiceException("当前款式不存在");
//        }

        //顺序号分页查询(以工作指令单的顺序号为准)
        //查询工作指令单
        List<InstructSettingSortViewDto> settingSortViewDtos = instructSettingSortClient.queryList(InstructSettingSortQueryDto.builder().modelId(dispatchQueryDto.getModelId()).countryNameJoint(dispatchQueryDto.getCountry()).build());
        if (CollUtil.isEmpty(settingSortViewDtos)) {
            throw new ServiceException("查询国家没有信息");
        }
        List<String> productInstructFormIdList = settingSortViewDtos.stream().map(InstructSettingSortViewDto::getInstructFormId).toList();

        //裁片仅展示加工方案勾选过的裁片
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().modelId(dispatchQueryDto.getModelId()).status(Boolean.TRUE).build();

        List<String> dataWorkshopCodeList = new ArrayList<>(3);

        getWorkShopCodeList(dispatchQueryDto, dataWorkshopCodeList, courseQueryDto);
        //工段列表
        courseQueryDto.setDataWorkshopCodeList(dataWorkshopCodeList);


//        courseQueryDto.setDataWorkshopCodeList(Arrays.asList(WorkshopCodeEnum.WFYXH.getCode(),WorkshopCodeEnum.WFXH.getCode(),WorkshopCodeEnum.TH.getCode()));
        List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtos = modelWorkshopCourseClient.queryList(courseQueryDto);
        if (CollUtil.isEmpty(modelWorkshopCourseViewDtos)) {
            throw new ServiceException("加工方案裁片全部未勾选");
        }
        List<String> modelPartIdList = modelWorkshopCourseViewDtos.stream().map(ModelWorkshopCourseViewDto::getModelPartId).distinct().toList();
        List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder().idList(modelPartIdList).build());


        //分页查询工作指令单顺序号数据
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().modelId(dispatchQueryDto.getModelId()).build();
        cropSortQueryDto.setSortColumn("+serialNumber");
        cropSortQueryDto.setIndex(dispatchQueryDto.getIndex());
        cropSortQueryDto.setSize(dispatchQueryDto.getSize());
        cropSortQueryDto.setInstructFormIdList(productInstructFormIdList);

        //过滤顺序号标准绑定数据
        if (dispatchQueryDto.getNextId() != null) {
            cropSortQueryDto.setSerialNumber(dispatchQueryDto.getNextId());
        }
        if (CollUtil.isNotEmpty(dispatchQueryDto.getNextIdList())) {
            cropSortQueryDto.setSerialNumberList(dispatchQueryDto.getNextIdList());

        }

        if (initReceive(dispatchQueryDto, cropSortQueryDto)) {
            return null;
        }


        //分页查询顺序号
        PageInfo<InstructFormCropSortViewDto> dtoPageInfo = instructFormCropSortClient.page(cropSortQueryDto);
        if (dtoPageInfo == null) {
            return null;
        }
        //处理数据
        List<InstructFormCropSortViewDto> pageInfoList = dtoPageInfo.getList();

        //顺序号
        Map<Integer, Map<String, List<Dispatch>>> nextGroupMap = new HashMap<>();
        List<Integer> serialNumberList = pageInfoList.stream().map(InstructFormCropSortViewDto::getSerialNumber).toList();
        CropDispatchQueryDto cropDispatchQueryDto = CropDispatchQueryDto.builder()
//                .craftDictionaryDetailCode(dispatchQueryDto.getCraftDictionaryDetailCode())
                .craftDictionaryDetailCodeList(dispatchQueryDto.getCraftDictionaryDetailCodeList())
                .modelId(dispatchQueryDto.getModelId())
                .nextIdList(serialNumberList)
                .build();

        nextGroupMap = getNextGroupMap(cropDispatchQueryDto, nextGroupMap);
        //按照顺序号以及裁片分组


        HashMap<String, Integer> numberMap = new HashMap<>();
        //返回列表-->  组装数据
        ArrayList<ObjectNode> objectNodes = new ArrayList<>(pageInfoList.size());
        Map<Integer, Map<String, List<Dispatch>>> finalNextGroupMap = nextGroupMap;
        pageInfoList.forEach(f -> {

            ObjectNode node = JsonUtils.createJson();
            objectNodes.add(node);
            node.put("modelCode", dispatchQueryDto.getModelCode());
            node.put("modelId", f.getModelId());
            node.put("articleNo", f.getArticleNo());
            node.put("color", f.getColour());
            node.put("nextId", f.getSerialNumber());
            node.put("quality", f.getQuality());
            node.put("btnsStatus", 1);
            node.put("craftDictionaryDetailCode", dispatchQueryDto.getCraftDictionaryDetailCode());
            node.putPOJO("craftDictionaryDetailCodeList", dispatchQueryDto.getCraftDictionaryDetailCodeList());

            numberMap.merge("quality", f.getQuality(), Integer::sum);
            computeDispatchNum(f, finalNextGroupMap, modelPartViewDtos, node, numberMap, dispatchQueryDto);
        });

        //合计合并


        mergeNode.put("modelCode", "合计");
        ObjectNode json = JsonUtils.createJson();
//        json.put("rowSpan",1);
        json.put("colSpan", 4);
        mergeNode.putPOJO("modelCode_cellConfig", json);

        ObjectNode json1 = JsonUtils.createJson();
        json1.put("colSpan", 0);

        mergeNode.put("articleNo", "articleNo");
        mergeNode.putPOJO("articleNo_cellConfig", json1);
        mergeNode.put("color", "color");
        mergeNode.putPOJO("color_cellConfig", json1);
        mergeNode.put("nextId", "nextId");
        mergeNode.putPOJO("nextId_cellConfig", json1);


        mergeNode.put("quality", numberMap.get("quality"));
        mergeNode.put("btnsStatus", 0);

        initDeliveryNumMargeNod(mergeNode, modelPartViewDtos, numberMap);


        //4、返回数据
        PageInfo<ObjectNode> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);
        pageInfo.setList(objectNodes);
        return pageInfo;


    }

    /**
     * 初始交付编号marge nod
     *
     * @param mergeNode         合并节点
     * @param modelPartViewDtos 模型零件视图dtos
     * @param numberMap         数字地图
     */
    private void initDeliveryNumMargeNod(ObjectNode mergeNode, List<ModelPartViewDto> modelPartViewDtos, HashMap<String, Integer> numberMap) {
        for (ModelPartViewDto modelPartViewDto : modelPartViewDtos) {
            //外发
            String deliveryNumberkey = modelPartViewDto.getId() + "deliveryNumber";
            Integer deliveryNumber = numberMap.get(deliveryNumberkey);
            if (deliveryNumber != null) {
                mergeNode.put(deliveryNumberkey, deliveryNumber);
            }
            //接收
            String receiveNumberkey = modelPartViewDto.getId() + "receiveNumber";
            Integer receiveNumber = numberMap.get(receiveNumberkey);
            if (receiveNumber != null) {
                mergeNode.put(receiveNumberkey, receiveNumber);
            }
        }
    }

    /**
     * 获取下一组地图
     *
     * @param cropDispatchQueryDto 作物调度查询dto
     * @param nextGroupMap         下一组地图
     * @return {@link Map }<{@link Integer }, {@link Map }<{@link String }, {@link List }<{@link Dispatch }>>>
     */
    private Map<Integer, Map<String, List<Dispatch>>> getNextGroupMap(CropDispatchQueryDto cropDispatchQueryDto, Map<Integer, Map<String, List<Dispatch>>> nextGroupMap) {
        List<Dispatch> dispatches = biz.queryList(cropDispatchQueryDto);
        if (CollUtil.isNotEmpty(dispatches)) {
            nextGroupMap = dispatches.stream().collect(Collectors.groupingBy(Dispatch::getNextId, Collectors.groupingBy(Dispatch::getModelPartId)));
        }
        return nextGroupMap;
    }

    /**
     * 初始化接收
     *
     * @param dispatchQueryDto 调度查询dto
     * @param cropSortQueryDto 作物排序查询dto
     * @return boolean
     */
    private boolean initReceive(CropDispatchQueryDto dispatchQueryDto, InstructFormCropSortQueryDto cropSortQueryDto) {
        if (dispatchQueryDto.getDeliveryStatusInt() != null || dispatchQueryDto.getReceiveStatusInt() != null) {
            CropDispatchQueryDto cropDispatchQueryDto = CropDispatchQueryDto.builder()
                    .craftDictionaryDetailCodeList(dispatchQueryDto.getCraftDictionaryDetailCodeList())
                    .modelId(dispatchQueryDto.getModelId())
                    .build();

            if (setDeliveryStatus(dispatchQueryDto, cropDispatchQueryDto)) {
                return true;
            }
            setReceiveStatus(dispatchQueryDto, cropDispatchQueryDto);

            List<Dispatch> dispatches = biz.queryList(cropDispatchQueryDto);

            if (CollUtil.isEmpty(dispatches)) {
                return true;
            }
            List<Integer> nextidList = dispatches.stream().map(Dispatch::getNextId).distinct().toList();

            //未外发只能是过滤掉已外发的顺序号，没有扫码的就是为外发的数据
            setSerialNumber(dispatchQueryDto, cropSortQueryDto, nextidList);

        }
        return false;
    }

    /**
     * 计算调度编号
     *
     * @param f                 f
     * @param finalNextGroupMap 最终下一组地图
     * @param modelPartViewDtos 模型零件视图dtos
     * @param node              node
     * @param numberMap         数字地图
     */
    private static void computeDispatchNum(InstructFormCropSortViewDto f, Map<Integer, Map<String, List<Dispatch>>> finalNextGroupMap, List<ModelPartViewDto> modelPartViewDtos, ObjectNode node, HashMap<String, Integer> numberMap, CropDispatchQueryDto dispatchQueryDto) {
        if (CollUtil.isNotEmpty(finalNextGroupMap)) {
            Map<String, List<Dispatch>> partGroupMap = finalNextGroupMap.get(f.getSerialNumber());
            if (partGroupMap != null) {
                for (ModelPartViewDto modelPartViewDto : modelPartViewDtos) {

                    //计算裁片外发回收数量
                    List<Dispatch> dispatchList = partGroupMap.get(modelPartViewDto.getId());
                    computeDispatchNumDetail(node, numberMap, modelPartViewDto, dispatchList, dispatchQueryDto);
                }
            }

        }
    }

    /**
     * 计算调度编号详细信息
     *
     * @param node             node
     * @param numberMap        数字地图
     * @param modelPartViewDto 模型零件视图dto
     * @param dispatchList     派遣清单
     */
    private static void computeDispatchNumDetail(ObjectNode node, HashMap<String, Integer> numberMap, ModelPartViewDto modelPartViewDto, List<Dispatch> dispatchList, CropDispatchQueryDto dispatchQueryDto) {
        if (CollUtil.isNotEmpty(dispatchList)) {

            //按照工艺分组
            Map<String, List<Dispatch>> craftDictionaryDetailCodeGroup = dispatchList.stream().collect(Collectors.groupingBy(Dispatch::getCraftDictionaryDetailCode));

            //按照工艺遍历
            craftDictionaryDetailCodeGroup.forEach((k, v) -> {

                int receiveNumber = v.stream().mapToInt(m -> m.getReceiveNumber() == null ? 0 : m.getReceiveNumber()).sum();
                int deliveryNumber = v.stream().mapToInt(m -> m.getDeliveryNumber() == null ? 0 : m.getDeliveryNumber()).sum();

                if (deliveryNumber != 0) {
                    //外发
                    node.put(modelPartViewDto.getId() + "deliveryNumber" + "_" + k, deliveryNumber);
                    numberMap.merge(modelPartViewDto.getId() + "deliveryNumber" + "_" + k, deliveryNumber, Integer::sum);
                }

                if (receiveNumber != 0) {
                    //接收
                    node.put(modelPartViewDto.getId() + "receiveNumber" + "_" + k, receiveNumber);
                    numberMap.merge(modelPartViewDto.getId() + "receiveNumber" + "_" + k, receiveNumber, Integer::sum);
                }
            });

        }
    }

    /**
     * 设置序列号
     *
     * @param dispatchQueryDto 调度查询dto
     * @param cropSortQueryDto 作物排序查询dto
     * @param nextidList       nextid列表
     */
    private static void setSerialNumber(CropDispatchQueryDto dispatchQueryDto, InstructFormCropSortQueryDto cropSortQueryDto, List<Integer> nextidList) {
        if (dispatchQueryDto.getDeliveryStatusInt() != null) {
            if (dispatchQueryDto.getDeliveryStatusInt() == 0) {
                cropSortQueryDto.setNotInSerialNumberList(nextidList);
            } else {
                cropSortQueryDto.setSerialNumberList(nextidList);
            }
        } else {
            cropSortQueryDto.setSerialNumberList(nextidList);
        }
    }

    /**
     * 设置接收状态
     *
     * @param dispatchQueryDto     调度查询dto
     * @param cropDispatchQueryDto 作物调度查询dto
     */
    private static void setReceiveStatus(CropDispatchQueryDto dispatchQueryDto, CropDispatchQueryDto cropDispatchQueryDto) {
        if (dispatchQueryDto.getReceiveStatusInt() != null) {
            if (dispatchQueryDto.getReceiveStatusInt() == 1) {
                cropDispatchQueryDto.setReceiveStatus(Boolean.TRUE);
            } else {
                cropDispatchQueryDto.setReceiveStatus(Boolean.FALSE);
            }
        }
    }

    /**
     * 设置交货状态
     *
     * @param dispatchQueryDto     调度查询dto
     * @param cropDispatchQueryDto 作物调度查询dto
     * @return boolean
     */
    private static boolean setDeliveryStatus(CropDispatchQueryDto dispatchQueryDto, CropDispatchQueryDto cropDispatchQueryDto) {
        if (dispatchQueryDto.getDeliveryStatusInt() != null) {
            if (dispatchQueryDto.getDeliveryStatusInt() == 1) {
                cropDispatchQueryDto.setDeliveryStatus(Boolean.TRUE);
            } else if (dispatchQueryDto.getReceiveStatusInt() != null) {
                //未外发，和回收状态同时搜索，只会为空，以为内未发发一定没有回收
                return true;
            }
        }
        return false;
    }

    /**
     * 获取车间代码列表
     *
     * @param dispatchQueryDto     调度查询dto
     * @param dataWorkshopCodeList 数据车间代码列表
     * @param courseQueryDto       课程查询dto
     */
    private static void getWorkShopCodeList(CropDispatchQueryDto dispatchQueryDto, List<String> dataWorkshopCodeList, ModelWorkshopCourseQueryDto courseQueryDto) {
        if (CollUtil.isNotEmpty(dispatchQueryDto.getCraftDictionaryDetailCodeList())) {
            dispatchQueryDto.getCraftDictionaryDetailCodeList().forEach(f -> {
                if (f.equals(CraftDictionaryDetailCodeStatus.YH.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.WFYXH.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.XH.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.WFXH.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.TH.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.TH.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.TH1.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.TH1.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.QJCK.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.QJCK.getCode());
                } else {
                    throw new ServiceException("只传入绣花、印花、烫画、激/切胶冲孔、贴合");
                }

            });
            //工段列表
            courseQueryDto.setDataWorkshopCodeList(dataWorkshopCodeList);
        } else {
            dataWorkshopCodeList.add(WorkshopCodeEnum.WFYXH.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.WFXH.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.TH.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.QJCK.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.TH1.getCode());
        }
    }

    /**
     * 查询裁片收发印绣花明细列表
     *
     * @param dispatchQueryDto
     * @return
     */
    @Override
    public List<ObjectNode> queryDispatchReportListDetail(CropDispatchQueryDto dispatchQueryDto) {
        if (StrUtil.isBlank(dispatchQueryDto.getModelId()) || dispatchQueryDto.getCraftDictionaryDetailCodeList() == null || dispatchQueryDto.getNextId() == null) {
            throw new ServiceException("顺序号,工艺信息,款信息必填");
        }

        dispatchQueryDto.setSortColumn("+partCode,+modelPartId");
        List<Dispatch> dispatches = biz.queryList(dispatchQueryDto);
        if (CollUtil.isEmpty(dispatches)) {
            return null;
        }

        List<ObjectNode> objectNodes = new ArrayList<>();
        dispatches.forEach(f -> {
            ObjectNode node = JsonUtils.createJson();
            objectNodes.add(node);

            node.put("craftDictionaryDetailName", f.getCraftDictionaryDetailName());
            node.put("customerName", f.getCustomerName());
            node.put("nextId", f.getNextId());
            node.put("color", f.getColor());
            node.put("measures", f.getMeasures());
            node.put("partCode", f.getPartCode());
            node.put("modelPartName", f.getModelPartName());
            node.put("deliveryNumber", f.getDeliveryNumber());
            node.put("deliveryTime", f.getDeliveryTime() != null ? f.getDeliveryTime().toLocalDate().toString() : "");
            node.put("receiveNumber", f.getReceiveNumber());
            node.put("receiveTime", f.getReceiveTime() != null ? f.getReceiveTime().toLocalDate().toString() : "");

        });

        return objectNodes;
    }

    @Override
    public DynamicTableTitleVo queryDispatchReportTableTitle(DispatchQueryVo queryDispatchVo) {
        String modelId = queryDispatchVo.getModelId();
        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(false)
                .isHidePagination(false)
                .isDynamicOperation(true)
                .wrapperClassName("zf-common-footerTotal-children")
                .rowKey(modelId)
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("款式编码").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("颜色").dataIndex("color").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("nextId").build());
        columnsList.add(ColumnsDTO.builder().title("件数").dataIndex("quality").build());


        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款号必填");
        }

        //裁片仅展示加工方案勾选过的裁片
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().modelId(modelId).status(Boolean.TRUE).build();

        List<String> dataWorkshopCodeList = new ArrayList<>(5);
        //设置工段列表
        handleDataWorkshopCodeList(queryDispatchVo, dataWorkshopCodeList);
        //工段列表
        courseQueryDto.setDataWorkshopCodeList(dataWorkshopCodeList);

//        courseQueryDto.setDataWorkshopCodeList(Arrays.asList(WorkshopCodeEnum.WFYXH.getCode(),WorkshopCodeEnum.WFXH.getCode(),WorkshopCodeEnum.TH.getCode()));
        List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtos = modelWorkshopCourseClient.queryList(courseQueryDto);
        if (CollUtil.isEmpty(modelWorkshopCourseViewDtos)) {
            throw new ServiceException("对应工段加工方案裁片未勾选");
        }

        Map<String, List<ModelWorkshopCourseViewDto>> modelWorkshopCourseViewDtoMap =
                modelWorkshopCourseViewDtos.stream().collect(Collectors.groupingBy(ModelWorkshopCourseViewDto::getModelPartId));

        List<String> modelPartIdList = modelWorkshopCourseViewDtos.stream().map(ModelWorkshopCourseViewDto::getModelPartId).distinct().toList();
        List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder().idList(modelPartIdList).build());


        for (ModelPartViewDto modelPartViewDto : modelPartViewDtos) {

            if (!modelWorkshopCourseViewDtoMap.containsKey(modelPartViewDto.getId())) {
                continue;
            }
            List<ModelWorkshopCourseViewDto> workshopCourseViewDtos = modelWorkshopCourseViewDtoMap.get(modelPartViewDto.getId());
            List<String> workShopCodeList = workshopCourseViewDtos.stream().filter(m -> StrUtil.isNotBlank(m.getDataWorkshopCode())).map(ModelWorkshopCourseViewDto::getDataWorkshopCode).distinct().toList();

            List<ChildrenDTO> juniorChildren = new ArrayList<>();
            //工段列表
            workShopCodeList.forEach(workshopCode -> {
                //工艺名称
                CraftDictionaryDetailCodeStatus dictionaryDetail = getCraftDictionaryDetailName(workshopCode);

                List<ChildrenDTO> childrenChildren = new ArrayList<>();

                childrenChildren.add(ChildrenDTO.builder()
                        .dataIndex(modelPartViewDto.getId() + "deliveryNumber" + "_" + dictionaryDetail.getValueName())
                        .title("发出")
                        .build());
                childrenChildren.add(ChildrenDTO.builder()
                        .dataIndex(modelPartViewDto.getId() + "receiveNumber" + "_" + dictionaryDetail.getValueName())
                        .title("回收")
                        .build());


                //按照查询工艺返回表头
                juniorChildren.add(ChildrenDTO.builder()
                        .dataIndex(modelPartViewDto.getId() + workshopCode)
                        .title(dictionaryDetail.getCode())
                        .children(childrenChildren)
                        .build());
            });

            //返回
            columnsList.add(ColumnsDTO.builder()
                    .title(modelPartViewDto.getPartName())
                    .dataIndex(modelPartViewDto.getId())
                    .children(juniorChildren)
                    .build());
        }
        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    /**
     * 处理工段列表
     *
     * @param queryDispatchVo
     * @param dataWorkshopCodeList
     */
    private static void handleDataWorkshopCodeList(DispatchQueryVo queryDispatchVo, List<String> dataWorkshopCodeList) {
        if (CollUtil.isNotEmpty(queryDispatchVo.getCraftDictionaryDetailCodeList())){

            queryDispatchVo.getCraftDictionaryDetailCodeList().forEach(f -> {
                if (f.equals(CraftDictionaryDetailCodeStatus.YH.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.WFYXH.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.XH.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.WFXH.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.TH.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.TH.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.TH1.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.TH1.getCode());
                } else if (f.equals(CraftDictionaryDetailCodeStatus.QJCK.getValueName())) {
                    dataWorkshopCodeList.add(WorkshopCodeEnum.QJCK.getCode());
                } else {
                    throw new ServiceException("只传入绣花、印花、烫画、激/切胶冲孔、贴合");
                }
            });

        } else {
            dataWorkshopCodeList.add(WorkshopCodeEnum.WFYXH.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.WFXH.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.TH.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.QJCK.getCode());
            dataWorkshopCodeList.add(WorkshopCodeEnum.TH1.getCode());
        }
    }

    /**
     * 工艺名称
     *
     * @param workshopCode
     * @return
     */
    private static CraftDictionaryDetailCodeStatus getCraftDictionaryDetailName(String workshopCode) {
        CraftDictionaryDetailCodeStatus dictionaryDetail = null;
        if (workshopCode.equals(WorkshopCodeEnum.WFYXH.getCode())) {
            dictionaryDetail = CraftDictionaryDetailCodeStatus.YH;
        } else if (workshopCode.equals(WorkshopCodeEnum.WFXH.getCode())) {
            dictionaryDetail = CraftDictionaryDetailCodeStatus.XH;

        } else if (workshopCode.equals(WorkshopCodeEnum.TH.getCode())) {
            dictionaryDetail = CraftDictionaryDetailCodeStatus.TH;
        } else if (workshopCode.equals(WorkshopCodeEnum.TH1.getCode())) {
            dictionaryDetail = CraftDictionaryDetailCodeStatus.TH1;
        } else if (workshopCode.equals(WorkshopCodeEnum.QJCK.getCode())) {
            dictionaryDetail = CraftDictionaryDetailCodeStatus.QJCK;
        }
        return dictionaryDetail;
    }


    @Override
    public List<CropDispatchViewDto> queryList(CropDispatchQueryDto queryDispatchDto) {
        if (StrUtil.isNotBlank(queryDispatchDto.getInstructFormPrintId())) {
            InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(queryDispatchDto.getInstructFormPrintId());
            if (ObjectUtil.isEmpty(instructFormPrint)) {
                throw new ServiceException("当前菲票不存在,或已被删除");
            }
            if (instructFormPrint.getPrintType().equals(CropPrintType.MAX.getValue())) {
                throw new ServiceException("大包码不支持扫");
            }

            //·扫码小包码后系统自动带出该小包码对应同任务ID、同床次、同顺序号、同部位名称的的其他包次信息。
            //裁片收发，扫码小包，带出对应批次下面的匹配数据
            InstructFormPrintQueryDto instructFormPrintQueryDto = InstructFormPrintQueryDto.builder().build();
            instructFormPrintQueryDto.setInstructFormId(instructFormPrint.getInstructFormId());
            instructFormPrintQueryDto.setBedNumber(instructFormPrint.getBedNumber());
            instructFormPrintQueryDto.setNextId(instructFormPrint.getNextId());
            instructFormPrintQueryDto.setModelPartId(instructFormPrint.getModelPartId());
            instructFormPrintQueryDto.setPrintType(instructFormPrint.getPrintType());

            List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(instructFormPrintQueryDto);
            List<String> instructFormPrintIdList = formPrints.stream().map(InstructFormPrint::getId).toList();
            queryDispatchDto.setInstructFormPrintIdList(instructFormPrintIdList);
            queryDispatchDto.setInstructFormPrintId(null);
        }

        List<Dispatch> dispatches = biz.queryList(queryDispatchDto);
        if (CollUtil.isEmpty(dispatches)) {
            throw new ServiceException("当前菲票下没有可回收包次,或已全部回收了");
//            return null;
        }

        //菲票
        List<String> instructFormPrintIdList = dispatches.stream().map(Dispatch::getInstructFormPrintId).toList();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(instructFormPrintIdList).build());
        Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));

        //裁剪任务
        List<String> instructFormIdList = instructFormPrints.stream().map(InstructFormPrint::getInstructFormId).distinct().toList();
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        Map<String, CropInstructForm> instructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));

        List<CropDispatchViewDto> cropDispatchViewDtos = DispatchMapper.INSTANCE.entityList2ViewDtoList(dispatches);
        cropDispatchViewDtos.forEach(f -> {
            //反查任务id,颜色
            InstructFormPrint instructFormPrint = instructFormPrintMap.get(f.getInstructFormPrintId());
            if (instructFormMap.containsKey(instructFormPrint.getInstructFormId())) {
                CropInstructForm instructForm = instructFormMap.get(instructFormPrint.getInstructFormId());
                f.setFlowingId(instructForm.getFlowingId());
                f.setItemColour(instructForm.getItemColour());
            }
        });

        return cropDispatchViewDtos;
    }

    @Override
    public PageInfo<CropDispatchViewDto> queryDispatchPage(CropDispatchQueryDto queryDispatchDto) {

        // 时间范围查询条件封装
        queryTimeEncapsulation(queryDispatchDto);

        initQueryWrapper(queryDispatchDto);

        PageInfo<CropDispatchViewDto> cropDispatchViewDtoPageInfo = biz.queryDispatchPage(queryDispatchDto);
        initResult(cropDispatchViewDtoPageInfo);

        return cropDispatchViewDtoPageInfo;
    }

    /**
     * 初始化响应结果
     *
     * @param cropDispatchViewDtoPageInfo
     */
    private void initResult(PageInfo<CropDispatchViewDto> cropDispatchViewDtoPageInfo) {
        if (cropDispatchViewDtoPageInfo != null) {
            Map<String, AccountUserViewDto> userViewDtoMap = new HashMap<>();
            List<String> userList = cropDispatchViewDtoPageInfo.getList().stream()
                    .flatMap(item -> Stream.of(item.getDeliveryer(), item.getReceiver()))
                    .filter(Objects::nonNull)
                    .distinct()
                    .toList();
            if (CollUtil.isNotEmpty(userList)) {
                List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userList).build());
                if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                    userViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
                }
            }

            for (CropDispatchViewDto cropDispatchViewDto : cropDispatchViewDtoPageInfo.getList()) {
                if (userViewDtoMap.containsKey(cropDispatchViewDto.getReceiver())) {
                    cropDispatchViewDto.setReceiver(userViewDtoMap.get(cropDispatchViewDto.getReceiver()).getName());
                }
                if (userViewDtoMap.containsKey(cropDispatchViewDto.getDeliveryer())) {
                    cropDispatchViewDto.setDeliveryer(userViewDtoMap.get(cropDispatchViewDto.getDeliveryer()).getName());
                }
            }
        }
    }

    private static void queryTimeEncapsulation(CropDispatchQueryDto queryDispatchDto) {

        //查询条件校验
        if (StringUtils.isBlank(queryDispatchDto.getArticleNo())
                && CollUtil.isEmpty(queryDispatchDto.getReceiveTimeList())
                && CollUtil.isEmpty(queryDispatchDto.getDeliveryTimeList())
                && queryDispatchDto.getReceiveStatus() == null
                && StrUtil.isBlank(queryDispatchDto.getCraftDictionaryDetailCode())
                && queryDispatchDto.getStartDeliveryTime() == null
                && queryDispatchDto.getEndDeliveryTime() == null) {
            throw new ServiceException("货号、发出时间、回收时间:请至少输入一个查询条件！");
        }


        if (queryDispatchDto.getReceiveTimeList() != null && queryDispatchDto.getReceiveTimeList().size() == 2) {
            List<String> receiveTimeList = queryDispatchDto.getReceiveTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(receiveTimeList.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(receiveTimeList.get(1)).atStartOfDay();
            queryDispatchDto.setStartReceiveTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDispatchDto.setEndReceiveTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        if (queryDispatchDto.getDeliveryTimeList() != null && queryDispatchDto.getDeliveryTimeList().size() == 2) {
            List<String> receiveTimeList = queryDispatchDto.getDeliveryTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(receiveTimeList.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(receiveTimeList.get(1)).atStartOfDay();
            queryDispatchDto.setStartDeliveryTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDispatchDto.setEndDeliveryTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
    }


    private List<DispatchMsgGetVo> checkData(List<CropDispatchAddDto> addDtos) {
        List<DispatchMsgGetVo> dispatchMsgGetVos = new ArrayList<>();

        List<String> instructFormPrintIdList = addDtos.stream().map(CropDispatchAddDto::getInstructFormPrintId).toList();

        Map<String, List<Dispatch>> instructFormPrintIdGroup = new HashMap<>();
        CropDispatchQueryDto queryDispatchDto = CropDispatchQueryDto.builder().instructFormPrintIdList(instructFormPrintIdList).build();
        List<Dispatch> dispatchs = biz.queryList(queryDispatchDto);
        if (CollUtil.isNotEmpty(dispatchs)) {
            instructFormPrintIdGroup = dispatchs.stream().collect(Collectors.groupingBy(Dispatch::getInstructFormPrintId));
        }


        // 判断裁片外发是否存在业务异常数据
        for (CropDispatchAddDto dispatchAddDto : addDtos) {
            // 根据包次部位主键|裁剪指令单包次打印记录ID
//            CropDispatchQueryDto queryDispatchDto = CropDispatchQueryDto.builder()
//                    .eqInstructFormPrintId(dispatchAddDto.getInstructFormPrintId())
//                    .craftDictionaryDetailCode(dispatchAddDto.getCraftDictionaryDetailCode())
//                    .eqInstructFormPrintMaxId(dispatchAddDto.getInstructFormPrintMaxId())
//                    .build();

//            List<Dispatch> dispatchList = biz.queryList(queryDispatchDto);
            if (CollUtil.isEmpty(instructFormPrintIdGroup)) {
                continue;
            }
            List<Dispatch> dispatchList = instructFormPrintIdGroup.get(dispatchAddDto.getInstructFormPrintId());


            if (CollUtil.isEmpty(dispatchList)) {
                continue;
            }

            for (Dispatch model : dispatchList) {
                String errMsg = null;
                if (StrUtil.equals(dispatchAddDto.getCraftDictionaryDetailCode(), model.getCraftDictionaryDetailCode())) {
                    errMsg = "相同工艺下,不可重复外发!";
                }
                // else if (model.getDeliveryStatus() && !model.getReceiveStatus()) {
                //                    errMsg = "裁片已外发,未回收";
                //                }
                if (StrUtil.isBlank(errMsg)) {
                    continue;
                }
                // 封装对应的业务异常消息
                DispatchMsgGetVo dispatchMsgGetVo = DispatchMsgGetVo.builder()
                        .instructFormPrintId(dispatchAddDto.getInstructFormPrintId())
                        .content(errMsg)
                        .build();
                dispatchMsgGetVos.add(dispatchMsgGetVo);
            }
        }
        return dispatchMsgGetVos;
    }

    /**
     * 更新裁片收发工段
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean updateWorkshop(CropDispatchModifyDto modifyDto) {
        // 查询主数据
        if (StrUtil.isBlank(modifyDto.getDispatchId())) {
            throw new ServiceException("主键不能为空");
        }
        if (StrUtil.isBlank(modifyDto.getCraftDictionaryDetailCode()) || StrUtil.isBlank(modifyDto.getCustomerId())) {
            return Boolean.TRUE;
        }
        List<String> idList = Arrays.stream(modifyDto.getDispatchId().split(",")).toList();
        List<Dispatch> dispatches = biz.queryList(CropDispatchQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(dispatches)) {
            throw new ServiceException("裁片不存在");
        }

        // 查询基础数据工段数据字典
        DataDictionaryDetailViewDto detailViewDto = dataDictionaryDetailClient
                .queryByModel(DataDictionaryDetailQueryDto
                        .builder().dictionaryCode(SelectDataSource.PRINTING_PROCESS.getCode())
                        .dictCode(modifyDto.getCraftDictionaryDetailCode())
                        .build());
        if (Optional.ofNullable(detailViewDto).isEmpty()) {
            throw new ServiceException("工艺不存在");
        }

        // 查询客商档案
        DataCustomerViewDto customerViewDto = dataCustomerClient.queryById(modifyDto.getCustomerId());
        if (Optional.ofNullable(customerViewDto).isEmpty()) {
            throw new ServiceException("加工单位不存在");
        }
        // 更新
        List<Dispatch> dispatchList = new ArrayList<>();
        dispatches.forEach(f -> {
            Dispatch dispatch = Dispatch
                    .builder()
                    .id(f.getId())
                    .craftDictionaryDetailCode(detailViewDto.getDictCode())
                    .craftDictionaryDetailName(detailViewDto.getDictName())
                    .customerId(customerViewDto.getId())
                    .customerName(customerViewDto.getName())
                    .build();
            dispatchList.add(dispatch);
        });

        return biz.updateBatchById(dispatchList);
    }

}
