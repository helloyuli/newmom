package com.cnatii.mom.crop.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.query.InstructFormClothBindQueryDto;
import com.cnatii.mom.crop.biz.InstructFormClothBindBiz;
import com.cnatii.mom.common.crop.dto.add.InstructFormClothBindAddDto;
import com.cnatii.mom.crop.mapper.InstructFormClothBindMapper;
import com.cnatii.mom.crop.service.InstructFormClothBindService;
import com.cnatii.mom.crop.vo.input.InstructFormClothBindPostVo;
import com.cnatii.mom.crop.vo.query.InstructFormClothBindQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 菲票打印卷包绑定表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-cloth-bind")
@Tag(name = "菲票打印卷包绑定表")
public class InstructFormClothBindController {

    private final InstructFormClothBindBiz biz;
    private final InstructFormClothBindService service;

    @Autowired(required = false)
    public InstructFormClothBindController(InstructFormClothBindBiz biz, InstructFormClothBindService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成菲票打印卷包绑定表
     *
     * @param instructFormClothBindPostVo 生成菲票打印卷包绑定表vo
     * @return 新增结果
     */
    @PostMapping("/batchCreate")
    @Operation(summary = "批量新增菲票绑定数据")
    public RestResult<String> batchCreate(@RequestBody @Valid InstructFormClothBindPostVo instructFormClothBindPostVo) {

        // 1、新增处理
        InstructFormClothBindAddDto formClothBindAddDto = InstructFormClothBindMapper.INSTANCE.postVo2Dto(instructFormClothBindPostVo);

        Boolean addFlg = service.batchAdd(formClothBindAddDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/clearClothBind")
    @Operation(summary = "清空菲票绑定数据")
    public RestResult<String> clearClothBind(@RequestBody InstructFormClothBindQueryVo instructFormClothBindQueryVo) {

        // 1、新增处理
        InstructFormClothBindQueryDto bindQueryDto = InstructFormClothBindMapper.INSTANCE.queryVo2Dto(instructFormClothBindQueryVo);

        Boolean clearClothBindFlg = service.clearClothBind(bindQueryDto);

        return clearClothBindFlg ? RestResult.success("清空成功") : RestResult.fail("清空失败");
    }


}
