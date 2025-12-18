package com.cnatii.mom.third.job;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.system.client.SystemWorkClient;
import com.cnatii.mom.common.system.client.UserLoginDailyClient;
import com.cnatii.mom.common.system.client.UserUsedDailyClient;
import com.cnatii.mom.common.system.dto.add.SystemWorkAddDto;
import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;
import com.cnatii.mom.third.service.HistoryLogService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;


/**
 * @ClassName UserUsedReportJob
 * @Description 用户使用报表
 * @Author zhuangwj
 * @Date 2023-10-24 16:05
 * @Version 1.0
 */

@Component
@Slf4j
public class UserUsedReportJob {
    @Resource
    private UserUsedDailyClient userUsedDailyClient;
    @Resource
    private HistoryLogService historyLogService;
    @Resource
    private SystemWorkClient systemWorkClient;
    @Resource
    private UserLoginDailyClient userLoginDailyClient;

    /**
     * 计算用户使用报表
     */
    @XxlJob("userUsedDailyJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void userUsedDailyJobHandler() throws IOException {
        LocalDate presentDate;
        String param = XxlJobHelper.getJobParam();
        //查看xxljob指定日期
        if (StrUtil.isNotBlank(param)) {
            XxlJobHelper.log("定时任务参数:{}", param);
            presentDate = LocalDate.parse(param.trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } else {
            presentDate = LocalDate.now().minusDays(1);

        }
        XxlJobHelper.log("定时任务参数:" + presentDate);

        List<UserUsedDailyAddDto> list = historyLogService.getHistoryLogStatistics(presentDate);
        if (!list.isEmpty()) {
            //按照租户ID分组
            list.stream().collect(Collectors.groupingBy(UserUsedDailyAddDto::getTenantId))
                    .forEach((tenantId, userUsedDailyAddDtos) -> {
                        //批量添加
                        userUsedDailyClient.batchAdd(tenantId, userUsedDailyAddDtos);
                        XxlJobHelper.log(tenantId + " 抓取条数：" + userUsedDailyAddDtos.size());
                    });
        }

    }

    /**
     * 计算系统使用报表
     */
    @XxlJob("systemWorkJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void systemWorkJobHandler() {
        SystemWorkAddDto param = SystemWorkAddDto.builder().tenantId(TenantEnum.CHANGTING.getCode()).build();
        XxlJobHelper.log("定时任务参数:{}", param);
        systemWorkClient.init(TenantEnum.CHANGTING.getCode(), param);

        SystemWorkAddDto param2 = SystemWorkAddDto.builder().tenantId(TenantEnum.TONGAN.getCode()).build();
        XxlJobHelper.log("定时任务参数:{}", param2);
        systemWorkClient.init(TenantEnum.TONGAN.getCode(), param2);
    }

    /**
     * 用户登录情况报表
     */
    @XxlJob("userLoginDailyJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void userLoginDailyJobHandler() {
        SystemWorkAddDto param = SystemWorkAddDto.builder().tenantId(TenantEnum.CHANGTING.getCode()).build();
        XxlJobHelper.log("定时任务参数:{}", param);
        userLoginDailyClient.init(TenantEnum.CHANGTING.getCode(), param);

        SystemWorkAddDto param2 = SystemWorkAddDto.builder().tenantId(TenantEnum.TONGAN.getCode()).build();
        XxlJobHelper.log("定时任务参数:{}", param2);
        userLoginDailyClient.init(TenantEnum.TONGAN.getCode(), param2);
    }


}
