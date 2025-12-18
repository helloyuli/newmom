package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.system.dto.add.AppVersionReplaceAddDto;
import com.cnatii.mom.common.system.dto.query.AppVersionReplaceQueryDto;
import com.cnatii.mom.common.system.dto.view.AppVersionReplaceViewDto;
import com.cnatii.mom.system.biz.AppVersionReplaceBiz;
import com.cnatii.mom.system.mapper.AppVersionReplaceMapper;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.service.AppVersionReplaceService;
import com.cnatii.mom.system.vo.input.AppVersionReplacePostVo;
import com.cnatii.mom.system.vo.query.AppVersionReplaceQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;


/**
 * <p>
 * 应用版本更新表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/appVersionReplace")
@Tag(name = "应用版本更新表")
public class AppVersionReplaceController {

    @Resource
    private AppVersionReplaceBiz biz;
    @Resource
    private AppVersionReplaceService service;
    /**
     * 新增app版本信息
     *
     * @param postVo 客户端
     * @return 成功信息
     */
    @PostMapping("/add")
    @Operation(summary = "新增app版本信息")
    public RestResult<String> add(@RequestBody @Valid AppVersionReplacePostVo postVo) {
        //转换对象
        AppVersionReplaceAddDto addDto = AppVersionReplaceMapper.INSTANCE.postVo2Dto(postVo);
        //1、查询处理
        service.add(addDto);
        return RestResult.success("新增成功");
    }

    /**
     * 查询应用版本列表
     *
     * @param queryVo 客户端
     * @return 应用版本更新表信息
     */
    @PostMapping("/page")
    @Operation(summary = "查询应用版本列表")
    public RestResult<List<AppVersionReplaceViewDto>> page(@RequestBody AppVersionReplaceQueryVo queryVo) {
        //转换对象
        AppVersionReplaceQueryDto queryDto = AppVersionReplaceMapper.INSTANCE.queryVo2Dto(queryVo);
        //1、查询处理
        PageInfo<AppVersionReplaceViewDto> pageInfo = biz.queryAppVersionReplacePage(queryDto);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }
}
