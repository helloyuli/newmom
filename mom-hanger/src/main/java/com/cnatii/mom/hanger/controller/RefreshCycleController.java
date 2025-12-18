package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.RefreshCycleAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RefreshCycleModifyDto;
import com.cnatii.mom.hanger.biz.RefreshCycleBiz;
import com.cnatii.mom.hanger.mapper.RefreshCycleMapper;
import com.cnatii.mom.hanger.vo.input.RefreshCyclePostVo;
import com.cnatii.mom.hanger.vo.input.RefreshCyclePutVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 衣架周期检测表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/refresh-cycle")
@Tag(name = "衣架周期检测表")
public class RefreshCycleController {

    private final RefreshCycleBiz biz;

    @Autowired(required = false)
    public RefreshCycleController(RefreshCycleBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成衣架周期检测表
     *
     * @param postRefreshCycleVo 生成衣架周期检测表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增衣架周期检测表")
    public RestResult<String> add(@RequestBody @Valid RefreshCyclePostVo postRefreshCycleVo) {

        // 1、新增处理
        RefreshCycleAddDto addDto = RefreshCycleMapper.INSTANCE.postVo2Dto(postRefreshCycleVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新衣架周期检测表
     *
     * @param putRefreshCycleVo 更新衣架周期检测表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新衣架周期检测表")
    public RestResult<String> update(@RequestBody @Valid RefreshCyclePutVo putRefreshCycleVo) {

        // 1、更新处理
        RefreshCycleModifyDto modifyDto = RefreshCycleMapper.INSTANCE.putVo2Dto(putRefreshCycleVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }
}
