package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.service.ModelJumpYardService;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardSettingPostVo;
import com.cnatii.mom.pdm.vo.output.ModelJumpYardSettingGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@Validated
@RequestMapping("/model-jump-yard")
@Tag(name = "款式跳码配置")
public class ModelJumpYardController {


    @Resource
    private ModelJumpYardService modelJumpYardService;

    @GetMapping("/setting/{modelId}")
    @Operation(summary = "款式跳码配置查询")
    public RestResult<ModelJumpYardSettingGetVo> settingQuery(@PathVariable("modelId") String modelId) {

        ModelJumpYardSettingGetVo detailGetVo = modelJumpYardService.settingQuery(modelId);

        return RestResult.success(detailGetVo);
    }

    @PostMapping("/setting")
    @Operation(summary = "款式跳码配置保存")
    public RestResult<String> settingSave(@RequestBody @Valid ModelJumpYardSettingPostVo settingPostVo) {

        Boolean addFlg = modelJumpYardService.settingSave(settingPostVo);

        return addFlg ? RestResult.success("配置成功") : RestResult.fail("修改失败");
    }


    @PostMapping("/calculate")
    @Operation(summary = "根据跳码规则计算款式尺码")
    public RestResult<ObjectNode> calculate(@RequestBody String param) {

        ObjectNode dataRows = modelJumpYardService.calculateModelSizeRow(param);

        return RestResult.success(dataRows);
    }


}
