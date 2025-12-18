package com.cnatii.mom.third.job;

import com.cnatii.mom.common.hanger.client.HangerStationClient;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


/**
 * 日产量汇总表统计表
 *
 * @author liyang
 */
@Component
@Slf4j
public class HangerStationJob {
    @Resource
    private HangerStationClient stationClient;
    /**
     * 吊挂产量汇总重算
     */
    @XxlJob("clearStationCurrentUserJobHandler")
    public void clearStationCurrentUserJobHandler() {
        String stationCode = XxlJobHelper.getJobParam().trim();
        XxlJobHelper.log("清除站位的登录信息", stationCode);
        stationClient.clearStationCurrentUser(stationCode);
        XxlJobHelper.handleSuccess();
    }

}
