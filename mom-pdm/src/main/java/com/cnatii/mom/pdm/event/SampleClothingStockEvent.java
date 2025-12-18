package com.cnatii.mom.pdm.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
public class SampleClothingStockEvent extends ApplicationEvent {

    private final Set<String> modelIds;
    private final LocalDateTime operationTime;

    public SampleClothingStockEvent(Object source, Set<String> modelIds, LocalDateTime operationTime) {
        super(source);
        this.modelIds = modelIds;
        this.operationTime = operationTime;
    }
}