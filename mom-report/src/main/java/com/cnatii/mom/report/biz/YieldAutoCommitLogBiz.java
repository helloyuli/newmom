package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.YieldAutoCommitLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.YieldAutoCommitLogAddDto;
import com.cnatii.mom.common.report.dto.query.YieldAutoCommitLogQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldAutoCommitLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
public interface YieldAutoCommitLogBiz extends IService<YieldAutoCommitLog> {

    /**
     * 新增信息
     *
     * @param addYieldAutoCommitLogDto 新增信息
     * @return 新增信息
     */
    Boolean add(YieldAutoCommitLogAddDto addYieldAutoCommitLogDto);


    /**
     * 批量新增信息
     *
     * @param addYieldAutoCommitLogDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<YieldAutoCommitLogAddDto> addYieldAutoCommitLogDtoList);


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    YieldAutoCommitLog queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryYieldAutoCommitLogDto 查询dto
     * @return 信息
     */
    YieldAutoCommitLog queryByModel(YieldAutoCommitLogQueryDto queryYieldAutoCommitLogDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryYieldAutoCommitLogDto 查询dto
     * @return 列表
     */
    List<YieldAutoCommitLog> queryList(YieldAutoCommitLogQueryDto queryYieldAutoCommitLogDto);


    /**
     * 分页查询列表
     *
     * @param queryYieldAutoCommitLogDto 查询dto
     * @return 列表
     */
    PageInfo<YieldAutoCommitLogViewDto> queryYieldAutoCommitLogPage(YieldAutoCommitLogQueryDto queryYieldAutoCommitLogDto);

}
