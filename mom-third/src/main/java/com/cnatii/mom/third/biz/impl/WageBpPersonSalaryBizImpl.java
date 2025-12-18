package com.cnatii.mom.third.biz.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.third.biz.WageBpPersonSalaryBiz;
import com.cnatii.mom.third.dao.WageBpPersonSalaryDao;
import com.cnatii.mom.third.entity.WageBpPersonSalary;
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
public class WageBpPersonSalaryBizImpl extends ServiceImpl<WageBpPersonSalaryDao, WageBpPersonSalary> implements WageBpPersonSalaryBiz {

    private final WageBpPersonSalaryDao dao;

    @Autowired(required = false)
    public WageBpPersonSalaryBizImpl(WageBpPersonSalaryDao dao) {
        this.dao = dao;
    }


}
