package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingDetailViewDto;
import com.cnatii.mom.pdm.biz.ModelPlushFillingDetailBiz;
import com.cnatii.mom.pdm.dao.ModelPlushFillingDetailDao;
import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式详情充绒明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Service
public class ModelPlushFillingDetailBizImpl extends ServiceImpl<ModelPlushFillingDetailDao, ModelPlushFillingDetail> implements ModelPlushFillingDetailBiz {

    private final ModelPlushFillingDetailDao dao;

    @Autowired(required = false)
    public ModelPlushFillingDetailBizImpl(ModelPlushFillingDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式详情充绒明细表信息
     *
     * @param addModelPlushFillingDetailDto 新增款式详情充绒明细表信息
     * @return 新增款式详情充绒明细表信息
     */
    @Override
    public Boolean add(ModelPlushFillingDetailAddDto addModelPlushFillingDetailDto) {
        ModelPlushFillingDetail info = ModelPlushFillingDetailMapper.INSTANCE.addDto2Entity(addModelPlushFillingDetailDto);
        if (addModelPlushFillingDetailDto.getIsAutoFillSpecial() != null && addModelPlushFillingDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelPlushFillingDetailDto.getIsAutoFill() != null && addModelPlushFillingDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlushFillingId(StringUtils.defaultString(info.getPlushFillingId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));
        info.setMeasureData(StringUtils.defaultString(info.getMeasureData()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式详情充绒明细表信息
     *
     * @param addModelPlushFillingDetailDtoList 批量新增款式详情充绒明细表信息
     * @return 批量新增款式详情充绒明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailDtoList) {
        List<ModelPlushFillingDetail> infoList = ModelPlushFillingDetailMapper.INSTANCE.addDtoList2Entity(addModelPlushFillingDetailDtoList);
        if (addModelPlushFillingDetailDtoList.get(0).getIsAutoFill() != null && addModelPlushFillingDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelPlushFillingDetailDtoList.get(0).getIsAutoFillSpecial() != null && addModelPlushFillingDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelPlushFillingDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlushFillingId(StringUtils.defaultString(info.getPlushFillingId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));
            info.setMeasureData(StringUtils.defaultString(info.getMeasureData()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式详情充绒明细表信息
     *
     * @param modifyModelPlushFillingDetailDto 更新款式详情充绒明细表信息
     * @return 更新款式详情充绒明细表信息
     */
    @Override
    public Boolean update(ModelPlushFillingDetailModifyDto modifyModelPlushFillingDetailDto) {
        ModelPlushFillingDetail info = ModelPlushFillingDetailMapper.INSTANCE.modifyDto2Entity(modifyModelPlushFillingDetailDto);
        if (modifyModelPlushFillingDetailDto.getIsAutoFillSpecial() != null && modifyModelPlushFillingDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelPlushFillingDetailDto.getIsAutoFill() != null && modifyModelPlushFillingDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelPlushFillingDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelPlushFillingDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式详情充绒明细表信息
     *
     * @param id 款式详情充绒明细表Id
     * @return 删除款式详情充绒明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelPlushFillingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPlushFillingDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式详情充绒明细表 信息
     *
     * @param queryModelPlushFillingDetailDto 查询款式详情充绒明细表dto
     * @return 款式详情充绒明细表 信息
     */
    @Override
    public ModelPlushFillingDetail queryByModel(ModelPlushFillingDetailQueryDto queryModelPlushFillingDetailDto) {
        QueryWrapper<ModelPlushFillingDetail> queryWrapper = buildQueryWrapper(queryModelPlushFillingDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式详情充绒明细表ID查询款式详情充绒明细表信息
     *
     * @param id 款式详情充绒明细表ID
     * @return 根据款式详情充绒明细表ID查询款式详情充绒明细表信息
     */
    @Override
    public ModelPlushFillingDetail queryById(String id) {
        QueryWrapper<ModelPlushFillingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPlushFillingDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式详情充绒明细表列表（不分页）
     *
     * @param queryModelPlushFillingDetailDto 查询款式详情充绒明细表dto
     * @return 款式详情充绒明细表列表
     */
    @Override
    public List<ModelPlushFillingDetail> queryList(ModelPlushFillingDetailQueryDto queryModelPlushFillingDetailDto) {

        // 1、查询款式详情充绒明细表列表信息
        return dao.selectList(buildQueryWrapper(queryModelPlushFillingDetailDto));
    }


    /**
     * 分页查询款式详情充绒明细表列表
     *
     * @param queryModelPlushFillingDetailDto 查询款式详情充绒明细表dto
     * @return 款式详情充绒明细表列表
     */
    @Override
    public PageInfo<ModelPlushFillingDetailViewDto> queryModelPlushFillingDetailPage(ModelPlushFillingDetailQueryDto queryModelPlushFillingDetailDto) {
        if (queryModelPlushFillingDetailDto.getIndex() != null && queryModelPlushFillingDetailDto.getSize() != null) {
            PageHelper.startPage(queryModelPlushFillingDetailDto.getIndex(), queryModelPlushFillingDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式详情充绒明细表列表信息
        List<ModelPlushFillingDetail> infoList = dao.selectList(buildQueryWrapper(queryModelPlushFillingDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelPlushFillingDetail> srcPageInfo = new PageInfo<>(infoList);

        return ModelPlushFillingDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式详情充绒明细表条件信息
     *
     * @param queryModelPlushFillingDetailDto 查询款式详情充绒明细表dto
     * @return 查询款式详情充绒明细表条件
     */
    private QueryWrapper<ModelPlushFillingDetail> buildQueryWrapper(ModelPlushFillingDetailQueryDto queryModelPlushFillingDetailDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelPlushFillingDetailDto);
    }
}
