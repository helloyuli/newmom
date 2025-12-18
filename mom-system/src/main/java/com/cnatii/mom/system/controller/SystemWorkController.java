package com.cnatii.mom.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.system.dto.query.SystemWorkQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemWorkViewDto;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.service.SystemWorkService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 系统运行报表 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/systemWork")
@Tag(name = "系统运行报表")
public class SystemWorkController {
    @Resource
    private SystemWorkService systemWorkService;
    /**
     * 修改系统运行报表
     *
     * @param dto 修改数据
     * @return 列表
     */
    @PutMapping("/modify")
    @Operation(summary = "修改系统运行报表")
    public RestResult<String> modify(@RequestBody @Valid SystemWorkViewDto dto) {
        systemWorkService.modify(dto);
        return RestResult.success("修改成功");
    }
    /**
     * 分页查询产数据列表
     *
     * @param queryDto 查询数据vo
     * @return 数据列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询数据列表")
    public RestResult<List<SystemWorkViewDto>> queryPage(@RequestBody @Valid SystemWorkQueryDto queryDto) {
        PageInfo<SystemWorkViewDto> pageInfo = systemWorkService.queryPage(queryDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            throw new CheckedException("该查询条件查找不到数据");
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    /**
     * 删除
     *
     * @param id Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = systemWorkService.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }
}
