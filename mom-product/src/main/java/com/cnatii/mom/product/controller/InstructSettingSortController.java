package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.InstructSettingSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.mapper.InstructSettingSortMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.vo.input.InstructSettingSortPostVo;
import com.cnatii.mom.product.vo.input.InstructSettingSortPutVo;
import com.cnatii.mom.product.vo.output.InstructSettingSortGetVo;
import com.cnatii.mom.product.vo.query.InstructSettingSortQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工作指令单裁款式设置 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-setting-sort")
@Tag(name = "工作指令单裁款式设置")
public class InstructSettingSortController {

    private final InstructSettingSortBiz biz;

    @Autowired(required = false)
    public InstructSettingSortController(InstructSettingSortBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成工作指令单裁款式设置
     *
     * @param postInstructSettingSortVo 生成工作指令单裁款式设置vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工作指令单裁款式设置")
    public RestResult<String> add(@RequestBody @Valid InstructSettingSortPostVo postInstructSettingSortVo) {
        log.info("InstructSettingSortController#add,请求参数信息为postInstructSettingSortVo:{}", JsonUtils.toJsonString(postInstructSettingSortVo));

        // 1、新增处理
        InstructSettingSortAddDto addDto = InstructSettingSortMapper.INSTANCE.postVo2Dto(postInstructSettingSortVo);
        boolean addFlg =true ;
        try {
            biz.add(addDto);
        }catch (Exception e){
            addFlg = false;
        }

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 查询工作指令单裁款式设置详情
     *
     * @param id 工作指令单裁款式设置ID
     * @return 工作指令单裁款式设置信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工作指令单裁款式设置ID查询工作指令单裁款式设置详情")
    public RestResult<InstructSettingSortGetVo> queryById(@PathVariable String id) {
        log.info("InstructSettingSortController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        InstructSettingSort viewInstructSettingSortDto = biz.queryById(id);
        if (viewInstructSettingSortDto == null) {
            return RestResult.success(null);
        }

        InstructSettingSortGetVo getInstructSettingSortVo = InstructSettingSortMapper.INSTANCE.entity2Vo(viewInstructSettingSortDto);
        return RestResult.success(getInstructSettingSortVo);
    }

}
