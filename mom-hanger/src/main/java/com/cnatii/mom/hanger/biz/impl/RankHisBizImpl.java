package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankHisViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.RankHisBiz;
import com.cnatii.mom.hanger.dao.RankHisDao;
import com.cnatii.mom.hanger.entity.RankHis;
import com.cnatii.mom.hanger.mapper.RankHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位主表-历史表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
public class RankHisBizImpl extends ServiceImpl<RankHisDao, RankHis> implements RankHisBiz {

    private final RankHisDao dao;

    @Autowired(required = false)
    public RankHisBizImpl(RankHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位主表-历史表信息
     *
     * @param addRankHisDto 新增人机排位主表-历史表信息
     * @return 新增人机排位主表-历史表信息
     */
    @Override
    public Boolean add(RankHisAddDto addRankHisDto) {
        RankHis info = RankHisMapper.INSTANCE.addDto2Entity(addRankHisDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setLogNo(StringUtils.defaultString(info.getLogNo()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位主表-历史表信息
     *
     * @param addRankHisDtoList 批量新增人机排位主表-历史表信息
     * @return 批量新增人机排位主表-历史表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankHisAddDto> addRankHisDtoList) {
        List<RankHis> infoList = RankHisMapper.INSTANCE.addDtoList2Entity(addRankHisDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankHis info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setLogNo(StringUtils.defaultString(info.getLogNo()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新人机排位主表-历史表信息
     *
     * @param modifyRankHisDto 更新人机排位主表-历史表信息
     * @return 更新人机排位主表-历史表信息
     */
    @Override
    public Boolean update(RankHisModifyDto modifyRankHisDto) {
        RankHis info = RankHisMapper.INSTANCE.modifyDto2Entity(modifyRankHisDto);

        UpdateWrapper<RankHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位主表-历史表信息
     *
     * @param id 人机排位主表-历史表Id
     * @return 删除人机排位主表-历史表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位主表-历史表 信息
     *
     * @param queryRankHisDto 查询人机排位主表-历史表dto
     * @return 人机排位主表-历史表 信息
     */
    @Override
    public RankHis queryByModel(RankHisQueryDto queryRankHisDto) {
        QueryWrapper<RankHis> queryWrapper = buildQueryWrapper(queryRankHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位主表-历史表ID查询人机排位主表-历史表信息
     *
     * @param id 人机排位主表-历史表ID
     * @return 根据人机排位主表-历史表ID查询人机排位主表-历史表信息
     */
    @Override
    public RankHis queryById(String id) {
        QueryWrapper<RankHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位主表-历史表列表（不分页）
     *
     * @param queryRankHisDto 查询人机排位主表-历史表dto
     * @return 人机排位主表-历史表列表
     */
    @Override
    public List<RankHis> queryList(RankHisQueryDto queryRankHisDto) {

        // 1、查询人机排位主表-历史表列表信息
        return dao.selectList(buildQueryWrapper(queryRankHisDto));
    }


    /**
     * 分页查询人机排位主表-历史表列表
     *
     * @param queryRankHisDto 查询人机排位主表-历史表dto
     * @return 人机排位主表-历史表列表
     */
    @Override
    public PageInfo<RankHisViewDto> queryRankHisPage(RankHisQueryDto queryRankHisDto) {
        if (queryRankHisDto.getIndex() != null && queryRankHisDto.getSize() != null) {
            PageHelper.startPage(queryRankHisDto.getIndex(), queryRankHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位主表-历史表列表信息
        List<RankHis> infoList = dao.selectList(buildQueryWrapper(queryRankHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankHis> srcPageInfo = new PageInfo<>(infoList);

        return RankHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询人机排位主表-历史表条件信息
     *
     * @param queryRankHisDto 查询人机排位主表-历史表dto
     * @return 查询人机排位主表-历史表条件
     */
    private QueryWrapper<RankHis> buildQueryWrapper(RankHisQueryDto queryRankHisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryRankHisDto);
    }
}
