package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.InstructSettingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingOrderViewDto;
import com.cnatii.mom.product.biz.InstructSettingOrderBiz;
import com.cnatii.mom.product.entity.InstructSettingOrder;
import com.cnatii.mom.product.mapper.InstructSettingOrderMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.vo.input.InstructSettingOrderPostVo;
import com.cnatii.mom.product.vo.input.InstructSettingOrderPutVo;
import com.cnatii.mom.product.vo.output.InstructSettingOrderGetVo;
import com.cnatii.mom.product.vo.query.InstructSettingOrderQueryVo;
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
 * 工作指令单裁款式国家订单 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-setting-order")
@Tag(name = "工作指令单裁款式国家订单")
public class InstructSettingOrderController {

    private final InstructSettingOrderBiz biz;

    @Autowired(required = false)
    public InstructSettingOrderController(InstructSettingOrderBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成工作指令单裁款式国家订单
     *
     * @param postInstructSettingOrderVo 生成工作指令单裁款式国家订单vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工作指令单裁款式国家订单")
    public RestResult<String> add(@RequestBody @Valid InstructSettingOrderPostVo postInstructSettingOrderVo) {
        log.info("InstructSettingOrderController#add,请求参数信息为postInstructSettingOrderVo:{}", JsonUtils.toJsonString(postInstructSettingOrderVo));

        // 1、新增处理
        InstructSettingOrderAddDto addDto = InstructSettingOrderMapper.INSTANCE.postVo2Dto(postInstructSettingOrderVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 查询工作指令单裁款式国家订单列表（不分页）
     *
     * @param queryInstructSettingOrderVo 查询工作指令单裁款式国家订单vo
     * @return 工作指令单裁款式国家订单列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工作指令单裁款式国家订单列表")
    public RestResult<List<InstructSettingOrderGetVo>> queryList(@RequestBody @Valid InstructSettingOrderQueryVo queryInstructSettingOrderVo) {
        log.info("InstructSettingOrderController#queryList,请求参数信息为queryInstructSettingOrderVo:{}", JsonUtils.toJsonString(queryInstructSettingOrderVo));

        //1、信息转换处理
        InstructSettingOrderQueryDto queryInstructSettingOrderDto = InstructSettingOrderMapper.INSTANCE.queryVo2Dto(queryInstructSettingOrderVo);

        //2、校验租户

        //3、查询处理
        List<InstructSettingOrder> viewDtoList = biz.queryList(queryInstructSettingOrderDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructSettingOrderGetVo> getVoList = InstructSettingOrderMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询工作指令单裁款式国家订单详情
     *
     * @param id 工作指令单裁款式国家订单ID
     * @return 工作指令单裁款式国家订单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工作指令单裁款式国家订单ID查询工作指令单裁款式国家订单详情")
    public RestResult<InstructSettingOrderGetVo> queryById(@PathVariable String id) {
        log.info("InstructSettingOrderController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        InstructSettingOrder viewInstructSettingOrderDto = biz.queryById(id);
        if (viewInstructSettingOrderDto == null) {
            return RestResult.success(null);
        }

        InstructSettingOrderGetVo getInstructSettingOrderVo = InstructSettingOrderMapper.INSTANCE.entity2Vo(viewInstructSettingOrderDto);
        return RestResult.success(getInstructSettingOrderVo);
    }

}
