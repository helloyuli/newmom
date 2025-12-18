package com.cnatii.mom.pdm.event;

import com.cnatii.mom.pdm.service.SampleClothingProgressService;
import jakarta.annotation.Resource;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ModelDevelopOrderConfirmedEventListener {
    @Resource
    private SampleClothingProgressService sampleClothingProgressService;

    @EventListener
    public void handle(ModelDevelopOrderConfirmedEvent event) {
        sampleClothingProgressService.updateOrderInfo(
                event.getModelId(),
                event.getMerchandiser(),
                event.getMerchandiserName(),
                event.getConfirmContractDate()
        );
    }
} 