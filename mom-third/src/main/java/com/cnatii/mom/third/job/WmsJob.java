package com.cnatii.mom.third.job;

import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.wms.client.OutReceiptClient;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;


/**
 * 类名称：WmsJob
 * <p>
 * 描述：wms定时任务
 * 创建人: lifuhao
 * 创建时间: 2024/07/29 21:47:58
 */
@Component
@Slf4j
public class WmsJob {

    @Resource
    private OutReceiptClient outReceiptClient;

    @Resource
    private ShippingOrderDetailsClient shippingOrderDetailsClient;

    /**
     * 吊挂产量上报表统计
     */
    @XxlJob("wmsOutReceiptJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void wmsOutReceiptJobHandler() {

        log.info("WmsJob,wmsOutReceiptJobHandler,开始查询松布完成的卷布信息进行自动出库");
        outReceiptClient.outReceiptScheduledTasks();

    }

    /**
     * 到货日期前一天通知仓储负责人
     */
    @XxlJob("productArrivalDateJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void productArrivalDateJobHandler() {
        log.info("WmsJob,wmsArrivalDateJobHandler,开始查询到货日期满足前一天的发货单进行邮件通知");
        shippingOrderDetailsClient.arrivalDateScheduledTasks();

    }


}
