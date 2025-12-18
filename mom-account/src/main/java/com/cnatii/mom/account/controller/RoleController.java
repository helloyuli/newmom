package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.RoleBiz;
import com.cnatii.mom.account.entity.Role;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.RoleMapper;
import com.cnatii.mom.account.service.RoleService;
import com.cnatii.mom.account.vo.input.RolePostVo;
import com.cnatii.mom.account.vo.input.RolePutVo;
import com.cnatii.mom.account.vo.output.RoleGetVo;
import com.cnatii.mom.account.vo.query.RoleQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 角色权限表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/role")
@Tag(name = "角色权限表")
public class RoleController {

    private final RoleBiz biz;

    private final RoleService roleService;

    @Autowired(required = false)
    public RoleController(RoleBiz biz, RoleService roleService) {
        this.biz = biz;
        this.roleService = roleService;
    }


    /**
     * 生成角色权限表
     *
     * @param postAccountRoleVo 生成角色权限表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增角色权限表")
    public RestResult<String> add(@RequestBody @Valid RolePostVo postAccountRoleVo) {
        log.info("AccountRoleController#add,请求参数信息为postAccountRoleVo:{}", JsonUtils.toJsonString(postAccountRoleVo));

        // 1、新增处理
        AccountRoleAddDto addDto = RoleMapper.INSTANCE.postVo2Dto(postAccountRoleVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新角色权限表
     *
     * @param putAccountRoleVo 更新角色权限表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新角色权限表")
    public RestResult<String> update(@RequestBody @Valid RolePutVo putAccountRoleVo) {
        log.info("AccountRoleController#update,请求参数信息为putAccountRoleVo:{}", JsonUtils.toJsonString(putAccountRoleVo));

        // 1、更新处理
        AccountRoleModifyDto modifyDto = RoleMapper.INSTANCE.putVo2Dto(putAccountRoleVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除角色权限表
     *
     * @param id 角色权限表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除角色权限表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("AccountRoleController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询角色权限表列表
     *
     * @param queryAccountRoleVo 查询角色权限表vo
     * @return 角色权限表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询角色权限表列表")
    public RestResult<List<RoleGetVo>> queryPage(@RequestBody @Valid RoleQueryVo queryAccountRoleVo) {
        log.info("AccountRoleController#queryPage,请求参数信息为queryAccountRoleVo:{}", JsonUtils.toJsonString(queryAccountRoleVo));

        //1、信息转换处理
        AccountRoleQueryDto queryAccountRoleDto = RoleMapper.INSTANCE.queryVo2Dto(queryAccountRoleVo);

        //3、查询处理
        PageInfo<AccountRoleViewDto> pageInfo = roleService.queryPage(queryAccountRoleDto);

        List<RoleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RoleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询角色权限表列表（不分页）
     *
     * @param queryAccountRoleVo 查询角色权限表vo
     * @return 角色权限表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询角色权限表列表")
    public RestResult<List<RoleGetVo>> queryList(@RequestBody @Valid RoleQueryVo queryAccountRoleVo) {
        log.info("AccountRoleController#queryList,请求参数信息为queryAccountRoleVo:{}", JsonUtils.toJsonString(queryAccountRoleVo));

        //1、信息转换处理
        AccountRoleQueryDto queryAccountRoleDto = RoleMapper.INSTANCE.queryVo2Dto(queryAccountRoleVo);

        //3、查询处理
        List<AccountRoleViewDto> viewDtoList = roleService.queryList(queryAccountRoleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RoleGetVo> getVoList = RoleMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询角色权限表详情
     *
     * @param id 角色权限表ID
     * @return 角色权限表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据角色权限表ID查询角色权限表详情")
    public RestResult<RoleGetVo> queryById(@PathVariable String id) {
        log.info("AccountRoleController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Role viewRoleDto = biz.queryById(id);
        if (viewRoleDto == null) {
            return RestResult.success(null);
        }

        RoleGetVo getAccountRoleVo = RoleMapper.INSTANCE.entity2Vo(viewRoleDto);
        return RestResult.success(getAccountRoleVo);
    }

}
