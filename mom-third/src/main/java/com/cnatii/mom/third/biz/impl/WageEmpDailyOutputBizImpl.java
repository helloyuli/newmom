package com.cnatii.mom.third.biz.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.third.biz.WageEmpDailyOutputBiz;
import com.cnatii.mom.third.dao.WageEmpDailyOutputDao;
import com.cnatii.mom.third.entity.WageEmpDailyOutput;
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
public class WageEmpDailyOutputBizImpl extends ServiceImpl<WageEmpDailyOutputDao, WageEmpDailyOutput> implements WageEmpDailyOutputBiz {

    private final WageEmpDailyOutputDao dao;

    @Autowired(required = false)
    public WageEmpDailyOutputBizImpl(WageEmpDailyOutputDao dao) {
        this.dao = dao;
    }
}
