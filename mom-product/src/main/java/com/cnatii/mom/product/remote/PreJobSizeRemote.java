package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.cnatii.mom.product.biz.PrePlanSizeBiz;
import com.cnatii.mom.product.entity.PrePlanSize;
import com.cnatii.mom.product.mapper.PrePlanSizeMapper;
import com.cnatii.mom.product.service.ReportGroupPrintService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/product_pre_plan_size")
public class PreJobSizeRemote {

    private final PrePlanSizeBiz prePlanSizeBiz;

    @PostMapping("/queryList")
    List<PrePlanSizeViewDto> queryList(@RequestBody PrePlanSizeQueryDto queryDto){
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(queryDto);
        return PrePlanSizeMapper.INSTANCE.entityList2ViewDtoList(prePlanSizes);
    }
}
