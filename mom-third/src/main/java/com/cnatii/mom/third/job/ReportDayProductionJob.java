package com.cnatii.mom.third.job;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.report.client.AppProductOrderClient;
import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * /summaryDayProductionJobHandler
 * app 查询日产量配套报表并保存数据 定时执行
 */
@Component
@Slf4j
public class ReportDayProductionJob {

    @Resource
    private AppProductOrderClient appProductOrderClient;

    /**
     * APP 配套日产量定时任务汇总
     */
    @XxlJob("summaryDayProductionJobHandler")
    public void summaryDayProductionJobHandler() {
        AppProductOrderQueryDto queryDto = new AppProductOrderQueryDto();
        // 默认计算当天的数据
        queryDto.setDayDate(LocalDate.now());
        String jobParam = XxlJobHelper.getJobParam();
        if (StrUtil.isNotBlank(jobParam)) {
            JSONObject jsonObject = JSON.parseObject(jobParam);
            String initDateStr = jsonObject.getString("dayDate");
            if (StrUtil.isNotBlank(initDateStr)) {
                queryDto.setDayDate(LocalDate.parse(initDateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            }
        }

        // 调用查询并保存数据接口
        Boolean aBoolean = appProductOrderClient.queryDayProductionListNew(queryDto);
        if (aBoolean) {
            XxlJobHelper.log("执行成功");
        }
    }

}
