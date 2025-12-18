package com.cnatii.mom.data.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.account.client.AccountPostClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.ProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.ProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.data.CycleType;
import com.cnatii.mom.common.enums.data.PlanRemindTypeEnum;
import com.cnatii.mom.common.enums.data.ProcessType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.pdm.client.AgencyNatureClient;
import com.cnatii.mom.common.pdm.client.PdmModelSamplingTaskProocessClient;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.biz.ProcessConfigBiz;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.entity.ProcessConfig;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.ProcessConfigMapper;
import com.cnatii.mom.data.service.ProcessConfigService;
import com.cnatii.mom.data.vo.output.ProcessConfigGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 流程配置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ProcessConfigServiceImpl implements ProcessConfigService {

    @Resource
    private ProcessConfigBiz biz;
    @Resource
    private AccountUserClient userClient;
    @Resource
    private PdmModelSamplingTaskProocessClient modelSamplingTaskProocessClient;

    @Resource
    private AccountPostClient accountPostClient;

    @Resource
    private AgencyNatureClient agencyNatureClient;

    @Resource
    private DataDictionaryDetailBiz dataDictionaryDetailBiz;

    /**
     * 不可删除的流程配置名称
     */
    private final List<String> notDelete = Arrays.asList("齐套","缝制");
    /**
     * 新增流程配置表
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(ProcessConfigAddDto addDto) {

        //默认字段1-打样流程(后期做兼容)
        //流程配置类型 1-打样流程(没有默认打样流程 同安只有一个流程)
        if (addDto.getProcessType() == null) {
            addDto.setProcessType(((byte) 1));
        }

        //前置流程配置id
        if (CollUtil.isNotEmpty(addDto.getFrontProcessIdList())){
            addDto.setFrontProcessId(String.join(",", addDto.getFrontProcessIdList()));
        }else {
            addDto.setFrontProcessId("");
        }

        //设置责任人员信息
        setHandlePerson(addDto);

        //提醒方式
        if (CollUtil.isNotEmpty(addDto.getReminderMethodList())){
            addDto.setReminderMethod(JSON.toJSONString(addDto.getReminderMethodList()));
        }

        //消息提醒 校验提醒时间
        if (addDto.getPlanBeginReminderTimeFlag() != null && addDto.getPlanBeginReminderTimeFlag() && (addDto.getAdvanceWarningDays() == null || StrUtil.isBlank(addDto.getReminderMethod()))){
            throw new ServiceException("预警开启时间和预警类型不可为空不可为空");
        }

        //新增校验名称是否有重复
        ProcessConfig processConfig = biz.queryByModel(ProcessConfigQueryDto.builder().processName(addDto.getProcessName()).processType(addDto.getProcessType()).build());

        Boolean addFlg = true;
        if (ObjectUtil.isNotEmpty(processConfig)){
            //校验当前页面是否有重复数据
            if(!processConfig.getDisableStatus()){
                throw new ServiceException("流程配置名称与配置类型不可重复");
            }
            //存在禁用的流程配置，新增的数据作为更新配置处理（这里的操作是为了防止这边异常删除，然后打样任务按照节点区分数据区分不出来）
            processConfig.setProcessType(addDto.getProcessType());
            processConfig.setOpenFlag(addDto.getOpenFlag());
            processConfig.setSortNum(addDto.getSortNum());
            processConfig.setDefaultResponsibilityType(addDto.getDefaultResponsibilityType());
            processConfig.setDefaultResponsibilityPersonId(addDto.getDefaultResponsibilityPersonId());
            processConfig.setDefaultResponsibilityPersonName(addDto.getDefaultResponsibilityPersonName());
            processConfig.setPlanBeginTime(addDto.getPlanBeginTime());
            processConfig.setPlanFinishTime(addDto.getPlanFinishTime());
            processConfig.setPlanBeginReminderTimeFlag(addDto.getPlanBeginReminderTimeFlag());
            processConfig.setReminderMethod(addDto.getReminderMethod());
            processConfig.setAdvanceWarningDays(addDto.getAdvanceWarningDays());
            processConfig.setCreator(LoginHelper.getUserId());
            processConfig.setCreateName(LoginHelper.getUsername());
            processConfig.setCreateTime(LocalDateTime.now());
            processConfig.setUpdater(LoginHelper.getUserId());
            processConfig.setUpdateName(LoginHelper.getUsername());
            processConfig.setUpdateTime(LocalDateTime.now());
            processConfig.setUpdateTime(LocalDateTime.now());
            processConfig.setDisableStatus(Boolean.FALSE);
            processConfig.setFrontProcessId(addDto.getFrontProcessId());
            processConfig.setWarningType(addDto.getWarningType());
            processConfig.setCycle(addDto.getCycle());
            processConfig.setCycleType(addDto.getCycleType());
            processConfig.setRemindType(addDto.getRemindType());

            addFlg =  biz.updateById(processConfig);
        }else {
            addDto.setId(IdUtil.getSnowflakeNextIdStr());
            addFlg = biz.add(addDto);

        }
        //同步款式流程配置
        if (addFlg){
            //同步新增的流程配置到任务的流程配置
            modelSamplingTaskProocessClient.syncTaskProocess(addDto.getId());
        }
        return addFlg;
    }

    /**
     * 设置流程配置责任人员信息
     * @param addDto
     */
    private void setHandlePerson(ProcessConfigAddDto addDto) {


        if (CollUtil.isEmpty(addDto.getResponsibilityPersonIdList()) && addDto.getDefaultResponsibilityType() == 3) {
            //长汀类型判断
            throw new ServiceException("指定人员,人员未填写");
        }else if (CollUtil.isEmpty(addDto.getResponsibilityPersonIdList()) && StrUtil.isNotBlank(addDto.getAgencyCode())){
            //查询责任岗位默认负责人
            List<AgencyNatureViewDto> natureViewDtos = agencyNatureClient.queryList(AgencyNatureQueryDto.builder().agencyCode(addDto.getAgencyCode()).build());
            if (CollUtil.isNotEmpty(natureViewDtos)){
                addDto.setDefaultResponsibilityPersonId(natureViewDtos.stream().map(AgencyNatureViewDto::getUserId).collect(Collectors.joining(",")));
                addDto.setDefaultResponsibilityPersonName(natureViewDtos.stream().map(AgencyNatureViewDto::getUserName).collect(Collectors.joining(",")));
            }else {
                addDto.setDefaultResponsibilityPersonId("");
                addDto.setDefaultResponsibilityPersonName("");
            }
        }else if (CollUtil.isNotEmpty(addDto.getResponsibilityPersonIdList())){
            addDto.setDefaultResponsibilityPersonId(String.join(",", addDto.getResponsibilityPersonIdList()));
            List<AccountUserViewDto> userViewDtos = userClient.queryList(AccountUserQueryDto.builder().idList(addDto.getResponsibilityPersonIdList()).build());
            addDto.setDefaultResponsibilityPersonName(userViewDtos.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
        }else {
            addDto.setDefaultResponsibilityPersonId("");
            addDto.setDefaultResponsibilityPersonName("");
        }

    }


    /**
     * 编辑
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(ProcessConfigModifyDto modifyDto) {


        //设置责任人员信息
        //这里转换一下公用代码
        ProcessConfigAddDto configAddDto = BeanUtil.copyProperties(modifyDto, ProcessConfigAddDto.class);
        setHandlePerson(configAddDto);
        modifyDto.setDefaultResponsibilityPersonId(configAddDto.getDefaultResponsibilityPersonId());
        modifyDto.setDefaultResponsibilityPersonName(configAddDto.getDefaultResponsibilityPersonName());

        //提醒方式
        if (CollUtil.isNotEmpty(modifyDto.getReminderMethodList())){
            modifyDto.setReminderMethod(JSON.toJSONString(modifyDto.getReminderMethodList()));
        }
        //前置流程配置id
        if (CollUtil.isNotEmpty(modifyDto.getFrontProcessIdList())){
            modifyDto.setFrontProcessId(String.join(",", modifyDto.getFrontProcessIdList()));
        }else {
            modifyDto.setFrontProcessId("");
        }

        //消息提醒 校验
        if (modifyDto.getPlanBeginReminderTimeFlag() !=null && modifyDto.getPlanBeginReminderTimeFlag() && (modifyDto.getAdvanceWarningDays() == null || StrUtil.isBlank(modifyDto.getReminderMethod()))){
            throw new ServiceException("计划开始提醒开启,到期预警天数和提醒方式不可为空");
        }

        List<ProcessConfig> processConfigs = biz.queryList(ProcessConfigQueryDto.builder().processName(modifyDto.getProcessName()).build());
        if (CollUtil.isNotEmpty(processConfigs) && !processConfigs.get(0).getId().equals(modifyDto.getId())){
            throw new ServiceException("流程配置名称不可重复,或者当前页面不存在流程配置名称需新增操作");
        }

        return biz.update(modifyDto);
    }

    /**
     * 分页列表
     *
     * @param queryProcessConfigDto
     * @return
     */
    @Override
    public RestResult<List<ProcessConfigGetVo>> queryProcessConfigPage(ProcessConfigQueryDto queryProcessConfigDto) {
        //2、查询处理
        PageInfo<ProcessConfigViewDto> pageInfo = biz.queryProcessConfigPage(queryProcessConfigDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ProcessConfigGetVo> getVoList = ProcessConfigMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

        //获取岗位信息
        Map<String, String> agencyCodeMap = getAgencyCodeMap(getVoList);
        getVoList.forEach(f-> {
            if (f.getPlanBeginTime() != null){
                f.setPlanBeginTimeName("交期提前"+f.getPlanBeginTime()+"天");
            }
            if (f.getPlanFinishTime() != null){
                f.setPlanFinishTimeName("交期提前"+f.getPlanFinishTime()+"天");
            }
            //长汀逻辑
            if (notDelete.contains(f.getProcessName())){
                f.setBtnsStatus(1);
            }else {
                f.setBtnsStatus(2);
            }

            //流程类型中文转换
            f.setProcessTypeName(ProcessType.getNameByByteCode(f.getProcessType()));
            //转换数据
            f.setResponsibilityPersonIdList(Arrays.asList(f.getDefaultResponsibilityPersonId().split(",")));
            f.setResponsibilityPersonNameList(Arrays.asList(f.getDefaultResponsibilityPersonName().split(",")));

            //提醒方式穿换一下给前端
            if (StrUtil.isNotBlank(f.getReminderMethod())){
                f.setReminderMethodList(JSON.parseArray(f.getReminderMethod(), String.class));
                String reminderMethod = f.getReminderMethodList().stream().map(m -> Channel.getNameByCode(Integer.valueOf(m))).collect(Collectors.joining(","));
                f.setReminderMethod(reminderMethod);
            }

            //流程配置(写在循环里面即可,因为数据不多且不是每个都有)
            if (StrUtil.isNotBlank(f.getFrontProcessId())){
                List<String> list = Arrays.stream(f.getFrontProcessId().split(",")).toList();
                List<ProcessConfig> processConfigList = biz.queryList(ProcessConfigQueryDto.builder().idList(list).build());
                f.setFrontProcessName(processConfigList.stream().map(ProcessConfig::getProcessName).collect(Collectors.joining(",")));
                f.setFrontProcessIdList(list);
            }
            setFillName(f, agencyCodeMap);

        });

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    private static void setFillName(ProcessConfigGetVo f, Map<String, String> agencyCodeMap) {
        //岗位名称
        if (StrUtil.isNotBlank(f.getAgencyCode())){
            f.setAgencyCodeName(agencyCodeMap.get(f.getAgencyCode()));
        }
        //预警时间提前几天
        if (f.getAdvanceWarningDays() != null){
            f.setAdvanceWarningDaysName("提前"+ f.getAdvanceWarningDays()+"天");
        }
        //计划提前日期设置
        if (f.getPlanBeginType() != null){
            f.setPlanBeginTimeName(PlanRemindTypeEnum.getNameByCode(f.getPlanBeginType()) + f.getPlanBeginTime() +"天");
        }
        if (f.getPlanFinishType() != null){
            f.setPlanFinishTimeName(PlanRemindTypeEnum.getNameByCode(f.getPlanFinishType()) + f.getPlanFinishTime() +"天");
        }
        //中文转换
        if (f.getWarningType() != null){
            f.setWarningTypeName(f.getWarningType() == 1 ? "普通预警" : "递增预警");
        }
        if (f.getCycleType() != null){
            f.setCycleTypeName("每"+ f.getCycle()+CycleType.getNameByCode(f.getCycleType()));
        }
        if (f.getRemindType() != null){
            f.setRemindTypeName(f.getRemindType() == 1 ? "订单" : "季度");
        }
    }

    /**
     * 查询非当前流程配置列表
     *
     * @param queryProcessConfigDto 查询参数
     * @return 非当前流程配置列表
     */
    @Override
    public List<ProcessConfig> queryNotCurrentList(ProcessConfigQueryDto queryProcessConfigDto) {

//        queryProcessConfigDto.setProcessType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue());
        List<ProcessConfig> processConfigList = biz.queryList(ProcessConfigQueryDto.builder().processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue()).build());
        if (CollUtil.isEmpty(processConfigList)){
            return null;
        }

        if (StrUtil.isNotBlank(queryProcessConfigDto.getDataProcessConfigId())){
            processConfigList = processConfigList.stream().filter(processConfig -> !processConfig.getId().equals(queryProcessConfigDto.getDataProcessConfigId())).toList();
        }
        if (CollUtil.isEmpty(processConfigList)){
            return null;
        }

        return processConfigList;
    }

    private Map<String, String> getAgencyCodeMap(List<ProcessConfigGetVo> getVoList) {
        Map<String, String> accountPostMap;
        List<String> agencyCodeList = getVoList.stream().map(ProcessConfigGetVo::getAgencyCode).filter(StrUtil::isNotBlank).toList();
        if (CollUtil.isNotEmpty(agencyCodeList)){

            List<DictionaryDetail> dictionaryDetails = dataDictionaryDetailBiz.queryList(DataDictionaryDetailQueryDto.builder().dictCodeList(agencyCodeList).dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode()).build());

            if (CollUtil.isNotEmpty(dictionaryDetails)){
                accountPostMap = dictionaryDetails.stream().collect(Collectors.toMap(DictionaryDetail::getDictCode, DictionaryDetail::getDictName,  (k1, k2) -> k2));
            }else {
                accountPostMap = new HashMap<>();
            }
        }else {
            accountPostMap = new HashMap<>();
        }
        return accountPostMap;
    }


}
