package com.cnatii.mom.hanger.service;

import com.cnatii.mom.hanger.vo.query.YieldProcessLibBalanceQueryVo;
import com.cnatii.mom.hanger.vo.query.YieldStationBalanceQueryVo;

/**
 * <p>
 * 产量站位平衡图 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
public interface YieldBalanceService {

    /**
     * 按照条件查询站位产量平衡图
     *
     * @param queryVo
     * @return
     */
    Object queryYieldStationBalance(YieldStationBalanceQueryVo queryVo);

    /**
     * 按照条件查询工序线产量平衡图
     *
     * @param queryVo
     * @return
     */
    Object queryYieldProcessLibBalance(YieldProcessLibBalanceQueryVo queryVo);

    /**
     * 按照条件查询线外工序线产量平衡图
     *
     * @param queryVo
     * @return
     */
    Object queryOutProcessLibBalance(YieldProcessLibBalanceQueryVo queryVo);
}
