package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.comparator.VersionComparator;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.product.dto.add.PreAttendeeTemplateAddDto;
import com.cnatii.mom.common.product.dto.query.PreAttendeeTemplateQueryDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingParticipantsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreAttendeeTemplateViewDto;
import com.cnatii.mom.product.biz.PreAttendeeTemplateBiz;
import com.cnatii.mom.product.biz.PreMeetingParticipantsBiz;
import com.cnatii.mom.product.entity.PreAttendeeTemplate;
import com.cnatii.mom.product.entity.PreMeetingParticipants;
import com.cnatii.mom.product.mapper.PreAttendeeTemplateMapper;
import com.cnatii.mom.product.service.PreAttendeeTemplateService;
import com.cnatii.mom.product.vo.input.PreAttendeeTemplateBtachVo;
import com.cnatii.mom.product.vo.output.PreAttendeeTemplateGetVo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.compare.ObjectToStringComparator;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前会议-参会人员模板表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Service
@RequiredArgsConstructor
public class PreAttendeeTemplateServiceImpl implements PreAttendeeTemplateService {

    private final PreAttendeeTemplateBiz biz;

    @Resource
    private final DataDictionaryDetailClient dictionaryDetailClient;

    @Resource
    private final AccountUserClient accountUserClient;

    private final PreMeetingParticipantsBiz participantsBiz;


    /**
     * 生成产前会议-参会人员模板表
     * @param postPreAttendeeTemplateVo
     * @return
     */
    @Override
    public Boolean add(PreAttendeeTemplateBtachVo postPreAttendeeTemplateVo) {

        if (StrUtil.isBlank(postPreAttendeeTemplateVo.getTemplateVersionName())){
            throw new ServiceException("请输入版本名称");
        }

        // 判断当前这个版本名称是否已经生成
        List<PreAttendeeTemplate> preAttendeeTemplates = biz.queryList(PreAttendeeTemplateQueryDto.builder().templateVersionName(postPreAttendeeTemplateVo.getTemplateVersionName()).build());
        if (CollUtil.isNotEmpty(preAttendeeTemplates)){
            throw new ServiceException("当前版本名称已经生成");
        }
        postPreAttendeeTemplateVo.setTemplateVersionId(IdUtil.getSnowflakeNextIdStr());
        List<PreAttendeeTemplateAddDto> addPreAttendeeTemplateDtoList = new ArrayList<>();
        for (PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode preAttendeeTemplatetaskCode : postPreAttendeeTemplateVo.getTaskCodeAndPeopleList()) {
            addPreAttendeeTemplateDtoList.add(PreAttendeeTemplateAddDto.builder()
                    .templateVersionId(postPreAttendeeTemplateVo.getTemplateVersionId())
                    .templateVersionName(postPreAttendeeTemplateVo.getTemplateVersionName())
                    .taskCode(preAttendeeTemplatetaskCode.getTaskCode())
                    .taskName(preAttendeeTemplatetaskCode.getTaskName())
                    .responsiblePersons(CollUtil.isNotEmpty(preAttendeeTemplatetaskCode.getResponsiblePersonList()) ? CollUtil.join(preAttendeeTemplatetaskCode.getResponsiblePersonList(), ",") : null)
                    .build());
        }

        if (CollUtil.isNotEmpty(addPreAttendeeTemplateDtoList)){
            biz.batchAdd(addPreAttendeeTemplateDtoList);
        }
        return Boolean.TRUE;
    }

    /**
     * 更新产前会议-参会人员模板表
     * @param postPreAttendeeTemplateVo
     * @return
     */
    @Override
    public Boolean update(PreAttendeeTemplateBtachVo postPreAttendeeTemplateVo) {
        List<PreAttendeeTemplate> preAttendeeTemplates = biz.queryList(PreAttendeeTemplateQueryDto.builder().templateVersionId(postPreAttendeeTemplateVo.getTemplateVersionId()).build());
        if (CollUtil.isEmpty(preAttendeeTemplates)){
            throw new ServiceException("当前版本不存在");
        }

        Map<String, List<PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode>> preAttendeeTemplateBtachVoMap = new HashMap<>();
        List<PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode> taskCodeAndPeopleList = postPreAttendeeTemplateVo.getTaskCodeAndPeopleList();
        if (CollUtil.isNotEmpty(taskCodeAndPeopleList)){
            preAttendeeTemplateBtachVoMap = taskCodeAndPeopleList.stream().collect(Collectors.groupingBy(PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode::getTaskCode));
        }

        for (PreAttendeeTemplate preAttendeeTemplate : preAttendeeTemplates) {
            if (preAttendeeTemplateBtachVoMap.containsKey(preAttendeeTemplate.getTaskCode())){
                PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode preAttendeeTemplatetaskCode = preAttendeeTemplateBtachVoMap.get(preAttendeeTemplate.getTaskCode()).get(0);
                if (CollUtil.isNotEmpty(preAttendeeTemplatetaskCode.getResponsiblePersonList())){
                    preAttendeeTemplate.setResponsiblePersons(preAttendeeTemplatetaskCode.getResponsiblePersonList().stream().collect(Collectors.joining(",")));
                }
            }
        }
        return biz.updateBatchById(preAttendeeTemplates);
    }

    /**
     * 发起会议 选择参会人员下拉框查询
     * @param queryPreAttendeeTemplateDto
     * @return
     */
    @Override
    public List<PreAttendeeTemplateBtachVo> queryDropDownList(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto) {

        // 获取所有员工信息
        List<Map<String, String>> defaultUserList = getDefaultUserList();

        List<PreAttendeeTemplate> preAttendeeTemplates = biz.queryList(PreAttendeeTemplateQueryDto.builder().build());

        List<PreAttendeeTemplateBtachVo> preAttendeeTemplateBtachVoList = new ArrayList<>();
        Map<String, List<PreAttendeeTemplate>> preAttendeeTemplateMap = new HashMap<>();
        if (CollUtil.isNotEmpty(preAttendeeTemplates)) {
            preAttendeeTemplateMap = preAttendeeTemplates.stream().collect(Collectors.groupingBy(PreAttendeeTemplate::getTemplateVersionId));
        }
        List<Map<String, String>> finalDefaultUserList = defaultUserList;
        preAttendeeTemplateMap.forEach((templateVersionId, preAttendeeTemplateList) -> {

            List<PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode> taskCodeAndPeopleList = new ArrayList<>();
            preAttendeeTemplateList.forEach(preAttendeeTemplate -> {
                PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode preAttendeeTemplatetaskCode = new PreAttendeeTemplateBtachVo.PreAttendeeTemplatetaskCode();
                preAttendeeTemplatetaskCode.setTaskCode(preAttendeeTemplate.getTaskCode());
                preAttendeeTemplatetaskCode.setTaskName(preAttendeeTemplate.getTaskName());
                preAttendeeTemplatetaskCode.setResponsiblePersonList(Arrays.stream(preAttendeeTemplate.getResponsiblePersons().split(",")).toList());
                preAttendeeTemplatetaskCode.setResponsiblePersons(preAttendeeTemplate.getResponsiblePersons());
                preAttendeeTemplatetaskCode.setDefaultUserList(finalDefaultUserList);
                taskCodeAndPeopleList.add(preAttendeeTemplatetaskCode);
            });

            preAttendeeTemplateBtachVoList.add(PreAttendeeTemplateBtachVo.builder()
                    .templateVersionId(templateVersionId)
                    .templateVersionName(preAttendeeTemplateList.get(0).getTemplateVersionName())
                    .taskCodeAndPeopleList(taskCodeAndPeopleList).build()
            );
        });



        return preAttendeeTemplateBtachVoList;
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

    /**
     * 产前会议模板查询 列表
     *
     * @param queryPreAttendeeTemplateDto
     * @return
     */
    @Override
    public List<PreAttendeeTemplateViewDto> queryTemplateList(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto) {

        // 获取所有员工信息
        List<Map<String, String>> defaultUserList = getDefaultUserList();

        List<PreAttendeeTemplateViewDto> preAttendeeTemplateViewDtos = new ArrayList<>();
        if (StrUtil.isNotBlank(queryPreAttendeeTemplateDto.getTemplateVersionId())) {
            queryPreAttendeeTemplateDto.setSortColumn("+taskCode");
            List<PreAttendeeTemplate> preAttendeeTemplates = biz.queryList(queryPreAttendeeTemplateDto);
            if (CollUtil.isEmpty(preAttendeeTemplates)) {
                return null;
            }
            preAttendeeTemplateViewDtos = PreAttendeeTemplateMapper.INSTANCE.entityList2ViewDtoList(preAttendeeTemplates).stream()
                    .sorted(Comparator.comparing(PreAttendeeTemplateViewDto::getTaskCode, VersionComparator.INSTANCE))
                    .toList();
            for (PreAttendeeTemplateViewDto preAttendeeTemplateViewDto : preAttendeeTemplateViewDtos) {
                if (StrUtil.isNotBlank(preAttendeeTemplateViewDto.getResponsiblePersons())) {
                    preAttendeeTemplateViewDto.setResponsiblePersonList(Arrays.stream(preAttendeeTemplateViewDto.getResponsiblePersons().split(",")).toList());
                }
                preAttendeeTemplateViewDto.setDefaultUserList(defaultUserList);
            }
        } else {
            // 查询数据字典
            DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.MEETING_DEPTS.getCode()).build();
            queryDto.setSortColumn("+dictSort");
            List<DataDictionaryDetailViewDto> quarterDictList =
                    dictionaryDetailClient.queryList(queryDto);
            for (DataDictionaryDetailViewDto dataDictionaryDetailViewDto : quarterDictList) {
                preAttendeeTemplateViewDtos.add(PreAttendeeTemplateViewDto.builder()
                        .taskCode(dataDictionaryDetailViewDto.getDictCode())
                        .taskName(dataDictionaryDetailViewDto.getDictName())
                        .defaultUserList(defaultUserList)
                        .build());
            }
        }
        return preAttendeeTemplateViewDtos;
    }

    /**
     * 删除产前会议-参会人员模板表
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        UpdateWrapper<PreAttendeeTemplate> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("template_version_id", id);
        updateWrapper.set("del_flag", Boolean.TRUE);
        return biz.update(updateWrapper);
    }
}
