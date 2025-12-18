package com.cnatii.mom.third.biz.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.third.biz.WageRouteInfoBiz;
import com.cnatii.mom.third.dao.WageRouteInfoDao;
import com.cnatii.mom.third.entity.WageRouteInfo;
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
public class WageRouteInfoBizImpl extends ServiceImpl<WageRouteInfoDao, WageRouteInfo> implements WageRouteInfoBiz {

    private final WageRouteInfoDao dao;

    @Autowired(required = false)
    public WageRouteInfoBizImpl(WageRouteInfoDao dao) {
        this.dao = dao;
    }


}
