package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.hanger.AssignGoalStatus;
import com.cnatii.mom.common.hanger.dto.add.AssignGoalAddDto;
import com.cnatii.mom.common.hanger.dto.modify.AssignGoalModifyDto;
import com.cnatii.mom.common.hanger.dto.query.AssignGoalQueryDto;
import com.cnatii.mom.common.hanger.dto.view.AssignGoalViewDto;
import com.cnatii.mom.hanger.biz.AssignGoalBiz;
import com.cnatii.mom.hanger.dao.AssignGoalDao;
import com.cnatii.mom.hanger.entity.AssignGoal;
import com.cnatii.mom.hanger.mapper.AssignGoalMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂指定打站记录表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@Service
public class AssignGoalBizImpl extends ServiceImpl<AssignGoalDao, AssignGoal> implements AssignGoalBiz {

    private final AssignGoalDao dao;

    @Autowired(required = false)
    public AssignGoalBizImpl(AssignGoalDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂指定打站记录表信息
     *
     * @param addAssignGoalDto 新增吊挂指定打站记录表信息
     * @return 新增吊挂指定打站记录表信息
     */
    @Override
    public Boolean add(AssignGoalAddDto addAssignGoalDto) {
        AssignGoal info = AssignGoalMapper.INSTANCE.addDto2Entity(addAssignGoalDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
        info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
        info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
        info.setCurrentStationCode(StringUtils.defaultString(info.getCurrentStationCode()));
        info.setCurrentStationName(StringUtils.defaultString(info.getCurrentStationName()));
        info.setGoalStationId(StringUtils.defaultString(info.getGoalStationId()));
        info.setGoalStationCode(StringUtils.defaultString(info.getGoalStationCode()));
        info.setGoalStationName(StringUtils.defaultString(info.getGoalStationName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂指定打站记录表信息
     *
     * @param addAssignGoalDtoList 批量新增吊挂指定打站记录表信息
     * @return 批量新增吊挂指定打站记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AssignGoalAddDto> addAssignGoalDtoList) {
        List<AssignGoal> infoList = AssignGoalMapper.INSTANCE.addDtoList2Entity(addAssignGoalDtoList);

        int size = infoList.size();
        int count = 0;
        for (AssignGoal info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
            info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
            info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
            info.setCurrentStationCode(StringUtils.defaultString(info.getCurrentStationCode()));
            info.setCurrentStationName(StringUtils.defaultString(info.getCurrentStationName()));
            info.setGoalStationId(StringUtils.defaultString(info.getGoalStationId()));
            info.setGoalStationCode(StringUtils.defaultString(info.getGoalStationCode()));
            info.setGoalStationName(StringUtils.defaultString(info.getGoalStationName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂指定打站记录表信息
     *
     * @param modifyAssignGoalDto 更新吊挂指定打站记录表信息
     * @return 更新吊挂指定打站记录表信息
     */
    @Override
    public Boolean update(AssignGoalModifyDto modifyAssignGoalDto) {
        AssignGoal info = AssignGoalMapper.INSTANCE.modifyDto2Entity(modifyAssignGoalDto);

        UpdateWrapper<AssignGoal> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AssignGoal::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂指定打站记录表信息
     *
     * @param id 吊挂指定打站记录表Id
     * @return 删除吊挂指定打站记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AssignGoal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AssignGoal::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂指定打站记录表 信息
     *
     * @param queryAssignGoalDto 查询吊挂指定打站记录表dto
     * @return 吊挂指定打站记录表 信息
     */
    @Override
    public AssignGoal queryByModel(AssignGoalQueryDto queryAssignGoalDto) {
        QueryWrapper<AssignGoal> queryWrapper = buildQueryWrapper(queryAssignGoalDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂指定打站记录表ID查询吊挂指定打站记录表信息
     *
     * @param id 吊挂指定打站记录表ID
     * @return 根据吊挂指定打站记录表ID查询吊挂指定打站记录表信息
     */
    @Override
    public AssignGoal queryById(String id) {
        QueryWrapper<AssignGoal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AssignGoal::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂指定打站记录表列表（不分页）
     *
     * @param queryAssignGoalDto 查询吊挂指定打站记录表dto
     * @return 吊挂指定打站记录表列表
     */
    @Override
    public List<AssignGoal> queryList(AssignGoalQueryDto queryAssignGoalDto) {

        // 1、查询吊挂指定打站记录表列表信息
        return dao.selectList(buildQueryWrapper(queryAssignGoalDto));
    }


    /**
     * 分页查询吊挂指定打站记录表列表
     *
     * @param queryAssignGoalDto 查询吊挂指定打站记录表dto
     * @return 吊挂指定打站记录表列表
     */
    @Override
    public PageInfo<AssignGoalViewDto> queryAssignGoalPage(AssignGoalQueryDto queryAssignGoalDto) {
        if (queryAssignGoalDto.getIndex() != null && queryAssignGoalDto.getSize() != null) {
            PageHelper.startPage(queryAssignGoalDto.getIndex(), queryAssignGoalDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryAssignGoalDto.getCreateTimeList())) {
            List<String> dayDates = queryAssignGoalDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToLDT(dayDates.get(0).toString());
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToLDT(dayDates.get(1).toString());
            queryAssignGoalDto.setStartCreateTime(startDateTime);
            queryAssignGoalDto.setEndCreateTime(endDateTime);
        } else {
            //无时间区间 默认查询当天
            queryAssignGoalDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(LocalDate.now().atStartOfDay()));
            queryAssignGoalDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(LocalDate.now().atStartOfDay()));
        }

        // 1、查询吊挂指定打站记录表列表信息
        List<AssignGoal> infoList = dao.selectList(buildQueryWrapper(queryAssignGoalDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AssignGoal> srcPageInfo = new PageInfo<>(infoList);
        PageInfo<AssignGoalViewDto> assignGoalViewDtoPageInfo = AssignGoalMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);

        //状态Name值转换
        for (AssignGoalViewDto assignGoalViewDto : assignGoalViewDtoPageInfo.getList()) {
            assignGoalViewDto.setFinishStatusName(AssignGoalStatus.getNameByCode(assignGoalViewDto.getFinishStatus()));
        }

        return assignGoalViewDtoPageInfo;
    }


    /**
     * 组装查询吊挂指定打站记录表条件信息
     *
     * @param queryAssignGoalDto 查询吊挂指定打站记录表dto
     * @return 查询吊挂指定打站记录表条件
     */
    private QueryWrapper<AssignGoal> buildQueryWrapper(AssignGoalQueryDto queryAssignGoalDto) {
        QueryWrapper<AssignGoal> queryWrapper = new QueryWrapper<>();

        extracted(queryAssignGoalDto, queryWrapper);

        if (StrUtil.isNotBlank(queryAssignGoalDto.getColor())) {
            queryWrapper.like("color", queryAssignGoalDto.getColor());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqColor())) {
            queryWrapper.eq("color", queryAssignGoalDto.getEqColor());
        }

        extracted1(queryAssignGoalDto, queryWrapper);

        extracted2(queryAssignGoalDto, queryWrapper);

        if (StrUtil.isNotBlank(queryAssignGoalDto.getUpdater())) {
            queryWrapper.like("updater", queryAssignGoalDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryAssignGoalDto.getEqUpdater());
        }


        extracted3(queryAssignGoalDto, queryWrapper);

        if (StrUtil.isBlank(queryAssignGoalDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryAssignGoalDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted3(AssignGoalQueryDto queryAssignGoalDto, QueryWrapper<AssignGoal> queryWrapper) {
        if (StrUtil.isNotBlank(queryAssignGoalDto.getUpdateName())) {
            queryWrapper.like("update_name", queryAssignGoalDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryAssignGoalDto.getEqUpdateName());
        }


        if (queryAssignGoalDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryAssignGoalDto.getUpdateTime());
        }


        if (queryAssignGoalDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryAssignGoalDto.getDelFlag());
        }

        if (queryAssignGoalDto.getFinishStatus() != null) {
            queryWrapper.eq("finish_status", queryAssignGoalDto.getFinishStatus());
        }

        // 创建时间条件
        if (queryAssignGoalDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryAssignGoalDto.getStartCreateTime());
        }
        if (queryAssignGoalDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryAssignGoalDto.getEndCreateTime());
        }
    }

    private void extracted2(AssignGoalQueryDto queryAssignGoalDto, QueryWrapper<AssignGoal> queryWrapper) {
        if (StrUtil.isNotBlank(queryAssignGoalDto.getCurrentStationCode())) {
            queryWrapper.like("current_station_code", queryAssignGoalDto.getCurrentStationCode());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqCurrentStationCode())) {
            queryWrapper.eq("current_station_code", queryAssignGoalDto.getEqCurrentStationCode());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getCurrentStationName())) {
            queryWrapper.like("current_station_name", queryAssignGoalDto.getCurrentStationName());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqCurrentStationName())) {
            queryWrapper.eq("current_station_name", queryAssignGoalDto.getEqCurrentStationName());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getGoalStationId())) {
            queryWrapper.like("goal_station_id", queryAssignGoalDto.getGoalStationId());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqGoalStationId())) {
            queryWrapper.eq("goal_station_id", queryAssignGoalDto.getEqGoalStationId());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getGoalStationCode())) {
            queryWrapper.like("goal_station_code", queryAssignGoalDto.getGoalStationCode());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqGoalStationCode())) {
            queryWrapper.eq("goal_station_code", queryAssignGoalDto.getEqGoalStationCode());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getGoalStationName())) {
            queryWrapper.like("goal_station_name", queryAssignGoalDto.getGoalStationName());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqGoalStationName())) {
            queryWrapper.eq("goal_station_name", queryAssignGoalDto.getEqGoalStationName());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getCreator())) {
            queryWrapper.like("creator", queryAssignGoalDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqCreator())) {
            queryWrapper.eq("creator", queryAssignGoalDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getCreateName())) {
            queryWrapper.like("create_name", queryAssignGoalDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryAssignGoalDto.getEqCreateName());
        }
    }

    private void extracted1(AssignGoalQueryDto queryAssignGoalDto, QueryWrapper<AssignGoal> queryWrapper) {
        if (StrUtil.isNotBlank(queryAssignGoalDto.getCarrierId())) {
            queryWrapper.like("carrier_id", queryAssignGoalDto.getCarrierId());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqCarrierId())) {
            queryWrapper.eq("carrier_id", queryAssignGoalDto.getEqCarrierId());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getCarrierCode())) {
            queryWrapper.like("carrier_code", queryAssignGoalDto.getCarrierCode());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqCarrierCode())) {
            queryWrapper.eq("carrier_code", queryAssignGoalDto.getEqCarrierCode());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getLineId())) {
            queryWrapper.like("line_id", queryAssignGoalDto.getLineId());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqLineId())) {
            queryWrapper.eq("line_id", queryAssignGoalDto.getEqLineId());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getLineCode())) {
            queryWrapper.like("line_code", queryAssignGoalDto.getLineCode());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqLineCode())) {
            queryWrapper.eq("line_code", queryAssignGoalDto.getEqLineCode());
        }

        if (queryAssignGoalDto.getEqFinishStatus()!=null) {
            queryWrapper.eq("finish_status", queryAssignGoalDto.getEqFinishStatus());
        }

        if (StrUtil.isNotBlank(queryAssignGoalDto.getLineName())) {
            queryWrapper.like("line_name", queryAssignGoalDto.getLineName());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqLineName())) {
            queryWrapper.eq("line_name", queryAssignGoalDto.getEqLineName());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getCurrentStationId())) {
            queryWrapper.like("current_station_id", queryAssignGoalDto.getCurrentStationId());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqCurrentStationId())) {
            queryWrapper.eq("current_station_id", queryAssignGoalDto.getEqCurrentStationId());
        }
    }

    private void extracted(AssignGoalQueryDto queryAssignGoalDto, QueryWrapper<AssignGoal> queryWrapper) {
        if (StrUtil.isNotBlank(queryAssignGoalDto.getId())) {
            queryWrapper.eq("id", queryAssignGoalDto.getId());
        }

        if (CollUtil.isNotEmpty(queryAssignGoalDto.getIdList())) {
            queryWrapper.in("id", queryAssignGoalDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryAssignGoalDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryAssignGoalDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getSingleFlowId())) {
            queryWrapper.like("single_flow_id", queryAssignGoalDto.getSingleFlowId());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqSingleFlowId())) {
            queryWrapper.eq("single_flow_id", queryAssignGoalDto.getEqSingleFlowId());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getSingleFlowCode())) {
            queryWrapper.like("single_flow_code", queryAssignGoalDto.getSingleFlowCode());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqSingleFlowCode())) {
            queryWrapper.eq("single_flow_code", queryAssignGoalDto.getEqSingleFlowCode());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getModelCode())) {
            queryWrapper.like("model_code", queryAssignGoalDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryAssignGoalDto.getEqModelCode());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getArticleNo())) {
            queryWrapper.like("article_no", queryAssignGoalDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryAssignGoalDto.getEqArticleNo());
        }


        if (StrUtil.isNotBlank(queryAssignGoalDto.getMeasures())) {
            queryWrapper.like("measures", queryAssignGoalDto.getMeasures());
        }
        if (StrUtil.isNotBlank(queryAssignGoalDto.getEqMeasures())) {
            queryWrapper.eq("measures", queryAssignGoalDto.getEqMeasures());
        }
    }
}
