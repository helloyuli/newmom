package com.cnatii.mom.common.satoken.utils;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.context.model.SaStorage;
import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.constant.UserConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.domain.model.LoginUserRole;
import com.cnatii.mom.common.core.enums.UserClientType;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;

import static cn.dev33.satoken.SaManager.log;

/**
 * 登录鉴权助手
 * <p>
 * user_type 为 用户类型 同一个用户表 可以有多种用户类型 例如 pc,app
 * device 为 设备类型 同一个用户类型 可以有 多种设备类型 例如 web,ios
 * 可以组成 用户类型与设备类型多对多的 权限灵活控制
 * <p>
 * 多用户体系 针对 多种用户类型 但权限控制不一致
 * 可以组成 多用户类型表与多设备类型 分别控制权限
 *
 * @author Lion Li
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class LoginHelper {

    public static final String LOGIN_USER_KEY = "loginUser";
    public static final String TENANT_KEY = "tenantId";
    public static final String USER_KEY = "userId";
    public static final String CLIENT_KEY = "clientid";

    /**
     * 踢出用户登录
     *
     */
    public static void logoutByUserId(String userId) {
        String loginId = getLoginId(userId);
        StpUtil.logout(loginId);
    }

    /**
     * 获取登录ID
     *
     */
    public static String getLoginId(String userId) {
        return UserConstants.SYS_USER_TYPE + ":" + userId;
    }

    /**
     * 登录系统 基于 设备类型
     * 针对相同用户体系不同设备
     *
     * @param loginUser 登录用户信息
     * @param model     配置参数
     */
    public static void login(LoginUser loginUser, SaLoginModel model) {
        SaStorage storage = SaHolder.getStorage();
        storage.set(LOGIN_USER_KEY, loginUser);
        storage.set(TENANT_KEY, loginUser.getTenantId());
        storage.set(USER_KEY, loginUser.getUserId());
        model = ObjectUtil.defaultIfNull(model, new SaLoginModel());
        StpUtil.login(loginUser.getLoginId(),
                model.setExtra(TENANT_KEY, loginUser.getTenantId())
                        .setExtra(USER_KEY, loginUser.getUserId()));
        StpUtil.getSession().set(LOGIN_USER_KEY, loginUser);
    }

    /**
     * 获取用户(多级缓存)
     */
    public static LoginUser getLoginUser() {
        LoginUser loginUser = (LoginUser) SaHolder.getStorage().get(LOGIN_USER_KEY);
        if (loginUser != null) {
            return loginUser;
        }
        SaSession session = StpUtil.getSession();
        if (ObjectUtil.isNull(session)) {
            return null;
        }
        loginUser = (LoginUser) session.get(LOGIN_USER_KEY);
        SaHolder.getStorage().set(LOGIN_USER_KEY, loginUser);
        return loginUser;
    }

    /**
     * 获取系统用户信息
     */
    public static LoginUser getSystemUser() {
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId("System");
        loginUser.setUsername("System");
        loginUser.setNickname("System");
        return loginUser;
    }

    public static LoginUser getLoginUserOrSysTem() {
        LoginUser loginUser;
        try {
            loginUser = getLoginUser();
        } catch (Exception e) {
            log.warn("自动注入警告 => 用户未登录");
            loginUser = new LoginUser();
            loginUser.setUserId("unknown");
            loginUser.setUsername("unknown");
            loginUser.setNickname("unknown");
            return loginUser;
        }
        return loginUser;
    }

    /**
     * 获取用户基于token
     */
    public static LoginUser getLoginUser(String token) {
        Object loginId = StpUtil.getLoginIdByToken(token);
        SaSession session = StpUtil.getSessionByLoginId(loginId);
        if (ObjectUtil.isNull(session)) {
            return null;
        }
        return (LoginUser) session.get(LOGIN_USER_KEY);
    }

    /**
     * 获取用户id
     */
    public static String getUserId() {
        LoginUser user = getLoginUser();
        if (ObjectUtil.isNull(user)) {
            return null;
        }
        return user.getUserId();
    }

    /**
     * 获取租户ID
     */
    public static String getTenantId() {
        String tenantId;
        try {
            tenantId = (String) SaHolder.getStorage().get(TENANT_KEY);
            if (ObjectUtil.isNull(tenantId)) {
                tenantId = (String) StpUtil.getExtra(TENANT_KEY);
                SaHolder.getStorage().set(TENANT_KEY, tenantId);
            }
        } catch (Exception e) {
            return getJobTenantId();
        }
        return tenantId;
    }

    private static String getJobTenantId() {
        try {
            // 获取当前 HTTP 请求
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest currentRequest = attributes.getRequest();
                // 从当前请求中获取
                String customHeader = currentRequest.getHeader(GlobalConstants.JOB_TENANT_ID);
                if (customHeader != null) {
                    return customHeader;
                }
                String defaultTenantId = (String) currentRequest.getAttribute(GlobalConstants.DEFAULT_TENANT_ID);
                if (defaultTenantId != null) {
                    return defaultTenantId;
                }
            }
        } catch (Exception ignored) {

        }
        return null;
    }

    public static String getDeviceType() {
        SaTokenInfo info = StpUtil.getTokenInfo();
        return info.getLoginDevice();
    }

    /**
     * 获取部门ID
     */
    public static String getDeptId() {
        LoginUser loginUser = getLoginUser();
        if (loginUser == null) {
            return null;
        }
        return loginUser.getDeptId();
    }

    /**
     * 获取用户账户-工号
     */
    public static String getUsername() {
        LoginUser loginUser = getLoginUser();
        if (loginUser == null) {
            return null;
        }
        return loginUser.getUsername();
    }

    /**
     * 获取用户账户-名称
     */
    public static String getNickname() {
        LoginUser loginUser = getLoginUser();
        if (loginUser == null) {
            return null;
        }
        return loginUser.getNickname();
    }

    /**
     * 获取用户类型
     */
    public static UserClientType getUserClientType() {
        String loginId = StpUtil.getLoginIdAsString();
        return UserClientType.getUserClientType(loginId);
    }

    /**
     * 是否为超级管理员
     *
     * @param userId 用户ID
     * @return 结果
     */
    public static boolean isSuperAdmin(String userId) {
        return UserConstants.SUPER_ADMIN_ID.equals(userId);
    }

    public static boolean isSuperAdmin() {
        return isSuperAdmin(getUserId());
    }

    /**
     * 是否部门负责人
     *
     */
    public static boolean isDeptLeader() {
        LoginUser loginUser = getLoginUser();
        if (loginUser == null) {
            return false;
        }
        return loginUser.getLeaderFlag() == 1;
    }

    /**
     * 获取角色url列表
     *
     * @return {@link List}<{@link String}>
     */
    public static List<String> getRoleUrlList() {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_ROLE + getUserId();
        LoginUserRole role = RedisUtils.getCacheObject(redisKey);
        if (role == null) {
            return null;
        }
        return role.getUrlList();
    }

    public static Integer getUrlRoleSwitch() {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_ROLE + getUserId();
        LoginUserRole role = RedisUtils.getCacheObject(redisKey);
        if (role == null) {
            return null;
        }
        return role.getUrlRoleSwitch();
    }

}
