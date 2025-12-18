package com.cnatii.mom.auth.service.impl;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.auth.domain.vo.LoginVo;
import com.cnatii.mom.auth.service.IAuthStrategy;
import com.cnatii.mom.auth.service.ILoginService;
import com.cnatii.mom.auth.service.SysLoginService;
import com.cnatii.mom.auth.vo.input.LoginSwitchTenantParam;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountSysClientClient;
import com.cnatii.mom.common.account.client.AccountTenantClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.GetLoginUserDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.Constants;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginBody;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.domain.model.MqLoginBody;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.exception.user.UserPasswordNotMatchException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.account.UserStatusEnum;
import com.cnatii.mom.common.log.event.LogininforEvent;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@Slf4j
public class LoginServiceImpl implements ILoginService {
    @Resource
    private AccountSysClientClient remoteClientService;
    @Resource
    private AccountUserClient remoteUserService;
    @Resource
    private SysLoginService sysLoginService;
    @Resource
    private SysLoginService loginService;
    @Resource
    private AccountTenantClient remoteTenantService;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private AccountDeptClient accountDeptClient;

    @Override
    public LoginVo login(LoginBody loginBody) {
        // 授权类型和客户端id
        String clientId = loginBody.getClientId();
        String grantType = loginBody.getGrantType();
        AccountSysClientViewDto client = remoteClientService.queryByClientId(clientId);
        // 查询不到 client
        if (ObjectUtil.isNull(client)) {
            log.info("客户端id: {} 认证类型：{} 异常!.", clientId, grantType);
            sysLoginService.loginError(loginBody.getUsername());
            throw new ServiceException("客户端类型异常");
        }
        // 获取登录信息
        LoginUser loginUser = IAuthStrategy.login(loginBody, client);
        if (loginUser == null) {
            sysLoginService.loginError(loginBody.getUsername());
            throw new UserPasswordNotMatchException();
        } else if (!UserStatusEnum.NORMAL.getCode().equals(loginUser.getStatus())) {
            throw new ServiceException("账号状态:" + UserStatusEnum.getNameByCode(loginUser.getStatus()) + "，请联系管理员");

        }
        loginUser.setGrantType(loginBody.getGrantType());
        return createToken(loginUser, client);
    }

    @Override
    public LoginVo loginSwitchTenant(LoginSwitchTenantParam param) {
        LoginUser oldUser = LoginHelper.getLoginUser();
        assert oldUser != null;
        if (param.getTenantId().equals(oldUser.getTenantId())) {
            throw new ServiceException("已经是‘" + param.getTenantId() + "’租户，无需切换");
        }
        GetLoginUserDto build = GetLoginUserDto.builder()
                .id(oldUser.getUserId())
                .tenantId(param.getTenantId())
                .build();
        LoginUser loginUser = remoteUserService.getLoginUserByUserId(build);
        if (!UserStatusEnum.NORMAL.getCode().equals(loginUser.getStatus())) {
            throw new ServiceException("账号状态:" + UserStatusEnum.getNameByCode(loginUser.getStatus()) + "，请联系管理员");
        }
        String clientId = StpUtil.getExtra(LoginHelper.CLIENT_KEY).toString();
        AccountSysClientViewDto client = remoteClientService.queryByClientId(clientId);
        StpUtil.logout();
        loginUser.setGrantType(oldUser.getGrantType());
        return createToken(loginUser, client);
    }

    @Override
    public LoginVo login(MqLoginBody body) {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + TenantEnum.CHANGTING.getCode() + ":" + body.getPresentNum();
        if (!RedisUtils.isExistsObject(redisKey)) {
            throw new ServiceException("user.not.exists");
        }
        String code = RedisUtils.getCacheObject(redisKey);
        if (!Objects.equals(code, body.getCode())) {
            throw new ServiceException("user.not.exists");
        }
        if (CommonStringUtils.isBlank(body.getPresentNum())) {
            throw new ServiceException("user.not.exists");
        }
        // 授权类型和客户端id
        String clientId = body.getClientId();
        String grantType = body.getGrantType();
        AccountSysClientViewDto client = remoteClientService.queryByClientId(clientId);
        // 查询不到 client 或 client 内不包含 grantType
        if (ObjectUtil.isNull(client) || !CommonStringUtils.contains(client.getGrantType(), grantType)) {
            throw new ServiceException("auth.grant.type.error");
        }
        // 校验租户
        sysLoginService.checkTenant(body.getTenantId());
        // 查询用户信息
        LoginUser loginUser = remoteUserService.getOneByPresentNum(body.getPresentNum(), body.getTenantId());
        if (Objects.isNull(loginUser)) {
            throw new CheckedException("user.not.exists");
        }
        return createToken(loginUser, client);
    }

    private LoginVo createToken(LoginUser loginUser, AccountSysClientViewDto client) {
        if (CommonStringUtils.isBlank(loginUser.getTenantId())) {
            throw new ServiceException(loginUser.getUsername() + "没有设置默认租户权限，无法登录");
        }
        // 清理多余字段
        loginUser.setPassword(null);
        //生成token
        SaLoginModel model = new SaLoginModel();
        model.setDevice(client.getDeviceType());
        // 自定义分配 不同用户体系 不同 token 授权时间 不设置默认走全局 yml 配置
        model.setTimeout(client.getTimeout());
        model.setActiveTimeout(client.getActiveTimeout());
        model.setExtra(LoginHelper.CLIENT_KEY, client.getClientId());
        LoginHelper.login(loginUser, model);
        AccountUserViewDto user = accountUserClient.getUserById(loginUser.getUserId());
        AccountDeptViewDto accountDeptViewDto = null;
        if (user != null && user.getDeptId() != null) {
            accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(user.getDeptId()).build());
        }

        LoginVo loginVo = new LoginVo();
        loginVo.setAccessToken(StpUtil.getTokenValue());
        loginVo.setExpireIn(StpUtil.getTokenTimeout());
        loginVo.setClientId(client.getClientId());
        loginVo.setUserName(loginUser.getUsername());
        loginVo.setNickname(loginUser.getNickname());
        loginVo.setTenantId(loginUser.getTenantId());
        if (accountDeptViewDto != null) {
            loginVo.setDeptName(accountDeptViewDto.getName());
            loginVo.setDeptId(accountDeptViewDto.getId());
        }
        AccountTenantViewDto tenant = remoteTenantService.queryByTenantId(loginUser.getTenantId());
        loginVo.setTenantName(tenant.getTenantName());

        LogininforEvent logininforEvent = new LogininforEvent();
        logininforEvent.setTenantId(loginUser.getTenantId());
        logininforEvent.setUserId(loginUser.getUserId());
        logininforEvent.setUserType(Integer.valueOf(loginUser.getUserType()));
        logininforEvent.setUserName(loginUser.getUsername());
        logininforEvent.setNickname(loginUser.getNickname());
        logininforEvent.setStatus(Constants.LOGIN_SUCCESS);
        logininforEvent.setMessage("登录成功");
        logininforEvent.setClientId(client.getClientId());
        logininforEvent.setClientName(client.getClientKey());
        logininforEvent.setAccessToken(loginVo.getAccessToken());
        //记录登录日志
        loginService.recordLogininfor(logininforEvent);
        return loginVo;
    }
}
