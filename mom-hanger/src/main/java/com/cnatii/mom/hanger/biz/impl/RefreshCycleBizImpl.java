package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RefreshCycleAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RefreshCycleModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RefreshCycleQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RefreshCycleViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.RefreshCycleBiz;
import com.cnatii.mom.hanger.dao.RefreshCycleDao;
import com.cnatii.mom.hanger.entity.RefreshCycle;
import com.cnatii.mom.hanger.mapper.RefreshCycleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 衣架周期检测表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
@Service
public class RefreshCycleBizImpl extends ServiceImpl<RefreshCycleDao, RefreshCycle> implements RefreshCycleBiz {

    private final RefreshCycleDao dao;

    @Autowired(required = false)
    public RefreshCycleBizImpl(RefreshCycleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增衣架周期检测表信息
     *
     * @param addRefreshCycleDto 新增衣架周期检测表信息
     * @return 新增衣架周期检测表信息
     */
    @Override
    public Boolean add(RefreshCycleAddDto addRefreshCycleDto) {
        RefreshCycle info = RefreshCycleMapper.INSTANCE.addDto2Entity(addRefreshCycleDto);
        if (addRefreshCycleDto.getIsAutoFillSpecial() != null && addRefreshCycleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRefreshCycleDto.getIsAutoFill() != null && addRefreshCycleDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增衣架周期检测表信息
     *
     * @param addRefreshCycleDtoList 批量新增衣架周期检测表信息
     * @return 批量新增衣架周期检测表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RefreshCycleAddDto> addRefreshCycleDtoList) {
        List<RefreshCycle> infoList = RefreshCycleMapper.INSTANCE.addDtoList2Entity(addRefreshCycleDtoList);

        for (RefreshCycle info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
        }

        return this.saveBatch(infoList);
    }


    /**
     * 更新衣架周期检测表信息
     *
     * @param modifyRefreshCycleDto 更新衣架周期检测表信息
     * @return 更新衣架周期检测表信息
     */
    @Override
    public Boolean update(RefreshCycleModifyDto modifyRefreshCycleDto) {
        RefreshCycle info = RefreshCycleMapper.INSTANCE.modifyDto2Entity(modifyRefreshCycleDto);
        if (modifyRefreshCycleDto.getIsAutoFillSpecial() != null && modifyRefreshCycleDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRefreshCycleDto.getIsAutoFill() != null && modifyRefreshCycleDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RefreshCycle> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RefreshCycle::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除衣架周期检测表信息
     *
     * @param id 衣架周期检测表Id
     * @return 删除衣架周期检测表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RefreshCycle> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RefreshCycle::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询衣架周期检测表 信息
     *
     * @param queryRefreshCycleDto 查询衣架周期检测表dto
     * @return 衣架周期检测表 信息
     */
    @Override
    public RefreshCycle queryByModel(RefreshCycleQueryDto queryRefreshCycleDto) {
        QueryWrapper<RefreshCycle> queryWrapper = buildQueryWrapper(queryRefreshCycleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据衣架周期检测表ID查询衣架周期检测表信息
     *
     * @param id 衣架周期检测表ID
     * @return 根据衣架周期检测表ID查询衣架周期检测表信息
     */
    @Override
    public RefreshCycle queryById(String id) {
        QueryWrapper<RefreshCycle> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RefreshCycle::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询衣架周期检测表列表（不分页）
     *
     * @param queryRefreshCycleDto 查询衣架周期检测表dto
     * @return 衣架周期检测表列表
     */
    @Override
    public List<RefreshCycle> queryList(RefreshCycleQueryDto queryRefreshCycleDto) {

        // 1、查询衣架周期检测表列表信息
        return dao.selectList(buildQueryWrapper(queryRefreshCycleDto));
    }


    /**
     * 分页查询衣架周期检测表列表
     *
     * @param queryRefreshCycleDto 查询衣架周期检测表dto
     * @return 衣架周期检测表列表
     */
    @Override
    public PageInfo<RefreshCycleViewDto> queryRefreshCyclePage(RefreshCycleQueryDto queryRefreshCycleDto) {
        if (queryRefreshCycleDto.getIndex() != null && queryRefreshCycleDto.getSize() != null) {
            PageHelper.startPage(queryRefreshCycleDto.getIndex(), queryRefreshCycleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询衣架周期检测表列表信息
        List<RefreshCycle> infoList = dao.selectList(buildQueryWrapper(queryRefreshCycleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RefreshCycle> srcPageInfo = new PageInfo<>(infoList);

        return RefreshCycleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询衣架周期检测表条件信息
     *
     * @param queryRefreshCycleDto 查询衣架周期检测表dto
     * @return 查询衣架周期检测表条件
     */
    private QueryWrapper<RefreshCycle> buildQueryWrapper(RefreshCycleQueryDto queryRefreshCycleDto) {
        QueryWrapper<RefreshCycle> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryRefreshCycleDto.getId())) {
            queryWrapper.eq("id", queryRefreshCycleDto.getId());
        }

        if (CollUtil.isNotEmpty(queryRefreshCycleDto.getIdList())) {
            queryWrapper.in("id", queryRefreshCycleDto.getIdList());
        }

        extracted(queryRefreshCycleDto, queryWrapper);

        // 创建时间条件
        if (queryRefreshCycleDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryRefreshCycleDto.getStartCreateTime());
        }
        if (queryRefreshCycleDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryRefreshCycleDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryRefreshCycleDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryRefreshCycleDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted(RefreshCycleQueryDto queryRefreshCycleDto, QueryWrapper<RefreshCycle> queryWrapper) {
        if (StrUtil.isNotBlank(queryRefreshCycleDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryRefreshCycleDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryRefreshCycleDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryRefreshCycleDto.getEqTenantId());
        }


        if (queryRefreshCycleDto.getCycleDays() != null) {
            queryWrapper.eq("cycle_days", queryRefreshCycleDto.getCycleDays());
        }


        if (StrUtil.isNotBlank(queryRefreshCycleDto.getCreator())) {
            queryWrapper.like("creator", queryRefreshCycleDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryRefreshCycleDto.getEqCreator())) {
            queryWrapper.eq("creator", queryRefreshCycleDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryRefreshCycleDto.getCreateName())) {
            queryWrapper.like("create_name", queryRefreshCycleDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryRefreshCycleDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryRefreshCycleDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryRefreshCycleDto.getUpdater())) {
            queryWrapper.like("updater", queryRefreshCycleDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryRefreshCycleDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryRefreshCycleDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryRefreshCycleDto.getUpdateName())) {
            queryWrapper.like("update_name", queryRefreshCycleDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryRefreshCycleDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryRefreshCycleDto.getEqUpdateName());
        }


        if (queryRefreshCycleDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryRefreshCycleDto.getUpdateTime());
        }


        if (queryRefreshCycleDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryRefreshCycleDto.getDelFlag());
        }
    }
}
