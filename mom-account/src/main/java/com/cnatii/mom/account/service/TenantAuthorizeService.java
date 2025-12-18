package com.cnatii.mom.account.service;


import com.cnatii.mom.account.vo.input.TenantAuthorizePutVo;
import com.cnatii.mom.common.account.dto.add.TenantAuthorizeAddDto;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
public interface TenantAuthorizeService {

    /**
     * 新增信息
     *
     * @param addTenantAuthorizeDto 新增信息
     * @return 新增信息
     */
    Boolean add(TenantAuthorizeAddDto addTenantAuthorizeDto);

    /**
     * 更新信息
     *
     * @param vo 更新信息
     * @return 更新信息
     */
    void updateDefaultTenant(TenantAuthorizePutVo vo);
}
