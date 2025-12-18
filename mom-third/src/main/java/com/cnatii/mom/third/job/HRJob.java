package com.cnatii.mom.third.job;

import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.add.getHrParam;
import com.cnatii.mom.common.account.dto.modify.AccountUserFreezeDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.system.client.UserUsedDailyClient;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * @ClassName hrJob
 * @Description hr定时任务
 * @Author zhuangwj
 * @Date 2023-10-24 16:05
 * @Version 1.0
 */

@Component
@Slf4j
public class HRJob {

    @Resource
    private AccountDeptClient deptClient;
    @Resource
    private AccountUserClient userClient;
    @Resource
    private UserUsedDailyClient userUsedDailyClient;

    /**
     * 工资系统-部门信息
     */
    @XxlJob("SyncHrDeptJobHandler")
    public void SyncHrDeptJobHandler() {
        getHrParam build = getHrParam.builder()
                .dayNum(1).build();
        String param = XxlJobHelper.getJobParam();
        if (!StringUtils.isBlank(param)) {
            build = JSON.parseObject(param, getHrParam.class);
        }
        XxlJobHelper.log("参数:" + JSON.toJSONString(build));
        if (deptClient.syncDept(build)) {
            XxlJobHelper.handleSuccess("成功同步人部门信息");
        } else {
            XxlJobHelper.handleFail("同步人部门信息失败");
        }
    }

    /**
     * 同步工资系统-用户信息
     */
    @XxlJob("SyncHrUserJobHandler")
    public void SyncHrUserJobHandler() {
        getHrParam build = getHrParam.builder()
                .dayNum(1).build();
        String param = XxlJobHelper.getJobParam();
        if (!StringUtils.isBlank(param)) {
            build = JSON.parseObject(param, getHrParam.class);
        }
        XxlJobHelper.log("参数:" + JSON.toJSONString(build));
        Integer num = userClient.syncUser(build);
        XxlJobHelper.handleSuccess("成功同步人员信息：" + num);
    }


    /**
     * 冻结用户
     */
    @XxlJob("freezeUserHandler")
    public void freezeUserHandler() {
        LocalDate useTime = LocalDate.now().minusDays(1);
        List<String> userWorkCodeList = userUsedDailyClient.queryUserListByDate(TenantEnum.CHANGTING.getCode(), UserUsedDailyUserSummaryQueryDto.builder()
                .startTime(useTime)
                .endTime(LocalDate.now())
                .build());
        List<String> userWorkCodeList2 = userUsedDailyClient.queryUserListByDate(TenantEnum.TONGAN.getCode(), UserUsedDailyUserSummaryQueryDto.builder()
                .startTime(useTime)
                .endTime(LocalDate.now())
                .build());
        userWorkCodeList.addAll(userWorkCodeList2);
        Long count = userClient.freezeUser(AccountUserFreezeDto.builder()
                .userWorkCodeList(userWorkCodeList)
                .useTime(useTime.atTime(0, 0))
                .build());
        XxlJobHelper.handleSuccess("成功冻结用户个数：" + count);
    }
}
