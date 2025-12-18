package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchBiz;
import com.cnatii.mom.product.dao.ModelAnalysisDispatchDao;
import com.cnatii.mom.product.entity.ModelAnalysisDispatch;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchMapper;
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
 * 工序派工货号表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Service
public class ModelAnalysisDispatchBizImpl extends ServiceImpl<ModelAnalysisDispatchDao, ModelAnalysisDispatch> implements ModelAnalysisDispatchBiz {

    private final ModelAnalysisDispatchDao dao;

    @Autowired(required = false)
    public ModelAnalysisDispatchBizImpl(ModelAnalysisDispatchDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工序派工货号表信息
     *
     * @param addModelAnalysisDispatchDto 新增工序派工货号表信息
     * @return 新增工序派工货号表信息
     */
    @Override
    public Boolean add(ModelAnalysisDispatchAddDto addModelAnalysisDispatchDto) {
        ModelAnalysisDispatch info = ModelAnalysisDispatchMapper.INSTANCE.addDto2Entity(addModelAnalysisDispatchDto);
        if (addModelAnalysisDispatchDto.getIsAutoFillSpecial() != null && addModelAnalysisDispatchDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
        info.setStageCode(StringUtils.defaultString(info.getStageCode()));
        info.setStageName(StringUtils.defaultString(info.getStageName()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工序派工货号表信息
     *
     * @param addModelAnalysisDispatchDtoList 批量新增工序派工货号表信息
     * @return 批量新增工序派工货号表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisDispatchAddDto> addModelAnalysisDispatchDtoList) {
        List<ModelAnalysisDispatch> infoList = ModelAnalysisDispatchMapper.INSTANCE.addDtoList2Entity(addModelAnalysisDispatchDtoList);
        if (addModelAnalysisDispatchDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisDispatchDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelAnalysisDispatch info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
            info.setStageCode(StringUtils.defaultString(info.getStageCode()));
            info.setStageName(StringUtils.defaultString(info.getStageName()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工序派工货号表信息
     *
     * @param modifyModelAnalysisDispatchDto 更新工序派工货号表信息
     * @return 更新工序派工货号表信息
     */
    @Override
    public Boolean update(ModelAnalysisDispatchModifyDto modifyModelAnalysisDispatchDto) {
        ModelAnalysisDispatch info = ModelAnalysisDispatchMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisDispatchDto);
        if (modifyModelAnalysisDispatchDto.getIsAutoFillSpecial() != null && modifyModelAnalysisDispatchDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisDispatch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisDispatch::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序派工货号表信息
     *
     * @param id 工序派工货号表Id
     * @return 删除工序派工货号表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisDispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisDispatch::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序派工货号表 信息
     *
     * @param queryModelAnalysisDispatchDto 查询工序派工货号表dto
     * @return 工序派工货号表 信息
     */
    @Override
    public ModelAnalysisDispatch queryByModel(ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto) {
        QueryWrapper<ModelAnalysisDispatch> queryWrapper = buildQueryWrapper(queryModelAnalysisDispatchDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序派工货号表ID查询工序派工货号表信息
     *
     * @param id 工序派工货号表ID
     * @return 根据工序派工货号表ID查询工序派工货号表信息
     */
    @Override
    public ModelAnalysisDispatch queryById(String id) {
        QueryWrapper<ModelAnalysisDispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisDispatch::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序派工货号表列表（不分页）
     *
     * @param queryModelAnalysisDispatchDto 查询工序派工货号表dto
     * @return 工序派工货号表列表
     */
    @Override
    public List<ModelAnalysisDispatch> queryList(ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto) {

        // 1、查询工序派工货号表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisDispatchDto));
    }


    /**
     * 分页查询工序派工货号表列表
     *
     * @param queryModelAnalysisDispatchDto 查询工序派工货号表dto
     * @return 工序派工货号表列表
     */
    @Override
    public PageInfo<ModelAnalysisDispatchViewDto> queryModelAnalysisDispatchPage(ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto) {
        if (queryModelAnalysisDispatchDto.getIndex() != null && queryModelAnalysisDispatchDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisDispatchDto.getIndex(), queryModelAnalysisDispatchDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序派工货号表列表信息
        List<ModelAnalysisDispatch> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisDispatchDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisDispatch> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisDispatchMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序派工货号表条件信息
     *
     * @param queryModelAnalysisDispatchDto 查询工序派工货号表dto
     * @return 查询工序派工货号表条件
     */
    private QueryWrapper<ModelAnalysisDispatch> buildQueryWrapper(ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisDispatchDto);
    }
}
