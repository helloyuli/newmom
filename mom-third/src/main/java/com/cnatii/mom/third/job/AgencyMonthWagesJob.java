package com.cnatii.mom.third.job;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.pdm.client.AgencyMonthWagesClient;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 * 基础数据日历同步
 * @author hcy
 */
@Component
@Slf4j
public class AgencyMonthWagesJob {

    @Resource
    private AgencyMonthWagesClient wagesClient;


    /**
     * 统计研发机构月工资表
     */
    @XxlJob("agencyMonthWagesStatisticsJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void agencyMonthWagesStatisticsJobHandler() {

        log.info("AgencyMonthWagesJob,agencyMonthWagesStatisticsJobHandler,开始统计");

        try {
            String jobParam = XxlJobHelper.getJobParam();
            String month;
            if (StrUtil.isBlank(jobParam)) {
                month = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
            } else {
                JSONObject jsonObject = JSON.parseObject(jobParam);
                month = jsonObject.getString("month");
            }
            try {
                wagesClient.statisticsWages(TenantEnum.TONGAN.getCode(), AgencyMonthWagesAddDto.builder().month(month).build());
            } catch (Exception e) {
                XxlJobHelper.log(e.getMessage());
            }


        } catch (Exception e) {
            log.error("AgencyMonthWagesJob,agencyMonthWagesStatisticsJobHandler,开始统计工资", e);
        }
    }


}
