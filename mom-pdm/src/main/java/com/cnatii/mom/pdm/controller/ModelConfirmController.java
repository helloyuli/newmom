package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.pdm.biz.ModelConfirmBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.pdm.mapper.ModelConfirmMapper;
import com.cnatii.mom.pdm.service.ModelConfirmService;
import com.cnatii.mom.pdm.vo.input.ModelConfirmPostVo;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

/**
 * <p>
 * 款式确认状态 前端控制器
 *
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-confirm")
@Tag(name = "款式确认状态")
public class ModelConfirmController {

    private final ModelConfirmService service;

    @Autowired(required = false)
    public ModelConfirmController(ModelConfirmService service) {
        this.service = service;
    }


    /**
     * 生成款式确认状态
     *
     * @param postModelConfirmVo 生成款式确认状态vo
     * @return 新增结果
     */
    @PostMapping("/confirm")
    @RepeatSubmit
    @Operation(summary = "款式table确认状态")
    public RestResult<String> add(@RequestBody @Valid ModelConfirmPostVo postModelConfirmVo) {

        // 1、新增处理
        ModelConfirmAddDto addDto = ModelConfirmMapper.INSTANCE.postVo2Dto(postModelConfirmVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

}
