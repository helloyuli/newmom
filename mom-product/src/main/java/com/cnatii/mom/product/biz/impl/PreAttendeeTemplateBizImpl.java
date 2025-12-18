package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PreAttendeeTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.PreAttendeeTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.PreAttendeeTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.PreAttendeeTemplateViewDto;
import com.cnatii.mom.product.biz.PreAttendeeTemplateBiz;
import com.cnatii.mom.product.dao.PreAttendeeTemplateDao;
import com.cnatii.mom.product.entity.PreAttendeeTemplate;
import com.cnatii.mom.product.mapper.PreAttendeeTemplateMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前会议-参会人员模板表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Service
public class PreAttendeeTemplateBizImpl extends ServiceImpl<PreAttendeeTemplateDao, PreAttendeeTemplate> implements PreAttendeeTemplateBiz {

    private final PreAttendeeTemplateDao dao;

    @Autowired(required = false)
    public PreAttendeeTemplateBizImpl(PreAttendeeTemplateDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前会议-参会人员模板表信息
     *
     * @param addPreAttendeeTemplateDto 新增产前会议-参会人员模板表信息
     * @return 新增产前会议-参会人员模板表信息
     */
    @Override
    public Boolean add(PreAttendeeTemplateAddDto addPreAttendeeTemplateDto) {
        PreAttendeeTemplate info = PreAttendeeTemplateMapper.INSTANCE.addDto2Entity(addPreAttendeeTemplateDto);
        if (addPreAttendeeTemplateDto.getIsAutoFillSpecial() != null && addPreAttendeeTemplateDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTemplateVersionId(StringUtils.defaultString(info.getTemplateVersionId()));
        info.setTemplateVersionName(StringUtils.defaultString(info.getTemplateVersionName()));
        info.setTaskCode(StringUtils.defaultString(info.getTaskCode()));
        info.setTaskName(StringUtils.defaultString(info.getTaskName()));
        info.setResponsiblePersons(StringUtils.defaultString(info.getResponsiblePersons()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前会议-参会人员模板表信息
     *
     * @param addPreAttendeeTemplateDtoList 批量新增产前会议-参会人员模板表信息
     * @return 批量新增产前会议-参会人员模板表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PreAttendeeTemplateAddDto> addPreAttendeeTemplateDtoList) {
        List<PreAttendeeTemplate> infoList = PreAttendeeTemplateMapper.INSTANCE.addDtoList2Entity(addPreAttendeeTemplateDtoList);
        if (addPreAttendeeTemplateDtoList.get(0).getIsAutoFillSpecial() != null && addPreAttendeeTemplateDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PreAttendeeTemplate info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTemplateVersionId(StringUtils.defaultString(info.getTemplateVersionId()));
            info.setTemplateVersionName(StringUtils.defaultString(info.getTemplateVersionName()));
            info.setTaskCode(StringUtils.defaultString(info.getTaskCode()));
            info.setTaskName(StringUtils.defaultString(info.getTaskName()));
            info.setResponsiblePersons(StringUtils.defaultString(info.getResponsiblePersons()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前会议-参会人员模板表信息
     *
     * @param modifyPreAttendeeTemplateDto 更新产前会议-参会人员模板表信息
     * @return 更新产前会议-参会人员模板表信息
     */
    @Override
    public Boolean update(PreAttendeeTemplateModifyDto modifyPreAttendeeTemplateDto) {
        PreAttendeeTemplate info = PreAttendeeTemplateMapper.INSTANCE.modifyDto2Entity(modifyPreAttendeeTemplateDto);
        if (modifyPreAttendeeTemplateDto.getIsAutoFillSpecial() != null && modifyPreAttendeeTemplateDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PreAttendeeTemplate> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PreAttendeeTemplate::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前会议-参会人员模板表信息
     *
     * @param id 产前会议-参会人员模板表Id
     * @return 删除产前会议-参会人员模板表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PreAttendeeTemplate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreAttendeeTemplate::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前会议-参会人员模板表 信息
     *
     * @param queryPreAttendeeTemplateDto 查询产前会议-参会人员模板表dto
     * @return 产前会议-参会人员模板表 信息
     */
    @Override
    public PreAttendeeTemplate queryByModel(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto) {
        QueryWrapper<PreAttendeeTemplate> queryWrapper = buildQueryWrapper(queryPreAttendeeTemplateDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前会议-参会人员模板表ID查询产前会议-参会人员模板表信息
     *
     * @param id 产前会议-参会人员模板表ID
     * @return 根据产前会议-参会人员模板表ID查询产前会议-参会人员模板表信息
     */
    @Override
    public PreAttendeeTemplate queryById(String id) {
        QueryWrapper<PreAttendeeTemplate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreAttendeeTemplate::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前会议-参会人员模板表列表（不分页）
     *
     * @param queryPreAttendeeTemplateDto 查询产前会议-参会人员模板表dto
     * @return 产前会议-参会人员模板表列表
     */
    @Override
    public List<PreAttendeeTemplate> queryList(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto) {

        // 1、查询产前会议-参会人员模板表列表信息
        return dao.selectList(buildQueryWrapper(queryPreAttendeeTemplateDto));
    }


    /**
     * 分页查询产前会议-参会人员模板表列表
     *
     * @param queryPreAttendeeTemplateDto 查询产前会议-参会人员模板表dto
     * @return 产前会议-参会人员模板表列表
     */
    @Override
    public PageInfo<PreAttendeeTemplateViewDto> queryPreAttendeeTemplatePage(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto) {
        if (queryPreAttendeeTemplateDto.getIndex() != null && queryPreAttendeeTemplateDto.getSize() != null) {
            PageHelper.startPage(queryPreAttendeeTemplateDto.getIndex(), queryPreAttendeeTemplateDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前会议-参会人员模板表列表信息
        List<PreAttendeeTemplate> infoList = dao.selectList(buildQueryWrapper(queryPreAttendeeTemplateDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreAttendeeTemplate> srcPageInfo = new PageInfo<>(infoList);

        return PreAttendeeTemplateMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前会议-参会人员模板表条件信息
     *
     * @param queryPreAttendeeTemplateDto 查询产前会议-参会人员模板表dto
     * @return 查询产前会议-参会人员模板表条件
     */
    private QueryWrapper<PreAttendeeTemplate> buildQueryWrapper(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto) {

        QueryWrapper<PreAttendeeTemplate> objectQueryWrapper = QueryWrapperUtil.buildQueryWrapper(queryPreAttendeeTemplateDto);
        if (CollUtil.isNotEmpty(queryPreAttendeeTemplateDto.getSelectColumns())){
            objectQueryWrapper.select(queryPreAttendeeTemplateDto.getSelectColumns());
        }
        if (CollUtil.isNotEmpty(queryPreAttendeeTemplateDto.getGroupByColumns())){
            objectQueryWrapper.groupBy(queryPreAttendeeTemplateDto.getGroupByColumns());
        }
        return objectQueryWrapper;
    }
}
