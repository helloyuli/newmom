package com.cnatii.mom.hanger.config;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.service.StationService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * @author admin
 */
@Slf4j
@Component
public class ScheduleConfig {


    public static final String REDIS_KEY_PREFIX = "mom:hanger:station:clear:currentUser";
    @Resource
    private StationService stationService;
    @Value("${spring.profiles.active}")
    private String env;

    @Scheduled(cron = "0 23 4 * * ?")
    public void run() {
        log.info("定时清除吊挂站位登录信息");
        String key = GlobalConstants.GLOBAL_REDIS_KEY + REDIS_KEY_PREFIX;
        long a = RedisUtils.incrAtomicValue(key);
        if (a == 1 && Objects.equals("ctprod", env)) {
            log.info("定时清除吊挂站位登录信息开始");
            stationService.clearStationCurrentUser("");
        }
        RedisUtils.expire(key, 60);
    }


}
