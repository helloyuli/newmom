package com.cnatii.mom.third.job;

import com.cnatii.mom.common.account.client.SyncUserClient;
import com.cnatii.mom.common.account.dto.add.SyncMenuPostDto;
import com.cnatii.mom.common.account.dto.add.SyncUserPostDto;
import com.cnatii.mom.common.account.dto.query.SyncUserParam;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 同步用户角色相关信息任务
 *
 * @author WangY
 * @date 2024/07/31
 */
@Slf4j
@Component
public class SyncUserInfoJob {

    @Resource
    private SyncUserClient syncUserClient;

    /**
     * 同步用户信息作业处理程序
     * 同步时间，12：05 和 00：05
     */
    @XxlJob("syncUserInfoHandler")
    public void syncUserInfoJobHandler() {
        //1. 获取请求参数
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = null;
        LocalDateTime end = null;
        if (now.getHour() > 12) {
            start = LocalDateTime.of(now.toLocalDate(), LocalTime.of(0, 0, 0));
            end = LocalDateTime.of(now.toLocalDate(), LocalTime.of(12, 0, 0));
        }
        if (now.getHour() > 0 && now.getHour() < 12) {
            start = LocalDateTime.of(now.toLocalDate().minusDays(1), LocalTime.of(12, 0, 0));
            end = LocalDateTime.of(now.toLocalDate(), LocalTime.of(0, 0, 0));
        }

        XxlJobHelper.log("syncUserInfoHandler:开始同步用户信息,"+start,  "结束同步用户信息,"+end);

        //同步用户
        SyncUserPostDto syncUserPost = syncUserClient.requestSyncUserInfo(SyncUserParam.builder()
                .startTime(start)
                .endTime(end)
                .tenantId(TenantEnum.CHANGTING.getCode())
                .build());
        syncUserClient.syncUser(syncUserPost);

        //同步菜单
        SyncMenuPostDto syncMenuPost = syncUserClient.requestSyncMenuInfo(SyncUserParam.builder()
                .startTime(start)
                .endTime(end)
                .tenantId(TenantEnum.CHANGTING.getCode())
                .build());
        syncUserClient.syncMenu(syncMenuPost);

    }

}
