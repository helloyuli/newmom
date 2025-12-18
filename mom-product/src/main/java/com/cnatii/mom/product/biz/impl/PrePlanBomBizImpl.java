package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanBomAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanBomModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanBomQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanBomViewDto;
import com.cnatii.mom.product.biz.PrePlanBomBiz;
import com.cnatii.mom.product.dao.PrePlanBomDao;
import com.cnatii.mom.product.entity.PrePlanBom;
import com.cnatii.mom.product.mapper.PrePlanBomMapper;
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
 * 产前计划-bom 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
public class PrePlanBomBizImpl extends ServiceImpl<PrePlanBomDao, PrePlanBom> implements PrePlanBomBiz {

    private final PrePlanBomDao dao;

    @Autowired(required = false)
    public PrePlanBomBizImpl(PrePlanBomDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前计划-bom信息
     *
     * @param addPrePlanBomDto 新增产前计划-bom信息
     * @return 新增产前计划-bom信息
     */
    @Override
    public Boolean add(PrePlanBomAddDto addPrePlanBomDto) {
        PrePlanBom info = PrePlanBomMapper.INSTANCE.addDto2Entity(addPrePlanBomDto);
        if (addPrePlanBomDto.getIsAutoFillSpecial() != null && addPrePlanBomDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanBomDto.getIsAutoFill() != null && addPrePlanBomDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setBomId(StringUtils.defaultString(info.getBomId()));
        info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前计划-bom信息
     *
     * @param addPrePlanBomDtoList 批量新增产前计划-bom信息
     * @return 批量新增产前计划-bom信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanBomAddDto> addPrePlanBomDtoList) {
        List<PrePlanBom> infoList = PrePlanBomMapper.INSTANCE.addDtoList2Entity(addPrePlanBomDtoList);
        if (addPrePlanBomDtoList.get(0).getIsAutoFill() != null && addPrePlanBomDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanBomDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanBomDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanBom info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setBomId(StringUtils.defaultString(info.getBomId()));
            info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setCreateTime(LocalDateTime.now());
            info.setUpdateTime(LocalDateTime.now());

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前计划-bom信息
     *
     * @param modifyPrePlanBomDto 更新产前计划-bom信息
     * @return 更新产前计划-bom信息
     */
    @Override
    public Boolean update(PrePlanBomModifyDto modifyPrePlanBomDto) {
        PrePlanBom info = PrePlanBomMapper.INSTANCE.modifyDto2Entity(modifyPrePlanBomDto);
        if (modifyPrePlanBomDto.getIsAutoFillSpecial() != null && modifyPrePlanBomDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanBomDto.getIsAutoFill() != null && modifyPrePlanBomDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanBom> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanBom::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前计划-bom信息
     *
     * @param id 产前计划-bomId
     * @return 删除产前计划-bom信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanBom> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanBom::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前计划-bom 信息
     *
     * @param queryPrePlanBomDto 查询产前计划-bomdto
     * @return 产前计划-bom 信息
     */
    @Override
    public PrePlanBom queryByModel(PrePlanBomQueryDto queryPrePlanBomDto) {
        QueryWrapper<PrePlanBom> queryWrapper = buildQueryWrapper(queryPrePlanBomDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前计划-bomID查询产前计划-bom信息
     *
     * @param id 产前计划-bomID
     * @return 根据产前计划-bomID查询产前计划-bom信息
     */
    @Override
    public PrePlanBom queryById(String id) {
        QueryWrapper<PrePlanBom> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanBom::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前计划-bom列表（不分页）
     *
     * @param queryPrePlanBomDto 查询产前计划-bomdto
     * @return 产前计划-bom列表
     */
    @Override
    public List<PrePlanBom> queryList(PrePlanBomQueryDto queryPrePlanBomDto) {

        // 1、查询产前计划-bom列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanBomDto));
    }


    /**
     * 分页查询产前计划-bom列表
     *
     * @param queryPrePlanBomDto 查询产前计划-bomdto
     * @return 产前计划-bom列表
     */
    @Override
    public PageInfo<PrePlanBomViewDto> queryPrePlanBomPage(PrePlanBomQueryDto queryPrePlanBomDto) {
        if (queryPrePlanBomDto.getIndex() != null && queryPrePlanBomDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanBomDto.getIndex(), queryPrePlanBomDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前计划-bom列表信息
        List<PrePlanBom> infoList = dao.selectList(buildQueryWrapper(queryPrePlanBomDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanBom> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanBomMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前计划-bom条件信息
     *
     * @param queryPrePlanBomDto 查询产前计划-bomdto
     * @return 查询产前计划-bom条件
     */
    private QueryWrapper<PrePlanBom> buildQueryWrapper(PrePlanBomQueryDto queryPrePlanBomDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanBomDto);
    }
}
