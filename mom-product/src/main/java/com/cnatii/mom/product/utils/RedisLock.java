package com.cnatii.mom.product.utils;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.Objects;

@Slf4j
@RestController
public class RedisLock {

    /**
     * 分布式锁过期时间 s  可以根据业务自己调节 单位：秒
     */
    private static final Long LOCK_REDIS_TIMEOUT = 20L;


    @Autowired
    private RedisTemplate<String, String> redisTemplate;


    public Boolean lock(String lockKey, String value) {
        try {
            Boolean lockStatus = redisTemplate.opsForValue().setIfAbsent(lockKey, value, Duration.ofSeconds(LOCK_REDIS_TIMEOUT));
            return lockStatus;
        } catch (Exception e) {
            throw new ServiceException("redis连接异常");
        }
    }

    public Boolean deleteKey(String key) {

        return redisTemplate.delete(key);

    }

    /**
     * key 锁的key
     * value 身份标识
     * return 成功返回true 失败返回false
     **/
    public Boolean unlock(String key, String value) {
        // 获取当前锁的拥有者
        Object currentValue = redisTemplate.opsForValue().get(key);
        Boolean result = false;
        // 判断value是否为锁的拥有者
        //删除锁
        if (StrUtil.isNotEmpty(String.valueOf(currentValue)) && Objects.equals(currentValue, value)) {
            result = redisTemplate.delete(key);
        }

        return result;
    }
}