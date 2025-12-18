package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.TenantBiz;
import com.cnatii.mom.account.entity.Tenant;
import com.cnatii.mom.account.mapper.TenantMapper;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.vo.input.TenantPutVo;
import com.cnatii.mom.account.vo.output.TenantGetVo;
import com.cnatii.mom.account.vo.query.TenantQueryVo;
import com.cnatii.mom.common.account.dto.modify.AccountTenantModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountTenantQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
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
 * 租户表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/tenant")
@Tag(name = "租户表")
public class TenantController {

    private final TenantBiz biz;

    @Autowired(required = false)
    public TenantController(TenantBiz biz) {
        this.biz = biz;
    }


    /**
     * 更新租户表
     *
     * @param putAccountTenantVo 更新租户表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新租户表")
    public RestResult<String> update(@RequestBody @Valid TenantPutVo putAccountTenantVo) {
        log.info("AccountTenantController#update,请求参数信息为putAccountTenantVo:{}", JsonUtils.toJsonString(putAccountTenantVo));

        // 1、更新处理
        AccountTenantModifyDto modifyDto = TenantMapper.INSTANCE.putVo2Dto(putAccountTenantVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    /**
     * 分页查询租户表列表
     *
     * @param queryAccountTenantVo 查询租户表vo
     * @return 租户表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询租户表列表")
    public RestResult<List<TenantGetVo>> queryPage(@RequestBody @Valid TenantQueryVo queryAccountTenantVo) {
        log.info("AccountTenantController#queryPage,请求参数信息为queryAccountTenantVo:{}", JsonUtils.toJsonString(queryAccountTenantVo));

        //1、信息转换处理
        AccountTenantQueryDto queryAccountTenantDto = TenantMapper.INSTANCE.queryVo2Dto(queryAccountTenantVo);

        //2、校验租户

        //3、查询处理
        PageInfo<AccountTenantViewDto> pageInfo = biz.queryAccountTenantPage(queryAccountTenantDto);

        List<TenantGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TenantMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询租户表列表（不分页）
     *
     * @param queryAccountTenantVo 查询租户表vo
     * @return 租户表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询租户表列表")
    public RestResult<List<TenantGetVo>> queryList(@RequestBody @Valid TenantQueryVo queryAccountTenantVo) {
        log.info("AccountTenantController#queryList,请求参数信息为queryAccountTenantVo:{}", JsonUtils.toJsonString(queryAccountTenantVo));

        //1、信息转换处理
        AccountTenantQueryDto queryAccountTenantDto = TenantMapper.INSTANCE.queryVo2Dto(queryAccountTenantVo);

        //2、校验租户

        //3、查询处理
        List<Tenant> viewDtoList = biz.queryList(queryAccountTenantDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<TenantGetVo> getVoList = TenantMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

}
