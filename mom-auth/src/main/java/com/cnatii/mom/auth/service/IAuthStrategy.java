package com.cnatii.mom.auth.service;

import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import com.cnatii.mom.common.core.domain.model.LoginBody;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.SpringUtils;

/**
 * 授权策略
 *
 * @author Michelle.Chung
 * @date 2024/07/04
 */
public interface IAuthStrategy {

    String BASE_NAME = "AuthStrategy";
    String IAM_TYPE = "iam";
    String PASSWORD_TYPE = "password";

    /**
     * 登录
     *
     * @param loginBody 登录主体
     * @param client    客户
     * @return {@link LoginUser }
     */
    static LoginUser login(LoginBody loginBody, AccountSysClientViewDto client) {
        // 授权类型和客户端id
        String clientId = loginBody.getClientId();
        String grantType = loginBody.getGrantType();
        String beanName = grantType + BASE_NAME;
        if (!SpringUtils.containsBean(beanName)) {
            throw new ServiceException("授权类型不正确!");
        }
        IAuthStrategy instance = SpringUtils.getBean(beanName);
        instance.validate(loginBody);
        return instance.login(clientId, loginBody, client);
    }

    /**
     * 参数校验
     *
     * @param loginBody 登录主体
     */
    void validate(LoginBody loginBody);

    /**
     * 登录
     *
     * @param clientId  客户端id
     * @param loginBody 登录主体
     * @param client    客户
     * @return {@link LoginUser }
     */
    LoginUser login(String clientId, LoginBody loginBody, AccountSysClientViewDto client);

}
