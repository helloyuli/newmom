package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.hanger.dto.add.OverhaulStatisticsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulStatisticsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulStatisticsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulStatisticsViewDto;
import com.cnatii.mom.hanger.biz.OverhaulStatisticsBiz;
import com.cnatii.mom.hanger.dao.OverhaulStatisticsDao;
import com.cnatii.mom.hanger.entity.OverhaulStatistics;
import com.cnatii.mom.hanger.mapper.OverhaulStatisticsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂返修处理统计表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@Service
public class OverhaulStatisticsBizImpl extends ServiceImpl<OverhaulStatisticsDao, OverhaulStatistics> implements OverhaulStatisticsBiz {

    private final OverhaulStatisticsDao dao;

    @Autowired(required = false)
    public OverhaulStatisticsBizImpl(OverhaulStatisticsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂返修处理统计表信息
     *
     * @param addOverhaulStatisticsDto 新增吊挂返修处理统计表信息
     * @return 新增吊挂返修处理统计表信息
     */
    @Override
    public Boolean add(OverhaulStatisticsAddDto addOverhaulStatisticsDto) {
        OverhaulStatistics info = OverhaulStatisticsMapper.INSTANCE.addDto2Entity(addOverhaulStatisticsDto);
        if (addOverhaulStatisticsDto.getIsAutoFillSpecial() != null && addOverhaulStatisticsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOverhaulStatisticsDto.getIsAutoFill() != null && addOverhaulStatisticsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setAbnormalMemo(StringUtils.defaultString(info.getAbnormalMemo()));
        info.setActionPlan(StringUtils.defaultString(info.getActionPlan()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂返修处理统计表信息
     *
     * @param addOverhaulStatisticsDtoList 批量新增吊挂返修处理统计表信息
     * @return 批量新增吊挂返修处理统计表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OverhaulStatisticsAddDto> addOverhaulStatisticsDtoList) {
        List<OverhaulStatistics> infoList = OverhaulStatisticsMapper.INSTANCE.addDtoList2Entity(addOverhaulStatisticsDtoList);
        if (addOverhaulStatisticsDtoList.get(0).getIsAutoFill() != null && addOverhaulStatisticsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addOverhaulStatisticsDtoList.get(0).getIsAutoFillSpecial() != null && addOverhaulStatisticsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (OverhaulStatistics info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setAbnormalMemo(StringUtils.defaultString(info.getAbnormalMemo()));
            info.setActionPlan(StringUtils.defaultString(info.getActionPlan()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新吊挂返修处理统计表信息
     *
     * @param modifyOverhaulStatisticsDto 更新吊挂返修处理统计表信息
     * @return 更新吊挂返修处理统计表信息
     */
    @Override
    public Boolean update(OverhaulStatisticsModifyDto modifyOverhaulStatisticsDto) {
        OverhaulStatistics info = OverhaulStatisticsMapper.INSTANCE.modifyDto2Entity(modifyOverhaulStatisticsDto);
        if (modifyOverhaulStatisticsDto.getIsAutoFillSpecial() != null && modifyOverhaulStatisticsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOverhaulStatisticsDto.getIsAutoFill() != null && modifyOverhaulStatisticsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OverhaulStatistics> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OverhaulStatistics::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂返修处理统计表信息
     *
     * @param id 吊挂返修处理统计表Id
     * @return 删除吊挂返修处理统计表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OverhaulStatistics> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OverhaulStatistics::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂返修处理统计表 信息
     *
     * @param queryOverhaulStatisticsDto 查询吊挂返修处理统计表dto
     * @return 吊挂返修处理统计表 信息
     */
    @Override
    public OverhaulStatistics queryByModel(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto) {
        QueryWrapper<OverhaulStatistics> queryWrapper = buildQueryWrapper(queryOverhaulStatisticsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
     *
     * @param id 吊挂返修处理统计表ID
     * @return 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
     */
    @Override
    public OverhaulStatistics queryById(String id) {
        QueryWrapper<OverhaulStatistics> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OverhaulStatistics::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂返修处理统计表列表（不分页）
     *
     * @param queryOverhaulStatisticsDto 查询吊挂返修处理统计表dto
     * @return 吊挂返修处理统计表列表
     */
    @Override
    public List<OverhaulStatistics> queryList(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto) {

        // 1、查询吊挂返修处理统计表列表信息
        return dao.selectList(buildQueryWrapper(queryOverhaulStatisticsDto));
    }


    /**
     * 分页查询吊挂返修处理统计表列表
     *
     * @param queryOverhaulStatisticsDto 查询吊挂返修处理统计表dto
     * @return 吊挂返修处理统计表列表
     */
    @Override
    public PageInfo<OverhaulStatisticsViewDto> queryOverhaulStatisticsPage(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto) {
        if (queryOverhaulStatisticsDto.getIndex() != null && queryOverhaulStatisticsDto.getSize() != null) {
            PageHelper.startPage(queryOverhaulStatisticsDto.getIndex(), queryOverhaulStatisticsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂返修处理统计表列表信息
        List<OverhaulStatistics> infoList = dao.selectList(buildQueryWrapper(queryOverhaulStatisticsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OverhaulStatistics> srcPageInfo = new PageInfo<>(infoList);

        return OverhaulStatisticsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂返修处理统计表条件信息
     *
     * @param queryOverhaulStatisticsDto 查询吊挂返修处理统计表dto
     * @return 查询吊挂返修处理统计表条件
     */
    private QueryWrapper<OverhaulStatistics> buildQueryWrapper(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto) {
        QueryWrapper<OverhaulStatistics> queryWrapper = new QueryWrapper<>();

        extracted(queryOverhaulStatisticsDto, queryWrapper);

        extracted1(queryOverhaulStatisticsDto, queryWrapper);

        // 创建时间条件
        if (queryOverhaulStatisticsDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryOverhaulStatisticsDto.getStartCreateTime());
        }
        if (queryOverhaulStatisticsDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryOverhaulStatisticsDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryOverhaulStatisticsDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryOverhaulStatisticsDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted1(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto, QueryWrapper<OverhaulStatistics> queryWrapper) {
        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getAbnormalMemo())) {
            queryWrapper.eq("abnormal_memo", queryOverhaulStatisticsDto.getAbnormalMemo());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getActionPlan())) {
            queryWrapper.eq("action_plan", queryOverhaulStatisticsDto.getActionPlan());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getCreator())) {
            queryWrapper.eq("creator", queryOverhaulStatisticsDto.getCreator());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getCreateName())) {
            queryWrapper.eq("create_name", queryOverhaulStatisticsDto.getCreateName());
        }

        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getCreateName())) {
            queryWrapper.like("create_name", queryOverhaulStatisticsDto.getCreateName());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getUpdater())) {
            queryWrapper.eq("updater", queryOverhaulStatisticsDto.getUpdater());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getUpdateName())) {
            queryWrapper.eq("update_name", queryOverhaulStatisticsDto.getUpdateName());
        }


        if (queryOverhaulStatisticsDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryOverhaulStatisticsDto.getUpdateTime());
        }


        if (queryOverhaulStatisticsDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryOverhaulStatisticsDto.getDelFlag());
        }
    }

    private void extracted(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto, QueryWrapper<OverhaulStatistics> queryWrapper) {
        if (CollUtil.isNotEmpty(queryOverhaulStatisticsDto.getIdList())) {
            queryWrapper.in("id", queryOverhaulStatisticsDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryOverhaulStatisticsDto.getTenantId());
        }

        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getModelCode())) {
            queryWrapper.like("model_code", queryOverhaulStatisticsDto.getModelCode());
        }


        if (queryOverhaulStatisticsDto.getReportDate() != null) {
            queryWrapper.eq("report_date", queryOverhaulStatisticsDto.getReportDate());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getLineId())) {
            queryWrapper.eq("line_id", queryOverhaulStatisticsDto.getLineId());
        }
        if (CollUtil.isNotEmpty(queryOverhaulStatisticsDto.getLineIdList())) {
            queryWrapper.in("line_id", queryOverhaulStatisticsDto.getLineIdList());
        }

        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getLineName())) {
            queryWrapper.eq("line_name", queryOverhaulStatisticsDto.getLineName());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getLineCode())) {
            queryWrapper.eq("line_code", queryOverhaulStatisticsDto.getLineCode());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getProcessId())) {
            queryWrapper.eq("process_id", queryOverhaulStatisticsDto.getProcessId());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getProcessCode())) {
            queryWrapper.eq("process_code", queryOverhaulStatisticsDto.getProcessCode());
        }


        if (StrUtil.isNotBlank(queryOverhaulStatisticsDto.getProcessName())) {
            queryWrapper.eq("process_name", queryOverhaulStatisticsDto.getProcessName());
        }


        if (queryOverhaulStatisticsDto.getSumOverhaulNum() != null) {
            queryWrapper.eq("sum_overhaul_num", queryOverhaulStatisticsDto.getSumOverhaulNum());
        }


        if (queryOverhaulStatisticsDto.getHandleOverhaulNum() != null) {
            queryWrapper.eq("handle_overhaul_num", queryOverhaulStatisticsDto.getHandleOverhaulNum());
        }
    }
}
