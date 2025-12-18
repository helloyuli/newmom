package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.pdm.biz.MaterialBiz;
import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.pdm.entity.Material;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.MaterialMapper;
import com.cnatii.mom.pdm.service.MaterialService;
import com.cnatii.mom.pdm.vo.input.MaterialPostVo;
import com.cnatii.mom.pdm.vo.input.MaterialPutVo;
import com.cnatii.mom.pdm.vo.output.MaterialGetVo;
import com.cnatii.mom.pdm.vo.query.MaterialQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * pdm物料档案 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/material")
@Tag(name = "pdm物料档案")
public class MaterialController {

    private final MaterialBiz biz;
    private final MaterialService service;

    @Autowired(required = false)
    public MaterialController(MaterialBiz biz, MaterialService service) {
        this.biz = biz;
        this.service = service;
    }



    /**
     * 分页查询pdm物料档案列表
     *
     * @param queryMaterialVo 查询pdm物料档案vo
     * @return pdm物料档案列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询pdm物料档案列表")
    public RestResult<List<MaterialGetVo>> queryPage(@RequestBody @Valid MaterialQueryVo queryMaterialVo) {


        return service.page(queryMaterialVo);

    }


    /**
     * 同安-物料分页接口
     *
     * @param queryMaterialVo 查询pdm物料档案vo
     */
    @PostMapping("/taQueryPage")
    @Operation(summary = "根据条件分页查询pdm物料档案列表")
    public RestResult<List<MaterialGetVo>> taQueryPage(@RequestBody @Valid MaterialQueryVo queryMaterialVo) {


        return service.taQueryPage(queryMaterialVo);

    }

    /**
     * 生成pdm物料档案
     *
     * @param postMaterialVo 生成pdm物料档案vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit
    @Operation(summary = "新增pdm物料档案")
    public RestResult<String> add(@RequestBody @Valid MaterialPostVo postMaterialVo) {

        // 1、新增处理
        MaterialAddDto addDto = MaterialMapper.INSTANCE.postVo2Dto(postMaterialVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新pdm物料档案
     *
     * @param putMaterialVo 更新pdm物料档案vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新pdm物料档案(更新库存)")
    public RestResult<String> update(@RequestBody @Valid MaterialPutVo putMaterialVo) {

        // 1、更新处理
        MaterialModifyDto modifyDto = MaterialMapper.INSTANCE.putVo2Dto(putMaterialVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

}
