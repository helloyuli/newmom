package com.cnatii.mom.system.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.system.dto.add.SystemAppAuthorizeAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppAuthorizeModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppAuthorizeQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppAuthorizeViewDto;
import com.cnatii.mom.system.biz.AppAuthorizeBiz;
import com.cnatii.mom.system.entity.AppAuthorize;
import com.cnatii.mom.system.mapper.AppAuthorizeMapper;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.service.AppAuthorizeService;
import com.cnatii.mom.system.vo.input.AppAuthorizePostVo;
import com.cnatii.mom.system.vo.input.AppAuthorizePutStatusVo;
import com.cnatii.mom.system.vo.input.AppAuthorizePutVo;
import com.cnatii.mom.system.vo.output.AppAuthorizeGetVo;
import com.cnatii.mom.system.vo.query.AppAuthorizeQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * <p>
 * 应用授权 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/app-authorize")
@RequiredArgsConstructor
@Tag(name = "应用授权")
public class AppAuthorizeController {
    private final AppAuthorizeBiz biz;
    private final AppAuthorizeService service;

    /**
     * 生成应用授权
     *
     * @param postAppAuthorizeVo 生成应用授权vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增应用授权")
    public RestResult<String> add(@RequestBody @Valid AppAuthorizePostVo postAppAuthorizeVo) {
        log.info("AppAuthorizeController#add,请求参数信息为postAppAuthorizeVo:{}", JsonUtils.toJsonString(postAppAuthorizeVo));
        // 1、新增处理
        SystemAppAuthorizeAddDto addDto = AppAuthorizeMapper.INSTANCE.postVo2Dto(postAppAuthorizeVo);

        // 2.保存数据信息
        Boolean addFlg = service.add(addDto);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新应用授权
     *
     * @param putAppAuthorizeVo 更新应用授权vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新应用授权")
    public RestResult<String> update(@RequestBody @Valid AppAuthorizePutVo putAppAuthorizeVo) {
        log.info("AppAuthorizeController#update,请求参数信息为putAppAuthorizeVo:{}", JsonUtils.toJsonString(putAppAuthorizeVo));
        // 1.更新处理
        SystemAppAuthorizeModifyDto modifyDto = AppAuthorizeMapper.INSTANCE.putVo2Dto(putAppAuthorizeVo);

        // 2.更新数据信息
        Boolean updateFlg = service.update(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除应用授权
     *
     * @param id 应用授权Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除应用授权")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("AppAuthorizeController#delete,请求参数信息为id:{}", id);
        Boolean deleteFlg = biz.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询应用授权列表
     *
     * @param queryAppAuthorizeVo 查询应用授权vo
     * @return 应用授权列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询应用授权列表")
    public RestResult<List<AppAuthorizeGetVo>> queryPage(@RequestBody @Valid AppAuthorizeQueryVo queryAppAuthorizeVo) {
        log.info("AppAuthorizeController#queryPage,请求参数信息为queryAppAuthorizeVo:{}", JsonUtils.toJsonString(queryAppAuthorizeVo));

        // 1、信息转换处理
        SystemAppAuthorizeQueryDto queryAppAuthorizeDto = AppAuthorizeMapper.INSTANCE.queryVo2Dto(queryAppAuthorizeVo);

        // 2、查询处理
        PageInfo<SystemAppAuthorizeViewDto> pageInfo = service.queryAppAuthorizePage(queryAppAuthorizeDto);
        List<AppAuthorizeGetVo> getVoList = new ArrayList<>();
        if (pageInfo == null) {
            return RestResult.success(getVoList, PageMapper.INSTANCE.mapping(pageInfo));
        }
        // 3、返回查询结果
        getVoList = AppAuthorizeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        return RestResult.success(getVoList, PageMapper.INSTANCE.mapping(pageInfo));
    }


    /**
     * 查询应用授权列表（不分页）
     *
     * @param queryAppAuthorizeVo 查询应用授权vo
     * @return 应用授权列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询应用授权列表")
    public RestResult<List<AppAuthorizeGetVo>> queryList(@RequestBody @Valid AppAuthorizeQueryVo queryAppAuthorizeVo) {
        log.info("AppAuthorizeController#queryList,请求参数信息为queryAppAuthorizeVo:{}", JsonUtils.toJsonString(queryAppAuthorizeVo));

        // 1、信息转换处理
        SystemAppAuthorizeQueryDto queryAppAuthorizeDto = AppAuthorizeMapper.INSTANCE.queryVo2Dto(queryAppAuthorizeVo);

        // 2、校验租户

        // 3、查询处理
        List<AppAuthorize> viewDtoList = biz.queryList(queryAppAuthorizeDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<AppAuthorizeGetVo> getVoList = AppAuthorizeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询应用授权详情
     *
     * @param id 应用授权ID
     * @return 应用授权信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据应用授权ID查询应用授权详情")
    public RestResult<AppAuthorizeGetVo> queryById(@PathVariable String id) {
        log.info("AppAuthorizeController#queryById,请求参数信息为id:{}", id);

        // 1、查询处理
        SystemAppAuthorizeViewDto viewAppAuthorizeDto = service.queryById(id);
        if (viewAppAuthorizeDto == null) {
            return RestResult.success(null);
        }

        AppAuthorizeGetVo getAppAuthorizeVo = AppAuthorizeMapper.INSTANCE.viewDto2Vo(viewAppAuthorizeDto);
        // 2、返回查询数据
        return RestResult.success(getAppAuthorizeVo);
    }

    /**
     * 根据应用授权ID更新应用授权状态
     *
     * @param putStatusVo 应用授权状态VO
     * @return 应用授权信息
     */
    @PutMapping("/updateStatus")
    @Operation(summary = "根据应用授权ID更新应用授权状态")
    public RestResult<String> updateStatus(@RequestBody @Valid AppAuthorizePutStatusVo putStatusVo) {
        log.info("AppAuthorizeController#updateStatus,请求参数信息为putStatusVo:{}", JsonUtils.toJsonString(putStatusVo));
        Boolean updateFlg = service.updateStatus(putStatusVo);
        return updateFlg ? RestResult.success("变更成功") : RestResult.success("变更异常");
    }
}
