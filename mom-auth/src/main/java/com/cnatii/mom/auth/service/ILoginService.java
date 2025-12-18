package com.cnatii.mom.auth.service;

import com.cnatii.mom.auth.domain.vo.LoginVo;
import com.cnatii.mom.auth.vo.input.LoginSwitchTenantParam;
import com.cnatii.mom.common.core.domain.model.LoginBody;
import com.cnatii.mom.common.core.domain.model.MqLoginBody;

public interface ILoginService {
    /**
     * 登录
     *
     * @param loginBody 登录主体
     * @return {@link LoginVo }
     */
    LoginVo login(LoginBody loginBody);
    /**
     * 登录
     */
    LoginVo loginSwitchTenant(LoginSwitchTenantParam param);

    /**
     * 登录
     *
     * @param body 身体
     * @return {@link LoginVo }
     */
    LoginVo login(MqLoginBody body);
}
