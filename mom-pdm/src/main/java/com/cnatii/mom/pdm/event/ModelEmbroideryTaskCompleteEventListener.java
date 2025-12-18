package com.cnatii.mom.pdm.event;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskEmbroideryBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskEmbroidery;
import com.cnatii.mom.pdm.service.SampleClothingProgressService;
import jakarta.annotation.Resource;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ModelEmbroideryTaskCompleteEventListener {

    @Resource
    private ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz;

    @Resource
    private SampleClothingProgressService sampleClothingProgressService;

    @EventListener
    public void handleEmbroideryTaskComplete(ModelEmbroideryTaskCompleteEvent event) {
        if (CollectionUtils.isEmpty(event.getModelIdList())) {
            return;
        }
        // 查询该款式下所有印绣花任务的actualRecycleTime最大值
        List<ModelSamplingTaskEmbroidery> embroideryList = modelSamplingTaskEmbroideryBiz.list(new LambdaQueryWrapper<ModelSamplingTaskEmbroidery>()
                .in(ModelSamplingTaskEmbroidery::getModelId, event.getModelIdList().stream().collect(Collectors.toSet())));
        if (CollectionUtils.isEmpty(embroideryList)) {
            return;
        }

        embroideryList.stream().collect(java.util.stream.Collectors.groupingBy(ModelSamplingTaskEmbroidery::getModelId)).forEach((modelId, list) -> {
            LocalDate maxTime = null;
            for (ModelSamplingTaskEmbroidery item : list) {
                if (item.getActualRecycleTime() != null) {
                    if (maxTime == null || item.getActualRecycleTime().isAfter(maxTime)) {
                        maxTime = item.getActualRecycleTime();
                    }
                }
            }
            // 调用进度服务同步
            sampleClothingProgressService.updateEmbroideryInfo(modelId, maxTime);
        });
    }
} 