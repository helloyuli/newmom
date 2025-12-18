package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
import com.cnatii.mom.hanger.biz.RankStationBiz;
import com.cnatii.mom.hanger.dao.RankStationDao;
import com.cnatii.mom.hanger.entity.RankStation;
import com.cnatii.mom.hanger.mapper.RankStationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位站位表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Service
public class RankStationBizImpl extends ServiceImpl<RankStationDao, RankStation> implements RankStationBiz {

    private final RankStationDao dao;

    @Autowired(required = false)
    public RankStationBizImpl(RankStationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位站位表信息
     *
     * @param addRankStationDto 新增人机排位站位表信息
     * @return 新增人机排位站位表信息
     */
    @Override
    public Boolean add(RankStationAddDto addRankStationDto) {
        RankStation info = RankStationMapper.INSTANCE.addDto2Entity(addRankStationDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationUserId(StringUtils.defaultString(info.getStationUserId()));
        info.setStationUserName(StringUtils.defaultString(info.getStationUserName()));
        info.setStationDeviceId(StringUtils.defaultString(info.getStationDeviceId()));
        info.setStationDeviceName(StringUtils.defaultString(info.getStationDeviceName()));
        info.setStationLineId(StringUtils.defaultString(info.getStationLineId()));
        info.setStationLineName(StringUtils.defaultString(info.getStationLineName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位站位表信息
     *
     * @param addRankStationDtoList 批量新增人机排位站位表信息
     * @return 批量新增人机排位站位表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankStationAddDto> addRankStationDtoList) {
        List<RankStation> infoList = RankStationMapper.INSTANCE.addDtoList2Entity(addRankStationDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankStation info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationUserId(StringUtils.defaultString(info.getStationUserId()));
            info.setStationUserName(StringUtils.defaultString(info.getStationUserName()));
            info.setStationDeviceId(StringUtils.defaultString(info.getStationDeviceId()));
            info.setStationDeviceName(StringUtils.defaultString(info.getStationDeviceName()));
            info.setStationLineId(StringUtils.defaultString(info.getStationLineId()));
            info.setStationLineName(StringUtils.defaultString(info.getStationLineName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新人机排位站位表信息
     *
     * @param modifyRankStationDto 更新人机排位站位表信息
     * @return 更新人机排位站位表信息
     */
    @Override
    public Boolean update(RankStationModifyDto modifyRankStationDto) {
        RankStation info = RankStationMapper.INSTANCE.modifyDto2Entity(modifyRankStationDto);

        UpdateWrapper<RankStation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankStation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位站位表信息
     *
     * @param id 人机排位站位表Id
     * @return 删除人机排位站位表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankStation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位站位表 信息
     *
     * @param queryRankStationDto 查询人机排位站位表dto
     * @return 人机排位站位表 信息
     */
    @Override
    public RankStation queryByModel(RankStationQueryDto queryRankStationDto) {
        QueryWrapper<RankStation> queryWrapper = buildQueryWrapper(queryRankStationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位站位表ID查询人机排位站位表信息
     *
     * @param id 人机排位站位表ID
     * @return 根据人机排位站位表ID查询人机排位站位表信息
     */
    @Override
    public RankStation queryById(String id) {
        QueryWrapper<RankStation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankStation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位站位表列表（不分页）
     *
     * @param queryRankStationDto 查询人机排位站位表dto
     * @return 人机排位站位表列表
     */
    @Override
    public List<RankStation> queryList(RankStationQueryDto queryRankStationDto) {

        // 1、查询人机排位站位表列表信息
        return dao.selectList(buildQueryWrapper(queryRankStationDto));
    }


    /**
     * 分页查询人机排位站位表列表
     *
     * @param queryRankStationDto 查询人机排位站位表dto
     * @return 人机排位站位表列表
     */
    @Override
    public PageInfo<RankStationViewDto> queryRankStationPage(RankStationQueryDto queryRankStationDto) {
        if (queryRankStationDto.getIndex() != null && queryRankStationDto.getSize() != null) {
            PageHelper.startPage(queryRankStationDto.getIndex(), queryRankStationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位站位表列表信息
        List<RankStation> infoList = dao.selectList(buildQueryWrapper(queryRankStationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankStation> srcPageInfo = new PageInfo<>(infoList);

        return RankStationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public RankStation innerJoinQuery(String rankId, String articleNo, String stationId) {

        return dao.joinQuery(rankId, articleNo, stationId);
    }


    /**
     * 组装查询人机排位站位表条件信息
     *
     * @param queryRankStationDto 查询人机排位站位表dto
     * @return 查询人机排位站位表条件
     */
    private QueryWrapper<RankStation> buildQueryWrapper(RankStationQueryDto queryRankStationDto) {
        QueryWrapper<RankStation> queryWrapper = new QueryWrapper<>();

        extracted(queryRankStationDto, queryWrapper);

        if (StrUtil.isNotBlank(queryRankStationDto.getStationId())) {
            queryWrapper.like("station_id", queryRankStationDto.getStationId());
        }

        extracted1(queryRankStationDto, queryWrapper);

        extracted2(queryRankStationDto, queryWrapper);

        if (queryRankStationDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryRankStationDto.getUpdateTime());
        }


        if (queryRankStationDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryRankStationDto.getDelFlag());
        }

        // 创建时间条件
        if (queryRankStationDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryRankStationDto.getStartCreateTime());
        }
        if (queryRankStationDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryRankStationDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryRankStationDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryRankStationDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(RankStationQueryDto queryRankStationDto, QueryWrapper<RankStation> queryWrapper) {
        if (queryRankStationDto.getStandTime() != null) {
            queryWrapper.eq("stand_time", queryRankStationDto.getStandTime());
        }


        if (queryRankStationDto.getEntryRatio() != null) {
            queryWrapper.eq("entry_ratio", queryRankStationDto.getEntryRatio());
        }


        if (queryRankStationDto.getStatus() != null) {
            queryWrapper.eq("status", queryRankStationDto.getStatus());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getCreator())) {
            queryWrapper.like("creator", queryRankStationDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqCreator())) {
            queryWrapper.eq("creator", queryRankStationDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getCreateName())) {
            queryWrapper.like("create_name", queryRankStationDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryRankStationDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getUpdater())) {
            queryWrapper.like("updater", queryRankStationDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryRankStationDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getUpdateName())) {
            queryWrapper.like("update_name", queryRankStationDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryRankStationDto.getEqUpdateName());
        }
    }

    private void extracted1(RankStationQueryDto queryRankStationDto, QueryWrapper<RankStation> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankStationDto.getEqStationId())) {
            queryWrapper.eq("station_id", queryRankStationDto.getEqStationId());
        }
        if (CollUtil.isNotEmpty(queryRankStationDto.getStationIdList())) {
            queryWrapper.in("station_id", queryRankStationDto.getStationIdList());
        }

        if (StrUtil.isNotBlank(queryRankStationDto.getStationUserId())) {
            queryWrapper.like("station_user_id", queryRankStationDto.getStationUserId());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqStationUserId())) {
            queryWrapper.eq("station_user_id", queryRankStationDto.getEqStationUserId());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getStationUserName())) {
            queryWrapper.like("station_user_name", queryRankStationDto.getStationUserName());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqStationUserName())) {
            queryWrapper.eq("station_user_name", queryRankStationDto.getEqStationUserName());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getStationDeviceId())) {
            queryWrapper.like("station_device_id", queryRankStationDto.getStationDeviceId());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqStationDeviceId())) {
            queryWrapper.eq("station_device_id", queryRankStationDto.getEqStationDeviceId());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getStationDeviceName())) {
            queryWrapper.like("station_device_name", queryRankStationDto.getStationDeviceName());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqStationDeviceName())) {
            queryWrapper.eq("station_device_name", queryRankStationDto.getEqStationDeviceName());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getStationLineId())) {
            queryWrapper.like("station_line_id", queryRankStationDto.getStationLineId());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqStationLineId())) {
            queryWrapper.eq("station_line_id", queryRankStationDto.getEqStationLineId());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getStationLineName())) {
            queryWrapper.like("station_line_name", queryRankStationDto.getStationLineName());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqStationLineName())) {
            queryWrapper.eq("station_line_name", queryRankStationDto.getEqStationLineName());
        }
    }

    private void extracted(RankStationQueryDto queryRankStationDto, QueryWrapper<RankStation> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankStationDto.getId())) {
            queryWrapper.eq("id", queryRankStationDto.getId());
        }

        if (CollUtil.isNotEmpty(queryRankStationDto.getIdList())) {
            queryWrapper.in("id", queryRankStationDto.getIdList());
        }
        if (Boolean.TRUE.equals(queryRankStationDto.getFixData())) {
            queryWrapper.isNotNull("connect_process_sort_number");
            queryWrapper.isNull("connect_process_code");
        }

        if (StrUtil.isNotBlank(queryRankStationDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryRankStationDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryRankStationDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getRankId())) {
            queryWrapper.like("rank_id", queryRankStationDto.getRankId());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqRankId())) {
            queryWrapper.eq("rank_id", queryRankStationDto.getEqRankId());
        }
        if (CollUtil.isNotEmpty(queryRankStationDto.getRankIdList())) {
            queryWrapper.in("rank_id", queryRankStationDto.getRankIdList());
        }

        if (StrUtil.isNotBlank(queryRankStationDto.getModelId())) {
            queryWrapper.like("model_id", queryRankStationDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryRankStationDto.getEqModelId());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getModelCode())) {
            queryWrapper.like("model_code", queryRankStationDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryRankStationDto.getEqModelCode());
        }


        if (StrUtil.isNotBlank(queryRankStationDto.getArticleNo())) {
            queryWrapper.like("article_no", queryRankStationDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryRankStationDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryRankStationDto.getEqArticleNo());
        }
    }
}
