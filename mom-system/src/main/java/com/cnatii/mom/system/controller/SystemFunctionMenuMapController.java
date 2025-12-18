package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapPostDto;
import com.cnatii.mom.system.biz.SystemFunctionMenuMapBiz;
import com.cnatii.mom.system.mapper.SystemFunctionMenuMapMapper;
import com.cnatii.mom.system.service.SystemFunctionMenuMapService;
import com.cnatii.mom.system.vo.input.SystemFunctionMenuMapPostVo;
import com.cnatii.mom.system.vo.output.SystemFunctionMenuMapGetVo;
import com.cnatii.mom.system.vo.query.SystemFunctionMenuMapQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 功能菜单映射 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/systemFunctionMenuMap")
@Tag(name = "功能菜单映射")
public class SystemFunctionMenuMapController {

    private final SystemFunctionMenuMapBiz biz;
    @Resource
    private SystemFunctionMenuMapService service;

    @Autowired(required = false)
    public SystemFunctionMenuMapController(SystemFunctionMenuMapBiz biz) {
        this.biz = biz;
    }

    /**
     * 新增功能菜单映射
     */
    @PostMapping("/add")
    @Operation(summary = "新增功能菜单映射")
    public RestResult<String> add(@RequestBody @Valid SystemFunctionMenuMapPostVo vo) {
        // 转换为 DTO
        SystemFunctionMenuMapPostDto dto = SystemFunctionMenuMapMapper.INSTANCE.postVo2Dto(vo);
        Boolean updateFlg = service.add(dto);

        return updateFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 删除功能菜单映射
     *
     * @param id 功能菜单映射Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除功能菜单映射")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 查询功能菜单映射列表（不分页）
     */
    @PostMapping("/queryListByMenuId")
    @Operation(summary = "根据条件查询功能菜单映射列表")
    public RestResult<List<SystemFunctionMenuMapGetVo>> queryListByMenuId(@RequestBody @Valid SystemFunctionMenuMapQueryVo vo) {
        return RestResult.success(service.queryListByMenuId(vo));
    }

    /**
     * excel导入功能菜单映射
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "excel导入功能菜单映射")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file) {
        service.importExcel(file);
        return RestResult.success("导入成功");
    }

}
