package com.cnatii.mom.product.event;

import cn.hutool.json.JSONUtil;
import com.cnatii.mom.product.service.MasterPlanQuarterService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProductionRefreshEventListener {


    @Resource
    private MasterPlanQuarterService masterPlanQuarterService;

    @EventListener
    public void handle(ProductionRefreshEvent event) {
        log.info("收到刷新生产进度事件, productionNumberList={}", JSONUtil.toJsonStr(event.getProductionNumberList()));

        masterPlanQuarterService.refreshMasterPlan(event.getProductionNumberList());
    }
} 