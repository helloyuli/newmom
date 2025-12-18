package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.product.biz.PreJobBiz;
import com.cnatii.mom.product.entity.PreJob;
import com.cnatii.mom.product.mapper.PreJobMapper;
import com.cnatii.mom.product.service.ReportGroupPrintService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/product_pre_job")
public class PreJobRemote {

    private final PreJobBiz preJobBiz;

    @PostMapping("/queryList")
    List<PreJobViewDto> queryList(@RequestBody PreJobQueryDto queryDto){
        List<PreJob> preJobs = preJobBiz.queryList(queryDto);
        return PreJobMapper.INSTANCE.entityList2ViewDtoList(preJobs);
    }

    @PostMapping("/updatePreJobStatus")
    Boolean updatePreJobStatus(@RequestBody PreJobModifyDto modifyDto){
        return preJobBiz.update(modifyDto);
    }
}
