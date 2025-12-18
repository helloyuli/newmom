package com.cnatii.mom.third.job;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.xxl.job.core.context.XxlJobHelper;
import org.springframework.stereotype.Component;

/**
 * 定时任务租户
 *
 * @author WangY
 * @date 2025/06/08
 */
@Component
public class CommonLogicJob {

    public String getTenantId() {
        String jobParam = XxlJobHelper.getJobParam();
        String tenantId = "";
        if (StrUtil.isNotBlank(jobParam)) {
            JSONObject jsonObject = JSON.parseObject(jobParam);
            tenantId = jsonObject.getString("tenantId");
        }
        return tenantId;
    }

}
