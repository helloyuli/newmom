package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleAuditHisAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleAuditHisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleAuditHisViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisArticleAuditHisBiz;
import com.cnatii.mom.product.dao.ModelAnalysisArticleAuditHisDao;
import com.cnatii.mom.product.entity.ModelAnalysisArticleAuditHis;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleAuditHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工价审核记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@Service
public class ModelAnalysisArticleAuditHisBizImpl extends ServiceImpl<ModelAnalysisArticleAuditHisDao, ModelAnalysisArticleAuditHis> implements ModelAnalysisArticleAuditHisBiz {

    private final ModelAnalysisArticleAuditHisDao dao;

    @Autowired(required = false)
    public ModelAnalysisArticleAuditHisBizImpl(ModelAnalysisArticleAuditHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工价审核记录表信息
     *
     * @param addModelAnalysisArticleAuditHisDto 新增工价审核记录表信息
     * @return 新增工价审核记录表信息
     */
    @Override
    public Boolean add(ModelAnalysisArticleAuditHisAddDto addModelAnalysisArticleAuditHisDto) {
        ModelAnalysisArticleAuditHis info = ModelAnalysisArticleAuditHisMapper.INSTANCE.addDto2Entity(addModelAnalysisArticleAuditHisDto);
        if (addModelAnalysisArticleAuditHisDto.getIsAutoFillSpecial() != null && addModelAnalysisArticleAuditHisDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelAnalysisArticleAuditHisDto.getIsAutoFill() != null && addModelAnalysisArticleAuditHisDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setArticleStatusId(StringUtils.defaultString(info.getArticleStatusId()));
        info.setCreateJobPerson(StringUtils.defaultString(info.getCreateJobPerson()));
        info.setCreateJobPersonName(StringUtils.defaultString(info.getCreateJobPersonName()));
        info.setAuditPerson(StringUtils.defaultString(info.getAuditPerson()));
        info.setAuditPersonName(StringUtils.defaultString(info.getAuditPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工价审核记录表信息
     *
     * @param addModelAnalysisArticleAuditHisDtoList 批量新增工价审核记录表信息
     * @return 批量新增工价审核记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisArticleAuditHisAddDto> addModelAnalysisArticleAuditHisDtoList) {
        List<ModelAnalysisArticleAuditHis> infoList = ModelAnalysisArticleAuditHisMapper.INSTANCE.addDtoList2Entity(addModelAnalysisArticleAuditHisDtoList);
        if (addModelAnalysisArticleAuditHisDtoList.get(0).getIsAutoFill() != null && addModelAnalysisArticleAuditHisDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelAnalysisArticleAuditHisDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisArticleAuditHisDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelAnalysisArticleAuditHis info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setArticleStatusId(StringUtils.defaultString(info.getArticleStatusId()));
            info.setCreateJobPerson(StringUtils.defaultString(info.getCreateJobPerson()));
            info.setCreateJobPersonName(StringUtils.defaultString(info.getCreateJobPersonName()));
            info.setAuditPerson(StringUtils.defaultString(info.getAuditPerson()));
            info.setAuditPersonName(StringUtils.defaultString(info.getAuditPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工价审核记录表信息
     *
     * @param modifyModelAnalysisArticleAuditHisDto 更新工价审核记录表信息
     * @return 更新工价审核记录表信息
     */
    @Override
    public Boolean update(ModelAnalysisArticleAuditHisModifyDto modifyModelAnalysisArticleAuditHisDto) {
        ModelAnalysisArticleAuditHis info = ModelAnalysisArticleAuditHisMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisArticleAuditHisDto);
        if (modifyModelAnalysisArticleAuditHisDto.getIsAutoFillSpecial() != null && modifyModelAnalysisArticleAuditHisDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelAnalysisArticleAuditHisDto.getIsAutoFill() != null && modifyModelAnalysisArticleAuditHisDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisArticleAuditHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisArticleAuditHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工价审核记录表信息
     *
     * @param id 工价审核记录表Id
     * @return 删除工价审核记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisArticleAuditHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisArticleAuditHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工价审核记录表 信息
     *
     * @param queryModelAnalysisArticleAuditHisDto 查询工价审核记录表dto
     * @return 工价审核记录表 信息
     */
    @Override
    public ModelAnalysisArticleAuditHis queryByModel(ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto) {
        QueryWrapper<ModelAnalysisArticleAuditHis> queryWrapper = buildQueryWrapper(queryModelAnalysisArticleAuditHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工价审核记录表ID查询工价审核记录表信息
     *
     * @param id 工价审核记录表ID
     * @return 根据工价审核记录表ID查询工价审核记录表信息
     */
    @Override
    public ModelAnalysisArticleAuditHis queryById(String id) {
        QueryWrapper<ModelAnalysisArticleAuditHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisArticleAuditHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工价审核记录表列表（不分页）
     *
     * @param queryModelAnalysisArticleAuditHisDto 查询工价审核记录表dto
     * @return 工价审核记录表列表
     */
    @Override
    public List<ModelAnalysisArticleAuditHis> queryList(ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto) {

        // 1、查询工价审核记录表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisArticleAuditHisDto));
    }


    /**
     * 分页查询工价审核记录表列表
     *
     * @param queryModelAnalysisArticleAuditHisDto 查询工价审核记录表dto
     * @return 工价审核记录表列表
     */
    @Override
    public PageInfo<ModelAnalysisArticleAuditHisViewDto> queryModelAnalysisArticleAuditHisPage(ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto) {
        if (queryModelAnalysisArticleAuditHisDto.getIndex() != null && queryModelAnalysisArticleAuditHisDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisArticleAuditHisDto.getIndex(), queryModelAnalysisArticleAuditHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工价审核记录表列表信息
        List<ModelAnalysisArticleAuditHis> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisArticleAuditHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisArticleAuditHis> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisArticleAuditHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工价审核记录表条件信息
     *
     * @param queryModelAnalysisArticleAuditHisDto 查询工价审核记录表dto
     * @return 查询工价审核记录表条件
     */
    private QueryWrapper<ModelAnalysisArticleAuditHis> buildQueryWrapper(ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisArticleAuditHisDto);
    }
}
