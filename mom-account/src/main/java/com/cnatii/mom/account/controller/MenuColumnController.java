package com.cnatii.mom.account.controller;

import com.cnatii.mom.account.entity.MenuColumn;
import com.cnatii.mom.account.service.MenuColumnService;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.account.biz.MenuColumnBiz;
import com.cnatii.mom.common.account.dto.add.MenuColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuColumnViewDto;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.MenuColumnMapper;
import com.cnatii.mom.account.vo.input.MenuColumnPostVo;
import com.cnatii.mom.account.vo.input.MenuColumnPutVo;
import com.cnatii.mom.account.vo.output.MenuColumnGetVo;
import com.cnatii.mom.account.vo.query.MenuColumnQueryVo;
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
 * 菜单显示列表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/menuColumn")
@Tag(name = "菜单显示列表")
public class MenuColumnController {

    private final MenuColumnBiz biz;

    private final MenuColumnService menuColumnService;

    @Autowired(required = false)
    public MenuColumnController(MenuColumnBiz biz, MenuColumnService menuColumnService) {
        this.biz = biz;
        this.menuColumnService = menuColumnService;
    }


    /**
     * 生成菜单显示列表
     *
     * @param postMenuColumnVo 生成菜单显示列表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增菜单显示列表")
    public RestResult<String> add(@RequestBody @Valid MenuColumnPostVo postMenuColumnVo) {

        // 1、新增处理
        MenuColumnAddDto addDto = MenuColumnMapper.INSTANCE.postVo2Dto(postMenuColumnVo);

        Boolean addFlg = menuColumnService.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新菜单显示列表
     *
     * @param putMenuColumnVo 更新菜单显示列表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新菜单显示列表")
    public RestResult<String> update(@RequestBody @Valid MenuColumnPutVo putMenuColumnVo) {

        // 1、更新处理
        MenuColumnModifyDto modifyDto = MenuColumnMapper.INSTANCE.putVo2Dto(putMenuColumnVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除菜单显示列表
     *
     * @param requestVo 请求vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除菜单显示列表")
    public RestResult<String> delete(@RequestBody @Valid MenuColumnPutVo requestVo) {

        Boolean deleteFlg = menuColumnService.delete(requestVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询菜单显示列表列表
     *
     * @param queryMenuColumnVo 查询菜单显示列表vo
     * @return 菜单显示列表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询菜单显示列表列表")
    public RestResult<List<MenuColumnGetVo>> queryPage(@RequestBody @Valid MenuColumnQueryVo queryMenuColumnVo) {

        //1、信息转换处理
        MenuColumnQueryDto queryMenuColumnDto = MenuColumnMapper.INSTANCE.queryVo2Dto(queryMenuColumnVo);

        //2、查询处理
        PageInfo<MenuColumnViewDto> pageInfo = biz.queryMenuColumnPage(queryMenuColumnDto);

        List<MenuColumnGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MenuColumnMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询菜单显示列表列表（不分页）
     *
     * @param queryMenuColumnVo 查询菜单显示列表vo
     * @return 菜单显示列表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询菜单显示列表列表")
    public RestResult<List<MenuColumnGetVo>> queryList(@RequestBody @Valid MenuColumnQueryVo queryMenuColumnVo) {

        //1、信息转换处理
        MenuColumnQueryDto queryMenuColumnDto = MenuColumnMapper.INSTANCE.queryVo2Dto(queryMenuColumnVo);

        //2、查询处理
        List<MenuColumn> viewDtoList = biz.queryList(queryMenuColumnDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MenuColumnGetVo> getVoList = MenuColumnMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询菜单显示列表详情
     *
     * @param id 菜单显示列表ID
     * @return 菜单显示列表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据菜单显示列表ID查询菜单显示列表详情")
    public RestResult<MenuColumnGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        MenuColumn viewMenuColumnDto = biz.queryById(id);
        if (viewMenuColumnDto == null) {
            return RestResult.success(null);
        }

        MenuColumnGetVo getMenuColumnVo = MenuColumnMapper.INSTANCE.entity2Vo(viewMenuColumnDto);
        return RestResult.success(getMenuColumnVo);
    }

}
