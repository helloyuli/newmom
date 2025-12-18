package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.pdm.SeamingReportUserSummaryWagesType;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryHoursWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryHoursWagesViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryBiz;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryHoursWagesBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummary;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummaryHoursWages;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryHoursWagesMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskAllocationService;
import com.cnatii.mom.pdm.service.SeamingReportUserSummaryHoursWagesService;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesBatchPutVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesPutVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskAllocationQueryVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 缝制报工用户特殊工时表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Service
public class SeamingReportUserSummaryHoursWagesServiceImpl implements SeamingReportUserSummaryHoursWagesService {

    @Resource
    private SeamingReportUserSummaryHoursWagesBiz summaryHoursWagesBiz;
    @Resource
    private SeamingReportUserSummaryBiz summaryBiz;
    @Resource
    private ModelSamplingTaskAllocationService taskAllocationService;

    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Override
    public List<SeamingReportUserSummaryHoursWagesViewDto> queryListBySummaryId(SeamingReportUserSummaryHoursWagesQueryDto queryDto) {
        //校验
        if (StrUtil.isBlank(queryDto.getSeamingReportUserSummaryId()) || queryDto.getWagesType() == null) {
            throw new ServiceException("用户任务汇总主键必填:seamingReportUserSummaryId,工时类型必填:wagesType");
        }

        //查询列表数据
        SeamingReportUserSummaryHoursWagesQueryDto hoursWagesQueryDto = SeamingReportUserSummaryHoursWagesQueryDto.builder()
                .seamingReportUserSummaryId(queryDto.getSeamingReportUserSummaryId())
                .wagesType(queryDto.getWagesType())
                .build();
        List<SeamingReportUserSummaryHoursWages> userSummaryHoursWages = summaryHoursWagesBiz.queryList(hoursWagesQueryDto);
        if (CollUtil.isEmpty(userSummaryHoursWages)) {
            return null;
        }

        return SeamingReportUserSummaryHoursWagesMapper.INSTANCE.entityList2ViewDtoList(userSummaryHoursWages);
    }

    /**
     * 新增或者修改
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean saveOrUpdate(SeamingReportUserSummaryHoursWagesModifyDto modifyDto) {

        if (StrUtil.isNotBlank(modifyDto.getId())){
            //更新数据
            if (StrUtil.isNotBlank(modifyDto.getAssistUserId())) {
                AccountUserViewDto assistUserViewDto = accountUserClient.getUserById(modifyDto.getAssistUserId());
                if (assistUserViewDto == null) {
                    throw new ServiceException("查询不到协助人员数据");
                }
                modifyDto.setAssistUserName(assistUserViewDto.getName());
            }

            if (StrUtil.isNotBlank(modifyDto.getTargetUserId())) {
                AccountUserViewDto targetUserViewDto = accountUserClient.getUserById(modifyDto.getTargetUserId());
                if (targetUserViewDto == null) {
                    throw new ServiceException("查询不到目标人员数据");
                }
                modifyDto.setTargetUserName(targetUserViewDto.getName());
            }

            summaryHoursWagesBiz.update(modifyDto);
        }else {
            //新增
            if (StrUtil.isBlank(modifyDto.getSeamingReportUserSummaryId()) || modifyDto.getWagesType() == null) {
                throw new ServiceException("用户任务汇总主键必填:seamingReportUserSummaryId,工时类型必填:wagesType");
            }
            //数据校验
            SeamingReportUserSummary reportUserSummary = summaryBiz.queryById(modifyDto.getSeamingReportUserSummaryId());
            if (reportUserSummary == null) {
                throw new ServiceException("查询不到用户任务汇总数据");
            }
            SeamingReportUserSummaryHoursWagesAddDto wagesAddDto = BeanUtil.copyProperties(modifyDto, SeamingReportUserSummaryHoursWagesAddDto.class);
            wagesAddDto.setModelId(reportUserSummary.getModelId());
            wagesAddDto.setModelCode(reportUserSummary.getModelCode());
            wagesAddDto.setSampleingTaskId(reportUserSummary.getSampleingTaskId());

            if (modifyDto.getWagesType().equals(SeamingReportUserSummaryWagesType.ASSIST.getCode())){
                if (wagesAddDto.getAssistUserId() == null) {
                    throw new ServiceException("协助人类型时,协助人必填");
                }
                //用户校验
                AccountUserViewDto userViewDto = accountUserClient.getUserById(wagesAddDto.getAssistUserId());
                if (userViewDto == null){
                    throw new ServiceException("查询不到样衣分支人员数据");
                }
                wagesAddDto.setAssistUserId(userViewDto.getId());
                wagesAddDto.setAssistUserName(userViewDto.getName());

                // 数据一致冗余维护 后续如有需要好迁移
                wagesAddDto.setTargetUserId(userViewDto.getId());
                wagesAddDto.setTargetUserName(userViewDto.getName());
            }else {
                //异常类型处理
                if (wagesAddDto.getTargetUserId() != null) {
                    //目标用户校验
                    AccountUserViewDto targetUserViewDto = accountUserClient.getUserById(wagesAddDto.getTargetUserId());
                    if (targetUserViewDto == null){
                        throw new ServiceException("查询不到目标用户数据");
                    }
                    wagesAddDto.setTargetUserId(targetUserViewDto.getId());
                    wagesAddDto.setTargetUserName(targetUserViewDto.getName());
                    // 默认设置为样衣工类型
                }

            }

            summaryHoursWagesBiz.add(wagesAddDto);
        }

        return true;
    }

    @Override
    public Boolean batchSaveOrUpdate(SeamingReportUserSummaryHoursWagesBatchPutVo batchPutVo) {
        SeamingReportUserSummary reportUserSummary = summaryBiz.queryById(batchPutVo.getSeamingReportUserSummaryId());
        if (reportUserSummary == null) {
            throw new ServiceException("查询不到用户任务汇总数据");
        }

        if (CollectionUtil.isEmpty(batchPutVo.getSeamingReportUserSummaryHoursWagesList())) {
            throw new ServiceException("请选择要保存的数据");
        }

        List<String> userIds = batchPutVo.getSeamingReportUserSummaryHoursWagesList().stream().map(SeamingReportUserSummaryHoursWagesBatchPutVo.SeamingReportUserSummaryHoursWages::getTargetUserId).distinct().toList();
        if (CollUtil.isEmpty(userIds)) {
            throw new ServiceException("请选择要保存的用户");
        }

        List<AccountUserViewDto> accountUserDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIds).build());
        if (CollUtil.isEmpty(accountUserDtoList) || accountUserDtoList.size() != userIds.size()) {
            throw new ServiceException("请选择正确的用户");
        }


        List<SeamingReportUserSummaryHoursWages> hoursWagesList = new ArrayList<>();
        Map<String, String> userId2Name = accountUserDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
        for (SeamingReportUserSummaryHoursWagesBatchPutVo.SeamingReportUserSummaryHoursWages hoursWages : batchPutVo.getSeamingReportUserSummaryHoursWagesList()){
            String targetUserId = hoursWages.getTargetUserId();
            String targetUserName = userId2Name.get(targetUserId);
            if (targetUserName == null) {
                throw new ServiceException("用户不存在");
            }

            SeamingReportUserSummaryHoursWages wagesAddDto = getSeamingReportUserSummaryHoursWages(hoursWages, reportUserSummary, targetUserName);
            hoursWagesList.add(wagesAddDto);

        }
        return summaryHoursWagesBiz.saveOrUpdateBatch(hoursWagesList);
    }

    @Override
    public Boolean saveOrUpdateList(List<SeamingReportUserSummaryHoursWagesModifyDto> modifyListDto) {

        //新增
        SeamingReportUserSummaryHoursWagesModifyDto wagesModifyDto = modifyListDto.get(0);
        if (wagesModifyDto.getWagesType() == null || wagesModifyDto.getSampleingTaskId() == null || wagesModifyDto.getTargetUserId() == null) {
            throw new ServiceException("工时类型必填:wagesType,任务id必填:sampleingTaskId,样衣工必填:targetUserId");
        }

        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(wagesModifyDto.getSampleingTaskId());
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modelSamplingTask.getModelId());


        Boolean saveOrUpdateFlg = true;
        for (SeamingReportUserSummaryHoursWagesModifyDto modifyDto : modifyListDto) {
//            saveOrUpdateFlg = saveOrUpdate(modifyDto);
            //新增
            if (modifyDto.getWagesType() == null || modifyDto.getSampleingTaskId() == null || modifyDto.getTargetUserId() == null) {
                throw new ServiceException("工时类型必填:wagesType,任务id必填:sampleingTaskId,样衣工必填:targetUserId");
            }

            if (modelViewDto.getSuitFlag() && StrUtil.isBlank(modifyDto.getSuit())) {
                throw new ServiceException("款式为套装时，选中套装标识");
            }

            //数据校验
            SeamingReportUserSummary reportUserSummary = summaryBiz.queryByModel(SeamingReportUserSummaryQueryDto
                    .builder()
                    .sampleingTaskId(modifyDto.getSampleingTaskId())
                    .reportPersonId(modifyDto.getTargetUserId())
                    .suit(modifyDto.getSuit())
                    .build());
            if (reportUserSummary == null) {
                throw new ServiceException("查询不到用户任务汇总数据");
            }

            saveOrUpdateFlg = handleSeamingReportUserSummaryHoursWages(modifyDto, reportUserSummary);
        }
        return saveOrUpdateFlg;
    }

    private Boolean handleSeamingReportUserSummaryHoursWages(SeamingReportUserSummaryHoursWagesModifyDto modifyDto, SeamingReportUserSummary reportUserSummary) {


        SeamingReportUserSummaryHoursWagesAddDto wagesAddDto = BeanUtil.copyProperties(modifyDto, SeamingReportUserSummaryHoursWagesAddDto.class);
        wagesAddDto.setModelId(reportUserSummary.getModelId());
        wagesAddDto.setModelCode(reportUserSummary.getModelCode());
        wagesAddDto.setSampleingTaskId(reportUserSummary.getSampleingTaskId());
        wagesAddDto.setSeamingReportUserSummaryId(reportUserSummary.getId());
        wagesAddDto.setSuit(modifyDto.getSuit());
        if (modifyDto.getWagesType().equals(SeamingReportUserSummaryWagesType.ASSIST.getCode())) {
            if (wagesAddDto.getAssistUserId() == null) {
                throw new ServiceException("协助人类型时,协助人必填");
            }
            //用户校验
            AccountUserViewDto userViewDto = accountUserClient.getUserById(wagesAddDto.getAssistUserId());
            if (userViewDto == null) {
                throw new ServiceException("查询不到样衣分支人员数据");
            }
            wagesAddDto.setAssistUserId(userViewDto.getId());
            wagesAddDto.setAssistUserName(userViewDto.getName());

            // 数据一致冗余维护 后续如有需要好迁移
            wagesAddDto.setTargetUserId(userViewDto.getId());
            wagesAddDto.setTargetUserName(userViewDto.getName());
        } else {
            //异常类型处理
            if (wagesAddDto.getTargetUserId() != null) {
                //目标用户校验
                AccountUserViewDto targetUserViewDto = accountUserClient.getUserById(wagesAddDto.getTargetUserId());
                if (targetUserViewDto == null) {
                    throw new ServiceException("查询不到目标用户数据");
                }
                wagesAddDto.setTargetUserId(targetUserViewDto.getId());
                wagesAddDto.setTargetUserName(targetUserViewDto.getName());
                // 默认设置为样衣工类型
            }
        }

        return summaryHoursWagesBiz.add(wagesAddDto);
    }

    private static SeamingReportUserSummaryHoursWages getSeamingReportUserSummaryHoursWages(SeamingReportUserSummaryHoursWagesBatchPutVo.SeamingReportUserSummaryHoursWages hoursWages, SeamingReportUserSummary reportUserSummary, String targetUserName) {
        SeamingReportUserSummaryHoursWages wagesAddDto = new SeamingReportUserSummaryHoursWages();
        wagesAddDto.setId(hoursWages.getSeamingReportUserSummaryHoursWagesId());
        wagesAddDto.setModelId(reportUserSummary.getModelId());
        wagesAddDto.setModelCode(reportUserSummary.getModelCode());
        wagesAddDto.setSampleingTaskId(reportUserSummary.getSampleingTaskId());
        wagesAddDto.setSeamingReportUserSummaryId(reportUserSummary.getId());
        wagesAddDto.setWagesType(hoursWages.getWagesType());
        wagesAddDto.setHours(hoursWages.getHours());
        wagesAddDto.setWages(hoursWages.getWages());
        wagesAddDto.setTargetUserId(hoursWages.getTargetUserId());
        wagesAddDto.setTargetUserName(targetUserName);
        
        if (SeamingReportUserSummaryWagesType.ASSIST.getCode().equals(hoursWages.getWagesType())) {
            wagesAddDto.setAssistUserId(hoursWages.getTargetUserId());
            wagesAddDto.setAssistUserName(targetUserName);
        } else if (SeamingReportUserSummaryWagesType.PROBLEM.getCode().equals(hoursWages.getWagesType())) {
            wagesAddDto.setProblemTypeCode(hoursWages.getProblemTypeCode());
            wagesAddDto.setProblemTypeName(hoursWages.getProblemTypeName());
        }
        return wagesAddDto;
    }
}
