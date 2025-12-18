package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisWagesArticleNoAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisWagesArticleNoModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWagesArticleNoViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisWagesArticleNoBiz;
import com.cnatii.mom.product.dao.ModelAnalysisWagesArticleNoDao;
import com.cnatii.mom.product.entity.ModelAnalysisWagesArticleNo;
import com.cnatii.mom.product.mapper.ModelAnalysisWagesArticleNoMapper;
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
 * 工序工价提交货号记录表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@Service
public class ModelAnalysisWagesArticleNoBizImpl extends ServiceImpl<ModelAnalysisWagesArticleNoDao, ModelAnalysisWagesArticleNo> implements ModelAnalysisWagesArticleNoBiz {

    private final ModelAnalysisWagesArticleNoDao dao;

    @Autowired(required = false)
    public ModelAnalysisWagesArticleNoBizImpl(ModelAnalysisWagesArticleNoDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工序工价提交货号记录表信息
     *
     * @param addModelAnalysisWagesArticleNoDto 新增工序工价提交货号记录表信息
     * @return 新增工序工价提交货号记录表信息
     */
    @Override
    public Boolean add(ModelAnalysisWagesArticleNoAddDto addModelAnalysisWagesArticleNoDto) {
        ModelAnalysisWagesArticleNo info = ModelAnalysisWagesArticleNoMapper.INSTANCE.addDto2Entity(addModelAnalysisWagesArticleNoDto);
        if (addModelAnalysisWagesArticleNoDto.getIsAutoFillSpecial() != null && addModelAnalysisWagesArticleNoDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setSuit(StringUtils.defaultString(info.getSuit()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
        info.setWorkshopNo(StringUtils.defaultString(info.getWorkshopNo()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProduceArticleNo(StringUtils.defaultString(info.getProduceArticleNo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工序工价提交货号记录表信息
     *
     * @param addModelAnalysisWagesArticleNoDtoList 批量新增工序工价提交货号记录表信息
     * @return 批量新增工序工价提交货号记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisWagesArticleNoAddDto> addModelAnalysisWagesArticleNoDtoList) {
        List<ModelAnalysisWagesArticleNo> infoList = ModelAnalysisWagesArticleNoMapper.INSTANCE.addDtoList2Entity(addModelAnalysisWagesArticleNoDtoList);
        if (addModelAnalysisWagesArticleNoDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisWagesArticleNoDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelAnalysisWagesArticleNo info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setSuit(StringUtils.defaultString(info.getSuit()));
            info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
            info.setWorkshopNo(StringUtils.defaultString(info.getWorkshopNo()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProduceArticleNo(StringUtils.defaultString(info.getProduceArticleNo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工序工价提交货号记录表信息
     *
     * @param modifyModelAnalysisWagesArticleNoDto 更新工序工价提交货号记录表信息
     * @return 更新工序工价提交货号记录表信息
     */
    @Override
    public Boolean update(ModelAnalysisWagesArticleNoModifyDto modifyModelAnalysisWagesArticleNoDto) {
        ModelAnalysisWagesArticleNo info = ModelAnalysisWagesArticleNoMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisWagesArticleNoDto);
        if (modifyModelAnalysisWagesArticleNoDto.getIsAutoFillSpecial() != null && modifyModelAnalysisWagesArticleNoDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisWagesArticleNo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisWagesArticleNo::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序工价提交货号记录表信息
     *
     * @param id 工序工价提交货号记录表Id
     * @return 删除工序工价提交货号记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisWagesArticleNo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisWagesArticleNo::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序工价提交货号记录表 信息
     *
     * @param queryModelAnalysisWagesArticleNoDto 查询工序工价提交货号记录表dto
     * @return 工序工价提交货号记录表 信息
     */
    @Override
    public ModelAnalysisWagesArticleNo queryByModel(ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto) {
        QueryWrapper<ModelAnalysisWagesArticleNo> queryWrapper = buildQueryWrapper(queryModelAnalysisWagesArticleNoDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序工价提交货号记录表ID查询工序工价提交货号记录表信息
     *
     * @param id 工序工价提交货号记录表ID
     * @return 根据工序工价提交货号记录表ID查询工序工价提交货号记录表信息
     */
    @Override
    public ModelAnalysisWagesArticleNo queryById(String id) {
        QueryWrapper<ModelAnalysisWagesArticleNo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisWagesArticleNo::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序工价提交货号记录表列表（不分页）
     *
     * @param queryModelAnalysisWagesArticleNoDto 查询工序工价提交货号记录表dto
     * @return 工序工价提交货号记录表列表
     */
    @Override
    public List<ModelAnalysisWagesArticleNo> queryList(ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto) {

        // 1、查询工序工价提交货号记录表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisWagesArticleNoDto));
    }


    /**
     * 分页查询工序工价提交货号记录表列表
     *
     * @param queryModelAnalysisWagesArticleNoDto 查询工序工价提交货号记录表dto
     * @return 工序工价提交货号记录表列表
     */
    @Override
    public PageInfo<ModelAnalysisWagesArticleNoViewDto> queryModelAnalysisWagesArticleNoPage(ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto) {
        if (queryModelAnalysisWagesArticleNoDto.getIndex() != null && queryModelAnalysisWagesArticleNoDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisWagesArticleNoDto.getIndex(), queryModelAnalysisWagesArticleNoDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序工价提交货号记录表列表信息
        List<ModelAnalysisWagesArticleNo> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisWagesArticleNoDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisWagesArticleNo> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisWagesArticleNoMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序工价提交货号记录表条件信息
     *
     * @param queryModelAnalysisWagesArticleNoDto 查询工序工价提交货号记录表dto
     * @return 查询工序工价提交货号记录表条件
     */
    private QueryWrapper<ModelAnalysisWagesArticleNo> buildQueryWrapper(ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisWagesArticleNoDto);
    }
}
