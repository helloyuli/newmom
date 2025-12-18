package com.cnatii.mom.pdm.event;

import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingProgress;
import com.cnatii.mom.pdm.service.ModelJumpYardService;
import com.cnatii.mom.pdm.service.SampleClothingProgressService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ModelSamplingTaskCreatedEventListener {

    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private SampleClothingProgressService sampleClothingProgressService;
    @Resource
    private ModelJumpYardService modelJumpYardService;

    @EventListener
    public void handle(ModelSamplingTaskCreatedEvent event) {
        ModelViewDto modelViewDto = productModelClient.queryById(event.getModelId());
        if (modelViewDto != null) {
            sampleClothingProgressService.initProgressInfo(SampleClothingProgress.builder()
                    .modelId(modelViewDto.getId())
                    .modelCode(modelViewDto.getModelCode())
                    .styleClassifyId(modelViewDto.getStyleClassifyId())
                    .styleClassifyName(modelViewDto.getStyleClassifyName())
                    .brandId(modelViewDto.getBrandId())
                    .brandName(modelViewDto.getBrandName())
                    .quarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode())
                    .seriesId(modelViewDto.getSeriesId())
                    .seriesName(modelViewDto.getSeriesName())
                    .deliveryTime(modelViewDto.getDeliveryDate())
                    .build());

            // 同步 jump_yard_setting
            modelJumpYardService.syncJumpYardSetting(modelViewDto);
        }

    }
} 