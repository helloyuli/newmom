package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropArticleNoMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import com.cnatii.mom.product.biz.MarkerPropArticleNoMergeBiz;
import com.cnatii.mom.product.dao.MarkerPropArticleNoMergeDao;
import com.cnatii.mom.product.entity.MarkerPropArticleNoMerge;
import com.cnatii.mom.product.mapper.MarkerPropArticleNoMergeMapper;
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
 * 唛架配比货号合并裁剪主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@Service
public class MarkerPropArticleNoMergeBizImpl extends ServiceImpl<MarkerPropArticleNoMergeDao, MarkerPropArticleNoMerge> implements MarkerPropArticleNoMergeBiz {

    private final MarkerPropArticleNoMergeDao dao;

    @Autowired(required = false)
    public MarkerPropArticleNoMergeBizImpl(MarkerPropArticleNoMergeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增唛架配比货号合并裁剪主表信息
     *
     * @param addMarkerPropArticleNoMergeDto 新增唛架配比货号合并裁剪主表信息
     * @return 新增唛架配比货号合并裁剪主表信息
     */
    @Override
    public Boolean add(MarkerPropArticleNoMergeAddDto addMarkerPropArticleNoMergeDto) {
        MarkerPropArticleNoMerge info = MarkerPropArticleNoMergeMapper.INSTANCE.addDto2Entity(addMarkerPropArticleNoMergeDto);
        if (addMarkerPropArticleNoMergeDto.getIsAutoFillSpecial() != null && addMarkerPropArticleNoMergeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增唛架配比货号合并裁剪主表信息
     *
     * @param addMarkerPropArticleNoMergeDtoList 批量新增唛架配比货号合并裁剪主表信息
     * @return 批量新增唛架配比货号合并裁剪主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MarkerPropArticleNoMergeAddDto> addMarkerPropArticleNoMergeDtoList) {
        List<MarkerPropArticleNoMerge> infoList = MarkerPropArticleNoMergeMapper.INSTANCE.addDtoList2Entity(addMarkerPropArticleNoMergeDtoList);
        if (addMarkerPropArticleNoMergeDtoList.get(0).getIsAutoFillSpecial() != null && addMarkerPropArticleNoMergeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MarkerPropArticleNoMerge info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新唛架配比货号合并裁剪主表信息
     *
     * @param modifyMarkerPropArticleNoMergeDto 更新唛架配比货号合并裁剪主表信息
     * @return 更新唛架配比货号合并裁剪主表信息
     */
    @Override
    public Boolean update(MarkerPropArticleNoMergeModifyDto modifyMarkerPropArticleNoMergeDto) {
        MarkerPropArticleNoMerge info = MarkerPropArticleNoMergeMapper.INSTANCE.modifyDto2Entity(modifyMarkerPropArticleNoMergeDto);
        if (modifyMarkerPropArticleNoMergeDto.getIsAutoFillSpecial() != null && modifyMarkerPropArticleNoMergeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MarkerPropArticleNoMerge> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MarkerPropArticleNoMerge::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除唛架配比货号合并裁剪主表信息
     *
     * @param id 唛架配比货号合并裁剪主表Id
     * @return 删除唛架配比货号合并裁剪主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MarkerPropArticleNoMerge> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropArticleNoMerge::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询唛架配比货号合并裁剪主表 信息
     *
     * @param queryMarkerPropArticleNoMergeDto 查询唛架配比货号合并裁剪主表dto
     * @return 唛架配比货号合并裁剪主表 信息
     */
    @Override
    public MarkerPropArticleNoMerge queryByModel(MarkerPropArticleNoMergeQueryDto queryMarkerPropArticleNoMergeDto) {
        QueryWrapper<MarkerPropArticleNoMerge> queryWrapper = buildQueryWrapper(queryMarkerPropArticleNoMergeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据唛架配比货号合并裁剪主表ID查询唛架配比货号合并裁剪主表信息
     *
     * @param id 唛架配比货号合并裁剪主表ID
     * @return 根据唛架配比货号合并裁剪主表ID查询唛架配比货号合并裁剪主表信息
     */
    @Override
    public MarkerPropArticleNoMerge queryById(String id) {
        QueryWrapper<MarkerPropArticleNoMerge> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropArticleNoMerge::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询唛架配比货号合并裁剪主表列表（不分页）
     *
     * @param queryMarkerPropArticleNoMergeDto 查询唛架配比货号合并裁剪主表dto
     * @return 唛架配比货号合并裁剪主表列表
     */
    @Override
    public List<MarkerPropArticleNoMerge> queryList(MarkerPropArticleNoMergeQueryDto queryMarkerPropArticleNoMergeDto) {

        // 1、查询唛架配比货号合并裁剪主表列表信息
        return dao.selectList(buildQueryWrapper(queryMarkerPropArticleNoMergeDto));
    }


    /**
     * 分页查询唛架配比货号合并裁剪主表列表
     *
     * @param queryMarkerPropArticleNoMergeDto 查询唛架配比货号合并裁剪主表dto
     * @return 唛架配比货号合并裁剪主表列表
     */
    @Override
    public PageInfo<MarkerPropArticleNoMergeViewDto> queryMarkerPropArticleNoMergePage(MarkerPropArticleNoMergeQueryDto queryMarkerPropArticleNoMergeDto) {
        if (queryMarkerPropArticleNoMergeDto.getIndex() != null && queryMarkerPropArticleNoMergeDto.getSize() != null) {
            PageHelper.startPage(queryMarkerPropArticleNoMergeDto.getIndex(), queryMarkerPropArticleNoMergeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询唛架配比货号合并裁剪主表列表信息
        List<MarkerPropArticleNoMerge> infoList = dao.selectList(buildQueryWrapper(queryMarkerPropArticleNoMergeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MarkerPropArticleNoMerge> srcPageInfo = new PageInfo<>(infoList);

        return MarkerPropArticleNoMergeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询唛架配比货号合并裁剪主表条件信息
     *
     * @param queryMarkerPropArticleNoMergeDto 查询唛架配比货号合并裁剪主表dto
     * @return 查询唛架配比货号合并裁剪主表条件
     */
    private QueryWrapper<MarkerPropArticleNoMerge> buildQueryWrapper(MarkerPropArticleNoMergeQueryDto queryMarkerPropArticleNoMergeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMarkerPropArticleNoMergeDto);
    }
}
