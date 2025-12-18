package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.DispatchReturnSupplierAddDto;
import com.cnatii.mom.common.crop.dto.modify.DispatchReturnSupplierModifyDto;
import com.cnatii.mom.common.crop.dto.query.DispatchReturnSupplierQueryDto;
import com.cnatii.mom.common.crop.dto.view.DispatchReturnSupplierViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.crop.biz.DispatchReturnSupplierBiz;
import com.cnatii.mom.crop.entity.DispatchReturnSupplier;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.mapper.DispatchReturnSupplierMapper;
import com.cnatii.mom.crop.mapper.InstructFormPrintMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.DispatchReturnSupplierService;
import com.cnatii.mom.crop.vo.input.DispatchReturnSupplierPostVo;
import com.cnatii.mom.crop.vo.input.DispatchReturnSupplierPutVo;
import com.cnatii.mom.crop.vo.output.DispatchReturnSupplierGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormPrintGetVo;
import com.cnatii.mom.crop.vo.query.DispatchReturnSupplierQueryVo;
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
 * 裁片验片退供应商 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/dispatch-return-supplier")
@Tag(name = "APP-裁片验片退供应商")
public class OutDispatchReturnSupplierController {

    private final DispatchReturnSupplierBiz biz;

    private final DispatchReturnSupplierService service;

    @Autowired(required = false)
    public OutDispatchReturnSupplierController(DispatchReturnSupplierBiz biz, DispatchReturnSupplierService service) {
        this.biz = biz;
        this.service = service;
    }


    @PostMapping("/queryPrintList")
    @Operation(summary = "查询需要退供应商的菲票数据")
    public RestResult<List<InstructFormPrintGetVo>> queryPrintList(@RequestBody @Valid DispatchReturnSupplierQueryVo queryDispatchReturnSupplierVo) {

        //1、信息转换处理
        DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto = DispatchReturnSupplierMapper.INSTANCE.queryVo2Dto(queryDispatchReturnSupplierVo);

        //2、查询处理
        List<InstructFormPrintViewDto> viewDtoList = service.queryPrintList(queryDispatchReturnSupplierDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructFormPrintGetVo> instructFormPrintGetVos = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(instructFormPrintGetVos);
    }


    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片验片退供应商列表")
    public RestResult<List<DispatchReturnSupplierGetVo>> queryPage(@RequestBody @Valid DispatchReturnSupplierQueryVo queryDispatchReturnSupplierVo) {

        //1、信息转换处理
        DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto = DispatchReturnSupplierMapper.INSTANCE.queryVo2Dto(queryDispatchReturnSupplierVo);

        //2、查询处理
        PageInfo<DispatchReturnSupplierViewDto> pageInfo = service.queryDispatchReturnSupplierPage(queryDispatchReturnSupplierDto);

        List<DispatchReturnSupplierGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DispatchReturnSupplierMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



    @PostMapping("/batchAdd")
    @Operation(summary = "批量新增退供应商")
        @RepeatSubmit
    public RestResult<String> batchAdd(@RequestBody @Valid List<DispatchReturnSupplierPostVo> batchList) {

        //1、信息转换处理entityList2ViewDtoList
        List<DispatchReturnSupplierAddDto> batchAddList = DispatchReturnSupplierMapper.INSTANCE.postListVo2DtoList(batchList);

        //2、查询处理
        Boolean addFlag = service.batchAddList(batchAddList);

        return addFlag ? RestResult.success("退供成功") : RestResult.fail("退供失败");
    }
}
