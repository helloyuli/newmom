package com.cnatii.mom.pdm.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.SeamingReportBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.SeamingReport;
import com.cnatii.mom.pdm.service.SampleProductionReportService;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 类名称：样衣产量表
 * <p>
 * 描述：pdm模型采样任务远程
 * 创建人: hhm
 * 创建时间: 2025/07/08 10:48:04
 */
@RestController
@RequestMapping("/remote/pdm_seaming_report")
@AllArgsConstructor
public class SeamingReportRemote {

    @Resource
    ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    SeamingReportBiz samplingReportBiz ;

    /**
     * 查询封样任务的报工数据
     * @param queryDto
     * @return
     */
    @PostMapping("/querySeamingPreJonReport")
    HashMap<String, Integer> querySeamingPreJonReport(@RequestBody SeamingReportQueryDto queryDto){

        if (CollUtil.isEmpty(queryDto.getPreJobIdList())){
            return new HashMap<>();
        }
        //查询样衣任务
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().preJobIdList(queryDto.getPreJobIdList()).build());
        if (CollUtil.isEmpty(modelSamplingTasks)){
            return new HashMap<>();
        }
        List<String> taskIdList = modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList();
        List<SeamingReport> seamingReports = samplingReportBiz.queryList(SeamingReportQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isEmpty(seamingReports)){
            return new HashMap<>();
        }

        Map<String, Integer> taskIdAndReoprtGroup = seamingReports.stream().collect(Collectors.groupingBy(SeamingReport::getSampleingTaskId, Collectors.summingInt(SeamingReport::getReportNum)));

        HashMap<String, Integer> proJobReportMap = new HashMap<>();
        modelSamplingTasks.forEach(task -> {
            if (taskIdAndReoprtGroup.containsKey(task.getId())){
                proJobReportMap.put(task.getPreJobId(), taskIdAndReoprtGroup.get(task.getId()));
            }
        });
        return proJobReportMap;
    }
}
