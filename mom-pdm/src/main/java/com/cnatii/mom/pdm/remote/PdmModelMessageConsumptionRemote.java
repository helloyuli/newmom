package com.cnatii.mom.pdm.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.pdm.mapper.ModelMessageConsumptionMapper;
import com.cnatii.mom.pdm.service.ModelMessageConsumptionService;
import com.cnatii.mom.pdm.vo.output.ModelMessageConsumptionGetVo;
import com.cnatii.mom.pdm.vo.query.ModelMessageConsumptionQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * pdm消息交互远程调用控制器
 *
 * @author WangY
 * @date 2024/07/12
 */
@RestController
@RequestMapping("/remote/pdmModelMessageConsumption")
public class PdmModelMessageConsumptionRemote {


    @Resource
    private ModelMessageConsumptionService modelMessageConsumptionService;


    /**
     * 查询我的交互消息
     *
     * @param queryDto 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelMessageConsumptionGetVo }>>
     */
    @PostMapping("/queryMyMessageList")
    public List<ModelMessageConsumptionViewDto> queryMyMessageList(@RequestBody @Valid ModelMessageConsumptionQueryDto queryDto){
        return modelMessageConsumptionService.queryMyMessageList(queryDto);
    }
}
