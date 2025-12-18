package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataWorkshopAccountClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.product.WorkSchemeStatusEnum;
import com.cnatii.mom.common.enums.product.WorkshopAllocationStatusEnum;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopAllocationModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelWorkshopAllocationMapper;
import com.cnatii.mom.product.service.MessagePushServce;
import com.cnatii.mom.product.service.ModelWorkshopAllocationService;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式-加工方案-工段分配表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@Service
@Slf4j
public class ModelWorkshopAllocationServiceImpl implements ModelWorkshopAllocationService {
    private final ModelWorkshopAllocationBiz biz;
    private final ModelWorkSchemeBiz modelWorkSchemeBiz;

    private final ModelWorkSchemeServiceImpl modelWorkSchemeServiceImpl;
    private final ModelWorkshopCourseBiz modelWorkshopCourseBiz;
    private final ModelWorkshopTimeBiz modelWorkshopTimeBiz;

    private final ModelPartBiz modelPartBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private DataWorkshopAccountClient dataWorkshopAccountClient;
    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private MessagePushServce messagePushServce;

    @Resource
    private ModelBiz modelBiz;

    public ModelWorkshopAllocationServiceImpl(ModelWorkshopAllocationBiz biz, ModelWorkSchemeBiz modelWorkSchemeBiz, ModelWorkSchemeServiceImpl modelWorkSchemeServiceImpl, ModelWorkshopCourseBiz modelWorkshopCourseBiz, ModelWorkshopTimeBiz modelWorkshopTimeBiz, ModelPartBiz modelPartBiz) {
        this.biz = biz;
        this.modelWorkSchemeBiz = modelWorkSchemeBiz;
        this.modelWorkSchemeServiceImpl = modelWorkSchemeServiceImpl;
        this.modelWorkshopCourseBiz = modelWorkshopCourseBiz;
        this.modelWorkshopTimeBiz = modelWorkshopTimeBiz;
        this.modelPartBiz = modelPartBiz;
    }


    /**
     * 0.3.4-查询加工方案-用户
     *
     * @return
     */
    @Override
    public Object getAllocationUser() {


        String tenantId = LoginHelper.getTenantId();
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().eqTenantId(tenantId).build());

        ObjectNode tableConfig = JsonUtils.createJson();

        //拼接表头
        ArrayNode columns = JsonUtils.createArrayJson();
        columns.add(this.mixColumnObj("任务名称", "dataWorkshopName"));
        columns.add(this.mixColumnObjHasInput("任务人", "accountUserId", "select", userViewDtos));

        tableConfig.putPOJO("columns", columns);
        tableConfig.put("isHidePagination", true);
        tableConfig.put("isHideOperation", true);
        tableConfig.put("isShowIndex", true);
        tableConfig.put("rowKey", "id");

        ObjectNode rootObj = JsonUtils.createJson();
        rootObj.putPOJO("tableConfig", tableConfig);

        return rootObj;
    }

    /**
     * 据modelId-查询-加工方案-流向任务分配模板
     *
     * @return 返回列表
     * <p>
     * [
     * {
     * "dataWorkshopId":"",
     * "dataWorkshopCode":"",
     * "dataWorkshopName":"",
     * "accountUserId":"",
     * "allocationType":"",
     * }
     * ]
     */
    @Override
    public Object allocationTemplate() {

        DataWorkshopQueryDto workshopQueryDto = DataWorkshopQueryDto.builder().currencyStatus(Boolean.TRUE).build();
        workshopQueryDto.setSortColumn("+sort");
        List<DataWorkshopViewDto> workshopViewList = dataWorkshopClient.queryList(workshopQueryDto);
        if (CollUtil.isEmpty(workshopViewList)) {
            throw new ServiceException("没有维护对应工段");
        }

        Map<String, List<WorkshopAccountViewDto>> workshopAccountGroupMap = new HashMap<>();
        List<WorkshopAccountViewDto> workshopAccountViewDtos = dataWorkshopAccountClient.queryList(WorkshopAccountQueryDto.builder().build());
        if (CollUtil.isNotEmpty(workshopAccountViewDtos)) {
            workshopAccountGroupMap = workshopAccountViewDtos.stream().collect(Collectors.groupingBy(WorkshopAccountViewDto::getDataWorkshopId));
        }


        ArrayNode dataWorkshopName = JsonUtils.createArrayJson();
        //包装备注去掉
//        ObjectNode packageMemoNode = JsonUtils.createJson();
//        packageMemoNode.put("dataWorkshopId", "");
//        packageMemoNode.put("dataWorkshopCode", "");
//        packageMemoNode.put("dataWorkshopName", "包装备注");
//        //多加一个空字段，后面前端好返回过来
//        packageMemoNode.put("accountUserId", "");
//        //任务分配类型  1-工段, 2-包装备注 --> type=2,工段相关的数据为空
//        packageMemoNode.put("allocationType", 2);
//        dataWorkshopName.add(packageMemoNode);


        for (DataWorkshopViewDto dataWorkshopViewDto : workshopViewList) {
            ObjectNode workshopNode = JsonUtils.createJson();
            workshopNode.put("dataWorkshopId", dataWorkshopViewDto.getId());
            workshopNode.put("dataWorkshopCode", dataWorkshopViewDto.getCode());
            workshopNode.put("dataWorkshopName", dataWorkshopViewDto.getName());
            workshopNode.put("accountUserId", "");
            //任务分配类型  1-工段, 2-包装备注 --> type=2,工段相关的数据为空
            workshopNode.put("allocationType", 1);
//            //计划完成时间
//            workshopNode.put("planCompleteTime", "");

            ArrayList<ObjectNode> nodeArrayList = new ArrayList<>();
            if (CollUtil.isNotEmpty(workshopAccountGroupMap)) {
                List<WorkshopAccountViewDto> accountViewList = workshopAccountGroupMap.get(dataWorkshopViewDto.getId());
                if (CollUtil.isNotEmpty(accountViewList)) {
                    for (WorkshopAccountViewDto accountViewDto : accountViewList) {
                        ObjectNode objectNode = JsonUtils.createJson();
                        objectNode.put("name", accountViewDto.getAccountUserName());
                        objectNode.put("code", accountViewDto.getAccountUserId());
                        nodeArrayList.add(objectNode);
                    }
                }
            }


            if (CollUtil.isNotEmpty(nodeArrayList) && nodeArrayList.size() > 0) {
                ObjectNode accountUserId_cellConfig = JsonUtils.createJson();
                accountUserId_cellConfig.putPOJO("options", nodeArrayList);
                workshopNode.putPOJO("accountUserId_cellConfig", accountUserId_cellConfig);
            }


            dataWorkshopName.add(workshopNode);
        }

//        rootObj.putPOJO("dataWorkshopName",dataWorkshopName);

        return dataWorkshopName;
//        log.info(JSONUtil.toJsonStr(rootObj));
//        return rootObj;
    }


    /**
     * 保存审核信息
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean saveAudited(ModelWorkshopAllocationModifyDto modifyDto) {
        //校验
        ModelWorkshopAllocation modelWorkshopAllocation = checkParam(modifyDto);

        if (modifyDto.getAuditedStatus().equals(BooleanEnum.YES.getCode().intValue())) {
            modifyDto.setStatus(WorkshopAllocationStatusEnum.AUDITED.getCode());
        } else {
            modifyDto.setStatus(WorkshopAllocationStatusEnum.REVIEW_FAILED.getCode());
        }
        modifyDto.setConfirmTime(LocalDateTime.now());
        modifyDto.setConfirmUser(LoginHelper.getNickname());
        modifyDto.setConfirmUserName(LoginHelper.getNickname());
        //这里设置一遍，防止被系统自带的架构设置了最新的数据
        modifyDto.setUpdater(modelWorkshopAllocation.getUpdater());
        modifyDto.setUpdateName(modelWorkshopAllocation.getUpdateName());
        modifyDto.setUpdateTime(modelWorkshopAllocation.getUpdateTime());
        biz.update(modifyDto);


        //全部审核完---> 就算是拒绝也是审核了的
        String workSchemeId = modelWorkshopAllocation.getWorkSchemeId();
        List<ModelWorkshopAllocation> workshopAllocations = biz.queryList(ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(workSchemeId).build());

        AtomicBoolean allStatsWaitAudit = new AtomicBoolean(false);
        workshopAllocations.forEach(f -> {
            if (!f.getId().equals(modifyDto.getId())) {
                if (f.getStatus().equals(WorkshopAllocationStatusEnum.AUDITED.getCode())
                        || f.getStatus().equals(WorkshopAllocationStatusEnum.REVIEW_FAILED.getCode())
                        || f.getStatus().equals(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode())) {
                    allStatsWaitAudit.set(true);
                } else {
                    allStatsWaitAudit.set(false);
                }
            }
        });

        //所有任务都审核完之后，更新加工方案主表的状态
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(modelWorkshopAllocation.getWorkSchemeId());
        reverseCheckUpdateStatus(modelWorkScheme);
//        if (allStatsWaitAudit.get()) {
//            ModelWorkSchemeModifyDto schemeModifyDto = ModelWorkSchemeModifyDto.builder().build();
//            schemeModifyDto.setId(workSchemeId);
//            schemeModifyDto.setStatus(WorkSchemeStatusEnum.AUDITED.getCode());
//            modelWorkSchemeBiz.update(schemeModifyDto);
//
//            // 已完善待审核 推送消息
//            String dataWorkshopNameStr = JSON.toJSONString(workshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopName).toList());
//            messagePushServce.pushMessage(schemeModifyDto.getModelCode() + "款,工段" + dataWorkshopNameStr + "已全部维护完毕，请进入系统进行审核确认", null, "裁片流向完善审核", List.of(schemeModifyDto.getCreator()), List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
//        }

        //如果是 外发印花\外发绣花  则对这个裁片进行一个拆分(只有勾选对应的状态，这个裁片才会进行拆分)
        //审核通过,对裁片进行拆分
        if (modifyDto.getAuditedStatus().equals(BooleanEnum.YES.getCode().intValue())
                && (modelWorkshopAllocation.getDataWorkshopCode().equals(WorkshopCodeEnum.WFYXH.getCode())
                || modelWorkshopAllocation.getDataWorkshopCode().equals(WorkshopCodeEnum.WFXH.getCode()))) {

            //根据 加工方案工段分配+款式id
            ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().build();
            courseQueryDto.setDataWorkshopId(modelWorkshopAllocation.getDataWorkshopId());
            courseQueryDto.setWorkSchemeId(modelWorkshopAllocation.getWorkSchemeId());
            courseQueryDto.setModelId(modelWorkshopAllocation.getModelId());

            List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
            if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
                handleData(modelWorkshopCourses);
            }

        }


        return Boolean.TRUE;
    }

    private void handleData(List<ModelWorkshopCourse> modelWorkshopCourses) {
        //过滤需要外发印绣花的裁片
        List<ModelWorkshopCourse> workshopCourseList = modelWorkshopCourses.stream().filter(ModelWorkshopCourse::getStatus).toList();
        if (CollUtil.isNotEmpty(workshopCourseList)) {
            //处理外发印绣花的数据
            List<ModelPart> modelParts = new ArrayList<>();
            for (ModelWorkshopCourse modelWorkshopCourse : workshopCourseList) {

                if (StrUtil.isBlank(modelWorkshopCourse.getPartName())) {
                    continue;
                }

                //拆分裁片看是否需要拆多少数量
                String partName = modelWorkshopCourse.getPartName();

                //  包绳布*3   或   大身捆*1 2.5X900CM 切
                String[] splitArray = partName.split("\\*");

                int splitQuantity;
                try {
                    splitQuantity = Integer.parseInt(splitArray[splitArray.length - 1]);
                } catch (Exception e) {
                    splitQuantity = 0;
                }

                //裁片拆分异常,不需要解析
                if (splitQuantity <= 1) {
                    continue;
                }

                //更新裁片数据
                ModelPart modelPart = ModelPart.builder().build();
                modelPart.setId(modelWorkshopCourse.getModelPartId());
                modelPart.setSplitPrintStatus(Boolean.TRUE);
                modelPart.setSplitQuantity(splitQuantity);
                modelParts.add(modelPart);
            }
            //更新裁片状态 和外发数量
            if (CollUtil.isNotEmpty(modelParts)) {
                modelPartBiz.updateBatchById(modelParts);
            }
        }
    }


    private void reverseCheckUpdateStatus(ModelWorkScheme modelWorkScheme) {
        //完善中： 各工段只要有一个状态为待完善
        //已完善待审核： 各工段不存在待完善状态，且其中一个为待审核
        //已审核： 各工段不存在待完善和待审核
        List<ModelWorkshopAllocation> modelWorkshopAllocationList =
                biz.queryList(ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(modelWorkScheme.getId()).build());
        if (CollUtil.isNotEmpty(modelWorkshopAllocationList)) {
            // 过滤出状态为待完善的
            int tobBeImproveSize = modelWorkshopAllocationList.stream().filter(f -> f.getStatus().equals(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode()) &&
                    !f.getStatus().equals(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode())).toList().size();
            // 过滤出状态为待审核的
            int waitAuditSize = modelWorkshopAllocationList.stream().filter(f -> f.getStatus().equals(WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode()) &&
                    !f.getStatus().equals(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode())).toList().size();
            //更新数据 ---> 更新加工方案主表的状态
            if (tobBeImproveSize == 0 && waitAuditSize > 0) {
                modelWorkScheme.setStatus(WorkSchemeStatusEnum.COMPLETED_FOR_REVIEW.getCode());

                // 已完善待审核 推送消息
                String dataWorkshopNameStr = JSON.toJSONString(modelWorkshopAllocationList.stream().map(ModelWorkshopAllocation::getDataWorkshopName).toList());
                messagePushServce.pushMessage(modelWorkScheme.getModelCode() + "款,工段" + dataWorkshopNameStr + "已全部维护完毕，请进入系统进行审核确认", null, "裁片流向完善审核", List.of(modelWorkScheme.getCreator()), List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
            } else if (tobBeImproveSize == 0 && waitAuditSize == 0) {
                modelWorkScheme.setStatus(WorkSchemeStatusEnum.AUDITED.getCode());
            }
            modelWorkSchemeBiz.updateById(modelWorkScheme);
        }
    }

    private ModelWorkshopAllocation checkParam(ModelWorkshopAllocationModifyDto modifyDto) {
        if (modifyDto.getAuditedStatus() == null) {
            throw new ServiceException("审核状态不能为空");
        }
        if (modifyDto.getAuditedStatus().equals(BooleanEnum.NO.getCode().intValue()) && StrUtil.isBlank(modifyDto.getRejectReason())) {
            throw new ServiceException("审核不通过请输入原因");
        }

        ModelWorkshopAllocation modelWorkshopAllocation = biz.queryById(modifyDto.getId());
        if (ObjectUtil.isEmpty(modelWorkshopAllocation)) {
            throw new ServiceException("传的数据不对,查不到这个任务数据");
        }
        if (modelWorkshopAllocation.getStatus().equals(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode())) {
            throw new ServiceException("待完善不能审核");
        }
        return modelWorkshopAllocation;
    }


    /**
     * 撤销审核
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean saveRevoke(ModelWorkshopAllocationModifyDto modifyDto) {
        ModelWorkshopAllocation modelWorkshopAllocation = biz.queryById(modifyDto.getId());
        modelWorkshopAllocation.setStatus(WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode());

        //如果加工方案是已审核，撤回已完善待审核
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(modelWorkshopAllocation.getWorkSchemeId());
        if (modelWorkScheme.getStatus().equals(WorkSchemeStatusEnum.AUDITED.getCode())) {
            modelWorkScheme.setStatus(WorkSchemeStatusEnum.COMPLETED_FOR_REVIEW.getCode());
        }
        return biz.updateById(modelWorkshopAllocation);
    }


    /**
     * 0.3.4 ---> 0.3.4-->查看加工方案-->任务id查询裁片动向信息
     *
     * @param id 任务分配id
     * @return
     */
    @Override
    public Object queryWorkSchemeAllocationByAllocationId(String id) {

        List<ModelWorkshopAllocation> modelWorkshopAllocations = biz.queryList(ModelWorkshopAllocationQueryDto.builder().id(id).build());
        if (CollUtil.isEmpty(modelWorkshopAllocations)) {
            return null;
        }

        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(modelWorkshopAllocations.get(0).getWorkSchemeId());

        //处理加工方案模板
        return modelWorkSchemeServiceImpl.handleWorkSchemeTemplate(modelWorkScheme, modelWorkshopAllocations);
    }

    /**
     * 0.3.4-根据加工方案主表id查询分配任务列表
     *
     * @param workSchemeId
     * @return
     */
    @Override
    public List<ModelWorkshopAllocationViewDto> allocationListByWorkSchemeId(String workSchemeId) {
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(workSchemeId);
        if (ObjectUtil.isEmpty(modelWorkScheme)) {
            throw new ServiceException("加工方案没有主表数据");
        }

        ModelWorkshopAllocationQueryDto allocationQueryDto = ModelWorkshopAllocationQueryDto.builder().build();
        allocationQueryDto.setEqWorkSchemeId(modelWorkScheme.getId());
        allocationQueryDto.setEqModelId(modelWorkScheme.getModelId());
        allocationQueryDto.setSortColumn("+sort");

        List<ModelWorkshopAllocation> modelWorkshopAllocations = biz.queryList(allocationQueryDto);
        if (CollUtil.isEmpty(modelWorkshopAllocations)) {
            return null;
        }

        List<ModelWorkshopAllocationViewDto> allocationViewDtos = ModelWorkshopAllocationMapper.INSTANCE.entityList2ViewDtoList(modelWorkshopAllocations);

        allocationViewDtos.forEach(f -> {
            f.setStatusName(WorkshopAllocationStatusEnum.getNameByCode(f.getStatus()));
            if (WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode().equals(f.getStatus())) {
                //显示是0
                f.setBtnsStatus(0);
            } else if (WorkshopAllocationStatusEnum.AUDITED.getCode().equals(f.getStatus())) {
                f.setBtnsStatus(2);
            } else if (WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode().equals(f.getStatus())) {
                // 显示 更改状态
                f.setBtnsStatus(3);
            } else {
                //不显示是1
                f.setBtnsStatus(1);
            }


        });

        return allocationViewDtos;
    }

    /**
     * 0.3.4--->更改责任人
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateAllocation(ModelWorkshopAllocationModifyDto modifyDto) {
        ModelWorkshopAllocation modelWorkshopAllocation = biz.queryById(modifyDto.getId());

        //只有待完善才能更改责任人
        if (!modelWorkshopAllocation.getStatus().equals(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode())) {
            throw new ServiceException("只有待完善才能更改责任人");
        }

        List<AccountUserViewDto> allInfo = accountUserClient.getAllInfo(Collections.singletonList(modifyDto.getAccountUserId()));
        if (CollUtil.isNotEmpty(allInfo)) {
            modifyDto.setAccountUserName(allInfo.get(0).getName());
        }

        //更新一下裁片流向的用户信息
        Boolean updateAllocationFlg = biz.update(modifyDto);
        // 包装备注没有裁片流向 不执行下面的操作
        if (modelWorkshopAllocation.getType() == 2) {
            return updateAllocationFlg;
        }
        // 修改裁片流向
        if (updateAllocationFlg) {
            ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().build();
            courseQueryDto.setEqModelId(modelWorkshopAllocation.getModelId());
            courseQueryDto.setEqWorkSchemeId(modelWorkshopAllocation.getWorkSchemeId());
            courseQueryDto.setDataWorkshopId(modelWorkshopAllocation.getDataWorkshopId());

            List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
            if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
                modelWorkshopCourses.forEach(f -> {
                    f.setAccountUserId(modifyDto.getAccountUserId());
                });
            }
            modelWorkshopCourseBiz.updateBatchById(modelWorkshopCourses);

        }

        Model model = modelBiz.getById(modelWorkshopAllocation.getModelId());
        //任务分配推送
        messagePushServce.pushMessage(model.getModelCode() + "款加工方案已分配，请及时维护,工段[" + modelWorkshopAllocation.getDataWorkshopName() + "]", null, "加工方案任务分配流向任务人更改", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));


        return updateAllocationFlg;
    }

    /**
     * 加工方案维护-删除不审核工段
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean notUpholdCourse(ModelWorkshopAllocationModifyDto modifyDto) {

        String allocationId = modifyDto.getId();

        //查询分配
        ModelWorkshopAllocation modelWorkshopAllocation = biz.queryById(allocationId);
        if (Objects.isNull(modelWorkshopAllocation)) {
            throw new ServiceException("分配不存在");
        }
        // 不删除 只改状态 用户误操作可以手动恢复
        biz.updateById(modelWorkshopAllocation.setStatus(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode()));

//        //删除分配
//        Boolean deleteAllocation = biz.delete(allocationId);
//
//        //查询流向
//        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().modelId(modelWorkshopAllocation.getModelId()).workSchemeId(modelWorkshopAllocation.getWorkSchemeId()).dataWorkshopId(modelWorkshopAllocation.getDataWorkshopId()).build());
//        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
//            //删除流向
//            modelWorkshopCourseBiz.removeBatchByIds(modelWorkshopCourses.stream().map(ModelWorkshopCourse::getId).collect(Collectors.toList()));
//        }
//
//        //查询时间
//        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.builder().modelId(modelWorkshopAllocation.getModelId()).workSchemeId(modelWorkshopAllocation.getWorkSchemeId()).dataWorkshopId(modelWorkshopAllocation.getDataWorkshopId()).build());
//        if (CollUtil.isNotEmpty(modelWorkshopTimes)){
//            //删除时间
//            modelWorkshopTimeBiz.removeBatchByIds(modelWorkshopTimes.stream().map(ModelWorkshopTime::getId).collect(Collectors.toList()));
//        }
        return Boolean.TRUE;
    }

    /**
     * 根据分配id查询已勾选的裁片数据
     *
     * @param id
     * @return
     */
    @Override
    public List<ObjectNode> queryAllocationCourse(String id) {

        ModelWorkshopAllocation modelWorkshopAllocation = biz.queryById(id);
        if (Objects.isNull(modelWorkshopAllocation)) {
            throw new ServiceException("查询不到分配流向");
        }
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().build();
        courseQueryDto.setEqModelId(modelWorkshopAllocation.getModelId());
        courseQueryDto.setEqWorkSchemeId(modelWorkshopAllocation.getWorkSchemeId());
        courseQueryDto.setDataWorkshopId(modelWorkshopAllocation.getDataWorkshopId());
        courseQueryDto.setStatus(Boolean.TRUE);

        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
        if (CollUtil.isEmpty(modelWorkshopCourses)) {
            throw new ServiceException("查询不到已维护的流向裁片数据");
        }

        List<ObjectNode> returnNodeList = modelWorkshopCourses.stream().map(f -> {
            ObjectNode objectNode = JsonUtils.createJson();
            objectNode.put("modelPartId", f.getModelPartId());
            objectNode.put("partName", f.getPartName());
            return objectNode;
        }).collect(Collectors.toList());


        return returnNodeList;
    }

    /**
     * 保存裁片数据
     *
     * @param param
     * @return
     */
    @Override
    public String saveAllocationCourse(String param) {

        JSONObject objJson = JSONUtil.parseObj(param);
        String allocationId = objJson.getStr("id");
        if (StrUtil.isBlank(allocationId)) {
            throw new ServiceException("裁片流向id为传");
        }
        JSONArray courseList = objJson.getJSONArray("courseList");
        if (CollUtil.isEmpty(courseList) || courseList.size() == 0) {
            throw new ServiceException("裁片数据为空");
        }

        List<String> modelPartIdList = new ArrayList<>();
        //将表头需要保存的标准工段拆分出来 --> 方便给加工方案时间、加工方案流向转换
        for (Object courseObj : courseList) {
            JSONObject courseJSON = JSONUtil.parseObj(courseObj);

            String partName = courseJSON.getStr("partName");
            String modelPartId = courseJSON.getStr("modelPartId");
            modelPartIdList.add(modelPartId);
        }

        //校验是否相同
        if (modelPartIdList.stream().distinct().count() != modelPartIdList.size()) {
            throw new ServiceException("裁片数据重复，请重新选择");
        }

        ModelWorkshopAllocation modelWorkshopAllocation = biz.queryById(allocationId);
        if (Objects.isNull(modelWorkshopAllocation)) {
            throw new ServiceException("查询不到分配信息");
        }
        //查询流向数据
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().modelId(modelWorkshopAllocation.getModelId()).workSchemeId(modelWorkshopAllocation.getWorkSchemeId()).dataWorkshopId(modelWorkshopAllocation.getDataWorkshopId()).build());
        modelWorkshopCourses.forEach(f -> {
            if (modelPartIdList.contains(f.getModelPartId())) {
                f.setStatus(Boolean.TRUE);
            } else {
                f.setStatus(Boolean.FALSE);
            }
        });

        //更新裁片流向
        boolean updateFlag = modelWorkshopCourseBiz.updateBatchById(modelWorkshopCourses);


        return updateFlag ? "更新成功" : "更新失败";
    }


    /**
     * 根据分配id查询未勾选的裁片数据
     *
     * @param id
     * @return
     */
    @Override
    public List<ObjectNode> queryAllocationPartList(String id) {
        ModelWorkshopAllocation modelWorkshopAllocation = biz.queryById(id);
        if (Objects.isNull(modelWorkshopAllocation)) {
            throw new ServiceException("查询不到分配流向");
        }

        //只查询未勾选的
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().build();
        courseQueryDto.setEqModelId(modelWorkshopAllocation.getModelId());
        courseQueryDto.setEqWorkSchemeId(modelWorkshopAllocation.getWorkSchemeId());
        courseQueryDto.setDataWorkshopId(modelWorkshopAllocation.getDataWorkshopId());
        courseQueryDto.setStatus(Boolean.FALSE);

        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
        if (CollUtil.isEmpty(modelWorkshopCourses)) {
            throw new ServiceException("查询不到已维护的流向裁片数据");
        }

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().idList(modelWorkshopCourses.stream().map(ModelWorkshopCourse::getModelPartId).toList()).build());
        if (CollUtil.isEmpty(modelPartList)) {
            throw new ServiceException("查询不到裁片数据");
        }
        return modelPartList.stream().map(f -> JsonUtils.createJson().put("modelPartId", f.getId()).put("partName", f.getPartName())).toList();
    }

    /**
     * 加工方案-工段分配表修改
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(ModelWorkshopAllocationModifyDto modifyDto) {

        // 如果工段分配改成 待完善 则加工方案状态也也保持 “完善中”
        if (modifyDto.getStatus() == 1) {
            ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(modifyDto.getWorkSchemeId());
            modelWorkScheme.setStatus(WorkSchemeStatusEnum.IMPROVING.getCode());
            modelWorkSchemeBiz.updateById(modelWorkScheme);
        }
        return biz.update(modifyDto);
    }


    /**
     * 拼装表头对象
     *
     * @param title     标题
     * @param dataIndex 数据索引
     * @return {@link JSONObject}
     */
    private ObjectNode mixColumnObj(String title, String dataIndex) {
        return mixColumnObjHasInput(title, dataIndex, null, null);
    }

    /**
     * 拼装表头对象，存在输入框，并确认输入框类型
     *
     * @param title     标题
     * @param dataIndex 数据索引
     * @param valueType 值类型
     * @return {@link ObjectNode}
     */
    private ObjectNode mixColumnObjHasInput(String title, String dataIndex, String valueType, List<AccountUserViewDto> userViewDtos) {
        ObjectNode tmpObj = JsonUtils.createJson();

        tmpObj.put("title", title);
        tmpObj.put("dataIndex", dataIndex);
        if (StrUtil.isNotBlank(valueType)) {
            tmpObj.put("valueType", valueType);
        }

        if (CollUtil.isNotEmpty(userViewDtos)) {
            List<ObjectNode> objectNodes = userViewDtos.stream().map(m -> {
                ObjectNode userNode = JsonUtils.createJson();
                userNode.put("name", m.getName());
                userNode.put("code", m.getId());
                return userNode;
            }).toList();

            ObjectNode fieldProps = JsonUtils.createJson();
            fieldProps.putPOJO("options", objectNodes);
            tmpObj.putPOJO("fieldProps", fieldProps);

        }

        return tmpObj;
    }

}
