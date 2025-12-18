package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.OperationRecordsBiz;
import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.modify.OperationRecordsModifyDto;
import com.cnatii.mom.common.product.dto.query.OperationRecordsQueryDto;
import com.cnatii.mom.common.product.dto.view.OperationRecordsViewDto;
import com.cnatii.mom.product.entity.OperationRecords;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.OperationRecordsMapper;
import com.cnatii.mom.product.service.OperationRecordsService;
import com.cnatii.mom.product.vo.input.OperationRecordsPostVo;
import com.cnatii.mom.product.vo.input.OperationRecordsPutVo;
import com.cnatii.mom.product.vo.output.OperationRecordsGetVo;
import com.cnatii.mom.product.vo.query.OperationRecordsQueryVo;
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
 * 待待采购订单操作记录 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/operationRecords")
@Tag(name = "待待采购订单操作记录")
public class OperationRecordsController {

    private final OperationRecordsBiz biz;

    private final OperationRecordsService service;

    @Autowired(required = false)
    public OperationRecordsController(OperationRecordsBiz biz, OperationRecordsService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 分页查询待采购订单操作记录列表
     *
     * @param queryOperationRecordsVo 查询待采购订单操作记录vo
     * @return 待采购订单操作记录列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询待采购订单操作记录列表")
    public RestResult<List<OperationRecordsGetVo>> queryPage(@RequestBody @Valid OperationRecordsQueryVo queryOperationRecordsVo) {

        //1、信息转换处理
        OperationRecordsQueryDto queryOperationRecordsDto = OperationRecordsMapper.INSTANCE.queryVo2Dto(queryOperationRecordsVo);

        //2、查询处理
        PageInfo<OperationRecordsViewDto> pageInfo = service.queryOperationRecordsPage(queryOperationRecordsDto);

        List<OperationRecordsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OperationRecordsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询待采购订单操作记录列表（不分页）
     *
     * @param queryOperationRecordsVo 查询待采购订单操作记录vo
     * @return 待采购订单操作记录列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询待采购订单操作记录列表")
    public RestResult<List<OperationRecordsGetVo>> queryList(@RequestBody @Valid OperationRecordsQueryVo queryOperationRecordsVo) {

        //1、信息转换处理
        OperationRecordsQueryDto queryOperationRecordsDto = OperationRecordsMapper.INSTANCE.queryVo2Dto(queryOperationRecordsVo);

        //2、查询处理
        List<OperationRecords> viewDtoList = biz.queryList(queryOperationRecordsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OperationRecordsGetVo> getVoList = OperationRecordsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


}
