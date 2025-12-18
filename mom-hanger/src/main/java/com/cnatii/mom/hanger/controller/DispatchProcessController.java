package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.hanger.mapper.DispatchProcessMapper;
import com.cnatii.mom.hanger.service.DispatchProcessService;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPutVo;
import com.cnatii.mom.hanger.vo.query.DispatchProcessQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 派工工序表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dispatch-process")
@Tag(name = "派工工序表")
public class DispatchProcessController {

    @Resource
    private DispatchProcessService service;


    /**
     * 更新派工工序表
     *
     * @param putDispatchProcessVo 更新派工工序表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新派工工序表")
    public RestResult<String> update(@RequestBody @Valid DispatchProcessPutVo putDispatchProcessVo) {
        // 1、更新处理
        DispatchProcessModifyDto modifyDto = DispatchProcessMapper.INSTANCE.putVo2Dto(putDispatchProcessVo);
        service.update(modifyDto);
        return RestResult.success("更新成功");
    }

    /**
     * 批量更新工序记录
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchUpdate")
    @Operation(summary = "批量更新工序")
    public RestResult<String> batchUpdate(@RequestBody @Valid DispatchProcessPostVo postVo){
        DispatchProcessAddDto addDto = DispatchProcessMapper.INSTANCE.postVo2Dto(postVo);
        service.batchUpdate(addDto);
        return RestResult.success("更新成功");
    }



    /**
     * 导出Excel
     *
     * @param response               响应
     * @param queryDispatchProcessVo 查询调度过程vo
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出表格")
    public void exportExcel(@RequestBody @Valid DispatchProcessQueryVo queryDispatchProcessVo,HttpServletResponse response) {
        DispatchProcessQueryDto queryDto = DispatchProcessMapper.INSTANCE.queryVo2Dto(queryDispatchProcessVo);
        service.exportExcel(response, queryDto);
    }

}
