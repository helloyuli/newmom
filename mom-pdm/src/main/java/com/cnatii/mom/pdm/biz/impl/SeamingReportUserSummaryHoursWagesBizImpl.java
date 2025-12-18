package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryHoursWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryHoursWagesViewDto;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryHoursWagesBiz;
import com.cnatii.mom.pdm.dao.SeamingReportUserSummaryHoursWagesDao;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummaryHoursWages;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryHoursWagesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 缝制报工用户特殊工时表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Service
public class SeamingReportUserSummaryHoursWagesBizImpl extends ServiceImpl<SeamingReportUserSummaryHoursWagesDao, SeamingReportUserSummaryHoursWages> implements SeamingReportUserSummaryHoursWagesBiz {

    private final SeamingReportUserSummaryHoursWagesDao dao;

    @Autowired(required = false)
    public SeamingReportUserSummaryHoursWagesBizImpl(SeamingReportUserSummaryHoursWagesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增缝制报工用户特殊工时表信息
     *
     * @param addSeamingReportUserSummaryHoursWagesDto 新增缝制报工用户特殊工时表信息
     * @return 新增缝制报工用户特殊工时表信息
     */
    @Override
    public Boolean add(SeamingReportUserSummaryHoursWagesAddDto addSeamingReportUserSummaryHoursWagesDto) {
        SeamingReportUserSummaryHoursWages info = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.addDto2Entity(addSeamingReportUserSummaryHoursWagesDto);
        if (addSeamingReportUserSummaryHoursWagesDto.getIsAutoFillSpecial() != null && addSeamingReportUserSummaryHoursWagesDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setSeamingReportUserSummaryId(StringUtils.defaultString(info.getSeamingReportUserSummaryId()));
        info.setAssistUserId(StringUtils.defaultString(info.getAssistUserId()));
        info.setAssistUserName(StringUtils.defaultString(info.getAssistUserName()));
        info.setProblemTypeCode(StringUtils.defaultString(info.getProblemTypeCode()));
        info.setProblemTypeName(StringUtils.defaultString(info.getProblemTypeName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增缝制报工用户特殊工时表信息
     *
     * @param addSeamingReportUserSummaryHoursWagesDtoList 批量新增缝制报工用户特殊工时表信息
     * @return 批量新增缝制报工用户特殊工时表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SeamingReportUserSummaryHoursWagesAddDto> addSeamingReportUserSummaryHoursWagesDtoList) {
        List<SeamingReportUserSummaryHoursWages> infoList = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.addDtoList2Entity(addSeamingReportUserSummaryHoursWagesDtoList);
        if (addSeamingReportUserSummaryHoursWagesDtoList.get(0).getIsAutoFillSpecial() != null && addSeamingReportUserSummaryHoursWagesDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (SeamingReportUserSummaryHoursWages info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setSeamingReportUserSummaryId(StringUtils.defaultString(info.getSeamingReportUserSummaryId()));
            info.setAssistUserId(StringUtils.defaultString(info.getAssistUserId()));
            info.setAssistUserName(StringUtils.defaultString(info.getAssistUserName()));
            info.setProblemTypeCode(StringUtils.defaultString(info.getProblemTypeCode()));
            info.setProblemTypeName(StringUtils.defaultString(info.getProblemTypeName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新缝制报工用户特殊工时表信息
     *
     * @param modifySeamingReportUserSummaryHoursWagesDto 更新缝制报工用户特殊工时表信息
     * @return 更新缝制报工用户特殊工时表信息
     */
    @Override
    public Boolean update(SeamingReportUserSummaryHoursWagesModifyDto modifySeamingReportUserSummaryHoursWagesDto) {
        SeamingReportUserSummaryHoursWages info = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.modifyDto2Entity(modifySeamingReportUserSummaryHoursWagesDto);
        if (modifySeamingReportUserSummaryHoursWagesDto.getIsAutoFillSpecial() != null && modifySeamingReportUserSummaryHoursWagesDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SeamingReportUserSummaryHoursWages> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SeamingReportUserSummaryHoursWages::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除缝制报工用户特殊工时表信息
     *
     * @param id 缝制报工用户特殊工时表Id
     * @return 删除缝制报工用户特殊工时表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SeamingReportUserSummaryHoursWages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeamingReportUserSummaryHoursWages::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询缝制报工用户特殊工时表 信息
     *
     * @param querySeamingReportUserSummaryHoursWagesDto 查询缝制报工用户特殊工时表dto
     * @return 缝制报工用户特殊工时表 信息
     */
    @Override
    public SeamingReportUserSummaryHoursWages queryByModel(SeamingReportUserSummaryHoursWagesQueryDto querySeamingReportUserSummaryHoursWagesDto) {
        QueryWrapper<SeamingReportUserSummaryHoursWages> queryWrapper = buildQueryWrapper(querySeamingReportUserSummaryHoursWagesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据缝制报工用户特殊工时表ID查询缝制报工用户特殊工时表信息
     *
     * @param id 缝制报工用户特殊工时表ID
     * @return 根据缝制报工用户特殊工时表ID查询缝制报工用户特殊工时表信息
     */
    @Override
    public SeamingReportUserSummaryHoursWages queryById(String id) {
        QueryWrapper<SeamingReportUserSummaryHoursWages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeamingReportUserSummaryHoursWages::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询缝制报工用户特殊工时表列表（不分页）
     *
     * @param querySeamingReportUserSummaryHoursWagesDto 查询缝制报工用户特殊工时表dto
     * @return 缝制报工用户特殊工时表列表
     */
    @Override
    public List<SeamingReportUserSummaryHoursWages> queryList(SeamingReportUserSummaryHoursWagesQueryDto querySeamingReportUserSummaryHoursWagesDto) {

        // 1、查询缝制报工用户特殊工时表列表信息
        return dao.selectList(buildQueryWrapper(querySeamingReportUserSummaryHoursWagesDto));
    }


    /**
     * 分页查询缝制报工用户特殊工时表列表
     *
     * @param querySeamingReportUserSummaryHoursWagesDto 查询缝制报工用户特殊工时表dto
     * @return 缝制报工用户特殊工时表列表
     */
    @Override
    public PageInfo<SeamingReportUserSummaryHoursWagesViewDto> querySeamingReportUserSummaryHoursWagesPage(SeamingReportUserSummaryHoursWagesQueryDto querySeamingReportUserSummaryHoursWagesDto) {
        if (querySeamingReportUserSummaryHoursWagesDto.getIndex() != null && querySeamingReportUserSummaryHoursWagesDto.getSize() != null) {
            PageHelper.startPage(querySeamingReportUserSummaryHoursWagesDto.getIndex(), querySeamingReportUserSummaryHoursWagesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询缝制报工用户特殊工时表列表信息
        List<SeamingReportUserSummaryHoursWages> infoList = dao.selectList(buildQueryWrapper(querySeamingReportUserSummaryHoursWagesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SeamingReportUserSummaryHoursWages> srcPageInfo = new PageInfo<>(infoList);

        return SeamingReportUserSummaryHoursWagesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询缝制报工用户特殊工时表条件信息
     *
     * @param queryDto 查询缝制报工用户特殊工时表dto
     * @return 查询缝制报工用户特殊工时表条件
     */
    private QueryWrapper<SeamingReportUserSummaryHoursWages> buildQueryWrapper(SeamingReportUserSummaryHoursWagesQueryDto queryDto) {
        QueryWrapper<SeamingReportUserSummaryHoursWages> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);
        if (CollUtil.isNotEmpty(queryDto.getTimeList()) && queryDto.getTimeList().size() == 2) {
            List<String> timeList = queryDto.getTimeList();
            queryWrapper.ge( "create_time", timeList.get(0));
            queryWrapper.le( "create_time", timeList.get(1));
        }
        return queryWrapper;
    }

}
