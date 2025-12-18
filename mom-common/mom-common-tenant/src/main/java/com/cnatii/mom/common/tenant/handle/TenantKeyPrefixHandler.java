package com.cnatii.mom.common.tenant.handle;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.redis.handler.KeyPrefixHandler;
import com.cnatii.mom.common.satoken.utils.LoginHelper;

/**
 * 多租户redis缓存key前缀处理
 *
 * @author Lion Li
 */
public class TenantKeyPrefixHandler extends KeyPrefixHandler {

    public TenantKeyPrefixHandler(String keyPrefix) {
        super(keyPrefix);
    }

    /**
     * 增加前缀
     */
    @Override
    public String map(String name) {
        if (CommonStringUtils.isBlank(name)) {
            return null;
        }
        if (CommonStringUtils.contains(name, GlobalConstants.GLOBAL_REDIS_KEY)) {
            return super.map(name);
        }
        String tenantId = LoginHelper.getTenantId();
        if (CommonStringUtils.startsWith(name, tenantId)) {
            // 如果存在则直接返回
            return super.map(name);
        }
        return super.map(tenantId + ":" + name);
    }

    /**
     * 去除前缀
     */
    @Override
    public String unmap(String name) {
        String unmap = super.unmap(name);
        if (CommonStringUtils.isBlank(unmap)) {
            return null;
        }
        if (CommonStringUtils.contains(name, GlobalConstants.GLOBAL_REDIS_KEY)) {
            return super.unmap(name);
        }
        String tenantId = LoginHelper.getTenantId();
        if (CommonStringUtils.startsWith(unmap, tenantId)) {
            // 如果存在则删除
            return unmap.substring((tenantId + ":").length());
        }
        return unmap;
    }

}
