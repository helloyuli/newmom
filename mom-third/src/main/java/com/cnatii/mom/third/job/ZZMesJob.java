package com.cnatii.mom.third.job;

import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.product.client.OrderClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ZZMesSyncParam;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;


/**
 * @ClassName ZZMesJob
 * @Description 赞助MES任务
 * @Author zhuangwj
 * @Date 2025-06-04 16:05
 * @Version 1.0
 */

@Component
@Slf4j
public class ZZMesJob {
    @Resource
    private ProductModelClient modelClient;
    @Resource
    private OrderClient orderClient;

    /**
     * 同步订单信息
     */
    @XxlJob("ZZMesOrderInfoJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void ZZMesOrderInfoJobHandler() {
        ZZMesSyncParam orderParam = getZzMesSyncParam();
        String message = orderClient.syncByZZMes(TenantEnum.TONGAN.getCode(), orderParam);
        XxlJobHelper.log("同步赞助MES订单信息结果: {}", message);
    }

    private static ZZMesSyncParam getZzMesSyncParam() {
        String param = XxlJobHelper.getJobParam();
        if (StringUtils.isBlank(param)) {
            return ZZMesSyncParam.builder().auditDate(LocalDate.now().minusDays(1)).build();
        }
        return JSON.parseObject(param, ZZMesSyncParam.class);
    }

    /**
     * 同步Bom信息
     */
    @XxlJob("ZZMesBomInfoJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void ZZMesBomInfoJobHandler() {
        ZZMesSyncParam orderParam = getZzMesSyncParam();
        String message = modelClient.syncByZZMes(TenantEnum.TONGAN.getCode(), orderParam);
        XxlJobHelper.log("同步赞助MES BOM信息结果: {}", message);
    }
}
