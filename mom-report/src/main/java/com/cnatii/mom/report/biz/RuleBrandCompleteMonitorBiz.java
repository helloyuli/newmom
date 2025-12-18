package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.RuleBrandCompleteMonitor;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.RuleBrandCompleteMonitorAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleBrandCompleteMonitorModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandCompleteMonitorQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleBrandCompleteMonitorViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 品牌完成情况总览 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
public interface RuleBrandCompleteMonitorBiz extends IService<RuleBrandCompleteMonitor> {

    /**
     * 新增品牌完成情况总览信息
     *
     * @param addRuleBrandCompleteMonitorDto 新增品牌完成情况总览信息
     * @return 新增品牌完成情况总览信息
     */
    Boolean add(RuleBrandCompleteMonitorAddDto addRuleBrandCompleteMonitorDto);


    /**
     * 批量新增品牌完成情况总览信息
     *
     * @param addRuleBrandCompleteMonitorDtoList 批量新增品牌完成情况总览信息
     * @return 批量新增品牌完成情况总览信息
     */
    Boolean batchAdd(List<RuleBrandCompleteMonitorAddDto> addRuleBrandCompleteMonitorDtoList);


    /**
     * 更新品牌完成情况总览信息
     *
     * @param modifyRuleBrandCompleteMonitorDto 更新品牌完成情况总览信息
     * @return 更新品牌完成情况总览信息
     */
    Boolean update(RuleBrandCompleteMonitorModifyDto modifyRuleBrandCompleteMonitorDto);


    /**
     * 删除品牌完成情况总览信息
     *
     * @param id 品牌完成情况总览Id
     * @return 删除品牌完成情况总览信息
     */
    Boolean delete(String id);


    /**
     * 根据品牌完成情况总览ID查询品牌完成情况总览信息
     *
     * @param id 品牌完成情况总览ID
     * @return 根据品牌完成情况总览ID查询品牌完成情况总览信息
     */
    RuleBrandCompleteMonitor queryById(String id);


    /**
     * 根据条件查询品牌完成情况总览 信息
     *
     * @param queryRuleBrandCompleteMonitorDto 查询品牌完成情况总览dto
     * @return 品牌完成情况总览 信息
     */
    RuleBrandCompleteMonitor queryByModel(RuleBrandCompleteMonitorQueryDto queryRuleBrandCompleteMonitorDto);


    /**
     * 查询品牌完成情况总览列表（不分页）
     *
     * @param queryRuleBrandCompleteMonitorDto 查询品牌完成情况总览dto
     * @return 品牌完成情况总览列表
     */
    List<RuleBrandCompleteMonitor> queryList(RuleBrandCompleteMonitorQueryDto queryRuleBrandCompleteMonitorDto);


    /**
     * 分页查询品牌完成情况总览列表
     *
     * @param queryRuleBrandCompleteMonitorDto 查询品牌完成情况总览dto
     * @return 品牌完成情况总览列表
     */
    PageInfo<RuleBrandCompleteMonitorViewDto> queryRuleBrandCompleteMonitorPage(RuleBrandCompleteMonitorQueryDto queryRuleBrandCompleteMonitorDto);

}
