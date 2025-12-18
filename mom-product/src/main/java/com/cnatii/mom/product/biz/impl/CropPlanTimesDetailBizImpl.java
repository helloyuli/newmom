package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.product.biz.CropPlanTimesDetailBiz;
import com.cnatii.mom.product.dao.CropPlanTimesDetailDao;
import com.cnatii.mom.product.entity.CropPlanTimesDetail;
import com.cnatii.mom.product.mapper.CropPlanTimesDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Service
public class CropPlanTimesDetailBizImpl extends ServiceImpl<CropPlanTimesDetailDao, CropPlanTimesDetail> implements CropPlanTimesDetailBiz {

    private final CropPlanTimesDetailDao dao;

    @Autowired(required = false)
    public CropPlanTimesDetailBizImpl(CropPlanTimesDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪计划裁次详情表信息
     *
     * @param addCropPlanTimesDetailDto 新增裁剪计划裁次详情表信息
     * @return 新增裁剪计划裁次详情表信息
     */
    @Override
    public Boolean add(ProductCropPlanTimesDetailAddDto addCropPlanTimesDetailDto) {
        CropPlanTimesDetail info = CropPlanTimesDetailMapper.INSTANCE.addDto2Entity(addCropPlanTimesDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪计划裁次详情表信息
     *
     * @param addCropPlanTimesDetailDtoList 批量新增裁剪计划裁次详情表信息
     * @return 批量新增裁剪计划裁次详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductCropPlanTimesDetailAddDto> addCropPlanTimesDetailDtoList) {
        List<CropPlanTimesDetail> infoList = CropPlanTimesDetailMapper.INSTANCE.addDtoList2Entity(addCropPlanTimesDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (CropPlanTimesDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪计划裁次详情表信息
     *
     * @param modifyCropPlanTimesDetailDto 更新裁剪计划裁次详情表信息
     * @return 更新裁剪计划裁次详情表信息
     */
    @Override
    public Boolean update(ProductCropPlanTimesDetailModifyDto modifyCropPlanTimesDetailDto) {
        CropPlanTimesDetail info = CropPlanTimesDetailMapper.INSTANCE.modifyDto2Entity(modifyCropPlanTimesDetailDto);

        UpdateWrapper<CropPlanTimesDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CropPlanTimesDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪计划裁次详情表信息
     *
     * @param id 裁剪计划裁次详情表Id
     * @return 删除裁剪计划裁次详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CropPlanTimesDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropPlanTimesDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪计划裁次详情表 信息
     *
     * @param queryCropPlanTimesDetailDto 查询裁剪计划裁次详情表dto
     * @return 裁剪计划裁次详情表 信息
     */
    @Override
    public CropPlanTimesDetail queryByModel(ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto) {
        QueryWrapper<CropPlanTimesDetail> queryWrapper = buildQueryWrapper(queryCropPlanTimesDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪计划裁次详情表ID查询裁剪计划裁次详情表信息
     *
     * @param id 裁剪计划裁次详情表ID
     * @return 根据裁剪计划裁次详情表ID查询裁剪计划裁次详情表信息
     */
    @Override
    public CropPlanTimesDetail queryById(String id) {
        QueryWrapper<CropPlanTimesDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropPlanTimesDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪计划裁次详情表列表（不分页）
     *
     * @param queryCropPlanTimesDetailDto 查询裁剪计划裁次详情表dto
     * @return 裁剪计划裁次详情表列表
     */
    @Override
    public List<CropPlanTimesDetail> queryList(ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto) {

        // 1、查询裁剪计划裁次详情表列表信息
        return dao.selectList(buildQueryWrapper(queryCropPlanTimesDetailDto));
    }


    /**
     * 分页查询裁剪计划裁次详情表列表
     *
     * @param queryCropPlanTimesDetailDto 查询裁剪计划裁次详情表dto
     * @return 裁剪计划裁次详情表列表
     */
    @Override
    public PageInfo<ProductCropPlanTimesDetailViewDto> queryCropPlanTimesDetailPage(ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto) {
        if (queryCropPlanTimesDetailDto.getIndex() != null && queryCropPlanTimesDetailDto.getSize() != null) {
            PageHelper.startPage(queryCropPlanTimesDetailDto.getIndex(), queryCropPlanTimesDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪计划裁次详情表列表信息
        List<CropPlanTimesDetail> infoList = dao.selectList(buildQueryWrapper(queryCropPlanTimesDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CropPlanTimesDetail> srcPageInfo = new PageInfo<>(infoList);

        return CropPlanTimesDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪计划裁次详情表条件信息
     *
     * @param queryCropPlanTimesDetailDto 查询裁剪计划裁次详情表dto
     * @return 查询裁剪计划裁次详情表条件
     */
    private QueryWrapper<CropPlanTimesDetail> buildQueryWrapper(ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryCropPlanTimesDetailDto);
    }
}
