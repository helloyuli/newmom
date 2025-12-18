package com.cnatii.mom.third.job;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
public class DataCalendarSettingJob {


    @Resource
    private CommonLogicJob commonLogicJob;
    @Resource
    private DataCalendarSettingClient dataCalendarSettingClient;
    /**
     * 吊挂产量上报表统计
     */
    @XxlJob("DataCalendarSettingInitJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void dataCalendarSettingInitJobHandler() {

        log.info("DataCalendarSettingJob,dataCalendarSettingInitJobHandler,开始初始化日历");

        try {
            String jobParam = XxlJobHelper.getJobParam();
            if (StrUtil.isBlank(jobParam)) {
                XxlJobHelper.log("没有配置参数，请复核入参");
                return;
            }

            String tenantId = commonLogicJob.getTenantId();
            if (StrUtil.isBlank(tenantId)) {
                XxlJobHelper.log("没有配置租户ID，请复核入参");
                return;
            }

            LocalDate now = LocalDate.now();
            LocalDate localDate = now.plusYears(1);

            JSONObject jsonObject = JSON.parseObject(jobParam);
            String initDateStr = jsonObject.getString("initDateStr");
            if (StrUtil.isNotBlank(initDateStr)) {
                localDate = LocalDate.parse(initDateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            }

            ObjectNode objectNode = JsonUtils.createJson();
            objectNode.put("initDateStr", localDate.toString());
            dataCalendarSettingClient.initCalendarSetting(tenantId, objectNode);

        } catch (Exception e) {
            log.error("DataCalendarSettingJob,dataCalendarSettingInitJobHandler,初始化日历异常", e);
        }
    }


}
