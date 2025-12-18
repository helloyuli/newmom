package com.cnatii.mom.pdm.event;

import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.pdm.service.SampleClothingProgressService;
import jakarta.annotation.Resource;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ModelSamplingTaskCompleteEventListener {

    @Resource
    private SampleClothingProgressService sampleClothingProgressService;

    @EventListener
    public void handleProcessNodeComplete(ModelSamplingTaskCompleteEvent event) {
        String processCode = event.getProcessCode();
        String modelId = event.getModelId();
        String userId = event.getConfirmUserId();
        String userName = event.getConfirmUserName();
        LocalDateTime beginTime = event.getActualStartTime();
        LocalDateTime finishTime = event.getActualFinishTime();

        // 打版师节点
        if (DataProcessConfigType.PATTERN_MAKER.getCode().equals(processCode)) {
            sampleClothingProgressService.updatePatternConfirmDate(modelId, userId, userName, finishTime);
        }
        // 唛架师节点
        else if (DataProcessConfigType.MARKER.getCode().equals(processCode)) {
            sampleClothingProgressService.updateMarkerInfo(modelId, userId, userName, finishTime);
        }
        // 裁剪节点
        else if (DataProcessConfigType.CROP.getCode().equals(processCode)) {
            // 这里completeTeamId为workshopId，completeTeamName为workshopName，code如有需求可后续补充
            sampleClothingProgressService.updateCropInfo(modelId, event.getCompleteTeamId(), null, event.getCompleteTeamName(), finishTime);
        }
        // 缝制节点
        else if (DataProcessConfigType.SEWING.getCode().equals(processCode)) {
            sampleClothingProgressService.updateSewingInfo(modelId, beginTime, finishTime);
        }
    }
} 