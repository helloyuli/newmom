package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.query.PrePlanInspectQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.product.biz.PreJobBiz;
import com.cnatii.mom.product.biz.PrePlanInspectBiz;
import com.cnatii.mom.product.entity.PreJob;
import com.cnatii.mom.product.entity.PrePlanInspect;
import com.cnatii.mom.product.mapper.PreJobMapper;
import com.cnatii.mom.product.service.PrePlanInspectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Coke
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/product_pre_plan_inspect")
public class PrePlanInspectRemote {

    private final PrePlanInspectBiz prePlanInspectBiz;


    /**
     * 更新封样质检结果
     * @param inspectModifyDto
     * @return
     */
    @PostMapping("/updateInspecResult")
    Boolean updateInspecResult(@RequestBody PrePlanInspectModifyDto inspectModifyDto){
        PrePlanInspect prePlanInspect = prePlanInspectBiz.queryByModel(PrePlanInspectQueryDto.builder().preJobId(inspectModifyDto.getPreJobId()).build());
        if (prePlanInspect == null){
            return false;
        }
        inspectModifyDto.setId(prePlanInspect.getId());
        return prePlanInspectBiz.update(inspectModifyDto);
    }

}
