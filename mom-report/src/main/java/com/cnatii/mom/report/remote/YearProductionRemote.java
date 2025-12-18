package com.cnatii.mom.report.remote;

import com.cnatii.mom.common.report.dto.add.YearProductionAddDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import com.cnatii.mom.report.biz.YearProductionBiz;
import com.cnatii.mom.report.mapper.YearProductionMapper;
import com.cnatii.mom.report.service.YearProductionReportService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @program: mom_git
 * @description:
 * @author: sxm
 * @create: 2024-04-22 13:20
 **/
@RestController
@Slf4j
@RequestMapping("/remote/report_year_production")
public class YearProductionRemote {
    @Resource
    private YearProductionBiz biz;
    @Resource
    private YearProductionReportService service;

    @PostMapping("/queryList")
    @Operation(summary = "获取")
    public List<YearProductionViewDto> queryList(@RequestBody YearProductionQueryDto queryDto) {
        return YearProductionMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(queryDto));
    }

    @PostMapping("/batchAdd")
    public void batchAdd(@RequestBody List<YearProductionAddDto> addDtoList) {
        biz.batchAdd(addDtoList);
    }

    @PostMapping("/batchDel")
    void batchDel(@RequestBody List<YearProductionViewDto> oldParentList) {
        service.batchDel(oldParentList);
    }
}
