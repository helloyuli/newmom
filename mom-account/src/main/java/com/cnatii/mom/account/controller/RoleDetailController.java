package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.RoleDetailBiz;
import com.cnatii.mom.account.entity.RoleDetail;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.RoleDetailMapper;
import com.cnatii.mom.account.mapper.RoleMapper;
import com.cnatii.mom.account.service.RoleDetailService;
import com.cnatii.mom.account.vo.input.RoleDetailDeleteVo;
import com.cnatii.mom.account.vo.input.RoleDetailPostVo;
import com.cnatii.mom.account.vo.input.RoleDetailPutVo;
import com.cnatii.mom.account.vo.output.RoleDetailGetVo;
import com.cnatii.mom.account.vo.output.RoleGetVo;
import com.cnatii.mom.account.vo.query.RoleDetailQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountRoleDetailAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleDetailModifyDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailDeleteDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleDetailViewDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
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
 * 角色权限明细表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/roleDetail")
@Tag(name = "角色权限明细表")
public class RoleDetailController {

    @Resource
    private RoleDetailBiz biz;

    @Resource
    private RoleDetailService service;


    /**
     * 生成角色权限明细表
     *
     * @param postAccountRoleDetailVo 生成角色权限明细表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增角色权限明细表")
    public RestResult<String> add(@RequestBody @Valid RoleDetailPostVo postAccountRoleDetailVo) {
        // 1、新增处理
        AccountRoleDetailAddDto addDto = RoleDetailMapper.INSTANCE.postVo2Dto(postAccountRoleDetailVo);
        service.create(addDto);
        return RestResult.success("新增成功");
    }

    /**
     * 删除角色权限明细表
     *
     * @param requestVo 请求vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除角色权限明细表")
    public RestResult<String> delete(@RequestBody @Valid RoleDetailDeleteVo requestVo) {
        RoleDetailDeleteDto roleDetailDeleteDto = RoleDetailMapper.INSTANCE.deleteVo2Dto(requestVo);
        service.delete(roleDetailDeleteDto);
        return RestResult.success("删除成功");
    }

    /**
     * 通过角色id查询权限选择明细
     *
     * @param queryVo 查询对象
     * @return 角色权限明细表信息
     */
    @PostMapping("/queryByRoleId")
    @Operation(summary = "根据角色权限明细表ID查询角色权限明细表详情")
    public RestResult<RoleGetVo> queryByRoleId(@RequestBody RoleDetailQueryVo queryVo) {
        log.info("AccountRoleDetailController#queryByRoleId,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));

        AccountRoleDetailQueryDto queryDto = RoleDetailMapper.INSTANCE.queryVo2Dto(queryVo);

        AccountRoleViewDto accountRoleViewDto = service.queryByRoleId(queryDto);

        return RestResult.success(RoleMapper.INSTANCE.viewDto2Vo(accountRoleViewDto));
    }

}
