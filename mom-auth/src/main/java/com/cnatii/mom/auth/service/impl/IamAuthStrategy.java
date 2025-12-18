package com.cnatii.mom.auth.service.impl;

import com.cnatii.mom.auth.AntaLoginUtil;
import com.cnatii.mom.auth.dto.AntaTokenResp;
import com.cnatii.mom.auth.dto.AntaUserInfo;
import com.cnatii.mom.auth.service.IAuthStrategy;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.GetLoginUserDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import com.cnatii.mom.common.core.domain.model.LoginBody;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.ValidatorUtils;
import com.cnatii.mom.common.core.validate.auth.SocialGroup;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 用户中心认证策略
 *
 * @author Michelle.Chung
 */
@Slf4j
@Service(IAuthStrategy.IAM_TYPE + IAuthStrategy.BASE_NAME)
@RequiredArgsConstructor
public class IamAuthStrategy implements IAuthStrategy {
    @Resource
    private AccountUserClient remoteUserService;
    @Resource
    private AntaLoginUtil loginUtil;

    @Override
    public void validate(LoginBody loginBody) {
        ValidatorUtils.validate(loginBody, SocialGroup.class);
    }

    @SneakyThrows
    @Override
    public LoginUser login(String clientId, LoginBody loginBody, AccountSysClientViewDto client) {
        AntaTokenResp resp = loginUtil.getAntaTokenByAuthCode(loginBody.getSocialCode());
        if (null == resp) {
            throw new ServiceException("IAM登陆异常,请联系管理员!");
        }
        if (resp.getSuccess()) {
            AntaUserInfo antaUserInfo = loginUtil.getAntaUserInfo(resp.getAccessToken());
            // 使用安踏域账号当做用户名
            String workNo = antaUserInfo.getEmployeeId().get(0);
            GetLoginUserDto build = GetLoginUserDto.builder()
                    .workNo(workNo)
                    .build();
            LoginUser loginUser = remoteUserService.getLoginUser(build);
            if (loginUser == null || StringUtils.isBlank(loginUser.getUserId())) {
                log.error("用户中心登陆成功，但是系统找不到用户,工号：{},名称:{}", workNo, antaUserInfo.getName().get(0));
                throw new ServiceException("没有系统权限，请联系管理员或者到BPM填写《服生产管理平台权限和账户申请单》进行申请");
            }
            return loginUser;
        } else {
            log.warn("{}:用户中心登陆失败:{}", loginBody.getUsername(), resp.getMessage());
            throw new ServiceException("用户中心登陆失败:" + resp.getMessage());
        }
    }

}
