package com.cnatii.mom.crop.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.DispatchReturnSupplierBiz;
import com.cnatii.mom.common.crop.dto.add.DispatchReturnSupplierAddDto;
import com.cnatii.mom.common.crop.dto.modify.DispatchReturnSupplierModifyDto;
import com.cnatii.mom.common.crop.dto.query.DispatchReturnSupplierQueryDto;
import com.cnatii.mom.common.crop.dto.view.DispatchReturnSupplierViewDto;
import com.cnatii.mom.crop.entity.DispatchReturnSupplier;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.DispatchReturnSupplierMapper;
import com.cnatii.mom.crop.vo.input.DispatchReturnSupplierPostVo;
import com.cnatii.mom.crop.vo.input.DispatchReturnSupplierPutVo;
import com.cnatii.mom.crop.vo.output.DispatchReturnSupplierGetVo;
import com.cnatii.mom.crop.vo.query.DispatchReturnSupplierQueryVo;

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
 * 裁片验片退供应商 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dispatch-return-supplier")
@Tag(name = "裁片验片退供应商")
public class DispatchReturnSupplierController {

    private final DispatchReturnSupplierBiz biz;

    @Autowired(required = false)
    public DispatchReturnSupplierController(DispatchReturnSupplierBiz biz) {
        this.biz = biz;
    }



    /**
     * 分页查询裁片验片退供应商列表
     *
     * @param queryDispatchReturnSupplierVo 查询裁片验片退供应商vo
     * @return 裁片验片退供应商列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片验片退供应商列表")
    public RestResult<List<DispatchReturnSupplierGetVo>> queryPage(@RequestBody @Valid DispatchReturnSupplierQueryVo queryDispatchReturnSupplierVo) {

        //1、信息转换处理
        DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto = DispatchReturnSupplierMapper.INSTANCE.queryVo2Dto(queryDispatchReturnSupplierVo);

        //2、查询处理
        PageInfo<DispatchReturnSupplierViewDto> pageInfo = biz.queryDispatchReturnSupplierPage(queryDispatchReturnSupplierDto);

        List<DispatchReturnSupplierGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DispatchReturnSupplierMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


}
