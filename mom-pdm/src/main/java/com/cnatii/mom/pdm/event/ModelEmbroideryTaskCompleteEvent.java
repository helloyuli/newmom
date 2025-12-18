package com.cnatii.mom.pdm.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class ModelEmbroideryTaskCompleteEvent extends ApplicationEvent {

    private final List<String> modelIdList;

    public ModelEmbroideryTaskCompleteEvent(Object source, List<String> modelIdList) {
        super(source);
        this.modelIdList = modelIdList;
    }
} 