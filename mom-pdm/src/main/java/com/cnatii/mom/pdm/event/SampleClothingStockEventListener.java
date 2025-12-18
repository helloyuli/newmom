package com.cnatii.mom.pdm.event;

import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.pdm.service.SampleClothingProgressService;
import jakarta.annotation.Resource;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SampleClothingStockEventListener {
    @Resource
    private SampleClothingProgressService sampleClothingProgressService;

    @EventListener
    public void handle(SampleClothingStockEvent event) {
        if (CollectionUtil.isEmpty(event.getModelIds())) {
            return;
        }
        for (String modelId : event.getModelIds()) {
            sampleClothingProgressService.updateShipmentInfo(modelId, event.getOperationTime());
        }
    }
} 