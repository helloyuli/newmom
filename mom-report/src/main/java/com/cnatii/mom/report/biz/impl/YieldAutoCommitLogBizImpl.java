package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.YieldAutoCommitLogAddDto;
import com.cnatii.mom.common.report.dto.query.YieldAutoCommitLogQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldAutoCommitLogViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.YieldAutoCommitLogBiz;
import com.cnatii.mom.report.dao.YieldAutoCommitLogDao;
import com.cnatii.mom.report.entity.YieldAutoCommitLog;
import com.cnatii.mom.report.mapper.YieldAutoCommitLogMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@Service
public class YieldAutoCommitLogBizImpl extends ServiceImpl<YieldAutoCommitLogDao, YieldAutoCommitLog> implements YieldAutoCommitLogBiz {

    private final YieldAutoCommitLogDao dao;

    @Autowired(required = false)
    public YieldAutoCommitLogBizImpl(YieldAutoCommitLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addYieldAutoCommitLogDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(YieldAutoCommitLogAddDto addYieldAutoCommitLogDto) {
        YieldAutoCommitLog info = YieldAutoCommitLogMapper.INSTANCE.addDto2Entity(addYieldAutoCommitLogDto);
        if (addYieldAutoCommitLogDto.getIsAutoFillSpecial() != null && addYieldAutoCommitLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addYieldAutoCommitLogDto.getIsAutoFill() != null && addYieldAutoCommitLogDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addYieldAutoCommitLogDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<YieldAutoCommitLogAddDto> addYieldAutoCommitLogDtoList) {
        List<YieldAutoCommitLog> infoList = YieldAutoCommitLogMapper.INSTANCE.addDtoList2Entity(addYieldAutoCommitLogDtoList);
        if (addYieldAutoCommitLogDtoList.get(0).getIsAutoFill() != null && addYieldAutoCommitLogDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addYieldAutoCommitLogDtoList.get(0).getIsAutoFillSpecial() != null && addYieldAutoCommitLogDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (YieldAutoCommitLog info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }

    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<YieldAutoCommitLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldAutoCommitLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryYieldAutoCommitLogDto 查询dto
     * @return 信息
     */
    @Override
    public YieldAutoCommitLog queryByModel(YieldAutoCommitLogQueryDto queryYieldAutoCommitLogDto) {
        QueryWrapper<YieldAutoCommitLog> queryWrapper = buildQueryWrapper(queryYieldAutoCommitLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public YieldAutoCommitLog queryById(String id) {
        QueryWrapper<YieldAutoCommitLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldAutoCommitLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryYieldAutoCommitLogDto 查询dto
     * @return 列表
     */
    @Override
    public List<YieldAutoCommitLog> queryList(YieldAutoCommitLogQueryDto queryYieldAutoCommitLogDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryYieldAutoCommitLogDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryYieldAutoCommitLogDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<YieldAutoCommitLogViewDto> queryYieldAutoCommitLogPage(YieldAutoCommitLogQueryDto queryYieldAutoCommitLogDto) {
        if (queryYieldAutoCommitLogDto.getIndex() != null && queryYieldAutoCommitLogDto.getSize() != null) {
            PageHelper.startPage(queryYieldAutoCommitLogDto.getIndex(), queryYieldAutoCommitLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<YieldAutoCommitLog> infoList = dao.selectList(buildQueryWrapper(queryYieldAutoCommitLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldAutoCommitLog> srcPageInfo = new PageInfo<>(infoList);

        return YieldAutoCommitLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    private static DateTimeFormatter DATE_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<YieldAutoCommitLog> buildQueryWrapper(YieldAutoCommitLogQueryDto queryDto) {

        QueryWrapper<YieldAutoCommitLog> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);

        //处理时间
        if (CollUtil.isNotEmpty(queryDto.getPresentDates())) {
            String startDayDate = queryDto.getPresentDates().get(0);
            String endDayDate = queryDto.getPresentDates().get(1);

            if (StrUtil.isNotBlank(startDayDate)) {
                queryDto.setStartPresentDate(LocalDate.parse(startDayDate, DATE_TTER));
            }

            if (StrUtil.isNotBlank(endDayDate)) {
                queryDto.setEndPresentDate(LocalDate.parse(endDayDate, DATE_TTER));
            }
        }
        return queryWrapper;
    }

}
