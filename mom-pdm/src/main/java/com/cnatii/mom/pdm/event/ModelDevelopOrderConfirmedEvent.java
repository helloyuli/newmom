package com.cnatii.mom.pdm.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import java.time.LocalDateTime;

@Getter
public class ModelDevelopOrderConfirmedEvent extends ApplicationEvent {
    private final String modelId;
    private final String merchandiser;
    private final String merchandiserName;
    private final LocalDateTime confirmContractDate;

    public ModelDevelopOrderConfirmedEvent(Object source, String modelId, String merchandiser, String merchandiserName, LocalDateTime confirmContractDate) {
        super(source);
        this.modelId = modelId;
        this.merchandiser = merchandiser;
        this.merchandiserName = merchandiserName;
        this.confirmContractDate = confirmContractDate;
    }
}