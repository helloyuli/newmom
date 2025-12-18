package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayDetailDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.hanger.entity.YieldDay;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 日产量汇总表 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Mapper
public interface YieldDayDao extends BaseMapper<YieldDay> {
    /**
     * @describe 最近有组检产量的7天，包含今日
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    List<YieldDayDetailDto> queryYieldDayByDayDate(@Param("dayDate") LocalDate dayDate);
    /**
     * @describe 最近有组检产量的7天，包含今日
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    List<LocalDate> queryLastYieldDay(@Param("lineId") String lineId);

    /**
     * @describe 最近有组检产量的7天，包含今日  多条产线 按区
     * @author lfh
     * @date 2024/04/26 10:22
     **/
    List<LocalDate> queryLineIdsLastYieldDay(@Param("lineIdList") List<String> lineIdList);


    /**
     * 日产量统计报表查询累计参数
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryAvgDayNumHasUser(@Param(Constants.WRAPPER) Wrapper<YieldDay> queryWrapper);


    /**
     * @describe 查询产线产量
     * @author lfh
     * @date 2024/04/26 10:22
     **/
    List<YieldDay> queryModelTransferEfficiency(@Param("queryParam") YieldDayQueryDto queryYieldDayVo);


    /**
     * 查询款式上线的最大天数和最小天数
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryUploadDayList(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);

    /**
     * 根据款式查询不同的报工数据
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> querySumCountByModelId(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);

    /**
     * 查询月份按月份查询总投入和总产出
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    YieldDayViewDto queryMonthPushAndProduct(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);


    /**
     * 查询各个产线的投入和产出
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryPushAndProductByLine(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);


    /**
     * 查询各个产线的投入和产出 按款 产线
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     * @author lifuhao
     * @date 2024/11/01 14:24:18
     */
    List<YieldDayViewDto> queryPushAndDayNumByLine(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);


    /**
     * 根据尺码查询产量及挂片数
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> queryDayNumBySize(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);

    /**
     * 查询产量合计
     *
     * @param queryWrapper 查询包装器
     * @return {@link Integer }
     */
    Integer querySumDayNum(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);

    /**
     * 查询每日生产数据 (pc日产量报表使用)
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link YieldDayViewDto }>
     * @author lifuhao
     * @date 2025/05/22 14:00:03
     */
    List<YieldDayViewDto> queryDailyProductionList(@Param(Constants.WRAPPER)Wrapper<YieldDay> queryWrapper);
}
