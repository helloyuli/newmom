package com.cnatii.mom.common.tenant.manager;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.redis.manager.PlusSpringCacheManager;
import com.cnatii.mom.common.tenant.helper.TenantHelper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cache.Cache;

/**
 * 重写 cacheName 处理方法 支持多租户
 *
 * @author Lion Li
 */
public class TenantSpringCacheManager extends PlusSpringCacheManager {


    @Override
    public Cache getCache(String name) {
        if (CommonStringUtils.contains(name, GlobalConstants.GLOBAL_REDIS_KEY)) {
            return super.getCache(name);
        }
        String tenantId = TenantHelper.getTenantId();
        if (StringUtils.isEmpty(tenantId)) {
            // 如果没有租户ID，则直接返回
            return super.getCache(GlobalConstants.GLOBAL_REDIS_KEY + name);
        }
        if (CommonStringUtils.startsWith(name, tenantId)) {
            // 如果存在则直接返回
            return super.getCache(name);
        }
        return super.getCache(tenantId + ":" + name);
    }

}
