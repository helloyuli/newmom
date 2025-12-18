package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricAdjustmentQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.dao.FabricPickingDao;
import com.cnatii.mom.wms.entity.FabricAdjustment;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 面料领料单 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class FabricPickingBizImpl extends ServiceImpl<FabricPickingDao, FabricPicking> implements FabricPickingBiz {

    private final FabricPickingDao dao;

    @Autowired(required = false)
    public FabricPickingBizImpl(FabricPickingDao dao) {
        this.dao = dao;
    }


    /**
     * 新增面料领料单信息
     *
     * @param addFabricPickingDto 新增面料领料单信息
     * @return 新增面料领料单信息
     */
    @Override
    public Boolean add(FabricPickingAddDto addFabricPickingDto) {
        FabricPicking info = FabricPickingMapper.INSTANCE.addDto2Entity(addFabricPickingDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setPickingNumber(StringUtils.defaultString(info.getPickingNumber()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setCropPlanTimesId(info.getCropPlanTimesId());


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增面料领料单信息
     *
     * @param addFabricPickingDtoList 批量新增面料领料单信息
     * @return 批量新增面料领料单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<FabricPickingAddDto> batchAdd(List<FabricPickingAddDto> addFabricPickingDtoList) {
        List<FabricPicking> infoList = FabricPickingMapper.INSTANCE.addDtoList2Entity(addFabricPickingDtoList);

        int size = infoList.size();
        int count = 0;
        for (FabricPicking info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setPickingNumber(StringUtils.defaultString(info.getPickingNumber()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));
            info.setCropPlanTimesId(info.getCropPlanTimesId());


            count += dao.insert(info);
        }
         addFabricPickingDtoList= FabricPickingMapper.INSTANCE.Entity2addDto(infoList);

        return addFabricPickingDtoList;
    }


    /**
     * 更新面料领料单信息
     *
     * @param modifyFabricPickingDto 更新面料领料单信息
     * @return 更新面料领料单信息
     */
    @Override
    public Boolean update(FabricPickingModifyDto modifyFabricPickingDto) {
        FabricPicking info = FabricPickingMapper.INSTANCE.modifyDto2Entity(modifyFabricPickingDto);

        UpdateWrapper<FabricPicking> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(FabricPicking::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除面料领料单信息
     *
     * @param id 面料领料单Id
     * @return 删除面料领料单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<FabricPicking> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPicking::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询面料领料单 信息
     *
     * @param queryFabricPickingDto 查询面料领料单dto
     * @return 面料领料单 信息
     */
    @Override
    public FabricPicking queryByModel(FabricPickingQueryDto queryFabricPickingDto) {
        QueryWrapper<FabricPicking> queryWrapper = buildQueryWrapper(queryFabricPickingDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据面料领料单ID查询面料领料单信息
     *
     * @param id 面料领料单ID
     * @return 根据面料领料单ID查询面料领料单信息
     */
    @Override
    public FabricPicking queryById(String id) {
        QueryWrapper<FabricPicking> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPicking::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询面料领料单列表（不分页）
     *
     * @param queryFabricPickingDto 查询面料领料单dto
     * @return 面料领料单列表
     */
    @Override
    public List<FabricPicking> queryList(FabricPickingQueryDto queryFabricPickingDto) {

        // 1、查询面料领料单列表信息
        return dao.selectList(buildQueryWrapper(queryFabricPickingDto));
    }


    /**
     * 分页查询面料领料单列表
     *
     * @param queryFabricPickingDto 查询面料领料单dto
     * @return 面料领料单列表
     */
    @Override
    public PageInfo<FabricPickingViewDto> queryFabricPickingPage(FabricPickingQueryDto queryFabricPickingDto) {
        if (queryFabricPickingDto.getIndex() != null && queryFabricPickingDto.getSize() != null) {
            PageHelper.startPage(queryFabricPickingDto.getIndex(), queryFabricPickingDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询面料领料单列表信息
        List<FabricPicking>  infoList = dao.selectList(buildQueryWrapper(queryFabricPickingDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        PageInfo<FabricPicking> srcPageInfo = new PageInfo<>(infoList);

        return FabricPickingMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<FabricPickingViewDto> queryFabricPickingPageCustomized(FabricPickingQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        QueryWrapper<FabricPicking> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getFabricPickingHeaderIdList())) {
            queryWrapper.in("s1.fabric_picking_header_id", queryDto.getFabricPickingHeaderIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("s1.model_code", queryDto.getModelCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelIdList())) {
            queryWrapper.in("s1.model_id", queryDto.getModelIdList());
        }

        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("s1.model_id", queryDto.getModelId());
        }

        if (StrUtil.isNotBlank(queryDto.getPartCode())) {
            queryWrapper.like("s1.part_code", queryDto.getPartCode());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.like("s1.article_no", queryDto.getArticleNo());
        }

        queryWrapper.eq("s1.del_flag", BooleanEnum.NO.getCode().intValue());

        // 1、查询面料领料单主表列表信息
        List<FabricPickingViewDto> infoList = dao.queryFabricPickingPageCustomized(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<FabricPicking> buildQueryWrapper(FabricPickingQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
