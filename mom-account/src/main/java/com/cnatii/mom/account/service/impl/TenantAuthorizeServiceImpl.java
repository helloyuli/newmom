package com.cnatii.mom.account.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.account.biz.TenantAuthorizeBiz;
import com.cnatii.mom.account.biz.TenantBiz;
import com.cnatii.mom.account.biz.UserBiz;
import com.cnatii.mom.account.entity.Tenant;
import com.cnatii.mom.account.entity.TenantAuthorize;
import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.account.service.TenantAuthorizeService;
import com.cnatii.mom.account.vo.input.TenantAuthorizePutVo;
import com.cnatii.mom.common.account.dto.add.TenantAuthorizeAddDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
@Service
@RequiredArgsConstructor
public class TenantAuthorizeServiceImpl implements TenantAuthorizeService {
    private final TenantAuthorizeBiz tenantAuthorizeBiz;
    private final UserBiz userBiz;
    private final TenantBiz tenantBiz;

    @Override
    public Boolean add(TenantAuthorizeAddDto addTenantAuthorizeDto) {
        User user = userBiz.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getWorkNo, addTenantAuthorizeDto.getUserWorkNo().trim()), false);
        if (user == null) {
            throw new ServiceException("未找到该用户信息:" + addTenantAuthorizeDto.getUserWorkNo());
        }
        Tenant tenant = tenantBiz.getById(addTenantAuthorizeDto.getTenantId().trim());
        if (tenant == null) {
            throw new ServiceException("未找到该租户信息:" + addTenantAuthorizeDto.getTenantId());
        }
        long count = tenantAuthorizeBiz.count(new LambdaQueryWrapper<TenantAuthorize>()
                .eq(TenantAuthorize::getTenantId, tenant.getId())
                .eq(TenantAuthorize::getUserId, user.getId()));
        if (count > 0) {
            throw new ServiceException("该用户已经拥有租户权限：" + addTenantAuthorizeDto.getTenantId());
        }
        addTenantAuthorizeDto.setTenantId(tenant.getId());
        addTenantAuthorizeDto.setTenantName(tenant.getTenantName());
        addTenantAuthorizeDto.setUserId(user.getId());
        addTenantAuthorizeDto.setUserName(user.getName());
        addTenantAuthorizeDto.setUserWorkNo(user.getWorkNo());
        return tenantAuthorizeBiz.add(addTenantAuthorizeDto);
    }

    @Override
    public void updateDefaultTenant(TenantAuthorizePutVo vo) {
        TenantAuthorize tenantAuthorize = tenantAuthorizeBiz.queryById(vo.getId());
        if (tenantAuthorize == null) {
            throw new ServiceException("未找到该租户权限");
        }
        //更新用户的默认租户
        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<User>()
                .set(User::getTenantId, tenantAuthorize.getTenantId())
                .eq(User::getId, tenantAuthorize.getUserId());
        userBiz.update(updateWrapper);
    }
}
