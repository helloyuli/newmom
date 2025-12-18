package com.cnatii.mom.third.biz.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.third.biz.WageRoutePriceBiz;
import com.cnatii.mom.third.dao.WageRoutePriceDao;
import com.cnatii.mom.third.entity.WageRoutePrice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Service
public class WageRoutePriceBizImpl extends ServiceImpl<WageRoutePriceDao, WageRoutePrice> implements WageRoutePriceBiz {

    private final WageRoutePriceDao dao;

    @Autowired(required = false)
    public WageRoutePriceBizImpl(WageRoutePriceDao dao) {
        this.dao = dao;
    }


    @Override
    public void updateOldDataByArticleNo(String articleNo, Long updateDatetime) {
        dao.updateOldDataByArticleNo(articleNo, updateDatetime);
    }
}
