package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.service.LineUsageProcessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * <p>
 * 线用量工序表 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/line-usage-process")
@Tag(name = "线用量工序表")
public class LineUsageProcessController {

    @Resource
    private LineUsageProcessService service;
    

    /**
     * 导入线用量工序数据
     *
     * @param file        导入文件
     * @param lineUsageId 线用量主表ID
     * @return 导入结果
     */
    @PostMapping("/import")
    @Operation(summary = "导入线用量工序数据")
    public RestResult<Map<String, Object>> importValue(@RequestParam("file") MultipartFile file,
                                                       @RequestParam("lineUsageId") String lineUsageId) {
        Map<String, Object> result = service.importValue(file, lineUsageId);
        return RestResult.success(result);
    }


    @DeleteMapping("/delete/{lineUsageProcessId}")
    @Operation(summary = "删除线用量工序数据, 入参：lineUsageProcessId")
    public RestResult<String> delete(@PathVariable String lineUsageProcessId) {

        Boolean deleteFlg = service.delete(lineUsageProcessId);

        return Boolean.TRUE.equals(deleteFlg) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }
}
