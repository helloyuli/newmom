package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.YieldDayAddDto;
import com.cnatii.mom.common.hanger.dto.modify.YieldDayModifyDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.hanger.entity.YieldDay;
import com.github.pagehelper.PageInfo;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 日产量汇总表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
public interface YieldDayBiz extends IService<YieldDay> {

    /**
     * 新增日产量汇总表信息
     *
     * @param addYieldDayDto 新增日产量汇总表信息
     * @return 新增日产量汇总表信息
     */
    Boolean add(YieldDayAddDto addYieldDayDto);


    /**
     * 批量新增日产量汇总表信息
     *
     * @param addYieldDayDtoList 批量新增日产量汇总表信息
     * @return 批量新增日产量汇总表信息
     */
    Boolean batchAdd(List<YieldDayAddDto> addYieldDayDtoList);


    /**
     * 更新日产量汇总表信息
     *
     * @param modifyYieldDayDto 更新日产量汇总表信息
     * @return 更新日产量汇总表信息
     */
    Boolean update(YieldDayModifyDto modifyYieldDayDto);


    /**
     * 删除日产量汇总表信息
     *
     * @param id 日产量汇总表Id
     * @return 删除日产量汇总表信息
     */
    Boolean delete(String id);


    /**
     * 根据日产量汇总表ID查询日产量汇总表信息
     *
     * @param id 日产量汇总表ID
     * @return 根据日产量汇总表ID查询日产量汇总表信息
     */
    YieldDay queryById(String id);


    /**
     * 根据条件查询日产量汇总表 信息
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表 信息
     */
    YieldDay queryByModel(YieldDayQueryDto queryYieldDayDto);


    /**
     * 查询日产量汇总表列表（不分页）
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表列表
     */
    List<YieldDay> queryList(YieldDayQueryDto queryYieldDayDto);


    /**
     * 分页查询日产量汇总表列表
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表列表
     */
    PageInfo<YieldDayViewDto> queryYieldDayPage(YieldDayQueryDto queryYieldDayDto);

    /**
     * 查询日产量汇总表列表
     *
     * @param queryDto 查询日产量汇总表dto
     * @return 日产量汇总表列表
     */
    List<YieldDay> queryLineListAudit(YieldDayQueryDto queryDto);

    /**
     * 根据当前手机登录用户查询产线日产量
     *
     * @param queryYieldDayDto
     * @return
     */
    List<YieldDay> queryWrapperLineList(YieldDayQueryDto queryYieldDayDto);

    /**
     * 手机端分页查询站位明细日产量汇总表列表
     *
     * @param queryYieldDayDto
     * @return
     */
    List<YieldDay> queryWrapperStationList(YieldDayQueryDto queryYieldDayDto);

    /**
     * 根据当前手机登录用户查询产线日产量(不分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    List<YieldDay> queryLineList(YieldDayQueryDto queryYieldDayDto);

    /**
     * 手机端分页查询站位明细日产量汇总表列表(不分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    List<YieldDay> queryStationList(YieldDayQueryDto queryYieldDayDto);

    /**
     * @describe 最近有组检产量的7天，包含今日
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    List<LocalDate> queryLastYieldDay(String lineId);

    void updateDayNumPlusById(String id);

    List<YieldDay> queryGroupList(String date);

    PageInfo<YieldDayViewDto> queryProductionModelPage(YieldDayQueryDto yieldDayQueryDto);


    /**
     * 日产量统计报表查询累计产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryAllDayNumList(YieldDayQueryDto queryDto);


    /**
     * 日产量统计报表查询累计参数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryAvgDayNumHasUser(YieldDayQueryDto queryDto);

    List<YieldDay> queryModelTransferEfficiency(YieldDayQueryDto queryYieldDayDto);


    /**
     * 查询款式上线的最大天数和最小天数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryUploadDayList(YieldDayQueryDto queryDto);


    /**
     * 根据款式查询不同的报工数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> querySumCountByModelId(YieldDayQueryDto queryDto);


    /**
     * 按天查询每日产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryDayNumByDay(YieldDayQueryDto queryDto);

    /**
     * 按天查询每日产量和款式
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     * @author lifuhao
     * @date 2024/11/01 13:50:51
     */
    List<YieldDayViewDto> queryDayNumAndModelByDay(YieldDayQueryDto queryDto);


    /**
     * 查询月份按月份查询总投入和总产出
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    YieldDayViewDto queryMonthPushAndProduct(YieldDayQueryDto queryDto);


    /**
     * 查询产量合计
     *
     * @param queryDto 查询dto
     * @return {@link Integer }
     */
    Integer querySumDayNum(YieldDayQueryDto queryDto);

    /**
     * 查询第一个报工时间列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryFirstReportDate(YieldDayQueryDto queryDto);


    /**
     * 查询各个产线的投入和产出
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryPushAndProductByLine(YieldDayQueryDto queryDto);

    /**
     * 查询各个产线的投入和产出 分款
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     * @author lifuhao
     * @date 2024/11/01 14:26:04
     */
    List<YieldDayViewDto> queryPushAndDayNumByLine(YieldDayQueryDto queryDto);


    /**
     * 通过用户维度查询各工序的产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDay }>
     */
    List<YieldDay> querySumCountByUserId(YieldDayQueryDto queryDto);


    /**
     * 通过款号和产线主键分组获取产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDay }>
     */
    List<YieldDay> querySumCountByModelCodeAndLineId(YieldDayQueryDto queryDto);


    /**
     * 按照尺码查询产量及刮片数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryDayNumBySize(YieldDayQueryDto queryDto);

    /**
     * 查询每日生产数据 （日产量报表页面使用)
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDayViewDto }>
     * @author lifuhao
     * @date 2025/05/22 11:32:31
     */
    List<YieldDayViewDto> queryDailyProductionList(YieldDayQueryDto queryDto);


    /**
     * 通过款式id和产线主键分组获取产量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldDay }>
     */
    List<YieldDay> querySumCountByModelIdAndLineId(YieldDayQueryDto queryDto);
}
