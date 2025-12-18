package com.cnatii.mom.report.service;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.report.vo.output.QuarterDataGetVo;
import com.cnatii.mom.report.vo.query.HomePageQueryVo;

import java.util.List;

/**
 * 主页服务
 *
 * @author WangY
 * @date 2024/09/09
 */
public interface HomePageService {


    /**
     * 月份数据
     *
     * @return {@link JSONObject }
     */
    JSONObject monthData();


    /**
     * 季度数据
     *
     * @param queryVo 查询vo
     * @return {@link List }<{@link QuarterDataGetVo }>
     */
    List<QuarterDataGetVo> quarterData(HomePageQueryVo queryVo);


    /**
     * 班组日产量数据
     *
     * @return {@link JSONArray }
     */
    JSONArray groupDayData();


    /**
     * 产量汇总(七天)
     *
     * @return {@link JSONArray }
     */
    JSONArray yieldSummaryBySevenDay();

    /**
     * 产量汇总(月度汇总)
     *
     * @return {@link JSONArray }
     */
    JSONArray yieldSummaryByMonth();


    /**
     * 质量数据
     *
     * @param queryVo 查询vo
     * @return {@link JSONObject }
     */
    JSONObject qualityData(HomePageQueryVo queryVo);

    Boolean fixDeleteRedisKeys(String key);
}
