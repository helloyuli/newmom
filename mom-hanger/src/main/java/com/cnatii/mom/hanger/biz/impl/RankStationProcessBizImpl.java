package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankStationProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessViewDto;
import com.cnatii.mom.hanger.biz.RankStationProcessBiz;
import com.cnatii.mom.hanger.dao.RankStationProcessDao;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.mapper.RankStationProcessMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位站位工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Service
public class RankStationProcessBizImpl extends ServiceImpl<RankStationProcessDao, RankStationProcess> implements RankStationProcessBiz {

    private final RankStationProcessDao dao;

    @Autowired(required = false)
    public RankStationProcessBizImpl(RankStationProcessDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位站位工序表信息
     *
     * @param addRankStationProcessDto 新增人机排位站位工序表信息
     * @return 新增人机排位站位工序表信息
     */
    @Override
    public Boolean add(RankStationProcessAddDto addRankStationProcessDto) {
        RankStationProcess info = RankStationProcessMapper.INSTANCE.addDto2Entity(addRankStationProcessDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setRankStationId(StringUtils.defaultString(info.getRankStationId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位站位工序表信息
     *
     * @param addRankStationProcessDtoList 批量新增人机排位站位工序表信息
     * @return 批量新增人机排位站位工序表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankStationProcessAddDto> addRankStationProcessDtoList) {
        List<RankStationProcess> infoList = RankStationProcessMapper.INSTANCE.addDtoList2Entity(addRankStationProcessDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankStationProcess info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setRankStationId(StringUtils.defaultString(info.getRankStationId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新人机排位站位工序表信息
     *
     * @param modifyRankStationProcessDto 更新人机排位站位工序表信息
     * @return 更新人机排位站位工序表信息
     */
    @Override
    public Boolean update(RankStationProcessModifyDto modifyRankStationProcessDto) {
        RankStationProcess info = RankStationProcessMapper.INSTANCE.modifyDto2Entity(modifyRankStationProcessDto);

        UpdateWrapper<RankStationProcess> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankStationProcess::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位站位工序表信息
     *
     * @param id 人机排位站位工序表Id
     * @return 删除人机排位站位工序表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankStationProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStationProcess::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位站位工序表 信息
     *
     * @param queryRankStationProcessDto 查询人机排位站位工序表dto
     * @return 人机排位站位工序表 信息
     */
    @Override
    public RankStationProcess queryByModel(RankStationProcessQueryDto queryRankStationProcessDto) {
        QueryWrapper<RankStationProcess> queryWrapper = buildQueryWrapper(queryRankStationProcessDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位站位工序表ID查询人机排位站位工序表信息
     *
     * @param id 人机排位站位工序表ID
     * @return 根据人机排位站位工序表ID查询人机排位站位工序表信息
     */
    @Override
    public RankStationProcess queryById(String id) {
        QueryWrapper<RankStationProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStationProcess::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位站位工序表列表（不分页）
     *
     * @param queryRankStationProcessDto 查询人机排位站位工序表dto
     * @return 人机排位站位工序表列表
     */
    @Override
    public List<RankStationProcess> queryList(RankStationProcessQueryDto queryRankStationProcessDto) {

        // 1、查询人机排位站位工序表列表信息
        return dao.selectList(buildQueryWrapper(queryRankStationProcessDto));
    }


    /**
     * 分页查询人机排位站位工序表列表
     *
     * @param queryRankStationProcessDto 查询人机排位站位工序表dto
     * @return 人机排位站位工序表列表
     */
    @Override
    public PageInfo<RankStationProcessViewDto> queryRankStationProcessPage(RankStationProcessQueryDto queryRankStationProcessDto) {
        if (queryRankStationProcessDto.getIndex() != null && queryRankStationProcessDto.getSize() != null) {
            PageHelper.startPage(queryRankStationProcessDto.getIndex(), queryRankStationProcessDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位站位工序表列表信息
        List<RankStationProcess> infoList = dao.selectList(buildQueryWrapper(queryRankStationProcessDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankStationProcess> srcPageInfo = new PageInfo<>(infoList);

        return RankStationProcessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询已经存在站位下的工序信息
     *
     * @param rankId 等级id
     * @return {@link List}<{@link RankStationProcessViewDto}>
     */
    @Override
    public List<RankStationProcessViewDto> queryExistStationProcess(String rankId) {
        return dao.queryExistStationProcess(rankId);
    }


    /**
     * 组装查询人机排位站位工序表条件信息
     *
     * @param queryRankStationProcessDto 查询人机排位站位工序表dto
     * @return 查询人机排位站位工序表条件
     */
    private QueryWrapper<RankStationProcess> buildQueryWrapper(RankStationProcessQueryDto queryRankStationProcessDto) {
        QueryWrapper<RankStationProcess> queryWrapper = new QueryWrapper<>();

        extracted(queryRankStationProcessDto, queryWrapper);

        extracted1(queryRankStationProcessDto, queryWrapper);

        extracted2(queryRankStationProcessDto, queryWrapper);

        if (StrUtil.isBlank(queryRankStationProcessDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryRankStationProcessDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }


        return queryWrapper;
    }

    private void extracted2(RankStationProcessQueryDto queryRankStationProcessDto, QueryWrapper<RankStationProcess> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getCreator())) {
            queryWrapper.like("creator", queryRankStationProcessDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqCreator())) {
            queryWrapper.eq("creator", queryRankStationProcessDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryRankStationProcessDto.getCreateName())) {
            queryWrapper.like("create_name", queryRankStationProcessDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryRankStationProcessDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryRankStationProcessDto.getUpdater())) {
            queryWrapper.like("updater", queryRankStationProcessDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryRankStationProcessDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryRankStationProcessDto.getUpdateName())) {
            queryWrapper.like("update_name", queryRankStationProcessDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryRankStationProcessDto.getEqUpdateName());
        }


        if (queryRankStationProcessDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryRankStationProcessDto.getUpdateTime());
        }


        if (queryRankStationProcessDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryRankStationProcessDto.getDelFlag());
        }

        // 创建时间条件
        if (queryRankStationProcessDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryRankStationProcessDto.getStartCreateTime());
        }
        if (queryRankStationProcessDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryRankStationProcessDto.getEndCreateTime());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getProcessCode())) {
            queryWrapper.eq("process_code", queryRankStationProcessDto.getProcessCode());
        }
        if (CollUtil.isNotEmpty(queryRankStationProcessDto.getProcessCodeList())) {
            queryWrapper.in("process_code", queryRankStationProcessDto.getProcessCodeList());
        }
    }

    private void extracted1(RankStationProcessQueryDto queryRankStationProcessDto, QueryWrapper<RankStationProcess> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getModelCode())) {
            queryWrapper.like("model_code", queryRankStationProcessDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryRankStationProcessDto.getEqModelCode());
        }


        if (StrUtil.isNotBlank(queryRankStationProcessDto.getArticleNo())) {
            queryWrapper.like("article_no", queryRankStationProcessDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryRankStationProcessDto.getEqArticleNo());
        }


        if (StrUtil.isNotBlank(queryRankStationProcessDto.getProcessId())) {
            queryWrapper.like("process_id", queryRankStationProcessDto.getProcessId());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqProcessId())) {
            queryWrapper.eq("process_id", queryRankStationProcessDto.getEqProcessId());
        }
        if (CollUtil.isNotEmpty(queryRankStationProcessDto.getProcessIdList())) {
            queryWrapper.in("process_id", queryRankStationProcessDto.getProcessIdList());
        }

        if (StrUtil.isNotBlank(queryRankStationProcessDto.getProcessName())) {
            queryWrapper.like("process_name", queryRankStationProcessDto.getProcessName());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqProcessName())) {
            queryWrapper.eq("process_name", queryRankStationProcessDto.getEqProcessName());
        }


        if (queryRankStationProcessDto.getLineType() != null) {
            queryWrapper.eq("line_type", queryRankStationProcessDto.getLineType());
        }


        if (queryRankStationProcessDto.getSortNum() != null) {
            queryWrapper.eq("sort_num", queryRankStationProcessDto.getSortNum());
        }
        if (CollUtil.isNotEmpty(queryRankStationProcessDto.getSortNumList())) {
            queryWrapper.in("sort_num", queryRankStationProcessDto.getSortNumList());
        }

        if (queryRankStationProcessDto.getStandTime() != null) {
            queryWrapper.eq("stand_time", queryRankStationProcessDto.getStandTime());
        }


        if (queryRankStationProcessDto.getStatus() != null) {
            queryWrapper.eq("status", queryRankStationProcessDto.getStatus());
        }
    }

    private void extracted(RankStationProcessQueryDto queryRankStationProcessDto, QueryWrapper<RankStationProcess> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getId())) {
            queryWrapper.eq("id", queryRankStationProcessDto.getId());
        }

        if (CollUtil.isNotEmpty(queryRankStationProcessDto.getIdList())) {
            queryWrapper.in("id", queryRankStationProcessDto.getIdList());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getNeId())) {
            queryWrapper.ne("id", queryRankStationProcessDto.getNeId());
        }

        if (StrUtil.isNotBlank(queryRankStationProcessDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryRankStationProcessDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryRankStationProcessDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryRankStationProcessDto.getRankId())) {
            queryWrapper.like("rank_id", queryRankStationProcessDto.getRankId());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqRankId())) {
            queryWrapper.eq("rank_id", queryRankStationProcessDto.getEqRankId());
        }
        if (CollUtil.isNotEmpty(queryRankStationProcessDto.getRankIdList())) {
            queryWrapper.in("rank_id", queryRankStationProcessDto.getRankIdList());
        }

        if (StrUtil.isNotBlank(queryRankStationProcessDto.getRankStationId())) {
            queryWrapper.like("rank_station_id", queryRankStationProcessDto.getRankStationId());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqRankStationId())) {
            queryWrapper.eq("rank_station_id", queryRankStationProcessDto.getEqRankStationId());
        }
        if (CollUtil.isNotEmpty(queryRankStationProcessDto.getRankStationIdList())) {
            queryWrapper.in("rank_station_id", queryRankStationProcessDto.getRankStationIdList());
        }

        if (StrUtil.isNotBlank(queryRankStationProcessDto.getNeRankStationId())) {
            queryWrapper.ne("rank_station_id", queryRankStationProcessDto.getNeRankStationId());
        }

        if (StrUtil.isNotBlank(queryRankStationProcessDto.getModelId())) {
            queryWrapper.like("model_id", queryRankStationProcessDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryRankStationProcessDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryRankStationProcessDto.getEqModelId());
        }
    }
}
