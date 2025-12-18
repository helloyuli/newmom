package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.dto.view.LineUsageProcessItemListViewDto;
import com.cnatii.mom.product.mapper.LineUsageProcessItemMapper;
import com.cnatii.mom.product.service.LineUsageProcessItemService;
import com.cnatii.mom.product.vo.input.LineUsageProcessItemListPostVo;
import com.cnatii.mom.product.vo.output.LineUsageProcessItemListGetVo;
import com.cnatii.mom.product.vo.query.LineUsageProcessItemListQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 线用量工序明细 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/line-usage-process-item")
@Tag(name = "线用量工序明细")
public class LineUsageProcessItemController {

    @Resource
    private LineUsageProcessItemService service;

    /**
     * 查询线用量工序明细列表（不分页）
     *
     * @param queryLineUsageProcessItemVo 查询线用量工序明细vo
     * @return 线用量工序明细列表
     */
    @PostMapping("/queryItemList")
    @Operation(summary = "根据条件查询线用量工序明细列表")
    public RestResult<List<LineUsageProcessItemListGetVo>> queryItemList(@RequestBody @Valid LineUsageProcessItemListQueryVo queryLineUsageProcessItemVo) {

        //2、查询处理
        List<LineUsageProcessItemListViewDto> viewDtoList = service.queryItemList(queryLineUsageProcessItemVo);

        List<LineUsageProcessItemListGetVo> getVoList = LineUsageProcessItemMapper.INSTANCE.viewListDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping("/verifyAndConvert")
    @Operation(summary = "校验&转化线用量工序明细")
    public RestResult<List<LineUsageProcessItemListGetVo>> verifyAndConvert(@RequestBody @Valid List<LineUsageProcessItemListPostVo> convertPostVo) {

        List<LineUsageProcessItemListViewDto> viewDtoList = service.verifyAndConvert(convertPostVo);

        List<LineUsageProcessItemListGetVo> getVoList = LineUsageProcessItemMapper.INSTANCE.viewListDtoList2Vo(viewDtoList);

        return RestResult.success(getVoList);
    }

    @PostMapping("/saveItemList")
    @Operation(summary = "保存线用量工序明细")
    public RestResult<String> saveItemList(@RequestBody @Valid List<LineUsageProcessItemListPostVo> saveVoList) {

        Boolean flag = service.saveItemList(saveVoList);

        return RestResult.success(Boolean.TRUE.equals(flag) ? "保存成功" : "保存失败");
    }
}
