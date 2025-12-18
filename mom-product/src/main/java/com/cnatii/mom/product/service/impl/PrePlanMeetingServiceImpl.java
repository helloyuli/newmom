package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.comparator.VersionComparator;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataWorkshopAccountClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.PreMeetingParticipantsModifyDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.*;
import com.cnatii.mom.product.service.PrePlanMeetingService;
import com.cnatii.mom.product.vo.input.PreMeetingDetailsPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingPostVo;
import com.cnatii.mom.product.vo.output.CommonOwnerGetVo;
import com.cnatii.mom.product.vo.output.CommonWorkshopGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前计划会议表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Service
public class PrePlanMeetingServiceImpl implements PrePlanMeetingService {

    @Resource
    private PrePlanMeetingBiz biz;

    @Resource
    private PrePlanMeetingNotesBiz notesBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private PrePlanMeetingDeptBiz meetingDeptBiz;

    @Resource
    private PrePlanMeetingWorkshopBiz meetingWorkshopBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private ModelWorkSchemeBiz modelWorkSchemeBiz;

    @Resource
    private ModelWorkshopAllocationBiz modelWorkshopAllocationBiz;

    @Resource
    private ModelWorkshopCourseBiz modelWorkshopCourseBiz;

    @Resource
    private ModelWorkshopTimeBiz modelWorkshopTimeBiz;

    @Resource
    private ModelPartBiz modelPartBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private DataWorkshopAccountClient dataWorkshopAccountClient;

    @Resource
    private PreAttendeeTemplateBiz preAttendeeTemplateBiz;

    @Resource
    private PreMeetingDetailsBiz preMeetingDetailsBiz;

    @Resource
    private PreMeetingProductionDataBiz preMeetingProductionDataBiz;

    @Resource
    private PreMeetingParticipantsBiz preMeetingParticipantsBiz;

    /**
     * 创建会议
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createMeeting(PrePlanMeetingAddDto addDto) {
        //获取款式详情
        Model model = modelBiz.queryById(addDto.getModelId());
        if (model == null) {
            throw new CheckedException("查询不到对应的款式信息");
        }
        if (Boolean.TRUE.equals(model.getSuitFlag()) && StrUtil.isBlank(addDto.getSuit())) {
            throw new CheckedException("当前款是套装，套装标识不能为空");
        }
        List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().modelId(addDto.getModelId())
                .suit(addDto.getSuit()).build());
        if (CollUtil.isNotEmpty(modelWorkSchemes)) {
            throw new CheckedException("当前款已经生成过加工方案，不可重复选择");
        }
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(addDto.getModelId())
                .suit(addDto.getSuit()).build());
        if (CollUtil.isEmpty(modelPartList)) {
            throw new CheckedException("款式没有维护" + addDto.getSuit() + "裁片信息");
        }
        addDto.setModelCode(model.getModelCode());
        addDto.setStyleClassifyId(model.getStyleClassifyId());
        addDto.setStyleClassifyName(model.getStyleClassifyName());
        addDto.setBrandId(model.getBrandId());
        addDto.setBrandName(model.getBrandName());
        addDto.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
        addDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
        addDto.setModelCodeClassifyName(model.getModelCode() + model.getStyleClassifyName());
        //获取参会人员详情
        if (CollUtil.isNotEmpty(addDto.getMeetJoinUserIdList())) {
            List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(addDto.getMeetJoinUserIdList()).build());
            if (CollUtil.isNotEmpty(userViewDtoList)) {
                addDto.setMeetJoinUser(userViewDtoList.stream().map(AccountUserViewDto::getId).collect(Collectors.joining(",")));
                addDto.setMeetJoinUserName(userViewDtoList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
            }
        }
        //生成会议编号
        //获取最大的数字会议编号
        Integer selectMeetIntNo = biz.selectMaxMeetIntNo();
        if (selectMeetIntNo == null) {
            selectMeetIntNo = 1;
        } else {
            selectMeetIntNo = selectMeetIntNo + 1;
        }
        addDto.setMeetNo(getMeetNo(selectMeetIntNo));
        addDto.setMeetIntNo(selectMeetIntNo);
        //设置会议状态
        addDto.setMeetStatus(MeetStatus.TODO.getCode());
        //保存记录
        String meetId = biz.add(addDto);
        //保存部门信息
        saveDeptInfo(addDto.getDeptList(), meetId);
        //保存人员信息
        saveUserInfo(addDto.getMeetUserList(), meetId);
        //保存文件
        saveFileInfo(addDto.getPreFileList(), meetId);
        //生成加工方案
        initWorkScheme(addDto, model, modelPartList);
        //通知消息
        noticeMessage(addDto, model);
    }

    private void initWorkScheme(PrePlanMeetingAddDto addDto, Model model, List<ModelPart> modelPartList) {
        //获取订单数量
        List<OrderDetailsViewDto> orderDetailList = orderDetailsBiz.querySumCountByModelId(OrderDetailsQueryDto.builder().styleId(addDto.getModelId()).build());
        //1. 生成加工方案主表
        ModelWorkSchemeAddDto modelWorkSchemeAddDto = ModelWorkSchemeAddDto.builder().build();
        modelWorkSchemeAddDto.setModelId(model.getId());
        modelWorkSchemeAddDto.setOrderNum(0);
        if (CollUtil.isNotEmpty(orderDetailList)) {
            modelWorkSchemeAddDto.setOrderNum(Math.toIntExact(orderDetailList.get(0).getNumber()));
        }
        modelWorkSchemeAddDto.setReleaseTime(LocalDate.now());
        modelWorkSchemeAddDto.setModelCode(model.getModelCode());
        modelWorkSchemeAddDto.setStyleClassifyId(model.getStyleClassifyId());
        modelWorkSchemeAddDto.setStyleClassifyName(model.getStyleClassifyName());
        modelWorkSchemeAddDto.setStatus(WorkSchemeStatusEnum.IMPROVING.getCode());
        modelWorkSchemeAddDto.setSuit(addDto.getSuit());
        String workSchemeId = modelWorkSchemeBiz.add(modelWorkSchemeAddDto);
        //3. 生成加工方案子表及裁片流向
        int sort = 1;
        List<ModelWorkshopAllocationAddDto> allocationBatchAddList = new ArrayList<>();
        List<ModelWorkshopCourseAddDto> courseBatchAddList = new ArrayList<>();
        List<ModelWorkshopTimeAddDto> timeBatchAddList = new ArrayList<>();
        for (PrePlanMeetingWorkshopAddDto userAdd : addDto.getMeetUserList()) {
            ModelWorkshopAllocationAddDto allocationAddDto = new ModelWorkshopAllocationAddDto();
            allocationAddDto.setModelId(model.getId());
            allocationAddDto.setWorkSchemeId(workSchemeId);
            allocationAddDto.setAccountUserId(userAdd.getUserId());
            allocationAddDto.setAccountUserName(userAdd.getUserName());
            allocationAddDto.setType(1);
            allocationAddDto.setDataWorkshopCode(userAdd.getWorkshopCode());
            allocationAddDto.setDataWorkshopId(userAdd.getWorkshopId());
            allocationAddDto.setDataWorkshopName(userAdd.getWorkshopName());
            if (StrUtil.isNotBlank(userAdd.getUserId())) {
                allocationAddDto.setStatus(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode());
            } else {
                allocationAddDto.setStatus(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode());
            }
            for (ModelPart modelPart : modelPartList) {
                ModelWorkshopCourseAddDto courseAddDto = ModelWorkshopCourseAddDto.builder().build();
                courseAddDto.setPartCode(modelPart.getPartCode());
                courseAddDto.setPartName(modelPart.getPartName());
                courseAddDto.setModelPartId(modelPart.getId());
//                courseAddDto.setPackageMemo(packageMemo);
                courseAddDto.setWorkSchemeId(workSchemeId);
                courseAddDto.setModelId(model.getId());
                //裁片流向开关先默认关闭
                courseAddDto.setStatus(Boolean.FALSE);
                courseAddDto.setDataWorkshopId(userAdd.getWorkshopId());
                courseAddDto.setDataWorkshopCode(userAdd.getWorkshopCode());
                courseAddDto.setDataWorkshopName(userAdd.getWorkshopName());
                courseAddDto.setDataWorkshopAbbreviation(userAdd.getDataWorkshopAbbreviation());
                //展示打菲状态
                courseAddDto.setShowStatus(userAdd.getShowStatus());
                //分配责任人
                courseAddDto.setAccountUserId(allocationAddDto.getAccountUserId());
                courseBatchAddList.add(courseAddDto);
            }
            //3、加工方案时间  ---> 注，虽然时间可以放在分配表里面、或者流向表里面，但是拿出来做个区分吧，指不定后面改成什么样子
            ModelWorkshopTimeAddDto timeAddDto = ModelWorkshopTimeAddDto.builder().build();
            timeAddDto.setWorkSchemeId(workSchemeId);
            timeAddDto.setModelId(model.getId());
            //时间
            timeAddDto.setDataWorkshopId(userAdd.getWorkshopId());
            timeAddDto.setDataWorkshopCode(userAdd.getWorkshopCode());
            timeAddDto.setDataWorkshopName(userAdd.getWorkshopName());
            timeBatchAddList.add(timeAddDto);

            allocationAddDto.setSort(sort);
            sort++;
            allocationBatchAddList.add(allocationAddDto);
        }
        if (CollUtil.isNotEmpty(allocationBatchAddList)) {
            modelWorkshopAllocationBiz.batchAdd(allocationBatchAddList);
        }
        if (CollUtil.isNotEmpty(courseBatchAddList)) {
            modelWorkshopCourseBiz.batchAdd(courseBatchAddList);
        }
        if (CollUtil.isNotEmpty(timeBatchAddList)) {
            modelWorkshopTimeBiz.batchAdd(timeBatchAddList);
        }
    }

    private void noticeMessage(PrePlanMeetingAddDto addDto, Model model) {
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setMsgType(MsgType.NOTICE.getCode());
        messageAddDto.setJobNotice(Boolean.FALSE);
        messageAddDto.setTopic("产前会通知");
        //消息内容
        String content = "关于【款号:" + model.getModelCode() + "】的产前会通知\n" +
                "会议时间:" + addDto.getMeetTime() + ";\n" +
                "会议地址:" + addDto.getMeetAddr() + ";\n" +
                "加工方案已创建，请及时维护流向信息。\n";
        messageAddDto.setContent(content);
        messageAddDto.setRecipientList(addDto.getMeetUserList().stream().map(PrePlanMeetingWorkshopAddDto::getUserId).distinct().toList());
        //如果开关打开走正常钉钉、邮件
        messageAddDto.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        messageClient.addMessage(messageAddDto);
    }

    private void saveFileInfo(List<String> addDto, String meetId) {
        if (CollUtil.isNotEmpty(addDto)) {
            List<WorkFileAddDto> fileAddList = new ArrayList<>();
            for (String fileUrl : addDto) {
                WorkFileAddDto tmpAdd = new WorkFileAddDto();
                tmpAdd.setLinkId(meetId);
                tmpAdd.setFileNode(WorkFileNode.PRE_PLAN_MEETING_MATERIALS.getCode());
                tmpAdd.setFileType(FileType.OTHER.getCode());
                tmpAdd.setUrl(fileUrl);
                fileAddList.add(tmpAdd);
            }
            if (CollUtil.isNotEmpty(fileAddList)) {
                workFileBiz.batchAdd(fileAddList);
            }
        }
    }

    private void saveUserInfo(List<PrePlanMeetingWorkshopAddDto> meetUserList, String meetId) {
        if (CollUtil.isNotEmpty(meetUserList)) {
            //人员映射
            List<String> meetUserIdList = meetUserList.stream().map(PrePlanMeetingWorkshopAddDto::getUserId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, AccountUserViewDto> userMap = null;
            if (CollUtil.isNotEmpty(meetUserIdList)) {
                List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(meetUserIdList).build());
                if (CollUtil.isNotEmpty(userViewDtoList)) {
                    userMap = userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
                }
            }
            //工段映射
            List<String> workshopIdList = meetUserList.stream().map(PrePlanMeetingWorkshopAddDto::getWorkshopId).distinct().toList();
            Map<String, DataWorkshopViewDto> workshopMap = null;
            if (CollUtil.isNotEmpty(workshopIdList)) {
                List<DataWorkshopViewDto> workshopList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(workshopIdList).build());
                if (CollUtil.isNotEmpty(workshopList)) {
                    workshopMap = workshopList.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));
                }
            }
            for (PrePlanMeetingWorkshopAddDto meetingWorkshopAdd : meetUserList) {
                meetingWorkshopAdd.setMeetingId(meetId);
                if (CollUtil.isNotEmpty(userMap) && userMap.containsKey(meetingWorkshopAdd.getUserId())) {
                    meetingWorkshopAdd.setUserName(userMap.get(meetingWorkshopAdd.getUserId()).getName());
                }
                if (CollUtil.isNotEmpty(workshopMap) && workshopMap.containsKey(meetingWorkshopAdd.getWorkshopId())) {
                    DataWorkshopViewDto dataWorkshopViewDto = workshopMap.get(meetingWorkshopAdd.getWorkshopId());
                    meetingWorkshopAdd.setWorkshopCode(dataWorkshopViewDto.getCode());
                    meetingWorkshopAdd.setWorkshopName(dataWorkshopViewDto.getName());
                    meetingWorkshopAdd.setShowStatus(dataWorkshopViewDto.getPhilippineTicketShowStatus());
                    meetingWorkshopAdd.setDataWorkshopAbbreviation(dataWorkshopViewDto.getNameAbbreviation());
                }
            }
            meetingWorkshopBiz.batchAdd(meetUserList);


        }
    }

    private void saveDeptInfo(List<PrePlanMeetingDeptAddDto> deptList, String meetId) {
        if (CollUtil.isNotEmpty(deptList)) {
            //获取部门键值对
            List<String> deptIdList = deptList.stream().map(PrePlanMeetingDeptAddDto::getDeptId).distinct().toList();
            List<AccountDeptViewDto> accountDeptList = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().idList(deptIdList).build());
            Map<String, AccountDeptViewDto> deptMap = null;
            if (CollUtil.isNotEmpty(deptList)) {
                deptMap = accountDeptList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
            }
            //获取负责人键值对
            List<String> userIdList = deptList.stream().map(PrePlanMeetingDeptAddDto::getDeptUserId).distinct().toList();
            List<AccountUserViewDto> deptUserList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
            Map<String, AccountUserViewDto> deptUserMap = null;
            if (CollUtil.isNotEmpty(deptUserList)) {
                deptUserMap = deptUserList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
            }
            for (PrePlanMeetingDeptAddDto deptView : deptList) {
                deptView.setMeetingId(meetId);
                if (CollUtil.isNotEmpty(deptMap) && deptMap.containsKey(deptView.getDeptId())) {
                    AccountDeptViewDto tmpDept = deptMap.get(deptView.getDeptId());
                    deptView.setDeptName(tmpDept.getName());
                }
                if (CollUtil.isNotEmpty(deptUserMap) && deptUserMap.containsKey(deptView.getDeptUserId())) {
                    AccountUserViewDto tmpUser = deptUserMap.get(deptView.getDeptUserId());
                    deptView.setDeptUserName(tmpUser.getName());
                }
            }
            meetingDeptBiz.batchAdd(deptList);
        }
    }

    /**
     * 更新会议
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void updateMeeting(PrePlanMeetingModifyDto modifyDto) {
        PrePlanMeeting prePlanMeeting = biz.queryById(modifyDto.getId());
        prePlanMeeting.setMeetTime(modifyDto.getMeetTime());
        prePlanMeeting.setMeetAddr(modifyDto.getMeetAddr());
        //修改款
        if (!StrUtil.equals(modifyDto.getModelId(), prePlanMeeting.getModelId())) {
            Model model = modelBiz.queryById(modifyDto.getModelId());
            prePlanMeeting.setModelId(model.getId());
            prePlanMeeting.setModelCode(model.getModelCode());
            prePlanMeeting.setStyleClassifyId(model.getStyleClassifyId());
            prePlanMeeting.setStyleClassifyName(model.getStyleClassifyName());
            prePlanMeeting.setBrandId(model.getBrandId());
            prePlanMeeting.setBrandName(model.getBrandName());
            prePlanMeeting.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
            prePlanMeeting.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
            prePlanMeeting.setModelCodeClassifyName(model.getModelCode() + model.getStyleClassifyName());
        }
        //参会人员
        if (CollUtil.isNotEmpty(modifyDto.getMeetJoinUserIdList())) {
            List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(modifyDto.getMeetJoinUserIdList()).build());
            if (CollUtil.isNotEmpty(userViewDtoList)) {
                prePlanMeeting.setMeetJoinUser(userViewDtoList.stream().map(AccountUserViewDto::getId).collect(Collectors.joining(",")));
                prePlanMeeting.setMeetJoinUserName(userViewDtoList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
            }
        }
        prePlanMeeting.setUpdateTime(LocalDateTime.now());
        prePlanMeeting.setUpdater(LoginHelper.getUserId());
        prePlanMeeting.setUpdateName(LoginHelper.getUsername());
        //更新参会部门记录
        meetingDeptBiz.remove(new LambdaQueryWrapper<PrePlanMeetingDept>()
                .eq(PrePlanMeetingDept::getMeetingId, prePlanMeeting.getId()));
        if (CollUtil.isNotEmpty(modifyDto.getDeptList())) {
            List<PrePlanMeetingDeptAddDto> deptAddList = PrePlanMeetingDeptMapper.INSTANCE.modifyDtoList2AddDtoList(modifyDto.getDeptList());
            saveDeptInfo(deptAddList, prePlanMeeting.getId());
        }
        //更新参会人记录
        meetingWorkshopBiz.remove(new LambdaQueryWrapper<PrePlanMeetingWorkshop>()
                .eq(PrePlanMeetingWorkshop::getMeetingId, prePlanMeeting.getId()));
        if (CollUtil.isNotEmpty(modifyDto.getMeetUserList())) {
            List<PrePlanMeetingWorkshopAddDto> workshopAddList = PrePlanMeetingWorkshopMapper.INSTANCE.modifyDtoList2AddDtoList(modifyDto.getMeetUserList());
            saveUserInfo(workshopAddList, prePlanMeeting.getId());
        }
        //更新记录
        biz.updateById(prePlanMeeting);
        //会议附件
        workFileBiz.remove(new LambdaQueryWrapper<WorkFile>().eq(WorkFile::getLinkId, modifyDto.getId())
                .eq(WorkFile::getFileNode, WorkFileNode.PRE_PLAN_MEETING_MATERIALS.getCode())
                .eq(WorkFile::getFileType, FileType.OTHER.getCode()));
        saveFileInfo(modifyDto.getPreFileList(), modifyDto.getId());
    }

    /**
     * 保存会议记录列表
     *
     * @param meetingModifyDto 会议修改数据
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveNoteList(PrePlanMeetingModifyDto meetingModifyDto) {
        PrePlanMeeting prePlanMeeting = biz.queryById(meetingModifyDto.getId());
        prePlanMeeting.setMeetTime(meetingModifyDto.getMeetTime());
        prePlanMeeting.setMeetAddr(meetingModifyDto.getMeetAddr());
        prePlanMeeting.setMeetStatus(MeetStatus.FINISH.getCode());
        //参会人员
        if (CollUtil.isNotEmpty(meetingModifyDto.getMeetJoinUserIdList())) {
            List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(meetingModifyDto.getMeetJoinUserIdList()).build());
            if (CollUtil.isNotEmpty(userViewDtoList)) {
                prePlanMeeting.setMeetJoinUser(userViewDtoList.stream().map(AccountUserViewDto::getId).collect(Collectors.joining(",")));
                prePlanMeeting.setMeetJoinUserName(userViewDtoList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
            }
        }
        prePlanMeeting.setUpdateTime(LocalDateTime.now());
        prePlanMeeting.setUpdater(LoginHelper.getUserId());
        prePlanMeeting.setUpdateName(LoginHelper.getUsername());
        //更新参会部门记录
        meetingDeptBiz.remove(new LambdaQueryWrapper<PrePlanMeetingDept>()
                .eq(PrePlanMeetingDept::getMeetingId, prePlanMeeting.getId()));
        if (CollUtil.isNotEmpty(meetingModifyDto.getDeptList())) {
            List<PrePlanMeetingDeptAddDto> deptAddList = PrePlanMeetingDeptMapper.INSTANCE.modifyDtoList2AddDtoList(meetingModifyDto.getDeptList());
            saveDeptInfo(deptAddList, prePlanMeeting.getId());
        }
        //更新参会人记录
        meetingWorkshopBiz.remove(new LambdaQueryWrapper<PrePlanMeetingWorkshop>()
                .eq(PrePlanMeetingWorkshop::getMeetingId, prePlanMeeting.getId()));
        if (CollUtil.isNotEmpty(meetingModifyDto.getMeetUserList())) {
            List<PrePlanMeetingWorkshopAddDto> workshopAddList = PrePlanMeetingWorkshopMapper.INSTANCE.modifyDtoList2AddDtoList(meetingModifyDto.getMeetUserList());
            saveUserInfo(workshopAddList, prePlanMeeting.getId());
        }
        //更新记录
        biz.updateById(prePlanMeeting);
        //会议附件
        saveFileInfo(meetingModifyDto.getFileList(), meetingModifyDto.getId());
        //注意事项
        if (CollUtil.isNotEmpty(meetingModifyDto.getNoteList())) {
            List<String> workshopIdList = meetingModifyDto.getNoteList().stream().map(PrePlanMeetingNotesAddDto::getWorkshopId)
                    .filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, DataWorkshopViewDto> workshopMap = null;
            if (CollUtil.isNotEmpty(workshopIdList)) {
                List<DataWorkshopViewDto> deptList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(workshopIdList).build());
                if (CollUtil.isNotEmpty(deptList)) {
                    workshopMap = deptList.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));
                }
            }
            for (PrePlanMeetingNotesAddDto tmpAddDto : meetingModifyDto.getNoteList()) {
                tmpAddDto.setMeetingId(meetingModifyDto.getId());
                if (CollUtil.isNotEmpty(workshopMap) && workshopMap.containsKey(tmpAddDto.getWorkshopId())) {
                    tmpAddDto.setWorkshopName(workshopMap.get(tmpAddDto.getWorkshopId()).getName());
                }
            }
            notesBiz.batchAdd(meetingModifyDto.getNoteList());
        }
    }

    /**
     * 分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link PrePlanMeetingViewDto }>
     */
    @Override
    public PageInfo<PrePlanMeetingViewDto> queryPage(PrePlanMeetingQueryDto queryDto) {

        PageInfo<PrePlanMeetingViewDto> pageInfo = biz.queryPrePlanMeetingPage(queryDto);
        if (pageInfo != null) {
            initListResult(pageInfo.getList());
        }
        return pageInfo;
    }

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link PrePlanMeetingViewDto }
     */
    @Override
    public PrePlanMeetingViewDto queryById(String id) {
        PrePlanMeeting prePlanMeeting = biz.queryById(id);
        PrePlanMeetingViewDto prePlanMeetingViewDto = PrePlanMeetingMapper.INSTANCE.entity2ViewDto(prePlanMeeting);
        initVoResult(prePlanMeetingViewDto);
        return prePlanMeetingViewDto;
    }

    /**
     * 初始化工段列表
     *
     * @return {@link List }<{@link CommonWorkshopGetVo }>
     */
    @Override
    public List<CommonWorkshopGetVo> initWorkshopList() {
        List<CommonWorkshopGetVo> resultList = new ArrayList<>();
        DataWorkshopQueryDto workshopQueryDto = DataWorkshopQueryDto.builder().currencyStatus(Boolean.TRUE).build();
        workshopQueryDto.setSortColumn("+sort");
        List<DataWorkshopViewDto> allWorkshopList = dataWorkshopClient.queryList(workshopQueryDto);
        if (CollUtil.isEmpty(allWorkshopList)) {
            throw new CheckedException("没有维护对应的工段");
        }
        Map<String, List<WorkshopAccountViewDto>> accountMap = null;
        List<WorkshopAccountViewDto> accountViewList = dataWorkshopAccountClient.queryList(WorkshopAccountQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountViewList)) {
            accountMap = accountViewList.stream().collect(Collectors.groupingBy(WorkshopAccountViewDto::getDataWorkshopId));
        }
        for (DataWorkshopViewDto dataWorkshopViewDto : allWorkshopList) {
            CommonWorkshopGetVo tmpGetVo = new CommonWorkshopGetVo();
            tmpGetVo.setWorkshopId(dataWorkshopViewDto.getId());
            tmpGetVo.setWorkshopCode(dataWorkshopViewDto.getCode());
            tmpGetVo.setWorkshopName(dataWorkshopViewDto.getName());
            List<CommonOwnerGetVo> ownerList = new ArrayList<>();
            if (CollUtil.isNotEmpty(accountMap) && accountMap.containsKey(dataWorkshopViewDto.getId())) {
                List<WorkshopAccountViewDto> tmpAccountList = accountMap.get(dataWorkshopViewDto.getId());
                for (WorkshopAccountViewDto tmpAccountView : tmpAccountList) {
                    CommonOwnerGetVo tmpOwnerGetVo = new CommonOwnerGetVo();
                    tmpOwnerGetVo.setUserId(tmpAccountView.getAccountUserId());
                    tmpOwnerGetVo.setUserName(tmpAccountView.getAccountUserName());
                    ownerList.add(tmpOwnerGetVo);
                }
            }
            tmpGetVo.setOwnerList(ownerList);
            resultList.add(tmpGetVo);
        }

        return resultList;
    }

    /**
     * 初始化工段责任人列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link CommonOwnerGetVo }>
     */
    @Override
    public List<CommonOwnerGetVo> initWorkshopAccountList(PrePlanMeetingQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getWorkshopId())) {
            throw new CheckedException("工段主键不能为空");
        }
        List<WorkshopAccountViewDto> accountViewDtoList = dataWorkshopAccountClient.queryList(WorkshopAccountQueryDto.builder().dataWorkshopId(queryDto.getWorkshopId()).build());
        if (CollUtil.isEmpty(accountViewDtoList)) {
            return null;
        }
        List<CommonOwnerGetVo> ownerList = new ArrayList<>();
        for (WorkshopAccountViewDto viewDto : accountViewDtoList) {
            CommonOwnerGetVo tmpGetVo = new CommonOwnerGetVo();
            tmpGetVo.setUserId(viewDto.getAccountUserId());
            tmpGetVo.setUserName(viewDto.getAccountUserName());
            ownerList.add(tmpGetVo);
        }
        return ownerList;
    }

    /**
     * 发起会议 (同安)
     * @param addDto
     * @return
     */
    @Override
    public Boolean taCreateMeeting(PrePlanMeetingAddDto addDto) {

        Model model = modelBiz.queryById(addDto.getModelId());
        if (model == null){
            throw new CheckedException("款式不存在");
        }
        BeanUtil.copyProperties(model,addDto);
        addDto.setMeetStatus(MeetStatus.TODO.getCode());

        addDto.setModelCodeClassifyName(model.getModelCode()+model.getStyleClassifyName());
        //生成会议编号
        //获取最大的数字会议编号
        Integer selectMeetIntNo = biz.selectMaxMeetIntNo();
        if (selectMeetIntNo == null) {
            selectMeetIntNo = 1;
        } else {
            selectMeetIntNo = selectMeetIntNo + 1;
        }
        addDto.setMeetNo(getTaMeetNo(selectMeetIntNo));
        addDto.setCreator(null);
        addDto.setCreateName(null);
        addDto.setCreateTime(null);
        addDto.setUpdater(null);
        addDto.setUpdateName(null);
        addDto.setUpdateTime(null);
        String meetId = biz.add(addDto);
        // 保存会议参会人员
        if (CollUtil.isNotEmpty(addDto.getPreMeetingParticipantList())) {
            for (PreMeetingParticipantsAddDto participantsAddDto : addDto.getPreMeetingParticipantList()) {
                if (CollUtil.isNotEmpty(participantsAddDto.getResponsiblePersonList())) {
                    participantsAddDto.setResponsiblePersons(String.join(",", participantsAddDto.getResponsiblePersonList()));
                }
                participantsAddDto.setPrePlanMeetingId(meetId);
            }
            preMeetingParticipantsBiz.batchAdd(addDto.getPreMeetingParticipantList());
        }

        saveFileInfo(addDto.getPreFileList(), meetId);
        return Boolean.TRUE;
    }

    /**
     * 编辑会议 (同安)
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean taUpdate(PrePlanMeetingModifyDto modifyDto) {
        Model model = modelBiz.queryById(modifyDto.getModelId());
        if (model == null){
            throw new CheckedException("款式不存在");
        }

        // 修改会议参会人员
        if (CollUtil.isNotEmpty(modifyDto.getPreMeetingParticipantList())) {
            // 先删除后添加
            UpdateWrapper<PreMeetingParticipants> updateWrapper = new UpdateWrapper<>();
            updateWrapper.set("del_flag", true);
            updateWrapper.eq("pre_plan_meeting_id", modifyDto.getId());
            preMeetingParticipantsBiz.update(updateWrapper);

            List<PreMeetingParticipantsAddDto> addPreMeetingParticipantsDtoList = new ArrayList<>();
            for (PreMeetingParticipantsModifyDto participantsModifyDto : modifyDto.getPreMeetingParticipantList()) {
                addPreMeetingParticipantsDtoList.add(
                        PreMeetingParticipantsAddDto.builder().prePlanMeetingId(modifyDto.getId())
                                .taskCode(participantsModifyDto.getTaskCode())
                                .taskName(participantsModifyDto.getTaskName())
                                .responsiblePersons(CollUtil.isNotEmpty(participantsModifyDto.getResponsiblePersonList()) ?
                                        String.join(",", participantsModifyDto.getResponsiblePersonList()) : null).build()
                );
            }
            if (CollUtil.isNotEmpty(addPreMeetingParticipantsDtoList)) {
                preMeetingParticipantsBiz.batchAdd(addPreMeetingParticipantsDtoList);
            }
        }

        BeanUtil.copyProperties(model,modifyDto,"id");
        modifyDto.setMeetStatus(MeetStatus.TODO.getCode());
        biz.update(modifyDto);
        saveFileInfo(modifyDto.getPreFileList(), modifyDto.getId());
        return Boolean.TRUE;
    }

    @Override
    public PageInfo<PrePlanMeetingViewDto> taQueryPage(PrePlanMeetingQueryDto queryPrePlanMeetingDto) {
        PageInfo<PrePlanMeetingViewDto> pageInfo = biz.queryPrePlanMeetingPage(queryPrePlanMeetingDto);
        if (pageInfo == null) {
            return null;
        }
        // 封装返回数据
        encapsulateData(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 封装返回数据
     * @param prePlanMeetingViewDtos
     */
    private void encapsulateData(List<PrePlanMeetingViewDto> prePlanMeetingViewDtos) {
        // 1.处理查询数据
        Set<String> userIdList = new HashSet<>();
        List<String> meetingIdList = prePlanMeetingViewDtos.stream()
                .map(PrePlanMeetingViewDto::getId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();

        Map<String, List<PreMeetingParticipants>> preMeetingParticipantsMap = new HashMap<>();

        if (CollUtil.isNotEmpty(meetingIdList)) {
            List<PreMeetingParticipants> meetingParticipantsList = preMeetingParticipantsBiz.queryList(
                    PreMeetingParticipantsQueryDto.builder()
                            .prePlanMeetingIdList(meetingIdList)
                            .build()
            );

            if (CollUtil.isNotEmpty(meetingParticipantsList)) {
                preMeetingParticipantsMap = meetingParticipantsList.stream()
                        .collect(Collectors.groupingBy(PreMeetingParticipants::getPrePlanMeetingId));

                userIdList = meetingParticipantsList.stream()
                        .filter(template -> StrUtil.isNotBlank(template.getResponsiblePersons()))
                        .flatMap(template -> Arrays.stream(template.getResponsiblePersons().split(",")))
                        .collect(Collectors.toSet());
            }
        }
        // 封装基础数据
        initListResult(prePlanMeetingViewDtos);

        Map<String, String> userNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(userIdList)) {
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList.stream().toList()).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                userNameMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
            }
        }

        // 封装参会人员信息
        Map<String, String> finalUserNameMap = userNameMap;
        for (PrePlanMeetingViewDto prePlanMeetingViewDto : prePlanMeetingViewDtos) {
            if (preMeetingParticipantsMap.containsKey(prePlanMeetingViewDto.getId())) {
                List<PreMeetingParticipants> preMeetingParticipants = preMeetingParticipantsMap.get(prePlanMeetingViewDto.getId());
                Map<String, List<PreMeetingParticipants>> taskNameMap = preMeetingParticipants.stream()
                        .filter(s -> StrUtil.isNotBlank(s.getResponsiblePersons()))
                        .collect(Collectors.groupingBy(PreMeetingParticipants::getTaskName));

                List<String> userList = taskNameMap.entrySet().stream()
                        .map(entry -> {
                            String taskName = entry.getKey();
                            List<String> userNameList = entry.getValue().stream()
                                    .flatMap(template -> Arrays.stream(template.getResponsiblePersons().split(",")))
                                    .map(userId -> finalUserNameMap.getOrDefault(userId, ""))
                                    .distinct()
                                    .toList();
                            return taskName + "-" + String.join(",", userNameList);
                        })
                        .toList();

                prePlanMeetingViewDto.setTemplateVersionName(String.join(",", userList));
            }
        }
    }

    /**
     * 会议记录查询(同安)
     * @param queryPrePlanMeetingDto
     * @return
     */
    @Override
    public PrePlanMeetingViewDto queryMeetingMinutes(PrePlanMeetingQueryDto queryPrePlanMeetingDto) {

        PrePlanMeeting prePlanMeeting = biz.queryById(queryPrePlanMeetingDto.getId());
        if (prePlanMeeting == null){
            throw new ServiceException("会议记录不存在");
        }
        // 封装返回数据
        List<PrePlanMeetingViewDto> prePlanMeetingViewDtos = List.of(PrePlanMeetingMapper.INSTANCE.entity2ViewDto(prePlanMeeting));
        encapsulateData(prePlanMeetingViewDtos);
        PrePlanMeetingViewDto prePlanMeetingViewDto = prePlanMeetingViewDtos.get(0);


        // 产前会议记录明细
        Map<Integer, List<PreMeetingDetails>> preMeetingDetailsMap = new HashMap<>();
        Map<String, String> userNameMap = new HashMap<>();
        Set<String> userIdSet = new HashSet<>();
        List<PreMeetingDetails> preMeetingDetails = preMeetingDetailsBiz.queryList(PreMeetingDetailsQueryDto.builder().prePlanMeetingId(queryPrePlanMeetingDto.getId()).build());
        if (CollUtil.isNotEmpty(preMeetingDetails)){
            preMeetingDetailsMap = preMeetingDetails.stream().collect(Collectors.groupingBy(PreMeetingDetails::getMeetingCategory));
            preMeetingDetails.stream().filter(template -> StrUtil.isNotBlank(template.getResponsiblePerson())).forEach(template -> {
                userIdSet.add(template.getResponsiblePerson());
            });
        }

        // 产前会议记录-参会人员信息
        Map<String, List<PreMeetingParticipants>> taskNameMap = new HashMap<>();
        List<PreMeetingParticipants> preMeetingParticipants = preMeetingParticipantsBiz.queryList(PreMeetingParticipantsQueryDto.builder()
                .prePlanMeetingId(queryPrePlanMeetingDto.getId()).build());
        userIdSet.addAll(preMeetingParticipants.stream()
                .filter(template -> StrUtil.isNotBlank(template.getResponsiblePersons()))
                .flatMap(template -> Arrays.stream(template.getResponsiblePersons().split(",")))
                .collect(Collectors.toSet()));

        if (CollUtil.isNotEmpty(userIdSet)){
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdSet.stream().toList()).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)){
                userNameMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
            }
        }
        Map<String, String> finalUserNameMap = userNameMap;
        if (CollUtil.isNotEmpty(preMeetingParticipants)){
            taskNameMap = preMeetingParticipants.stream()
                    .filter(s -> StrUtil.isNotBlank(s.getResponsiblePersons()))
                    .collect(Collectors.groupingBy(PreMeetingParticipants::getTaskName));

            List<String> userList = taskNameMap.entrySet().stream()
                    .map(entry -> {
                        String taskName = entry.getKey();
                        List<String> userNameList = entry.getValue().stream()
                                .flatMap(template -> Arrays.stream(template.getResponsiblePersons().split(",")))
                                .map(userId -> finalUserNameMap.getOrDefault(userId, ""))
                                .distinct()
                                .toList();
                        return taskName + "-" + String.join(",", userNameList);
                    })
                    .toList();

            prePlanMeetingViewDto.setTemplateVersionName(String.join(",", userList));
        }

        // 产前会议记录-生产信息封装
        List<PreMeetingProductionData> preMeetingProductionData = preMeetingProductionDataBiz.queryList(PreMeetingProductionDataQueryDto.builder().prePlanMeetingId(queryPrePlanMeetingDto.getId()).build());
        if (CollUtil.isNotEmpty(preMeetingProductionData)){
            PreMeetingProductionData meetingProductionData = preMeetingProductionData.get(0);
            BeanUtils.copyProperties(meetingProductionData, prePlanMeetingViewDto,"id");
        }

        // 产前会议记录-明细信息封装
        preMeetingDetailsMap.forEach((meetingCategory, meetingDetailsList) -> {
            List<PreMeetingDetailsViewDto> preMeetingDetailsViewDtoList = PreMeetingDetailsMapper.INSTANCE.entityList2ViewDtoList(meetingDetailsList);
            preMeetingDetailsViewDtoList.forEach(preMeetingDetailsViewDto -> {
                preMeetingDetailsViewDto.setResponsiblePersonName(finalUserNameMap.getOrDefault(preMeetingDetailsViewDto.getResponsiblePerson(), ""));
            });

            preMeetingDetailsViewDtoList = preMeetingDetailsViewDtoList.stream().sorted(Comparator.comparing(PreMeetingDetailsViewDto::getSort).thenComparing(PreMeetingDetailsViewDto::getId)).toList();

            if (MeetingCategoryEnum.DHCKZL.getCode().equals(meetingCategory)) {
                prePlanMeetingViewDto.setBulkReferenceMaterialList(preMeetingDetailsViewDtoList);
            } else if (MeetingCategoryEnum.CQBJDYJ.getCode().equals(meetingCategory)) {
                prePlanMeetingViewDto.setPrenatalVersionIdentificationOpinionList(preMeetingDetailsViewDtoList);
            } else if (MeetingCategoryEnum.HYJL.getCode().equals(meetingCategory)) {
                prePlanMeetingViewDto.setPreMeetingDetailList(preMeetingDetailsViewDtoList);
            } else if (MeetingCategoryEnum.HHXGJHLSSX.getCode().equals(meetingCategory)) {
                prePlanMeetingViewDto.setPreImplementationMattersList(preMeetingDetailsViewDtoList);
            }
        });
        return prePlanMeetingViewDto;
    }

    /**
     * 会议记录保存(同安)
     * @param postPrePlanMeetingVo
     * @return
     */
    @Override
    public Boolean taCreateMeetings(PrePlanMeetingPostVo postPrePlanMeetingVo) {
        if (StrUtil.isBlank(postPrePlanMeetingVo.getId())){
            throw new CheckedException("会议id不能为空");
        }

        List<PreMeetingDetailsAddDto> addPreMeetingDetailsDtoList = new ArrayList<>();
        String meetingId = postPrePlanMeetingVo.getId();

        // 大货参考资料
        processMeetingDetails(
                postPrePlanMeetingVo.getBulkReferenceMaterialList(),
                MeetingCategoryEnum.DHCKZL,
                addPreMeetingDetailsDtoList,
                meetingId
        );

        // 产前版鉴定意见
        processMeetingDetails(
                postPrePlanMeetingVo.getPrenatalVersionIdentificationOpinionList(),
                MeetingCategoryEnum.CQBJDYJ,
                addPreMeetingDetailsDtoList,
                meetingId
        );

        // 会议记录
        processMeetingDetails(
                postPrePlanMeetingVo.getPreMeetingDetailList(),
                MeetingCategoryEnum.HYJL,
                addPreMeetingDetailsDtoList,
                meetingId
        );

        // 会后需跟进和落实事项
        processMeetingDetails(
                postPrePlanMeetingVo.getPreImplementationMattersList(),
                MeetingCategoryEnum.HHXGJHLSSX,
                addPreMeetingDetailsDtoList,
                meetingId
        );


        // 生产信息
        PreMeetingProductionDataAddDto productionDataAddDto = PreMeetingProductionDataAddDto.builder()
                .prePlanMeetingId(postPrePlanMeetingVo.getId())
                .orderQuantity(postPrePlanMeetingVo.getOrderQuantity())
                .plannedProductionDept(postPrePlanMeetingVo.getPlannedProductionDept())
                .plannedProductionCycle(postPrePlanMeetingVo.getPlannedProductionCycle())
                .plannedOutsourcingProcess(postPrePlanMeetingVo.getPlannedOutsourcingProcess())
                .plannedOutsourcingFactory(postPrePlanMeetingVo.getPlannedOutsourcingFactory())
                .contractDeliveryDate(postPrePlanMeetingVo.getContractDeliveryDate())
                .plannedCuttingDate(postPrePlanMeetingVo.getPlannedCuttingDate())
                .bulkFirstBatchTopVersion(postPrePlanMeetingVo.getBulkFirstBatchTopVersion())
                .build();
        preMeetingProductionDataBiz.add(productionDataAddDto);


        // 产前会议状态变更
        PrePlanMeeting prePlanMeeting = biz.queryById(postPrePlanMeetingVo.getId());
        prePlanMeeting.setRemark(postPrePlanMeetingVo.getRemark());
        prePlanMeeting.setMeetStatus(MeetStatus.FINISH.getCode());
        biz.updateById(prePlanMeeting);

        if (CollUtil.isNotEmpty(addPreMeetingDetailsDtoList)) {
            preMeetingDetailsBiz.batchAdd(addPreMeetingDetailsDtoList);
        }
        return Boolean.TRUE;
    }


    // 提取共通处理方法
    private void processMeetingDetails(List<PreMeetingDetailsPostVo> sourceList,
                                       MeetingCategoryEnum category,
                                       List<PreMeetingDetailsAddDto> targetList,
                                       String meetingId) {
        if (CollUtil.isEmpty(sourceList)) {
            return;
        }
        AtomicInteger sortAtomic = new AtomicInteger(1);
        sourceList.forEach(preMeetingDetailsPostVo -> {
            PreMeetingDetailsAddDto preMeetingDetailsAddDto = PreMeetingDetailsMapper.INSTANCE.postVo2Dto(preMeetingDetailsPostVo);
            preMeetingDetailsAddDto.setMeetingCategory(category.getCode());
            preMeetingDetailsAddDto.setPrePlanMeetingId(meetingId);
            preMeetingDetailsAddDto.setMeetingRecordProjectCode(preMeetingDetailsPostVo.getCode());
            preMeetingDetailsAddDto.setMeetingRecordProjectName(preMeetingDetailsPostVo.getName());
            preMeetingDetailsAddDto.setSort(sortAtomic.getAndIncrement());
            targetList.add(preMeetingDetailsAddDto);
        });
    }


    @Override
    public Boolean taMeetingNotice(PrePlanMeetingPostVo postPrePlanMeetingVo) {
        throw new ServiceException("未实现该方法");
    }

    /**
     * 查询同安会议详情 (同安)
     * @param id 产前会议主键
     * @return
     */
    @Override
    public PrePlanMeetingViewDto taQueryById(String id) {
        PrePlanMeeting prePlanMeeting = biz.queryById(id);
        if (prePlanMeeting == null) {
            return null;
        }
        PrePlanMeetingViewDto prePlanMeetingViewDto = PrePlanMeetingMapper.INSTANCE.entity2ViewDto(prePlanMeeting);
        encapsulateData(List.of(prePlanMeetingViewDto));
        //  查询参会人员
        List<PreMeetingParticipants> preAttendeeTemplates = preMeetingParticipantsBiz.queryList(
                PreMeetingParticipantsQueryDto.builder()
                        .prePlanMeetingId(id)
                        .build()
        );

        List<Map<String, String>> defaultUserList = getDefaultUserList();
        if (CollUtil.isNotEmpty(preAttendeeTemplates)) {
            List<PreMeetingParticipantsViewDto> preMeetingParticipantsViewDtoList = PreMeetingParticipantsMapper.INSTANCE.entityList2ViewDtoList(preAttendeeTemplates).stream()
                    .sorted(Comparator.comparing(PreMeetingParticipantsViewDto::getTaskCode, VersionComparator.INSTANCE))
                    .toList();;
            preMeetingParticipantsViewDtoList.forEach(preMeetingParticipantsViewDto -> {
                preMeetingParticipantsViewDto.setDefaultUserList(defaultUserList);
                preMeetingParticipantsViewDto.setResponsiblePersonList(StrUtil.isNotBlank(preMeetingParticipantsViewDto.getResponsiblePersons()) ?
                        Arrays.stream(preMeetingParticipantsViewDto.getResponsiblePersons().split(",")).toList() : new ArrayList<>());
            });
            prePlanMeetingViewDto.setPreMeetingParticipantList(preMeetingParticipantsViewDtoList);
        }
        return prePlanMeetingViewDto;
    }

    private List<Map<String, String>> getDefaultUserList() {
        List<Map<String, String>> defaultUserList = new ArrayList<>();
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().build());
        if (accountUserViewDtos != null) {
            defaultUserList = accountUserViewDtos.stream()
                    .map(accountUserViewDto -> {
                        Map<String, String> userMap = new HashMap<>();
                        userMap.put("id", accountUserViewDto.getId());
                        userMap.put("name", accountUserViewDto.getName());
                        return userMap;
                    })
                    .collect(Collectors.toList());
        }
        return defaultUserList;
    }



    private void initVoResult(PrePlanMeetingViewDto viewDto) {
        List<WorkFile> fileList = workFileBiz.queryList(WorkFileQueryDto.builder().linkId(viewDto.getId())
                .fileType(FileType.OTHER.getCode()).build());
        //会前资料和会议资料
        if (CollUtil.isNotEmpty(fileList)) {
            viewDto.setPreFileList(fileList.stream().filter(i -> WorkFileNode.PRE_PLAN_MEETING_MATERIALS.getCode().equals(i.getFileNode())).map(WorkFile::getUrl).toList());
//            viewDto.setFileList(fileList.stream().filter(i->WorkFileNode.PRE_PLAN_MEETING_ATTACHMENT.getCode().equals(i.getFileNode())).map(WorkFile::getUrl).toList());
        }
        if (StrUtil.isNotBlank(viewDto.getMeetJoinUser())) {
            viewDto.setMeetJoinUserIdList(List.of(viewDto.getMeetJoinUser().split(",")));
        }
        //参会部门
        List<PrePlanMeetingDept> deptList = meetingDeptBiz.queryList(PrePlanMeetingDeptQueryDto.builder().meetingId(viewDto.getId()).build());
        if (CollUtil.isNotEmpty(deptList)) {
            List<PrePlanMeetingDeptViewDto> deptViewList = PrePlanMeetingDeptMapper.INSTANCE.entityList2ViewDtoList(deptList);
            viewDto.setDeptList(deptViewList);
        }
        //参会人员
        List<PrePlanMeetingWorkshop> workshopList = meetingWorkshopBiz.queryList(PrePlanMeetingWorkshopQueryDto.builder().meetingId(viewDto.getId()).build());//注意事项
        if (CollUtil.isNotEmpty(workshopList)) {
            List<PrePlanMeetingWorkshopViewDto> workshopViewList = PrePlanMeetingWorkshopMapper.INSTANCE.entityList2ViewDtoList(workshopList);

            viewDto.setMeetUserList(workshopViewList);
        }
        List<PrePlanMeetingNotes> noteList = notesBiz.queryList(PrePlanMeetingNotesQueryDto.builder().meetingId(viewDto.getId()).build());
        if (CollUtil.isNotEmpty(noteList)) {
            viewDto.setNoteList(PrePlanMeetingNotesMapper.INSTANCE.entityList2ViewDtoList(noteList));
        }
    }

    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<PrePlanMeetingViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {

            List<String> meetIdList = list.stream().map(PrePlanMeetingViewDto::getId).toList();

            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(meetIdList)
                    .fileNode(WorkFileNode.PRE_PLAN_MEETING_MATERIALS.getCode()).fileType(FileType.OTHER.getCode()).build());
            Map<String, List<WorkFile>> workFileMap = null;
            if (CollUtil.isNotEmpty(workFiles)) {
                workFileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
            }

            for (PrePlanMeetingViewDto viewDto : list) {
                viewDto.setBtnsStatus(viewDto.getMeetStatus());
                viewDto.setMeetStatusName(MeetStatus.getNameByCode(viewDto.getMeetStatus()));
                if (CollUtil.isNotEmpty(workFileMap) && workFileMap.containsKey(viewDto.getId())) {
                    viewDto.setPreFileList(workFileMap.get(viewDto.getId()).stream().map(WorkFile::getUrl).toList());
                }
            }
        }
    }


    /**
     * 获取会议编号
     *
     * @param meetIntNo 数字会议编号
     * @return {@link String }
     */
    private String getMeetNo(Integer meetIntNo) {
        return "HY" + String.format("%06d", meetIntNo);
    }

    /**
     * 获取会议编号 (同安版本)
     * 格式: HY + 两位年份 + 两位月份 + 四位流水号
     * 例如: HY24120001
     *
     * @param meetIntNo 数字会议编号(流水号)
     * @return {@link String}
     */
    private String getTaMeetNo(Integer meetIntNo) {
        LocalDateTime now = LocalDateTime.now();
        String year = String.valueOf(now.getYear() % 100); // 取年份后两位
        String month = String.format("%02d", now.getMonthValue()); // 两位月份
        String sequence = String.format("%04d", meetIntNo); // 四位流水号
        return "HY" + year + month + sequence;
    }

}
