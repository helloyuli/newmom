package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import com.cnatii.mom.common.report.dto.modify.MatchingDaySummaryModifyDto;
import com.cnatii.mom.common.report.dto.query.MatchingDaySummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.MatchingDaySummaryViewDto;
import com.cnatii.mom.report.biz.MatchingDaySummaryBiz;
import com.cnatii.mom.report.dao.MatchingDaySummaryDao;
import com.cnatii.mom.report.entity.MatchingDaySummary;
import com.cnatii.mom.report.mapper.MatchingDaySummaryMapper;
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
 * 配套日产量报表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@Service
public class MatchingDaySummaryBizImpl extends ServiceImpl<MatchingDaySummaryDao, MatchingDaySummary> implements MatchingDaySummaryBiz {

    private final MatchingDaySummaryDao dao;

    @Autowired(required = false)
    public MatchingDaySummaryBizImpl(MatchingDaySummaryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增配套日产量报表信息
     *
     * @param addMatchingDaySummaryDto 新增配套日产量报表信息
     * @return 新增配套日产量报表信息
     */
    @Override
    public Boolean add(MatchingDaySummaryAddDto addMatchingDaySummaryDto) {
        MatchingDaySummary info = MatchingDaySummaryMapper.INSTANCE.addDto2Entity(addMatchingDaySummaryDto);
        if (addMatchingDaySummaryDto.getIsAutoFillSpecial() != null && addMatchingDaySummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增配套日产量报表信息
     *
     * @param addMatchingDaySummaryDtoList 批量新增配套日产量报表信息
     * @return 批量新增配套日产量报表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatchingDaySummaryAddDto> addMatchingDaySummaryDtoList) {
        List<MatchingDaySummary> infoList = MatchingDaySummaryMapper.INSTANCE.addDtoList2Entity(addMatchingDaySummaryDtoList);
        if (addMatchingDaySummaryDtoList.get(0).getIsAutoFillSpecial() != null && addMatchingDaySummaryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MatchingDaySummary info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新配套日产量报表信息
     *
     * @param modifyMatchingDaySummaryDto 更新配套日产量报表信息
     * @return 更新配套日产量报表信息
     */
    @Override
    public Boolean update(MatchingDaySummaryModifyDto modifyMatchingDaySummaryDto) {
        MatchingDaySummary info = MatchingDaySummaryMapper.INSTANCE.modifyDto2Entity(modifyMatchingDaySummaryDto);
        if (modifyMatchingDaySummaryDto.getIsAutoFillSpecial() != null && modifyMatchingDaySummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MatchingDaySummary> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MatchingDaySummary::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除配套日产量报表信息
     *
     * @param id 配套日产量报表Id
     * @return 删除配套日产量报表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MatchingDaySummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatchingDaySummary::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询配套日产量报表 信息
     *
     * @param queryMatchingDaySummaryDto 查询配套日产量报表dto
     * @return 配套日产量报表 信息
     */
    @Override
    public MatchingDaySummary queryByModel(MatchingDaySummaryQueryDto queryMatchingDaySummaryDto) {
        QueryWrapper<MatchingDaySummary> queryWrapper = buildQueryWrapper(queryMatchingDaySummaryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据配套日产量报表ID查询配套日产量报表信息
     *
     * @param id 配套日产量报表ID
     * @return 根据配套日产量报表ID查询配套日产量报表信息
     */
    @Override
    public MatchingDaySummary queryById(String id) {
        QueryWrapper<MatchingDaySummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatchingDaySummary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询配套日产量报表列表（不分页）
     *
     * @param queryMatchingDaySummaryDto 查询配套日产量报表dto
     * @return 配套日产量报表列表
     */
    @Override
    public List<MatchingDaySummary> queryList(MatchingDaySummaryQueryDto queryMatchingDaySummaryDto) {

        // 1、查询配套日产量报表列表信息
        return dao.selectList(buildQueryWrapper(queryMatchingDaySummaryDto));
    }


    /**
     * 分页查询配套日产量报表列表
     *
     * @param queryMatchingDaySummaryDto 查询配套日产量报表dto
     * @return 配套日产量报表列表
     */
    @Override
    public PageInfo<MatchingDaySummaryViewDto> queryMatchingDaySummaryPage(MatchingDaySummaryQueryDto queryMatchingDaySummaryDto) {
        if (queryMatchingDaySummaryDto.getIndex() != null && queryMatchingDaySummaryDto.getSize() != null) {
            PageHelper.startPage(queryMatchingDaySummaryDto.getIndex(), queryMatchingDaySummaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询配套日产量报表列表信息
        List<MatchingDaySummary> infoList = dao.selectList(buildQueryWrapper(queryMatchingDaySummaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MatchingDaySummary> srcPageInfo = new PageInfo<>(infoList);

        return MatchingDaySummaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询配套日产量报表条件信息
     *
     * @param queryMatchingDaySummaryDto 查询配套日产量报表dto
     * @return 查询配套日产量报表条件
     */
    private QueryWrapper<MatchingDaySummary> buildQueryWrapper(MatchingDaySummaryQueryDto queryMatchingDaySummaryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMatchingDaySummaryDto);
    }
}
