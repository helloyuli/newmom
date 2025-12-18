package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowLogViewDto;
import com.cnatii.mom.hanger.biz.ProcessFlowLogBiz;
import com.cnatii.mom.hanger.dao.ProcessFlowLogDao;
import com.cnatii.mom.hanger.entity.ProcessFlowLog;
import com.cnatii.mom.hanger.mapper.ProcessFlowLogMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式工序流日志表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
public class ProcessFlowLogBizImpl extends ServiceImpl<ProcessFlowLogDao, ProcessFlowLog> implements ProcessFlowLogBiz {

    private final ProcessFlowLogDao dao;

    @Autowired(required = false)
    public ProcessFlowLogBizImpl(ProcessFlowLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式工序流日志表信息
     *
     * @param addProcessFlowLogDto 新增款式工序流日志表信息
     * @return 新增款式工序流日志表信息
     */
    @Override
    public Boolean add(ProcessFlowLogAddDto addProcessFlowLogDto) {
        ProcessFlowLog info = ProcessFlowLogMapper.INSTANCE.addDto2Entity(addProcessFlowLogDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setLogNo(StringUtils.defaultString(info.getLogNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setChengePersonId(StringUtils.defaultString(info.getChengePersonId()));
        info.setChangePersonName(StringUtils.defaultString(info.getChangePersonName()));
        info.setChangeField(StringUtils.defaultString(info.getChangeField()));
        info.setChangeBefore(StringUtils.defaultString(info.getChangeBefore()));
        info.setChangeAfter(StringUtils.defaultString(info.getChangeAfter()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式工序流日志表信息
     *
     * @param addProcessFlowLogDtoList 批量新增款式工序流日志表信息
     * @return 批量新增款式工序流日志表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProcessFlowLogAddDto> addProcessFlowLogDtoList) {
        List<ProcessFlowLog> infoList = ProcessFlowLogMapper.INSTANCE.addDtoList2Entity(addProcessFlowLogDtoList);

        int size = infoList.size();
        int count = 0;
        for (ProcessFlowLog info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLogNo(StringUtils.defaultString(info.getLogNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setChengePersonId(StringUtils.defaultString(info.getChengePersonId()));
            info.setChangePersonName(StringUtils.defaultString(info.getChangePersonName()));
            info.setChangeField(StringUtils.defaultString(info.getChangeField()));
            info.setChangeBefore(StringUtils.defaultString(info.getChangeBefore()));
            info.setChangeAfter(StringUtils.defaultString(info.getChangeAfter()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式工序流日志表信息
     *
     * @param modifyProcessFlowLogDto 更新款式工序流日志表信息
     * @return 更新款式工序流日志表信息
     */
    @Override
    public Boolean update(ProcessFlowLogModifyDto modifyProcessFlowLogDto) {
        ProcessFlowLog info = ProcessFlowLogMapper.INSTANCE.modifyDto2Entity(modifyProcessFlowLogDto);

        UpdateWrapper<ProcessFlowLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessFlowLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式工序流日志表信息
     *
     * @param id 款式工序流日志表Id
     * @return 删除款式工序流日志表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessFlowLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessFlowLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式工序流日志表 信息
     *
     * @param queryProcessFlowLogDto 查询款式工序流日志表dto
     * @return 款式工序流日志表 信息
     */
    @Override
    public ProcessFlowLog queryByModel(ProcessFlowLogQueryDto queryProcessFlowLogDto) {
        QueryWrapper<ProcessFlowLog> queryWrapper = buildQueryWrapper(queryProcessFlowLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式工序流日志表ID查询款式工序流日志表信息
     *
     * @param id 款式工序流日志表ID
     * @return 根据款式工序流日志表ID查询款式工序流日志表信息
     */
    @Override
    public ProcessFlowLog queryById(String id) {
        QueryWrapper<ProcessFlowLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessFlowLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式工序流日志表列表（不分页）
     *
     * @param queryProcessFlowLogDto 查询款式工序流日志表dto
     * @return 款式工序流日志表列表
     */
    @Override
    public List<ProcessFlowLog> queryList(ProcessFlowLogQueryDto queryProcessFlowLogDto) {

        // 1、查询款式工序流日志表列表信息
        return dao.selectList(buildQueryWrapper(queryProcessFlowLogDto));
    }


    /**
     * 分页查询款式工序流日志表列表
     *
     * @param queryProcessFlowLogDto 查询款式工序流日志表dto
     * @return 款式工序流日志表列表
     */
    @Override
    public PageInfo<ProcessFlowLogViewDto> queryProcessFlowLogPage(ProcessFlowLogQueryDto queryProcessFlowLogDto) {
        if (queryProcessFlowLogDto.getIndex() != null && queryProcessFlowLogDto.getSize() != null) {
            PageHelper.startPage(queryProcessFlowLogDto.getIndex(), queryProcessFlowLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式工序流日志表列表信息
        List<ProcessFlowLog> infoList = dao.selectList(buildQueryWrapper(queryProcessFlowLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessFlowLog> srcPageInfo = new PageInfo<>(infoList);

        return ProcessFlowLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式工序流日志表条件信息
     *
     * @param queryProcessFlowLogDto 查询款式工序流日志表dto
     * @return 查询款式工序流日志表条件
     */
    private QueryWrapper<ProcessFlowLog> buildQueryWrapper(ProcessFlowLogQueryDto queryProcessFlowLogDto) {
        QueryWrapper<ProcessFlowLog> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getId())) {
            queryWrapper.eq("id", queryProcessFlowLogDto.getId());
        }

        if (CollUtil.isNotEmpty(queryProcessFlowLogDto.getIdList())) {
            queryWrapper.in("id", queryProcessFlowLogDto.getIdList());
        }

        extracted(queryProcessFlowLogDto, queryWrapper);

        extracted1(queryProcessFlowLogDto, queryWrapper);

        extracted2(queryProcessFlowLogDto, queryWrapper);

        if (StrUtil.isBlank(queryProcessFlowLogDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryProcessFlowLogDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(ProcessFlowLogQueryDto queryProcessFlowLogDto, QueryWrapper<ProcessFlowLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getUpdateName())) {
            queryWrapper.like("update_name", queryProcessFlowLogDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryProcessFlowLogDto.getEqUpdateName());
        }


        if (queryProcessFlowLogDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryProcessFlowLogDto.getUpdateTime());
        }


        if (queryProcessFlowLogDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryProcessFlowLogDto.getDelFlag());
        }

        // 创建时间条件
        if (queryProcessFlowLogDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryProcessFlowLogDto.getStartCreateTime());
        }
        if (queryProcessFlowLogDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryProcessFlowLogDto.getEndCreateTime());
        }
    }

    private void extracted1(ProcessFlowLogQueryDto queryProcessFlowLogDto, QueryWrapper<ProcessFlowLog> queryWrapper) {
        if (queryProcessFlowLogDto.getChangeType() != null) {
            queryWrapper.eq("change_type", queryProcessFlowLogDto.getChangeType());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getChangeField())) {
            queryWrapper.like("change_field", queryProcessFlowLogDto.getChangeField());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqChangeField())) {
            queryWrapper.eq("change_field", queryProcessFlowLogDto.getEqChangeField());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getChangeBefore())) {
            queryWrapper.like("change_before", queryProcessFlowLogDto.getChangeBefore());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqChangeBefore())) {
            queryWrapper.eq("change_before", queryProcessFlowLogDto.getEqChangeBefore());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getChangeAfter())) {
            queryWrapper.like("change_after", queryProcessFlowLogDto.getChangeAfter());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqChangeAfter())) {
            queryWrapper.eq("change_after", queryProcessFlowLogDto.getEqChangeAfter());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getCreator())) {
            queryWrapper.like("creator", queryProcessFlowLogDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqCreator())) {
            queryWrapper.eq("creator", queryProcessFlowLogDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getCreateName())) {
            queryWrapper.like("create_name", queryProcessFlowLogDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryProcessFlowLogDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getUpdater())) {
            queryWrapper.like("updater", queryProcessFlowLogDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryProcessFlowLogDto.getEqUpdater());
        }
    }

    private void extracted(ProcessFlowLogQueryDto queryProcessFlowLogDto, QueryWrapper<ProcessFlowLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryProcessFlowLogDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryProcessFlowLogDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getLogNo())) {
            queryWrapper.like("log_no", queryProcessFlowLogDto.getLogNo());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqLogNo())) {
            queryWrapper.eq("log_no", queryProcessFlowLogDto.getEqLogNo());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getModelId())) {
            queryWrapper.like("model_id", queryProcessFlowLogDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryProcessFlowLogDto.getEqModelId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getArticleNo())) {
            queryWrapper.like("article_no", queryProcessFlowLogDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryProcessFlowLogDto.getEqArticleNo());
        }


        if (queryProcessFlowLogDto.getChengeTime() != null) {
            queryWrapper.eq("chenge_time", queryProcessFlowLogDto.getChengeTime());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getChengePersonId())) {
            queryWrapper.like("chenge_person_id", queryProcessFlowLogDto.getChengePersonId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqChengePersonId())) {
            queryWrapper.eq("chenge_person_id", queryProcessFlowLogDto.getEqChengePersonId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getChangePersonName())) {
            queryWrapper.like("change_person_name", queryProcessFlowLogDto.getChangePersonName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowLogDto.getEqChangePersonName())) {
            queryWrapper.eq("change_person_name", queryProcessFlowLogDto.getEqChangePersonName());
        }
    }
}
