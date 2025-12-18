package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.product.client.ModelAnalysisClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 共同逻辑
 *
 * @author WangY
 * @date 2024/12/18
 */
@Component
public class CommonLogic {

    @Resource
    private ModelAnalysisClient modelAnalysisClient;


    public List<String> getAnalysisModelCodeList(LocalDateTime startTime, LocalDateTime endTime) {
        List<ModelAnalysisViewDto> analysisList = modelAnalysisClient.queryList(ModelAnalysisQueryDto.builder().startCreateTime(startTime).endCreateTime(endTime).build());
        List<String> modelCodeList = null;
        if (CollUtil.isNotEmpty(analysisList)) {
            modelCodeList = analysisList.stream().map(ModelAnalysisViewDto::getModelCode).distinct().toList();
        }
        if (CollUtil.isEmpty(modelCodeList)) {
            throw new CheckedException("当月工价创建没有新增的款");
        }
        return modelCodeList;
    }
}
