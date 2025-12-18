package com.cnatii.mom.third.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.third.entity.WageRoutePrice;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface WageRoutePriceBiz extends IService<WageRoutePrice> {
    /**
     * 跟据货号更新数据
     */
    void updateOldDataByArticleNo(String articleNo, Long updateDatetime);
}
