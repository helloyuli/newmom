package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.MenuButtonInterfaceBiz;
import com.cnatii.mom.account.entity.MenuButtonInterface;
import com.cnatii.mom.account.mapper.MenuButtonInterfaceMapper;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.service.MenuButtonInterfaceService;
import com.cnatii.mom.account.vo.input.MenuButtonInterfacePostVo;
import com.cnatii.mom.account.vo.input.MenuButtonInterfacePutVo;
import com.cnatii.mom.account.vo.output.MenuButtonInterfaceGetVo;
import com.cnatii.mom.account.vo.query.MenuButtonInterfaceQueryVo;
import com.cnatii.mom.common.account.dto.add.MenuButtonInterfaceAddDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonInterfaceQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 菜单按钮接口表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/menuButtonInterface")
@Tag(name = "菜单按钮接口表")
public class MenuButtonInterfaceController {

    private final MenuButtonInterfaceBiz biz;
    private final MenuButtonInterfaceService service;

    @Autowired(required = false)
    public MenuButtonInterfaceController(MenuButtonInterfaceBiz biz, MenuButtonInterfaceService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成菜单按钮接口表
     *
     * @param postMenuButtonInterfaceVo 生成菜单按钮接口表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增菜单按钮接口表")
    public RestResult<String> add(@RequestBody @Valid MenuButtonInterfacePostVo postMenuButtonInterfaceVo) {
        // 1、新增处理
        MenuButtonInterfaceAddDto addDto = MenuButtonInterfaceMapper.INSTANCE.postVo2Dto(postMenuButtonInterfaceVo);

        service.add(addDto);

        return RestResult.success("新增成功");
    }


    /**
     * 删除菜单按钮接口表
     *
     * @param requestVo 请求vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除菜单按钮接口表")
    public RestResult<String> delete(@RequestBody @Valid MenuButtonInterfacePutVo requestVo) {

        service.delete(requestVo.getId());

        return RestResult.success("删除成功");
    }


    /**
     * 分页查询菜单按钮接口表列表
     *
     * @param queryMenuButtonInterfaceVo 查询菜单按钮接口表vo
     * @return 菜单按钮接口表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询菜单按钮接口表列表")
    public RestResult<List<MenuButtonInterfaceGetVo>> queryPage(@RequestBody @Valid MenuButtonInterfaceQueryVo queryMenuButtonInterfaceVo) {

        //1、信息转换处理
        MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto = MenuButtonInterfaceMapper.INSTANCE.queryVo2Dto(queryMenuButtonInterfaceVo);

        //2、查询处理
        PageInfo<MenuButtonInterfaceViewDto> pageInfo = service.queryMenuButtonInterfacePage(queryMenuButtonInterfaceDto);

        List<MenuButtonInterfaceGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MenuButtonInterfaceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询菜单按钮接口表列表（不分页）
     *
     * @param queryMenuButtonInterfaceVo 查询菜单按钮接口表vo
     * @return 菜单按钮接口表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询菜单按钮接口表列表")
    public RestResult<List<MenuButtonInterfaceGetVo>> queryList(@RequestBody @Valid MenuButtonInterfaceQueryVo queryMenuButtonInterfaceVo) {

        //1、信息转换处理
        MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto = MenuButtonInterfaceMapper.INSTANCE.queryVo2Dto(queryMenuButtonInterfaceVo);

        //2、查询处理
        List<MenuButtonInterface> viewDtoList = biz.queryList(queryMenuButtonInterfaceDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MenuButtonInterfaceGetVo> getVoList = MenuButtonInterfaceMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询菜单按钮接口表详情
     *
     * @param id 菜单按钮接口表ID
     * @return 菜单按钮接口表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据菜单按钮接口表ID查询菜单按钮接口表详情")
    public RestResult<MenuButtonInterfaceGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        MenuButtonInterface viewMenuButtonInterfaceDto = biz.queryById(id);
        if (viewMenuButtonInterfaceDto == null) {
            return RestResult.success(null);
        }

        MenuButtonInterfaceGetVo getMenuButtonInterfaceVo = MenuButtonInterfaceMapper.INSTANCE.entity2Vo(viewMenuButtonInterfaceDto);
        return RestResult.success(getMenuButtonInterfaceVo);
    }


    /**
     * 导出菜单按钮接口表
     *
     * @param param 导出菜单按钮接口表参数
     */
    @PostMapping("/exportButtonInterface")
    @Operation(summary = "导出按钮接口")
    public void exportButtonInterface(@RequestBody String param, HttpServletResponse response) {
        service.exportButtonInterface(response);
    }

    /**
     * 导入菜单按钮接口表
     *
     * @param file 导入菜单按钮接口表文件
     */
    @PostMapping("/importButtonInterface")
    @Operation(summary = "导入按钮接口")
    public RestResult<String> importButtonInterfaceNew(@Valid MultipartFile file) {
        service.importButtonInterfaceNew(file);
        return RestResult.success("导入成功");
    }
}
