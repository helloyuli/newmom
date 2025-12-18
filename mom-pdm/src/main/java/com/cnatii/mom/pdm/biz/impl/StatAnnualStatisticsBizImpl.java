package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.StatAnnualStatisticsAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatAnnualStatisticsModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatAnnualStatisticsQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatAnnualStatisticsViewDto;
import com.cnatii.mom.pdm.biz.StatAnnualStatisticsBiz;
import com.cnatii.mom.pdm.dao.StatAnnualStatisticsDao;
import com.cnatii.mom.pdm.entity.StatAnnualStatistics;
import com.cnatii.mom.pdm.mapper.StatAnnualStatisticsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 研发年度统计中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Service
public class StatAnnualStatisticsBizImpl extends ServiceImpl<StatAnnualStatisticsDao, StatAnnualStatistics> implements StatAnnualStatisticsBiz {

    private final StatAnnualStatisticsDao dao;

    @Autowired(required = false)
    public StatAnnualStatisticsBizImpl(StatAnnualStatisticsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增研发年度统计中间表信息
     *
     * @param addStatAnnualStatisticsDto 新增研发年度统计中间表信息
     * @return 新增研发年度统计中间表信息
     */
    @Override
    public Boolean add(StatAnnualStatisticsAddDto addStatAnnualStatisticsDto) {
        StatAnnualStatistics info = StatAnnualStatisticsMapper.INSTANCE.addDto2Entity(addStatAnnualStatisticsDto);
        if (addStatAnnualStatisticsDto.getIsAutoFillSpecial() != null && addStatAnnualStatisticsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增研发年度统计中间表信息
     *
     * @param addStatAnnualStatisticsDtoList 批量新增研发年度统计中间表信息
     * @return 批量新增研发年度统计中间表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StatAnnualStatisticsAddDto> addStatAnnualStatisticsDtoList) {
        List<StatAnnualStatistics> infoList = StatAnnualStatisticsMapper.INSTANCE.addDtoList2Entity(addStatAnnualStatisticsDtoList);
        if (addStatAnnualStatisticsDtoList.get(0).getIsAutoFillSpecial() != null && addStatAnnualStatisticsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (StatAnnualStatistics info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新研发年度统计中间表信息
     *
     * @param modifyStatAnnualStatisticsDto 更新研发年度统计中间表信息
     * @return 更新研发年度统计中间表信息
     */
    @Override
    public Boolean update(StatAnnualStatisticsModifyDto modifyStatAnnualStatisticsDto) {
        StatAnnualStatistics info = StatAnnualStatisticsMapper.INSTANCE.modifyDto2Entity(modifyStatAnnualStatisticsDto);
        if (modifyStatAnnualStatisticsDto.getIsAutoFillSpecial() != null && modifyStatAnnualStatisticsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StatAnnualStatistics> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StatAnnualStatistics::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除研发年度统计中间表信息
     *
     * @param id 研发年度统计中间表Id
     * @return 删除研发年度统计中间表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StatAnnualStatistics> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatAnnualStatistics::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询研发年度统计中间表 信息
     *
     * @param queryStatAnnualStatisticsDto 查询研发年度统计中间表dto
     * @return 研发年度统计中间表 信息
     */
    @Override
    public StatAnnualStatistics queryByModel(StatAnnualStatisticsQueryDto queryStatAnnualStatisticsDto) {
        QueryWrapper<StatAnnualStatistics> queryWrapper = buildQueryWrapper(queryStatAnnualStatisticsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据研发年度统计中间表ID查询研发年度统计中间表信息
     *
     * @param id 研发年度统计中间表ID
     * @return 根据研发年度统计中间表ID查询研发年度统计中间表信息
     */
    @Override
    public StatAnnualStatistics queryById(String id) {
        QueryWrapper<StatAnnualStatistics> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatAnnualStatistics::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询研发年度统计中间表列表（不分页）
     *
     * @param queryStatAnnualStatisticsDto 查询研发年度统计中间表dto
     * @return 研发年度统计中间表列表
     */
    @Override
    public List<StatAnnualStatistics> queryList(StatAnnualStatisticsQueryDto queryStatAnnualStatisticsDto) {

        // 1、查询研发年度统计中间表列表信息
        return dao.selectList(buildQueryWrapper(queryStatAnnualStatisticsDto));
    }


    /**
     * 分页查询研发年度统计中间表列表
     *
     * @param queryStatAnnualStatisticsDto 查询研发年度统计中间表dto
     * @return 研发年度统计中间表列表
     */
    @Override
    public PageInfo<StatAnnualStatisticsViewDto> queryStatAnnualStatisticsPage(StatAnnualStatisticsQueryDto queryStatAnnualStatisticsDto) {
        if (queryStatAnnualStatisticsDto.getIndex() != null && queryStatAnnualStatisticsDto.getSize() != null) {
            PageHelper.startPage(queryStatAnnualStatisticsDto.getIndex(), queryStatAnnualStatisticsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询研发年度统计中间表列表信息
        List<StatAnnualStatistics> infoList = dao.selectList(buildQueryWrapper(queryStatAnnualStatisticsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StatAnnualStatistics> srcPageInfo = new PageInfo<>(infoList);

        return StatAnnualStatisticsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询研发年度统计中间表条件信息
     *
     * @param queryStatAnnualStatisticsDto 查询研发年度统计中间表dto
     * @return 查询研发年度统计中间表条件
     */
    private QueryWrapper<StatAnnualStatistics> buildQueryWrapper(StatAnnualStatisticsQueryDto queryStatAnnualStatisticsDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryStatAnnualStatisticsDto);
    }
}
