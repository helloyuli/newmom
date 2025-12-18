package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.RoleDetailColumnBiz;
import com.cnatii.mom.account.entity.RoleDetailColumn;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.RoleDetailColumnMapper;
import com.cnatii.mom.account.service.RoleDetailColumnService;
import com.cnatii.mom.account.vo.input.RoleDetailColumnPostVo;
import com.cnatii.mom.account.vo.input.RoleDetailColumnPutVo;
import com.cnatii.mom.account.vo.output.RoleDetailColumnGetVo;
import com.cnatii.mom.account.vo.query.RoleDetailColumnQueryVo;
import com.cnatii.mom.common.account.dto.add.RoleDetailColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailColumnViewDto;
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
 * 权限详情显示列表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/roleDetailColumn")
@Tag(name = "权限详情显示列表")
public class RoleDetailColumnController {

    @Resource
    private RoleDetailColumnBiz biz;

    @Resource
    private RoleDetailColumnService service;

    /**
     * 生成权限详情显示列表
     *
     * @param postRoleDetailColumnVo 生成权限详情显示列表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增权限详情显示列表")
    public RestResult<String> add(@RequestBody @Valid RoleDetailColumnPostVo postRoleDetailColumnVo) {
        // 1、新增处理
        RoleDetailColumnAddDto addDto = RoleDetailColumnMapper.INSTANCE.postVo2Dto(postRoleDetailColumnVo);
        service.create(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 更新权限详情显示列表
     *
     * @param putRoleDetailColumnVo 更新权限详情显示列表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新权限详情显示列表")
    public RestResult<String> update(@RequestBody @Valid RoleDetailColumnPutVo putRoleDetailColumnVo) {

        // 1、更新处理
        RoleDetailColumnModifyDto modifyDto = RoleDetailColumnMapper.INSTANCE.putVo2Dto(putRoleDetailColumnVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除权限详情显示列表
     *
     * @param postRoleDetailColumnVo 职位详细信息栏vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除权限详情显示列表")
    public RestResult<String> delete(@RequestBody @Valid RoleDetailColumnPostVo postRoleDetailColumnVo) {
        RoleDetailColumnAddDto deleteVo = RoleDetailColumnMapper.INSTANCE.postVo2Dto(postRoleDetailColumnVo);
        service.delete(deleteVo);
        return RestResult.success("删除成功");
    }


    /**
     * 分页查询权限详情显示列表列表
     *
     * @param queryRoleDetailColumnVo 查询权限详情显示列表vo
     * @return 权限详情显示列表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询权限详情显示列表列表")
    public RestResult<List<RoleDetailColumnGetVo>> queryPage(@RequestBody @Valid RoleDetailColumnQueryVo queryRoleDetailColumnVo) {

        //1、信息转换处理
        RoleDetailColumnQueryDto queryRoleDetailColumnDto = RoleDetailColumnMapper.INSTANCE.queryVo2Dto(queryRoleDetailColumnVo);

        //2、查询处理
        PageInfo<RoleDetailColumnViewDto> pageInfo = biz.queryRoleDetailColumnPage(queryRoleDetailColumnDto);

        List<RoleDetailColumnGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RoleDetailColumnMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询权限详情显示列表列表（不分页）
     *
     * @param queryRoleDetailColumnVo 查询权限详情显示列表vo
     * @return 权限详情显示列表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询权限详情显示列表列表")
    public RestResult<List<RoleDetailColumnGetVo>> queryList(@RequestBody @Valid RoleDetailColumnQueryVo queryRoleDetailColumnVo) {

        //1、信息转换处理
        RoleDetailColumnQueryDto queryRoleDetailColumnDto = RoleDetailColumnMapper.INSTANCE.queryVo2Dto(queryRoleDetailColumnVo);

        //2、查询处理
        List<RoleDetailColumn> viewDtoList = biz.queryList(queryRoleDetailColumnDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RoleDetailColumnGetVo> getVoList = RoleDetailColumnMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询权限详情显示列表详情
     *
     * @param id 权限详情显示列表ID
     * @return 权限详情显示列表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据权限详情显示列表ID查询权限详情显示列表详情")
    public RestResult<RoleDetailColumnGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        RoleDetailColumn viewRoleDetailColumnDto = biz.queryById(id);
        if (viewRoleDetailColumnDto == null) {
            return RestResult.success(null);
        }

        RoleDetailColumnGetVo getRoleDetailColumnVo = RoleDetailColumnMapper.INSTANCE.entity2Vo(viewRoleDetailColumnDto);
        return RestResult.success(getRoleDetailColumnVo);
    }

}
