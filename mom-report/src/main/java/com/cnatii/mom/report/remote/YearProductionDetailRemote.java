package com.cnatii.mom.report.remote;

import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import com.cnatii.mom.report.biz.YearProductionDetailBiz;
import com.cnatii.mom.report.mapper.YearProductionDetailMapper;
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
@RequestMapping("/remote/report_year_production_detail")
public class YearProductionDetailRemote {
    @Resource
    private YearProductionDetailBiz biz;

    @PostMapping("/queryList")
    @Operation(summary = "获取")
    public List<YearProductionDetailViewDto> queryList(@RequestBody YearProductionDetailQueryDto queryDto) {
        return YearProductionDetailMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(queryDto));
    }

    @PostMapping("/batchAdd")
    public void batchAdd(@RequestBody List<YearProductionDetailAddDto> addDtoList) {
        biz.batchAdd(addDtoList);
    }
}
