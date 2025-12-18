package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.YearProductionDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.YearProductionDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
public interface YearProductionDetailBiz extends IService<YearProductionDetail> {

    /**
     * 新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param addYearProductionDetailDto 新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     * @return 新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    Boolean add(YearProductionDetailAddDto addYearProductionDetailDto);


    /**
     * 批量新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param addYearProductionDetailDtoList 批量新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     * @return 批量新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    Boolean batchAdd(List<YearProductionDetailAddDto> addYearProductionDetailDtoList);


    /**
     * 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param modifyYearProductionDetailDto 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     * @return 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    Boolean update(YearProductionDetailModifyDto modifyYearProductionDetailDto);


    /**
     * 删除年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param id 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据Id
     * @return 删除年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    Boolean delete(String id);


    /**
     * 根据年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param id 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID
     * @return 根据年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    YearProductionDetail queryById(String id);


    /**
     * 根据条件查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 信息
     *
     * @param queryYearProductionDetailDto 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据dto
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 信息
     */
    YearProductionDetail queryByModel(YearProductionDetailQueryDto queryYearProductionDetailDto);


    /**
     * 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表（不分页）
     *
     * @param queryYearProductionDetailDto 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据dto
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     */
    List<YearProductionDetail> queryList(YearProductionDetailQueryDto queryYearProductionDetailDto);


    /**
     * 分页查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     *
     * @param queryYearProductionDetailDto 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据dto
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     */
    PageInfo<YearProductionDetailViewDto> queryYearProductionDetailPage(YearProductionDetailQueryDto queryYearProductionDetailDto);

    void batchDel(List<String> parentIdList);

    /**
     * 获取所有已完成订单数量
     * @return
     */
    Integer allCompleteOrderCount();
}
