package com.cnatii.mom.pdm.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class ModelSamplingTaskCreatedEvent extends ApplicationEvent {

    private final String modelId;

    public ModelSamplingTaskCreatedEvent(Object source, String modelId) {
        super(source);
        this.modelId = modelId;
    }
}