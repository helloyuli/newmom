package com.cnatii.mom.pdm.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import java.time.LocalDateTime;

@Getter
public class ModelSamplingTaskCompleteEvent extends ApplicationEvent {
    private final String modelId;
    private final String processCode;
    private final String processName;
    private final String confirmUserId;
    private final String confirmUserName;
    private final LocalDateTime actualFinishTime;
    private final String completeTeamId;
    private final String completeTeamName;
    private final LocalDateTime actualStartTime;

    public ModelSamplingTaskCompleteEvent(Object source, String modelId, String processCode, String processName, String confirmUserId, String confirmUserName, LocalDateTime actualStartTime, LocalDateTime actualFinishTime, String completeTeamId, String completeTeamName) {
        super(source);
        this.modelId = modelId;
        this.processCode = processCode;
        this.processName = processName;
        this.confirmUserId = confirmUserId;
        this.confirmUserName = confirmUserName;
        this.actualStartTime = actualStartTime;
        this.actualFinishTime = actualFinishTime;
        this.completeTeamId = completeTeamId;
        this.completeTeamName = completeTeamName;
    }

}