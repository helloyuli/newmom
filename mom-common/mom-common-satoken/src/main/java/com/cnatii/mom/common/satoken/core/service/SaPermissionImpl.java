package com.cnatii.mom.common.satoken.core.service;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.domain.model.LoginUserRole;
import com.cnatii.mom.common.core.enums.UserClientType;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import cn.dev33.satoken.stp.StpInterface;

import java.util.ArrayList;
import java.util.List;

/**
 * sa-token 权限管理实现类
 *
 * @author Lion Li
 */
public class SaPermissionImpl implements StpInterface {

    /**
     * 获取菜单权限列表
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        LoginUserRole loginUserRole = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_ROLE + loginUser.getUserId());
        UserClientType userClientType = UserClientType.getUserClientType(loginUser.getUserClientType());
        if (userClientType == UserClientType.SYS_USER) {
            return new ArrayList<>(loginUserRole.getMenuPermission());
        } else if (userClientType == UserClientType.APP_USER) {
            // 其他端 自行根据业务编写
        }
        return new ArrayList<>();
    }

    /**
     * 获取角色权限列表
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        UserClientType userClientType = UserClientType.getUserClientType(loginUser.getUserClientType());
        LoginUserRole loginUserRole = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_ROLE + loginUser.getUserId());
        if (userClientType == UserClientType.SYS_USER) {
            return new ArrayList<>(loginUserRole.getRolePermission());
        } else if (userClientType == UserClientType.APP_USER) {
            // 其他端 自行根据业务编写
        }
        return new ArrayList<>();
    }
}
