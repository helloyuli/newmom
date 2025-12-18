package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessHisViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.RankProcessHisBiz;
import com.cnatii.mom.hanger.dao.RankProcessHisDao;
import com.cnatii.mom.hanger.entity.RankProcessHis;
import com.cnatii.mom.hanger.mapper.RankProcessHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位工序表-历史表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
public class RankProcessHisBizImpl extends ServiceImpl<RankProcessHisDao, RankProcessHis> implements RankProcessHisBiz {

    private final RankProcessHisDao dao;

    @Autowired(required = false)
    public RankProcessHisBizImpl(RankProcessHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位工序表-历史表信息
     *
     * @param addRankProcessHisDto 新增人机排位工序表-历史表信息
     * @return 新增人机排位工序表-历史表信息
     */
    @Override
    public Boolean add(RankProcessHisAddDto addRankProcessHisDto) {
        RankProcessHis info = RankProcessHisMapper.INSTANCE.addDto2Entity(addRankProcessHisDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位工序表-历史表信息
     *
     * @param addRankProcessHisDtoList 批量新增人机排位工序表-历史表信息
     * @return 批量新增人机排位工序表-历史表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankProcessHisAddDto> addRankProcessHisDtoList) {
        List<RankProcessHis> infoList = RankProcessHisMapper.INSTANCE.addDtoList2Entity(addRankProcessHisDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankProcessHis info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新人机排位工序表-历史表信息
     *
     * @param modifyRankProcessHisDto 更新人机排位工序表-历史表信息
     * @return 更新人机排位工序表-历史表信息
     */
    @Override
    public Boolean update(RankProcessHisModifyDto modifyRankProcessHisDto) {
        RankProcessHis info = RankProcessHisMapper.INSTANCE.modifyDto2Entity(modifyRankProcessHisDto);

        UpdateWrapper<RankProcessHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankProcessHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位工序表-历史表信息
     *
     * @param id 人机排位工序表-历史表Id
     * @return 删除人机排位工序表-历史表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankProcessHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcessHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位工序表-历史表 信息
     *
     * @param queryRankProcessHisDto 查询人机排位工序表-历史表dto
     * @return 人机排位工序表-历史表 信息
     */
    @Override
    public RankProcessHis queryByModel(RankProcessHisQueryDto queryRankProcessHisDto) {
        QueryWrapper<RankProcessHis> queryWrapper = buildQueryWrapper(queryRankProcessHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位工序表-历史表ID查询人机排位工序表-历史表信息
     *
     * @param id 人机排位工序表-历史表ID
     * @return 根据人机排位工序表-历史表ID查询人机排位工序表-历史表信息
     */
    @Override
    public RankProcessHis queryById(String id) {
        QueryWrapper<RankProcessHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcessHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位工序表-历史表列表（不分页）
     *
     * @param queryRankProcessHisDto 查询人机排位工序表-历史表dto
     * @return 人机排位工序表-历史表列表
     */
    @Override
    public List<RankProcessHis> queryList(RankProcessHisQueryDto queryRankProcessHisDto) {

        // 1、查询人机排位工序表-历史表列表信息
        return dao.selectList(buildQueryWrapper(queryRankProcessHisDto));
    }


    /**
     * 分页查询人机排位工序表-历史表列表
     *
     * @param queryRankProcessHisDto 查询人机排位工序表-历史表dto
     * @return 人机排位工序表-历史表列表
     */
    @Override
    public PageInfo<RankProcessHisViewDto> queryRankProcessHisPage(RankProcessHisQueryDto queryRankProcessHisDto) {
        if (queryRankProcessHisDto.getIndex() != null && queryRankProcessHisDto.getSize() != null) {
            PageHelper.startPage(queryRankProcessHisDto.getIndex(), queryRankProcessHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位工序表-历史表列表信息
        List<RankProcessHis> infoList = dao.selectList(buildQueryWrapper(queryRankProcessHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankProcessHis> srcPageInfo = new PageInfo<>(infoList);

        return RankProcessHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询人机排位工序表-历史表条件信息
     *
     * @param queryRankProcessHisDto 查询人机排位工序表-历史表dto
     * @return 查询人机排位工序表-历史表条件
     */
    private QueryWrapper<RankProcessHis> buildQueryWrapper(RankProcessHisQueryDto queryRankProcessHisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryRankProcessHisDto);
    }
}
