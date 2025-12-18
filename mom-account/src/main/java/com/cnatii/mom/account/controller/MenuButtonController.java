package com.cnatii.mom.account.controller;

import com.cnatii.mom.account.entity.MenuButton;
import com.cnatii.mom.account.service.MenuButtonService;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.account.biz.MenuButtonBiz;
import com.cnatii.mom.common.account.dto.add.MenuButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.MenuButtonMapper;
import com.cnatii.mom.account.vo.input.MenuButtonPostVo;
import com.cnatii.mom.account.vo.input.MenuButtonPutVo;
import com.cnatii.mom.account.vo.output.MenuButtonGetVo;
import com.cnatii.mom.account.vo.query.MenuButtonQueryVo;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 菜单按钮表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/menuButton")
@Tag(name = "菜单按钮表")
public class MenuButtonController {

    private final MenuButtonBiz biz;

    private final MenuButtonService menuButtonService;

    @Autowired(required = false)
    public MenuButtonController(MenuButtonBiz biz, MenuButtonService menuButtonService) {
        this.biz = biz;
        this.menuButtonService = menuButtonService;
    }


    /**
     * 生成菜单按钮表
     *
     * @param postMenuButtonVo 生成菜单按钮表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增菜单按钮表")
    public RestResult<String> add(@RequestBody @Valid MenuButtonPostVo postMenuButtonVo) {

        // 1、新增处理
        MenuButtonAddDto addDto = MenuButtonMapper.INSTANCE.postVo2Dto(postMenuButtonVo);

        Boolean addFlg = menuButtonService.create(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新菜单按钮表
     *
     * @param putMenuButtonVo 更新菜单按钮表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新菜单按钮表")
    public RestResult<String> update(@RequestBody @Valid MenuButtonPutVo putMenuButtonVo) {
        // 1、更新处理
        MenuButtonModifyDto modifyDto = MenuButtonMapper.INSTANCE.putVo2Dto(putMenuButtonVo);

        Boolean updateFlg = menuButtonService.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除菜单按钮表
     *
     * @param requestVo 请求vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除菜单按钮表")
    public RestResult<String> delete(@RequestBody @Valid MenuButtonPutVo requestVo) {

        Boolean deleteFlg = menuButtonService.delete(requestVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询菜单按钮表列表
     *
     * @param queryMenuButtonVo 查询菜单按钮表vo
     * @return 菜单按钮表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询菜单按钮表列表")
    public RestResult<List<MenuButtonGetVo>> queryPage(@RequestBody @Valid MenuButtonQueryVo queryMenuButtonVo) {

        //1、信息转换处理
        MenuButtonQueryDto queryMenuButtonDto = MenuButtonMapper.INSTANCE.queryVo2Dto(queryMenuButtonVo);

        //2、查询处理
        PageInfo<MenuButtonViewDto> pageInfo = menuButtonService.queryPage(queryMenuButtonDto);

        List<MenuButtonGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MenuButtonMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询菜单按钮表列表（不分页）
     *
     * @param queryMenuButtonVo 查询菜单按钮表vo
     * @return 菜单按钮表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询菜单按钮表列表")
    public RestResult<List<MenuButtonGetVo>> queryList(@RequestBody @Valid MenuButtonQueryVo queryMenuButtonVo) {

        //1、信息转换处理
        MenuButtonQueryDto queryMenuButtonDto = MenuButtonMapper.INSTANCE.queryVo2Dto(queryMenuButtonVo);

        //2、查询处理
        List<MenuButton> viewDtoList = biz.queryList(queryMenuButtonDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MenuButtonGetVo> getVoList = MenuButtonMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "批量导入菜单按钮")
    @RepeatSubmit
    public RestResult<String> importExcel(@RequestParam(name = "file") MultipartFile file) {
        Integer successCount = menuButtonService.importExcel(file);
        return RestResult.success("导入成功条数：" + successCount);
    }

}
