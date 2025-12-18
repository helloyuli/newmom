package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankStationProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessHisViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.RankStationProcessHisBiz;
import com.cnatii.mom.hanger.dao.RankStationProcessHisDao;
import com.cnatii.mom.hanger.entity.RankStationProcessHis;
import com.cnatii.mom.hanger.mapper.RankStationProcessHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位站位工序表-历史表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
public class RankStationProcessHisBizImpl extends ServiceImpl<RankStationProcessHisDao, RankStationProcessHis> implements RankStationProcessHisBiz {

    private final RankStationProcessHisDao dao;

    @Autowired(required = false)
    public RankStationProcessHisBizImpl(RankStationProcessHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位站位工序表-历史表信息
     *
     * @param addRankStationProcessHisDto 新增人机排位站位工序表-历史表信息
     * @return 新增人机排位站位工序表-历史表信息
     */
    @Override
    public Boolean add(RankStationProcessHisAddDto addRankStationProcessHisDto) {
        RankStationProcessHis info = RankStationProcessHisMapper.INSTANCE.addDto2Entity(addRankStationProcessHisDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setRankStationId(StringUtils.defaultString(info.getRankStationId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setBeforeProcessId(StringUtils.defaultString(info.getBeforeProcessId()));
        info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位站位工序表-历史表信息
     *
     * @param addRankStationProcessHisDtoList 批量新增人机排位站位工序表-历史表信息
     * @return 批量新增人机排位站位工序表-历史表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankStationProcessHisAddDto> addRankStationProcessHisDtoList) {
        List<RankStationProcessHis> infoList = RankStationProcessHisMapper.INSTANCE.addDtoList2Entity(addRankStationProcessHisDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankStationProcessHis info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setRankStationId(StringUtils.defaultString(info.getRankStationId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setBeforeProcessId(StringUtils.defaultString(info.getBeforeProcessId()));
            info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新人机排位站位工序表-历史表信息
     *
     * @param modifyRankStationProcessHisDto 更新人机排位站位工序表-历史表信息
     * @return 更新人机排位站位工序表-历史表信息
     */
    @Override
    public Boolean update(RankStationProcessHisModifyDto modifyRankStationProcessHisDto) {
        RankStationProcessHis info = RankStationProcessHisMapper.INSTANCE.modifyDto2Entity(modifyRankStationProcessHisDto);

        UpdateWrapper<RankStationProcessHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankStationProcessHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位站位工序表-历史表信息
     *
     * @param id 人机排位站位工序表-历史表Id
     * @return 删除人机排位站位工序表-历史表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankStationProcessHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStationProcessHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位站位工序表-历史表 信息
     *
     * @param queryRankStationProcessHisDto 查询人机排位站位工序表-历史表dto
     * @return 人机排位站位工序表-历史表 信息
     */
    @Override
    public RankStationProcessHis queryByModel(RankStationProcessHisQueryDto queryRankStationProcessHisDto) {
        QueryWrapper<RankStationProcessHis> queryWrapper = buildQueryWrapper(queryRankStationProcessHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位站位工序表-历史表ID查询人机排位站位工序表-历史表信息
     *
     * @param id 人机排位站位工序表-历史表ID
     * @return 根据人机排位站位工序表-历史表ID查询人机排位站位工序表-历史表信息
     */
    @Override
    public RankStationProcessHis queryById(String id) {
        QueryWrapper<RankStationProcessHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStationProcessHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位站位工序表-历史表列表（不分页）
     *
     * @param queryRankStationProcessHisDto 查询人机排位站位工序表-历史表dto
     * @return 人机排位站位工序表-历史表列表
     */
    @Override
    public List<RankStationProcessHis> queryList(RankStationProcessHisQueryDto queryRankStationProcessHisDto) {

        // 1、查询人机排位站位工序表-历史表列表信息
        return dao.selectList(buildQueryWrapper(queryRankStationProcessHisDto));
    }


    /**
     * 分页查询人机排位站位工序表-历史表列表
     *
     * @param queryRankStationProcessHisDto 查询人机排位站位工序表-历史表dto
     * @return 人机排位站位工序表-历史表列表
     */
    @Override
    public PageInfo<RankStationProcessHisViewDto> queryRankStationProcessHisPage(RankStationProcessHisQueryDto queryRankStationProcessHisDto) {
        if (queryRankStationProcessHisDto.getIndex() != null && queryRankStationProcessHisDto.getSize() != null) {
            PageHelper.startPage(queryRankStationProcessHisDto.getIndex(), queryRankStationProcessHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位站位工序表-历史表列表信息
        List<RankStationProcessHis> infoList = dao.selectList(buildQueryWrapper(queryRankStationProcessHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankStationProcessHis> srcPageInfo = new PageInfo<>(infoList);

        return RankStationProcessHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询人机排位站位工序表-历史表条件信息
     *
     * @param queryRankStationProcessHisDto 查询人机排位站位工序表-历史表dto
     * @return 查询人机排位站位工序表-历史表条件
     */
    private QueryWrapper<RankStationProcessHis> buildQueryWrapper(RankStationProcessHisQueryDto queryRankStationProcessHisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryRankStationProcessHisDto);
    }
}
