package com.cnatii.mom.account.controller;

import com.cnatii.mom.account.service.TenantAuthorizeService;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.account.biz.TenantAuthorizeBiz;
import com.cnatii.mom.common.account.dto.add.TenantAuthorizeAddDto;
import com.cnatii.mom.common.account.dto.query.TenantAuthorizeQueryDto;
import com.cnatii.mom.common.account.dto.view.TenantAuthorizeViewDto;
import com.cnatii.mom.account.entity.TenantAuthorize;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.TenantAuthorizeMapper;
import com.cnatii.mom.account.vo.input.TenantAuthorizePostVo;
import com.cnatii.mom.account.vo.input.TenantAuthorizePutVo;
import com.cnatii.mom.account.vo.output.TenantAuthorizeGetVo;
import com.cnatii.mom.account.vo.query.TenantAuthorizeQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/tenantAuthorize")
@Tag(name = "租户授权表")
public class TenantAuthorizeController {
    @Resource
    private TenantAuthorizeBiz biz;
    @Resource
    private TenantAuthorizeService service;


    /**
     * 生成
     *
     * @param postTenantAuthorizeVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid TenantAuthorizePostVo postTenantAuthorizeVo) {

        // 1、新增处理
        TenantAuthorizeAddDto addDto = TenantAuthorizeMapper.INSTANCE.postVo2Dto(postTenantAuthorizeVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新默认租户
     *
     * @param vo 更新vo
     * @return 更新结果
     */
    @PostMapping("/updateDefaultTenant")
    @Operation(summary = "更新")
    public RestResult<String> updateDefaultTenant(@RequestBody @Valid TenantAuthorizePutVo vo) {
        service.updateDefaultTenant(vo);
        return RestResult.success("更新成功");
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

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询列表
     *
     * @param queryTenantAuthorizeVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<TenantAuthorizeGetVo>> queryPage(@RequestBody @Valid TenantAuthorizeQueryVo queryTenantAuthorizeVo) {

        //1、信息转换处理
        TenantAuthorizeQueryDto queryTenantAuthorizeDto = TenantAuthorizeMapper.INSTANCE.queryVo2Dto(queryTenantAuthorizeVo);

        //2、查询处理
        PageInfo<TenantAuthorizeViewDto> pageInfo = biz.queryTenantAuthorizePage(queryTenantAuthorizeDto);

        List<TenantAuthorizeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TenantAuthorizeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }
}
