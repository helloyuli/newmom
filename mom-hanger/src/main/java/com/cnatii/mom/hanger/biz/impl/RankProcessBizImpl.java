package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessViewDto;
import com.cnatii.mom.hanger.biz.RankProcessBiz;
import com.cnatii.mom.hanger.dao.RankProcessDao;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.cnatii.mom.hanger.mapper.RankProcessMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Service
public class RankProcessBizImpl extends ServiceImpl<RankProcessDao, RankProcess> implements RankProcessBiz {

    private final RankProcessDao dao;

    @Autowired(required = false)
    public RankProcessBizImpl(RankProcessDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位工序表信息
     *
     * @param addRankProcessDto 新增人机排位工序表信息
     * @return 新增人机排位工序表信息
     */
    @Override
    public Boolean add(RankProcessAddDto addRankProcessDto) {
        RankProcess info = RankProcessMapper.INSTANCE.addDto2Entity(addRankProcessDto);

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
     * 批量新增人机排位工序表信息
     *
     * @param addRankProcessDtoList 批量新增人机排位工序表信息
     * @return 批量新增人机排位工序表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankProcessAddDto> addRankProcessDtoList) {
        List<RankProcess> infoList = RankProcessMapper.INSTANCE.addDtoList2Entity(addRankProcessDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankProcess info : infoList) {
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
     * 更新人机排位工序表信息
     *
     * @param modifyRankProcessDto 更新人机排位工序表信息
     * @return 更新人机排位工序表信息
     */
    @Override
    public Boolean update(RankProcessModifyDto modifyRankProcessDto) {
        RankProcess info = RankProcessMapper.INSTANCE.modifyDto2Entity(modifyRankProcessDto);

        UpdateWrapper<RankProcess> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankProcess::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位工序表信息
     *
     * @param id 人机排位工序表Id
     * @return 删除人机排位工序表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcess::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位工序表 信息
     *
     * @param queryRankProcessDto 查询人机排位工序表dto
     * @return 人机排位工序表 信息
     */
    @Override
    public RankProcess queryByModel(RankProcessQueryDto queryRankProcessDto) {
        QueryWrapper<RankProcess> queryWrapper = buildQueryWrapper(queryRankProcessDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位工序表ID查询人机排位工序表信息
     *
     * @param id 人机排位工序表ID
     * @return 根据人机排位工序表ID查询人机排位工序表信息
     */
    @Override
    public RankProcess queryById(String id) {
        QueryWrapper<RankProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcess::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位工序表列表（不分页）
     *
     * @param queryRankProcessDto 查询人机排位工序表dto
     * @return 人机排位工序表列表
     */
    @Override
    public List<RankProcess> queryList(RankProcessQueryDto queryRankProcessDto) {

        // 1、查询人机排位工序表列表信息
        return dao.selectList(buildQueryWrapper(queryRankProcessDto));
    }


    /**
     * 分页查询人机排位工序表列表
     *
     * @param queryRankProcessDto 查询人机排位工序表dto
     * @return 人机排位工序表列表
     */
    @Override
    public PageInfo<RankProcessViewDto> queryRankProcessPage(RankProcessQueryDto queryRankProcessDto) {
        if (queryRankProcessDto.getIndex() != null && queryRankProcessDto.getSize() != null) {
            PageHelper.startPage(queryRankProcessDto.getIndex(), queryRankProcessDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位工序表列表信息
        List<RankProcess> infoList = dao.selectList(buildQueryWrapper(queryRankProcessDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankProcess> srcPageInfo = new PageInfo<>(infoList);

        return RankProcessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询人机排位工序表条件信息
     *
     * @param queryRankProcessDto 查询人机排位工序表dto
     * @return 查询人机排位工序表条件
     */
    private QueryWrapper<RankProcess> buildQueryWrapper(RankProcessQueryDto queryRankProcessDto) {
        QueryWrapper<RankProcess> queryWrapper = new QueryWrapper<>();

        extracted(queryRankProcessDto, queryWrapper);

        extracted1(queryRankProcessDto, queryWrapper);

        if (StrUtil.isNotBlank(queryRankProcessDto.getUpdateName())) {
            queryWrapper.like("update_name", queryRankProcessDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryRankProcessDto.getEqUpdateName());
        }


        if (queryRankProcessDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryRankProcessDto.getUpdateTime());
        }


        if (queryRankProcessDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryRankProcessDto.getDelFlag());
        }

        // 创建时间条件
        if (queryRankProcessDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryRankProcessDto.getStartCreateTime());
        }
        if (queryRankProcessDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryRankProcessDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryRankProcessDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryRankProcessDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted1(RankProcessQueryDto queryRankProcessDto, QueryWrapper<RankProcess> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankProcessDto.getProcessId())) {
            queryWrapper.like("process_id", queryRankProcessDto.getProcessId());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqProcessId())) {
            queryWrapper.eq("process_id", queryRankProcessDto.getEqProcessId());
        }
        if (CollUtil.isNotEmpty(queryRankProcessDto.getProcessIdList())) {
            queryWrapper.in("process_id", queryRankProcessDto.getProcessIdList());
        }

        if (StrUtil.isNotBlank(queryRankProcessDto.getProcessName())) {
            queryWrapper.like("process_name", queryRankProcessDto.getProcessName());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqProcessName())) {
            queryWrapper.eq("process_name", queryRankProcessDto.getEqProcessName());
        }


        if (queryRankProcessDto.getProcessStandTime() != null) {
            queryWrapper.eq("process_stand_time", queryRankProcessDto.getProcessStandTime());
        }


        if (queryRankProcessDto.getLineType() != null) {
            queryWrapper.eq("line_type", queryRankProcessDto.getLineType());
        }


        if (StrUtil.isNotBlank(queryRankProcessDto.getCreator())) {
            queryWrapper.like("creator", queryRankProcessDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqCreator())) {
            queryWrapper.eq("creator", queryRankProcessDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryRankProcessDto.getCreateName())) {
            queryWrapper.like("create_name", queryRankProcessDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryRankProcessDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryRankProcessDto.getUpdater())) {
            queryWrapper.like("updater", queryRankProcessDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryRankProcessDto.getEqUpdater());
        }
    }

    private void extracted(RankProcessQueryDto queryRankProcessDto, QueryWrapper<RankProcess> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankProcessDto.getId())) {
            queryWrapper.eq("id", queryRankProcessDto.getId());
        }

        if (CollUtil.isNotEmpty(queryRankProcessDto.getIdList())) {
            queryWrapper.in("id", queryRankProcessDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryRankProcessDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryRankProcessDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryRankProcessDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryRankProcessDto.getModelId())) {
            queryWrapper.like("model_id", queryRankProcessDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryRankProcessDto.getEqModelId());
        }


        if (StrUtil.isNotBlank(queryRankProcessDto.getModelCode())) {
            queryWrapper.like("model_code", queryRankProcessDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryRankProcessDto.getEqModelCode());
        }


        if (StrUtil.isNotBlank(queryRankProcessDto.getArticleNo())) {
            queryWrapper.like("article_no", queryRankProcessDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryRankProcessDto.getEqArticleNo());
        }

        if (StrUtil.isNotBlank(queryRankProcessDto.getRankId())) {
            queryWrapper.like("rank_id", queryRankProcessDto.getRankId());
        }
        if (StrUtil.isNotBlank(queryRankProcessDto.getEqRankId())) {
            queryWrapper.eq("rank_id", queryRankProcessDto.getEqRankId());
        }
        if (CollUtil.isNotEmpty(queryRankProcessDto.getRankIdList())) {
            queryWrapper.in("rank_id", queryRankProcessDto.getRankIdList());
        }
    }
}
