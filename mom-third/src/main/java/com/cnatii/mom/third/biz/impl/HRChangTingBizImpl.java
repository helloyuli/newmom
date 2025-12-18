package com.cnatii.mom.third.biz.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import com.cnatii.mom.third.biz.HRChangTingBiz;
import com.cnatii.mom.third.config.DSKeyConfig;
import com.cnatii.mom.third.dao.RBMDADao;
import com.cnatii.mom.third.dao.RRSDADao;
import com.cnatii.mom.third.entity.RBMDA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-22
 */
@DS(DSKeyConfig.HR_CHANG_TING)//指定所操作的数据源
@Service
public class HRChangTingBizImpl implements HRChangTingBiz {
    private final RRSDADao userDao;
    private final RBMDADao deptDao;

    @Autowired(required = false)
    public HRChangTingBizImpl(RRSDADao userDao, RBMDADao deptDao) {
        this.userDao = userDao;
        this.deptDao = deptDao;
    }

    @Override
    public List<ThirdUserSyncDto> getUserList(Integer dayNum) {
        List<ThirdUserSyncDto> list = userDao.getPersonByUser(dayNum);
        for (ThirdUserSyncDto thirdUserSyncDto : list) {
            thirdUserSyncDto.setTenantId(TenantEnum.CHANGTING.getCode());
        }
        return list;
    }

    @Override
    public List<RBMDA> getDeptList(Integer dayNum) {
        List<RBMDA> list = deptDao.getDept(dayNum);
        for (RBMDA data : list) {
            data.setTenantId(TenantEnum.CHANGTING.getCode());
        }
        return list;
    }
}
