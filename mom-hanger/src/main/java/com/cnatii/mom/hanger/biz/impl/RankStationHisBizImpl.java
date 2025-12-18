package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.hanger.dto.add.RankStationHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationHisViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.RankStationHisBiz;
import com.cnatii.mom.hanger.dao.RankStationHisDao;
import com.cnatii.mom.hanger.entity.RankStationHis;
import com.cnatii.mom.hanger.mapper.RankStationHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位站位表-历史表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
public class RankStationHisBizImpl extends ServiceImpl<RankStationHisDao, RankStationHis> implements RankStationHisBiz {

    private final RankStationHisDao dao;

    @Autowired(required = false)
    public RankStationHisBizImpl(RankStationHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位站位表-历史表信息
     *
     * @param addRankStationHisDto 新增人机排位站位表-历史表信息
     * @return 新增人机排位站位表-历史表信息
     */
    @Override
    public Boolean add(RankStationHisAddDto addRankStationHisDto) {
        RankStationHis info = RankStationHisMapper.INSTANCE.addDto2Entity(addRankStationHisDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));
        info.setStationUserId(StringUtils.defaultString(info.getStationUserId()));
        info.setStationUserName(StringUtils.defaultString(info.getStationUserName()));
        info.setStationDeviceId(StringUtils.defaultString(info.getStationDeviceId()));
        info.setStationDeviceName(StringUtils.defaultString(info.getStationDeviceName()));
        info.setStationLineId(StringUtils.defaultString(info.getStationLineId()));
        info.setStationLineName(StringUtils.defaultString(info.getStationLineName()));
        info.setConnectProcessSortNumber(StringUtils.defaultString(info.getConnectProcessSortNumber()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位站位表-历史表信息
     *
     * @param addRankStationHisDtoList 批量新增人机排位站位表-历史表信息
     * @return 批量新增人机排位站位表-历史表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankStationHisAddDto> addRankStationHisDtoList) {
        List<RankStationHis> infoList = RankStationHisMapper.INSTANCE.addDtoList2Entity(addRankStationHisDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankStationHis info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));
            info.setStationUserId(StringUtils.defaultString(info.getStationUserId()));
            info.setStationUserName(StringUtils.defaultString(info.getStationUserName()));
            info.setStationDeviceId(StringUtils.defaultString(info.getStationDeviceId()));
            info.setStationDeviceName(StringUtils.defaultString(info.getStationDeviceName()));
            info.setStationLineId(StringUtils.defaultString(info.getStationLineId()));
            info.setStationLineName(StringUtils.defaultString(info.getStationLineName()));
            info.setConnectProcessSortNumber(StringUtils.defaultString(info.getConnectProcessSortNumber()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新人机排位站位表-历史表信息
     *
     * @param modifyRankStationHisDto 更新人机排位站位表-历史表信息
     * @return 更新人机排位站位表-历史表信息
     */
    @Override
    public Boolean update(RankStationHisModifyDto modifyRankStationHisDto) {
        RankStationHis info = RankStationHisMapper.INSTANCE.modifyDto2Entity(modifyRankStationHisDto);

        UpdateWrapper<RankStationHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankStationHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位站位表-历史表信息
     *
     * @param id 人机排位站位表-历史表Id
     * @return 删除人机排位站位表-历史表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankStationHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStationHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位站位表-历史表 信息
     *
     * @param queryRankStationHisDto 查询人机排位站位表-历史表dto
     * @return 人机排位站位表-历史表 信息
     */
    @Override
    public RankStationHis queryByModel(RankStationHisQueryDto queryRankStationHisDto) {
        QueryWrapper<RankStationHis> queryWrapper = buildQueryWrapper(queryRankStationHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位站位表-历史表ID查询人机排位站位表-历史表信息
     *
     * @param id 人机排位站位表-历史表ID
     * @return 根据人机排位站位表-历史表ID查询人机排位站位表-历史表信息
     */
    @Override
    public RankStationHis queryById(String id) {
        QueryWrapper<RankStationHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStationHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位站位表-历史表列表（不分页）
     *
     * @param queryRankStationHisDto 查询人机排位站位表-历史表dto
     * @return 人机排位站位表-历史表列表
     */
    @Override
    public List<RankStationHis> queryList(RankStationHisQueryDto queryRankStationHisDto) {

        // 1、查询人机排位站位表-历史表列表信息
        return dao.selectList(buildQueryWrapper(queryRankStationHisDto));
    }


    /**
     * 分页查询人机排位站位表-历史表列表
     *
     * @param queryRankStationHisDto 查询人机排位站位表-历史表dto
     * @return 人机排位站位表-历史表列表
     */
    @Override
    public PageInfo<RankStationHisViewDto> queryRankStationHisPage(RankStationHisQueryDto queryRankStationHisDto) {
        if (queryRankStationHisDto.getIndex() != null && queryRankStationHisDto.getSize() != null) {
            PageHelper.startPage(queryRankStationHisDto.getIndex(), queryRankStationHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位站位表-历史表列表信息
        List<RankStationHis> infoList = dao.selectList(buildQueryWrapper(queryRankStationHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankStationHis> srcPageInfo = new PageInfo<>(infoList);

        return RankStationHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询人机排位站位表-历史表条件信息
     *
     * @param queryRankStationHisDto 查询人机排位站位表-历史表dto
     * @return 查询人机排位站位表-历史表条件
     */
    private QueryWrapper<RankStationHis> buildQueryWrapper(RankStationHisQueryDto queryRankStationHisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryRankStationHisDto);
    }
}
