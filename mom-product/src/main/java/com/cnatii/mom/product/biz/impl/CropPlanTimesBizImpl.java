package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.product.biz.CropPlanTimesBiz;
import com.cnatii.mom.product.dao.CropPlanTimesDao;
import com.cnatii.mom.product.entity.CropPlanTimes;
import com.cnatii.mom.product.mapper.CropPlanTimesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Service
public class CropPlanTimesBizImpl extends ServiceImpl<CropPlanTimesDao, CropPlanTimes> implements CropPlanTimesBiz {

    private final CropPlanTimesDao dao;

    @Autowired(required = false)
    public CropPlanTimesBizImpl(CropPlanTimesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪计划裁次表信息
     *
     * @param addCropPlanTimesDto 新增裁剪计划裁次表信息
     * @return 新增裁剪计划裁次表信息
     */
    @Override
    public String add(ProductCropPlanTimesAddDto addCropPlanTimesDto) {
        CropPlanTimes info = CropPlanTimesMapper.INSTANCE.addDto2Entity(addCropPlanTimesDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
//        info.setCropInstructFormCode(StringUtils.defaultString(info.getCropInstructFormCode()));
//        info.setCropInstructFormSort(StringUtils.defaultString(info.getCropInstructFormSort()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增裁剪计划裁次表信息
     *
     * @param addCropPlanTimesDtoList 批量新增裁剪计划裁次表信息
     * @return 批量新增裁剪计划裁次表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductCropPlanTimesAddDto> addCropPlanTimesDtoList) {
        List<CropPlanTimes> infoList = CropPlanTimesMapper.INSTANCE.addDtoList2Entity(addCropPlanTimesDtoList);

        int size = infoList.size();
        int count = 0;
        for (CropPlanTimes info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪计划裁次表信息
     *
     * @param modifyCropPlanTimesDto 更新裁剪计划裁次表信息
     * @return 更新裁剪计划裁次表信息
     */
    @Override
    public Boolean update(ProductCropPlanTimesModifyDto modifyCropPlanTimesDto) {
        CropPlanTimes info = CropPlanTimesMapper.INSTANCE.modifyDto2Entity(modifyCropPlanTimesDto);

        UpdateWrapper<CropPlanTimes> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CropPlanTimes::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪计划裁次表信息
     *
     * @param id 裁剪计划裁次表Id
     * @return 删除裁剪计划裁次表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CropPlanTimes> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropPlanTimes::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪计划裁次表 信息
     *
     * @param queryCropPlanTimesDto 查询裁剪计划裁次表dto
     * @return 裁剪计划裁次表 信息
     */
    @Override
    public CropPlanTimes queryByModel(ProductCropPlanTimesQueryDto queryCropPlanTimesDto) {
        QueryWrapper<CropPlanTimes> queryWrapper = buildQueryWrapper(queryCropPlanTimesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪计划裁次表ID查询裁剪计划裁次表信息
     *
     * @param id 裁剪计划裁次表ID
     * @return 根据裁剪计划裁次表ID查询裁剪计划裁次表信息
     */
    @Override
    public CropPlanTimes queryById(String id) {
        QueryWrapper<CropPlanTimes> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropPlanTimes::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪计划裁次表列表（不分页）
     *
     * @param queryCropPlanTimesDto 查询裁剪计划裁次表dto
     * @return 裁剪计划裁次表列表
     */
    @Override
    public List<CropPlanTimes> queryList(ProductCropPlanTimesQueryDto queryCropPlanTimesDto) {

        // 1、查询裁剪计划裁次表列表信息
        return dao.selectList(buildQueryWrapper(queryCropPlanTimesDto));
    }


    /**
     * 分页查询裁剪计划裁次表列表
     *
     * @param queryCropPlanTimesDto 查询裁剪计划裁次表dto
     * @return 裁剪计划裁次表列表
     */
    @Override
    public PageInfo<ProductCropPlanTimesViewDto> queryCropPlanTimesPage(ProductCropPlanTimesQueryDto queryCropPlanTimesDto) {
        if (queryCropPlanTimesDto.getIndex() != null && queryCropPlanTimesDto.getSize() != null) {
            PageHelper.startPage(queryCropPlanTimesDto.getIndex(), queryCropPlanTimesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪计划裁次表列表信息
        List<CropPlanTimes> infoList = dao.selectList(buildQueryWrapper(queryCropPlanTimesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CropPlanTimes> srcPageInfo = new PageInfo<>(infoList);

        return CropPlanTimesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪计划裁次表条件信息
     *
     * @param queryCropPlanTimesDto 查询裁剪计划裁次表dto
     * @return 查询裁剪计划裁次表条件
     */
    private QueryWrapper<CropPlanTimes> buildQueryWrapper(ProductCropPlanTimesQueryDto queryCropPlanTimesDto) {
        QueryWrapper<CropPlanTimes> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryCropPlanTimesDto);

        if (CollUtil.isNotEmpty(queryCropPlanTimesDto.getSelectColumns())) {
            queryWrapper.select(queryCropPlanTimesDto.getSelectColumns());
        }
        //因为下面分组原因，这边排序就按照状态排序了
        if (queryCropPlanTimesDto.getSortStatus() == null || queryCropPlanTimesDto.getSortStatus()) {
            queryWrapper.orderByDesc("id");
        }


        if (CollUtil.isNotEmpty(queryCropPlanTimesDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryCropPlanTimesDto.getGroupByColumns());
        }
        return queryWrapper;
    }
}
