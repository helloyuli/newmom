package com.cnatii.mom.auth.service;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import com.cnatii.mom.auth.properties.IamConfigProperties;
import com.cnatii.mom.auth.properties.UserPasswordProperties;
import com.cnatii.mom.common.account.client.AccountTenantClient;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import com.cnatii.mom.common.core.constant.Constants;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.constant.TenantConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.enums.TenantStatus;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.ServletUtils;
import com.cnatii.mom.common.core.utils.SpringUtils;
import com.cnatii.mom.common.enums.account.Client;
import com.cnatii.mom.common.log.event.LogininforEvent;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.tenant.exception.TenantException;
import com.cnatii.mom.common.tenant.helper.TenantHelper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * 登录校验方法
 *
 * @author ruoyi
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class SysLoginService {

    private final AccountTenantClient remoteTenantService;

    @Autowired
    private UserPasswordProperties userPasswordProperties;
    @Resource
    private IamConfigProperties iamConfig;


    /**
     * 退出登录
     */
    public String logout() {
        LoginUser loginUser = LoginHelper.getLoginUser();
        try {
            if (TenantHelper.isEnable() && LoginHelper.isSuperAdmin()) {
                // 超级管理员 登出清除动态租户
                TenantHelper.clearDynamic();
            }
            String clientid = ServletUtils.getRequest().getHeader("clientid");
            String clientName = Client.getNameByCode(clientid);
            LogininforEvent logininforEvent = new LogininforEvent();
            logininforEvent.setTenantId(loginUser.getTenantId());
            logininforEvent.setUserId(loginUser.getUserId());
            logininforEvent.setUserType(Integer.valueOf(loginUser.getUserType()));
            logininforEvent.setUserName(loginUser.getUsername());
            logininforEvent.setNickname(loginUser.getNickname());
            logininforEvent.setStatus(Constants.LOGOUT);
            logininforEvent.setMessage("退出登录");
            logininforEvent.setClientId( clientid);
            logininforEvent.setClientName(clientName);
            logininforEvent.setAccessToken(StpUtil.getTokenValue());
            recordLogininfor(logininforEvent);
        } catch (NotLoginException ignored) {
        } finally {
            StpUtil.logout();
        }
        // IAM 登出
        assert loginUser != null;
        if (IAuthStrategy.IAM_TYPE.equals(loginUser.getGrantType())) {
            return iamConfig.getIamBaseUrl() + "/logout?service=";
        }
        return null;

    }

    /**
     * 记录登录信息
     *
     * @return
     */
    public void recordLogininfor(LogininforEvent logininforEvent) {
        HttpServletRequest request = ServletUtils.getRequest();
        final UserAgent userAgent = UserAgentUtil.parse(request.getHeader("User-Agent"));
        final String ip = ServletUtils.getClientIP(request);
        // 获取客户端操作系统
        String os = userAgent.getOs().getName();
        // 获取客户端浏览器
        String browser = userAgent.getBrowser().getName();
        logininforEvent.setIpaddr(ip);
        logininforEvent.setBrowser(browser);
        logininforEvent.setOs(os);
        logininforEvent.setWorkNoName(logininforEvent.getUserName() + logininforEvent.getNickname());
        SpringUtils.context().publishEvent(logininforEvent);
        // 登录成功 清空错误次数
        RedisUtils.deleteObject(getErrorKey(logininforEvent.getUserName()));
    }

    /**
     * 登录校验
     */
    public void checkLoginError(String username) {
        if (CommonStringUtils.isEmpty(username)) {
            return;
        }
        // 获取用户登录错误次数，默认为0 (可自定义限制策略 例如: key + username + ip)
        int errorNumber = ObjectUtil.defaultIfNull(RedisUtils.getCacheObject(getErrorKey(username)), 0);
        // 锁定时间内登录 则踢出
        if (errorNumber >= userPasswordProperties.getMaxRetryCount()) {
            throw new ServiceException("登陆失败次数过多，请联系管理员解锁");
        }
    }

    private String getErrorKey(String username) {
        return GlobalConstants.LOGIN_ERR_CNT_KEY + username;
    }

    public int getLoginErrorNum(String username) {
        String errorKey = GlobalConstants.LOGIN_ERR_CNT_KEY + username;
        int errorNumber = ObjectUtil.defaultIfNull(RedisUtils.getCacheObject(errorKey), 0);
        return errorNumber;

    }

    /**
     * 登录校验
     */
    public int loginError(String username) {
        String errorKey = getErrorKey(username);
        // 获取用户登录错误次数，默认为0 (可自定义限制策略 例如: key + username + ip)
        int errorNumber = ObjectUtil.defaultIfNull(RedisUtils.getCacheObject(errorKey), 0);
        // 错误次数递增
        errorNumber++;
        RedisUtils.setCacheObject(errorKey, errorNumber, Duration.ofMinutes(userPasswordProperties.getLockTime()));
        return errorNumber;
    }

    /**
     * 校验租户
     *
     * @param tenantId 租户ID
     */
    public void checkTenant(String tenantId) {
        if (!TenantHelper.isEnable()) {
            return;
        }
        if (TenantConstants.DEFAULT_TENANT_ID.equals(tenantId)) {
            return;
        }
        AccountTenantViewDto tenant = remoteTenantService.queryByTenantId(tenantId);
        if (ObjectUtil.isNull(tenant)) {
            log.info("登录租户：{} 不存在.", tenantId);
            throw new TenantException("tenant.not.exists");
        } else if (TenantStatus.DISABLE.getCode().equals(tenant.getStatus())) {
            log.info("登录租户：{} 已被停用.", tenantId);
            throw new TenantException("tenant.blocked");
        } else if (ObjectUtil.isNotNull(tenant.getSignEndDate())
                && LocalDateTime.now().isAfter(tenant.getSignEndDate())) {
            log.info("登录租户：{} 已超过有效期.", tenantId);
            throw new TenantException("tenant.expired");
        }
    }
}
