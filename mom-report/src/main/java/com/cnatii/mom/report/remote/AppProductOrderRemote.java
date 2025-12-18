package com.cnatii.mom.report.remote;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.cnatii.mom.report.mapper.AppProductOrderMapper;
import com.cnatii.mom.report.service.AppProductOrderService;
import com.cnatii.mom.report.service.DailyAssetVolumeService;
import com.cnatii.mom.report.vo.query.AppProductOrderQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/remote/report_app_product_order")
public class AppProductOrderRemote {


    @Resource
    private AppProductOrderService appProductOrderService;



    /**
     * 查询日生产列表 (新)
     * @Version 2.0
     * @return {@link RestResult}<{@link List}<>>
     */
    @PostMapping({"/queryDayProductionListNew"})
    public Boolean queryDayProductionListNew(@RequestBody AppProductOrderQueryVo queryVo) {
        AppProductOrderQueryDto appProductOrderQueryDto = AppProductOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        return appProductOrderService.queryDayProductionListNew(appProductOrderQueryDto);
    }

}
