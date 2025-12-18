package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisVersionAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisVersionModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisVersionQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisVersionViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisVersionBiz;
import com.cnatii.mom.product.dao.ModelAnalysisVersionDao;
import com.cnatii.mom.product.entity.ModelAnalysisVersion;
import com.cnatii.mom.product.mapper.ModelAnalysisVersionMapper;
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
 * 款式分析版本表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@Service
public class ModelAnalysisVersionBizImpl extends ServiceImpl<ModelAnalysisVersionDao, ModelAnalysisVersion> implements ModelAnalysisVersionBiz {

    private final ModelAnalysisVersionDao dao;

    @Autowired(required = false)
    public ModelAnalysisVersionBizImpl(ModelAnalysisVersionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式分析版本表信息
     *
     * @param addModelAnalysisVersionDto 新增款式分析版本表信息
     * @return 新增款式分析版本表信息
     */
    @Override
    public Boolean add(ModelAnalysisVersionAddDto addModelAnalysisVersionDto) {
        ModelAnalysisVersion info = ModelAnalysisVersionMapper.INSTANCE.addDto2Entity(addModelAnalysisVersionDto);
        if (addModelAnalysisVersionDto.getIsAutoFillSpecial() != null && addModelAnalysisVersionDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setProduceArticleNo(StringUtils.defaultString(info.getProduceArticleNo()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式分析版本表信息
     *
     * @param addModelAnalysisVersionDtoList 批量新增款式分析版本表信息
     * @return 批量新增款式分析版本表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisVersionAddDto> addModelAnalysisVersionDtoList) {
        List<ModelAnalysisVersion> infoList = ModelAnalysisVersionMapper.INSTANCE.addDtoList2Entity(addModelAnalysisVersionDtoList);
        if (addModelAnalysisVersionDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisVersionDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelAnalysisVersion info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setProduceArticleNo(StringUtils.defaultString(info.getProduceArticleNo()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式分析版本表信息
     *
     * @param modifyModelAnalysisVersionDto 更新款式分析版本表信息
     * @return 更新款式分析版本表信息
     */
    @Override
    public Boolean update(ModelAnalysisVersionModifyDto modifyModelAnalysisVersionDto) {
        ModelAnalysisVersion info = ModelAnalysisVersionMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisVersionDto);
        if (modifyModelAnalysisVersionDto.getIsAutoFillSpecial() != null && modifyModelAnalysisVersionDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisVersion> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisVersion::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式分析版本表信息
     *
     * @param id 款式分析版本表Id
     * @return 删除款式分析版本表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisVersion> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisVersion::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式分析版本表 信息
     *
     * @param queryModelAnalysisVersionDto 查询款式分析版本表dto
     * @return 款式分析版本表 信息
     */
    @Override
    public ModelAnalysisVersion queryByModel(ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto) {
        QueryWrapper<ModelAnalysisVersion> queryWrapper = buildQueryWrapper(queryModelAnalysisVersionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式分析版本表ID查询款式分析版本表信息
     *
     * @param id 款式分析版本表ID
     * @return 根据款式分析版本表ID查询款式分析版本表信息
     */
    @Override
    public ModelAnalysisVersion queryById(String id) {
        QueryWrapper<ModelAnalysisVersion> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisVersion::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式分析版本表列表（不分页）
     *
     * @param queryModelAnalysisVersionDto 查询款式分析版本表dto
     * @return 款式分析版本表列表
     */
    @Override
    public List<ModelAnalysisVersion> queryList(ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto) {

        // 1、查询款式分析版本表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisVersionDto));
    }


    /**
     * 分页查询款式分析版本表列表
     *
     * @param queryModelAnalysisVersionDto 查询款式分析版本表dto
     * @return 款式分析版本表列表
     */
    @Override
    public PageInfo<ModelAnalysisVersionViewDto> queryModelAnalysisVersionPage(ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto) {
        if (queryModelAnalysisVersionDto.getIndex() != null && queryModelAnalysisVersionDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisVersionDto.getIndex(), queryModelAnalysisVersionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式分析版本表列表信息
        List<ModelAnalysisVersion> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisVersionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisVersion> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisVersionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式分析版本表条件信息
     *
     * @param queryModelAnalysisVersionDto 查询款式分析版本表dto
     * @return 查询款式分析版本表条件
     */
    private QueryWrapper<ModelAnalysisVersion> buildQueryWrapper(ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisVersionDto);
    }
}
