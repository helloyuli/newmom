package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.product.service.ModelPartService;
import com.cnatii.mom.product.vo.input.CropModelPartPutVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * <p>
 * 款式裁片分包设置 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelPartSeparatePack")
@Tag(name = "款式裁片分包设置")
public class ModelPartSeparatePackController {

    private final ModelPartService modelPartService;


    @Autowired(required = false)
    public ModelPartSeparatePackController( ModelPartService modelPartService) {
        this.modelPartService = modelPartService;
    }


    /**
     * 根据款式id查询裁片设置模型
     * @param modelId 款式id
     */
    @GetMapping("/querySeparatePackByModelId/{modelId}")
    @Operation(summary = "根据款式id查询裁片设置模型")
    public RestResult<ArrayNode> querySeparatePackByModelId(@PathVariable String modelId){

        log.info("ModelPartSeparatePackController#querySeparatePackByModelId,请求参数信息为modelId:{}", modelId);

        return RestResult.success(modelPartService.querySeparatePackByModelId(modelId));
    }


    @PostMapping("/saveSeparatePack")
    @Operation(summary = "保存裁片分包信息")
    public RestResult<String> saveSeparatePack(@RequestBody ObjectNode dataJson){
        log.info("ModelPartSeparatePackController#saveSeparatePack,请求参数信息为dataJson:{}", JsonUtils.toJsonString(dataJson));

        return modelPartService.saveSeparatePack(dataJson) ? RestResult.success("保存成功") : RestResult.fail("保存失败");


    }


    @PostMapping("/batchSaveSeparatePackNumber")
    @Operation(summary = "批量保存裁片分包数量")
    public RestResult<String> batchSaveSeparatePackNumber(@RequestBody ObjectNode dataJson){
        log.info("ModelPartSeparatePackController#batchSaveSeparatePackNumber,请求参数信息为dataJson:{}", JsonUtils.toJsonString(dataJson));
        return modelPartService.batchSaveSeparatePackNumber(dataJson) ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 裁片分包配置 已有款式复制
     * @param partPostVo
     * @return
     */
    @PostMapping("/batchModelPartCopy")
    @Operation(summary = "已有款式复制")
    public RestResult<String> batchModelPartCopy(@RequestBody @Valid CropModelPartPutVo partPostVo){
        log.info("ModelPartSeparatePackController#batchModelPartCopy,请求参数信息为dataJson:{}", JsonUtils.toJsonString(partPostVo));
        return modelPartService.batchModelPartCopy(partPostVo) ? RestResult.success("复制成功") : RestResult.fail("复制失败");
    }

}
