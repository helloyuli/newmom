package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.RuleBrandOrderMonitor;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.RuleBrandOrderMonitorAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleBrandOrderMonitorModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandOrderMonitorQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleBrandOrderMonitorViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 品牌在线监控 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
public interface RuleBrandOrderMonitorBiz extends IService<RuleBrandOrderMonitor> {

    /**
     * 新增品牌在线监控信息
     *
     * @param addRuleBrandOrderMonitorDto 新增品牌在线监控信息
     * @return 新增品牌在线监控信息
     */
    Boolean add(RuleBrandOrderMonitorAddDto addRuleBrandOrderMonitorDto);


    /**
     * 批量新增品牌在线监控信息
     *
     * @param addRuleBrandOrderMonitorDtoList 批量新增品牌在线监控信息
     * @return 批量新增品牌在线监控信息
     */
    Boolean batchAdd(List<RuleBrandOrderMonitorAddDto> addRuleBrandOrderMonitorDtoList);


    /**
     * 更新品牌在线监控信息
     *
     * @param modifyRuleBrandOrderMonitorDto 更新品牌在线监控信息
     * @return 更新品牌在线监控信息
     */
    Boolean update(RuleBrandOrderMonitorModifyDto modifyRuleBrandOrderMonitorDto);


    /**
     * 删除品牌在线监控信息
     *
     * @param id 品牌在线监控Id
     * @return 删除品牌在线监控信息
     */
    Boolean delete(String id);


    /**
     * 根据品牌在线监控ID查询品牌在线监控信息
     *
     * @param id 品牌在线监控ID
     * @return 根据品牌在线监控ID查询品牌在线监控信息
     */
    RuleBrandOrderMonitor queryById(String id);


    /**
     * 根据条件查询品牌在线监控 信息
     *
     * @param queryRuleBrandOrderMonitorDto 查询品牌在线监控dto
     * @return 品牌在线监控 信息
     */
    RuleBrandOrderMonitor queryByModel(RuleBrandOrderMonitorQueryDto queryRuleBrandOrderMonitorDto);


    /**
     * 查询品牌在线监控列表（不分页）
     *
     * @param queryRuleBrandOrderMonitorDto 查询品牌在线监控dto
     * @return 品牌在线监控列表
     */
    List<RuleBrandOrderMonitor> queryList(RuleBrandOrderMonitorQueryDto queryRuleBrandOrderMonitorDto);


    /**
     * 分页查询品牌在线监控列表
     *
     * @param queryRuleBrandOrderMonitorDto 查询品牌在线监控dto
     * @return 品牌在线监控列表
     */
    PageInfo<RuleBrandOrderMonitorViewDto> queryRuleBrandOrderMonitorPage(RuleBrandOrderMonitorQueryDto queryRuleBrandOrderMonitorDto);

}
