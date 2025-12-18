package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.YieldHour;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.YieldHourAddDto;
import com.cnatii.mom.common.hanger.dto.modify.YieldHourModifyDto;
import com.cnatii.mom.common.hanger.dto.query.YieldHourQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldHourViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 时段产量汇总表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-11-12
 */
public interface YieldHourBiz extends IService<YieldHour> {

    /**
     * 新增时段产量汇总表信息
     *
     * @param addYieldHourDto 新增时段产量汇总表信息
     * @return 新增时段产量汇总表信息
     */
    Boolean add(YieldHourAddDto addYieldHourDto);


    /**
     * 批量新增时段产量汇总表信息
     *
     * @param addYieldHourDtoList 批量新增时段产量汇总表信息
     * @return 批量新增时段产量汇总表信息
     */
    Boolean batchAdd(List<YieldHourAddDto> addYieldHourDtoList);


    /**
     * 更新时段产量汇总表信息
     *
     * @param modifyYieldHourDto 更新时段产量汇总表信息
     * @return 更新时段产量汇总表信息
     */
    Boolean update(YieldHourModifyDto modifyYieldHourDto);


    /**
     * 删除时段产量汇总表信息
     *
     * @param id 时段产量汇总表Id
     * @return 删除时段产量汇总表信息
     */
    Boolean delete(String id);


    /**
     * 根据时段产量汇总表ID查询时段产量汇总表信息
     *
     * @param id 时段产量汇总表ID
     * @return 根据时段产量汇总表ID查询时段产量汇总表信息
     */
    YieldHour queryById(String id);


    /**
     * 根据条件查询时段产量汇总表 信息
     *
     * @param queryYieldHourDto 查询时段产量汇总表dto
     * @return 时段产量汇总表 信息
     */
    YieldHour queryByModel(YieldHourQueryDto queryYieldHourDto);


    /**
     * 查询时段产量汇总表列表（不分页）
     *
     * @param queryYieldHourDto 查询时段产量汇总表dto
     * @return 时段产量汇总表列表
     */
    List<YieldHour> queryList(YieldHourQueryDto queryYieldHourDto);


    /**
     * 分页查询时段产量汇总表列表
     *
     * @param queryYieldHourDto 查询时段产量汇总表dto
     * @return 时段产量汇总表列表
     */
    PageInfo<YieldHourViewDto> queryYieldHourPage(YieldHourQueryDto queryYieldHourDto);

    /**
     * 通过主键更新小时产量
     *
     * @param id 身份证件
     */
    void updateHourNumById(String id);
}
