package com.cnatii.mom.pdm.remote;

import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.pdm.service.SampleProductionReportService;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 类名称：样衣产量表
 * <p>
 * 描述：pdm模型采样任务远程
 * 创建人: hhm
 * 创建时间: 2025/07/08 10:48:04
 */
@RestController
@RequestMapping("/remote/pdm_sample_production_report")
@AllArgsConstructor
public class SampleProductionReportRemote {
    @Resource
    private SampleProductionReportService service;

    /**
     *
     * 同步更细样衣产量
     *
     * @param modifyDto
     * @return Boolean
     */
    @PutMapping("/updateReport")
    public Boolean updateReport(@RequestBody SampleProductionReportModifyDto  modifyDto) {

        return service.updateReport(modifyDto);

    }
}
