package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.MaterialPickingDetailBiz;
import com.cnatii.mom.common.pdm.dto.add.MaterialPickingDetailAddDto;
import com.cnatii.mom.pdm.mapper.MaterialPickingDetailMapper;
import com.cnatii.mom.pdm.service.MaterialPickingDetailService;
import com.cnatii.mom.pdm.vo.input.MaterialPickingDetailPostVo;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

/**
 * <p>
 * 物料领料明细 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/material-picking-detail")
@Tag(name = "物料领料明细")
public class MaterialPickingDetailController {

    private final MaterialPickingDetailService service;

    @Autowired(required = false)
    public MaterialPickingDetailController(MaterialPickingDetailService service) {
        this.service = service;
    }


    /**
     * 生成物料领料明细
     *
     * @param postMaterialPickingDetailVo 生成物料领料明细vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增物料领料明细")
    public RestResult<String> add(@RequestBody @Valid MaterialPickingDetailPostVo postMaterialPickingDetailVo) {

        // 1、新增处理
        MaterialPickingDetailAddDto addDto = MaterialPickingDetailMapper.INSTANCE.postVo2Dto(postMaterialPickingDetailVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

}
