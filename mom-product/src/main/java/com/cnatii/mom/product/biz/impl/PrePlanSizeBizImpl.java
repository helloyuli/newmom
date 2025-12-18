package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.cnatii.mom.product.biz.PrePlanSizeBiz;
import com.cnatii.mom.product.dao.PrePlanSizeDao;
import com.cnatii.mom.product.entity.PrePlanSize;
import com.cnatii.mom.product.mapper.PrePlanSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划-尺码 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
public class PrePlanSizeBizImpl extends ServiceImpl<PrePlanSizeDao, PrePlanSize> implements PrePlanSizeBiz {

    private final PrePlanSizeDao dao;

    @Autowired(required = false)
    public PrePlanSizeBizImpl(PrePlanSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前计划-尺码信息
     *
     * @param addPrePlanSizeDto 新增产前计划-尺码信息
     * @return 新增产前计划-尺码信息
     */
    @Override
    public Boolean add(PrePlanSizeAddDto addPrePlanSizeDto) {
        PrePlanSize info = PrePlanSizeMapper.INSTANCE.addDto2Entity(addPrePlanSizeDto);
        if (addPrePlanSizeDto.getIsAutoFillSpecial() != null && addPrePlanSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanSizeDto.getIsAutoFill() != null && addPrePlanSizeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColorDetail(StringUtils.defaultString(info.getColorDetail()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前计划-尺码信息
     *
     * @param addPrePlanSizeDtoList 批量新增产前计划-尺码信息
     * @return 批量新增产前计划-尺码信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanSizeAddDto> addPrePlanSizeDtoList) {
        List<PrePlanSize> infoList = PrePlanSizeMapper.INSTANCE.addDtoList2Entity(addPrePlanSizeDtoList);
        if (addPrePlanSizeDtoList.get(0).getIsAutoFill() != null && addPrePlanSizeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanSizeDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColorDetail(StringUtils.defaultString(info.getColorDetail()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));
            info.setCreateTime(LocalDateTime.now());
            info.setUpdateTime(LocalDateTime.now());

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前计划-尺码信息
     *
     * @param modifyPrePlanSizeDto 更新产前计划-尺码信息
     * @return 更新产前计划-尺码信息
     */
    @Override
    public Boolean update(PrePlanSizeModifyDto modifyPrePlanSizeDto) {
        PrePlanSize info = PrePlanSizeMapper.INSTANCE.modifyDto2Entity(modifyPrePlanSizeDto);
        if (modifyPrePlanSizeDto.getIsAutoFillSpecial() != null && modifyPrePlanSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanSizeDto.getIsAutoFill() != null && modifyPrePlanSizeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前计划-尺码信息
     *
     * @param id 产前计划-尺码Id
     * @return 删除产前计划-尺码信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前计划-尺码 信息
     *
     * @param queryPrePlanSizeDto 查询产前计划-尺码dto
     * @return 产前计划-尺码 信息
     */
    @Override
    public PrePlanSize queryByModel(PrePlanSizeQueryDto queryPrePlanSizeDto) {
        QueryWrapper<PrePlanSize> queryWrapper = buildQueryWrapper(queryPrePlanSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前计划-尺码ID查询产前计划-尺码信息
     *
     * @param id 产前计划-尺码ID
     * @return 根据产前计划-尺码ID查询产前计划-尺码信息
     */
    @Override
    public PrePlanSize queryById(String id) {
        QueryWrapper<PrePlanSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前计划-尺码列表（不分页）
     *
     * @param queryPrePlanSizeDto 查询产前计划-尺码dto
     * @return 产前计划-尺码列表
     */
    @Override
    public List<PrePlanSize> queryList(PrePlanSizeQueryDto queryPrePlanSizeDto) {

        // 1、查询产前计划-尺码列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanSizeDto));
    }


    /**
     * 分页查询产前计划-尺码列表
     *
     * @param queryPrePlanSizeDto 查询产前计划-尺码dto
     * @return 产前计划-尺码列表
     */
    @Override
    public PageInfo<PrePlanSizeViewDto> queryPrePlanSizePage(PrePlanSizeQueryDto queryPrePlanSizeDto) {
        if (queryPrePlanSizeDto.getIndex() != null && queryPrePlanSizeDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanSizeDto.getIndex(), queryPrePlanSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前计划-尺码列表信息
        List<PrePlanSize> infoList = dao.selectList(buildQueryWrapper(queryPrePlanSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanSize> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前计划-尺码条件信息
     *
     * @param queryPrePlanSizeDto 查询产前计划-尺码dto
     * @return 查询产前计划-尺码条件
     */
    private QueryWrapper<PrePlanSize> buildQueryWrapper(PrePlanSizeQueryDto queryPrePlanSizeDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanSizeDto);
    }
}
