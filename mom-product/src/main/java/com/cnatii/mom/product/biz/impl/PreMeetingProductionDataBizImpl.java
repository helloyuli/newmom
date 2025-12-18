package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PreMeetingProductionDataAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingProductionDataModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingProductionDataQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingProductionDataViewDto;
import com.cnatii.mom.product.biz.PreMeetingProductionDataBiz;
import com.cnatii.mom.product.dao.PreMeetingProductionDataDao;
import com.cnatii.mom.product.entity.PreMeetingProductionData;
import com.cnatii.mom.product.mapper.PreMeetingProductionDataMapper;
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
 * 产前会议记录-生产信息 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@Service
public class PreMeetingProductionDataBizImpl extends ServiceImpl<PreMeetingProductionDataDao, PreMeetingProductionData> implements PreMeetingProductionDataBiz {

    private final PreMeetingProductionDataDao dao;

    @Autowired(required = false)
    public PreMeetingProductionDataBizImpl(PreMeetingProductionDataDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前会议记录-生产信息信息
     *
     * @param addPreMeetingProductionDataDto 新增产前会议记录-生产信息信息
     * @return 新增产前会议记录-生产信息信息
     */
    @Override
    public Boolean add(PreMeetingProductionDataAddDto addPreMeetingProductionDataDto) {
        PreMeetingProductionData info = PreMeetingProductionDataMapper.INSTANCE.addDto2Entity(addPreMeetingProductionDataDto);
        if (addPreMeetingProductionDataDto.getIsAutoFillSpecial() != null && addPreMeetingProductionDataDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPrePlanMeetingId(StringUtils.defaultString(info.getPrePlanMeetingId()));
        info.setPlannedProductionDept(StringUtils.defaultString(info.getPlannedProductionDept()));
        info.setPlannedProductionCycle(StringUtils.defaultString(info.getPlannedProductionCycle()));
        info.setPlannedOutsourcingProcess(StringUtils.defaultString(info.getPlannedOutsourcingProcess()));
        info.setPlannedOutsourcingFactory(StringUtils.defaultString(info.getPlannedOutsourcingFactory()));
        info.setBulkFirstBatchTopVersion(StringUtils.defaultString(info.getBulkFirstBatchTopVersion()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前会议记录-生产信息信息
     *
     * @param addPreMeetingProductionDataDtoList 批量新增产前会议记录-生产信息信息
     * @return 批量新增产前会议记录-生产信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PreMeetingProductionDataAddDto> addPreMeetingProductionDataDtoList) {
        List<PreMeetingProductionData> infoList = PreMeetingProductionDataMapper.INSTANCE.addDtoList2Entity(addPreMeetingProductionDataDtoList);
        if (addPreMeetingProductionDataDtoList.get(0).getIsAutoFillSpecial() != null && addPreMeetingProductionDataDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PreMeetingProductionData info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPrePlanMeetingId(StringUtils.defaultString(info.getPrePlanMeetingId()));
            info.setPlannedProductionDept(StringUtils.defaultString(info.getPlannedProductionDept()));
            info.setPlannedProductionCycle(StringUtils.defaultString(info.getPlannedProductionCycle()));
            info.setPlannedOutsourcingProcess(StringUtils.defaultString(info.getPlannedOutsourcingProcess()));
            info.setPlannedOutsourcingFactory(StringUtils.defaultString(info.getPlannedOutsourcingFactory()));
            info.setBulkFirstBatchTopVersion(StringUtils.defaultString(info.getBulkFirstBatchTopVersion()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前会议记录-生产信息信息
     *
     * @param modifyPreMeetingProductionDataDto 更新产前会议记录-生产信息信息
     * @return 更新产前会议记录-生产信息信息
     */
    @Override
    public Boolean update(PreMeetingProductionDataModifyDto modifyPreMeetingProductionDataDto) {
        PreMeetingProductionData info = PreMeetingProductionDataMapper.INSTANCE.modifyDto2Entity(modifyPreMeetingProductionDataDto);
        if (modifyPreMeetingProductionDataDto.getIsAutoFillSpecial() != null && modifyPreMeetingProductionDataDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PreMeetingProductionData> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PreMeetingProductionData::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前会议记录-生产信息信息
     *
     * @param id 产前会议记录-生产信息Id
     * @return 删除产前会议记录-生产信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PreMeetingProductionData> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreMeetingProductionData::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前会议记录-生产信息 信息
     *
     * @param queryPreMeetingProductionDataDto 查询产前会议记录-生产信息dto
     * @return 产前会议记录-生产信息 信息
     */
    @Override
    public PreMeetingProductionData queryByModel(PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto) {
        QueryWrapper<PreMeetingProductionData> queryWrapper = buildQueryWrapper(queryPreMeetingProductionDataDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前会议记录-生产信息ID查询产前会议记录-生产信息信息
     *
     * @param id 产前会议记录-生产信息ID
     * @return 根据产前会议记录-生产信息ID查询产前会议记录-生产信息信息
     */
    @Override
    public PreMeetingProductionData queryById(String id) {
        QueryWrapper<PreMeetingProductionData> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreMeetingProductionData::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前会议记录-生产信息列表（不分页）
     *
     * @param queryPreMeetingProductionDataDto 查询产前会议记录-生产信息dto
     * @return 产前会议记录-生产信息列表
     */
    @Override
    public List<PreMeetingProductionData> queryList(PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto) {

        // 1、查询产前会议记录-生产信息列表信息
        return dao.selectList(buildQueryWrapper(queryPreMeetingProductionDataDto));
    }


    /**
     * 分页查询产前会议记录-生产信息列表
     *
     * @param queryPreMeetingProductionDataDto 查询产前会议记录-生产信息dto
     * @return 产前会议记录-生产信息列表
     */
    @Override
    public PageInfo<PreMeetingProductionDataViewDto> queryPreMeetingProductionDataPage(PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto) {
        if (queryPreMeetingProductionDataDto.getIndex() != null && queryPreMeetingProductionDataDto.getSize() != null) {
            PageHelper.startPage(queryPreMeetingProductionDataDto.getIndex(), queryPreMeetingProductionDataDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前会议记录-生产信息列表信息
        List<PreMeetingProductionData> infoList = dao.selectList(buildQueryWrapper(queryPreMeetingProductionDataDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreMeetingProductionData> srcPageInfo = new PageInfo<>(infoList);

        return PreMeetingProductionDataMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前会议记录-生产信息条件信息
     *
     * @param queryPreMeetingProductionDataDto 查询产前会议记录-生产信息dto
     * @return 查询产前会议记录-生产信息条件
     */
    private QueryWrapper<PreMeetingProductionData> buildQueryWrapper(PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPreMeetingProductionDataDto);
    }
}