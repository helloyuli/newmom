package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.RoleDetailButtonBiz;
import com.cnatii.mom.account.entity.RoleDetailButton;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.RoleDetailButtonMapper;
import com.cnatii.mom.account.service.RoleDetailButtonService;
import com.cnatii.mom.account.vo.input.RoleDetailButtonPostVo;
import com.cnatii.mom.account.vo.input.RoleDetailButtonPutVo;
import com.cnatii.mom.account.vo.output.RoleDetailButtonGetVo;
import com.cnatii.mom.account.vo.query.RoleDetailButtonQueryVo;
import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailButtonViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 权限详情按钮表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/role-detail-button")
@Tag(name = "权限详情按钮表")
public class RoleDetailButtonController {

    @Resource
    private RoleDetailButtonBiz biz;

    @Resource
    private RoleDetailButtonService service;

    /**
     * 生成权限详情按钮表
     *
     * @param postRoleDetailButtonVo 生成权限详情按钮表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增权限详情按钮表")
    public RestResult<String> add(@RequestBody @Valid RoleDetailButtonPostVo postRoleDetailButtonVo) {
        // 1、新增处理
        RoleDetailButtonAddDto addDto = RoleDetailButtonMapper.INSTANCE.postVo2Dto(postRoleDetailButtonVo);
        service.create(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 更新权限详情按钮表
     *
     * @param putRoleDetailButtonVo 更新权限详情按钮表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新权限详情按钮表")
    public RestResult<String> update(@RequestBody @Valid RoleDetailButtonPutVo putRoleDetailButtonVo) {

        // 1、更新处理
        RoleDetailButtonModifyDto modifyDto = RoleDetailButtonMapper.INSTANCE.putVo2Dto(putRoleDetailButtonVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除权限详情按钮表
     *
     * @param postRoleDetailButtonVo 发布角色详细信息按钮vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除权限详情按钮表")
    public RestResult<String> delete(@RequestBody @Valid RoleDetailButtonPostVo postRoleDetailButtonVo) {
        RoleDetailButtonAddDto deleteVo = RoleDetailButtonMapper.INSTANCE.postVo2Dto(postRoleDetailButtonVo);
        service.delete(deleteVo);
        return RestResult.success("删除成功");
    }


    /**
     * 分页查询权限详情按钮表列表
     *
     * @param queryRoleDetailButtonVo 查询权限详情按钮表vo
     * @return 权限详情按钮表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询权限详情按钮表列表")
    public RestResult<List<RoleDetailButtonGetVo>> queryPage(@RequestBody @Valid RoleDetailButtonQueryVo queryRoleDetailButtonVo) {

        //1、信息转换处理
        RoleDetailButtonQueryDto queryRoleDetailButtonDto = RoleDetailButtonMapper.INSTANCE.queryVo2Dto(queryRoleDetailButtonVo);

        //2、查询处理
        PageInfo<RoleDetailButtonViewDto> pageInfo = biz.queryRoleDetailButtonPage(queryRoleDetailButtonDto);

        List<RoleDetailButtonGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RoleDetailButtonMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询权限详情按钮表列表（不分页）
     *
     * @param queryRoleDetailButtonVo 查询权限详情按钮表vo
     * @return 权限详情按钮表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询权限详情按钮表列表")
    public RestResult<List<RoleDetailButtonGetVo>> queryList(@RequestBody @Valid RoleDetailButtonQueryVo queryRoleDetailButtonVo) {

        //1、信息转换处理
        RoleDetailButtonQueryDto queryRoleDetailButtonDto = RoleDetailButtonMapper.INSTANCE.queryVo2Dto(queryRoleDetailButtonVo);

        //2、查询处理
        List<RoleDetailButton> viewDtoList = biz.queryList(queryRoleDetailButtonDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RoleDetailButtonGetVo> getVoList = RoleDetailButtonMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询权限详情按钮表详情
     *
     * @param id 权限详情按钮表ID
     * @return 权限详情按钮表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据权限详情按钮表ID查询权限详情按钮表详情")
    public RestResult<RoleDetailButtonGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        RoleDetailButton viewRoleDetailButtonDto = biz.queryById(id);
        if (viewRoleDetailButtonDto == null) {
            return RestResult.success(null);
        }

        RoleDetailButtonGetVo getRoleDetailButtonVo = RoleDetailButtonMapper.INSTANCE.entity2Vo(viewRoleDetailButtonDto);
        return RestResult.success(getRoleDetailButtonVo);
    }

}
