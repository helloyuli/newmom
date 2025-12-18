package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisOperateAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisOperateAuditBiz;
import com.cnatii.mom.product.dao.ModelAnalysisOperateAuditDao;
import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;
import com.cnatii.mom.product.mapper.ModelAnalysisOperateAuditMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@Service
public class ModelAnalysisOperateAuditBizImpl extends ServiceImpl<ModelAnalysisOperateAuditDao, ModelAnalysisOperateAudit> implements ModelAnalysisOperateAuditBiz {

    private final ModelAnalysisOperateAuditDao dao;

    @Autowired(required = false)
    public ModelAnalysisOperateAuditBizImpl(ModelAnalysisOperateAuditDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addModelAnalysisOperateAuditDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(ModelAnalysisOperateAuditAddDto addModelAnalysisOperateAuditDto) {
        ModelAnalysisOperateAudit info = ModelAnalysisOperateAuditMapper.INSTANCE.addDto2Entity(addModelAnalysisOperateAuditDto);
        if (addModelAnalysisOperateAuditDto.getIsAutoFillSpecial() != null && addModelAnalysisOperateAuditDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelAnalysisOperateAuditDto.getIsAutoFill() != null && addModelAnalysisOperateAuditDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setAuditPerson(StringUtils.defaultString(info.getAuditPerson()));
        info.setAuditPersonName(StringUtils.defaultString(info.getAuditPersonName()));
        info.setCreateName(StringUtils.defaultString(info.getCreateName()));
        info.setUpdater(StringUtils.defaultString(info.getUpdater()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addModelAnalysisOperateAuditDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisOperateAuditAddDto> addModelAnalysisOperateAuditDtoList) {
        List<ModelAnalysisOperateAudit> infoList = ModelAnalysisOperateAuditMapper.INSTANCE.addDtoList2Entity(addModelAnalysisOperateAuditDtoList);
        if (addModelAnalysisOperateAuditDtoList.get(0).getIsAutoFill() != null && addModelAnalysisOperateAuditDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelAnalysisOperateAuditDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisOperateAuditDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelAnalysisOperateAudit info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setAuditPerson(StringUtils.defaultString(info.getAuditPerson()));
            info.setAuditPersonName(StringUtils.defaultString(info.getAuditPersonName()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyModelAnalysisOperateAuditDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(ModelAnalysisOperateAuditModifyDto modifyModelAnalysisOperateAuditDto) {
        ModelAnalysisOperateAudit info = ModelAnalysisOperateAuditMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisOperateAuditDto);
        if (modifyModelAnalysisOperateAuditDto.getIsAutoFillSpecial() != null && modifyModelAnalysisOperateAuditDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelAnalysisOperateAuditDto.getIsAutoFill() != null && modifyModelAnalysisOperateAuditDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisOperateAudit> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisOperateAudit::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisOperateAudit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisOperateAudit::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return 信息
     */
    @Override
    public ModelAnalysisOperateAudit queryByModel(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto) {
        QueryWrapper<ModelAnalysisOperateAudit> queryWrapper = buildQueryWrapper(queryModelAnalysisOperateAuditDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public ModelAnalysisOperateAudit queryById(String id) {
        QueryWrapper<ModelAnalysisOperateAudit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisOperateAudit::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return 列表
     */
    @Override
    public List<ModelAnalysisOperateAudit> queryList(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisOperateAuditDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<ModelAnalysisOperateAuditViewDto> queryModelAnalysisOperateAuditPage(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto) {
        if (queryModelAnalysisOperateAuditDto.getIndex() != null && queryModelAnalysisOperateAuditDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisOperateAuditDto.getIndex(), queryModelAnalysisOperateAuditDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<ModelAnalysisOperateAudit> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisOperateAuditDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisOperateAudit> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisOperateAuditMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<ModelAnalysisOperateAudit> buildQueryWrapper(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisOperateAuditDto);
    }
}
