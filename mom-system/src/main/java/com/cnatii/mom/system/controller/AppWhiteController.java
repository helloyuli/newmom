package com.cnatii.mom.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.system.dto.add.SystemAppWhiteAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppWhiteModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppWhiteViewDto;
import com.cnatii.mom.system.biz.AppWhiteBiz;
import com.cnatii.mom.system.entity.AppWhite;
import com.cnatii.mom.system.mapper.AppWhiteMapper;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.service.AppWhiteService;
import com.cnatii.mom.system.vo.input.AppWhiteBatchPostVo;
import com.cnatii.mom.system.vo.input.AppWhitePostVo;
import com.cnatii.mom.system.vo.input.AppWhitePutVo;
import com.cnatii.mom.system.vo.output.AppWhiteGetVo;
import com.cnatii.mom.system.vo.query.AppWhiteQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 应用白名单 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/app-white")
@RequiredArgsConstructor
@Tag(name = "应用白名单")
public class AppWhiteController {

    private final AppWhiteBiz biz;
    private final AppWhiteService service;



    /**
     * 生成应用白名单
     *
     * @param postAppWhiteVo 生成应用白名单vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增应用白名单")
    public RestResult<String> add(@RequestBody @Valid AppWhitePostVo postAppWhiteVo) {
        log.info("AppWhiteController#add,请求参数信息为postAppWhiteVo:{}", JsonUtils.toJsonString(postAppWhiteVo));
        SystemAppWhiteAddDto addDto = AppWhiteMapper.INSTANCE.postVo2Dto(postAppWhiteVo);
        Boolean addFlg = biz.add(addDto);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 批量生成应用白名单
     *
     * @param appWhiteBatchPostVo 生成应用白名单vo
     * @return 新增结果
     */
    @PostMapping("/batchCreate")
    @Operation(summary = "批量新增应用白名单")
    public RestResult<String> batchAdd(@RequestBody @Valid AppWhiteBatchPostVo appWhiteBatchPostVo) {
        log.info("AppWhiteController#batchAdd,信息为postAppWhiteVos:{}", JsonUtils.toJsonString(appWhiteBatchPostVo));
//
//        // 重新组装授权应用ID
//        List<AppWhitePostVo> postAppWhiteVos = appWhiteBatchPostVo.getPostAppWhiteVos();
//        for (AppWhitePostVo appWhitePostVo:postAppWhiteVos){
//            appWhitePostVo.setAuthorizeId(appWhiteBatchPostVo.getAuthorizeId());
//        }
//
//        // 批量保存白名单
//        List<SystemAppWhiteAddDto> addDto = AppWhiteMapper.INSTANCE.postVo2DtoBatch(postAppWhiteVos);
        Boolean addFlg = service.batchAdd(appWhiteBatchPostVo);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新应用白名单
     *
     * @param putAppWhiteVo 更新应用白名单vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新应用白名单")
    public RestResult<String> update(@RequestBody @Valid AppWhitePutVo putAppWhiteVo) {
        log.info("AppWhiteController#update,请求参数信息为putAppWhiteVo:{}", JsonUtils.toJsonString(putAppWhiteVo));

        // 1、更新处理
        SystemAppWhiteModifyDto modifyDto = AppWhiteMapper.INSTANCE.putVo2Dto(putAppWhiteVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除应用白名单
     *
     * @param id 应用白名单Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除应用白名单")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("AppWhiteController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询应用白名单列表
     *
     * @param queryAppWhiteVo 查询应用白名单vo
     * @return 应用白名单列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询应用白名单列表")
    public RestResult<List<AppWhiteGetVo>> queryPage(@RequestBody @Valid AppWhiteQueryVo queryAppWhiteVo) {
        log.info("AppWhiteController#queryPage,请求参数信息为queryAppWhiteVo:{}", JsonUtils.toJsonString(queryAppWhiteVo));

        //1、信息转换处理
        SystemAppWhiteQueryDto queryAppWhiteDto = AppWhiteMapper.INSTANCE.queryVo2Dto(queryAppWhiteVo);

        //2、校验租户

        //3、查询处理
        PageInfo<SystemAppWhiteViewDto> pageInfo = biz.queryAppWhitePage(queryAppWhiteDto);

        List<AppWhiteGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AppWhiteMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询应用白名单列表（不分页）
     *
     * @param queryAppWhiteVo 查询应用白名单vo
     * @return 应用白名单列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询应用白名单列表")
    public RestResult<List<AppWhiteGetVo>> queryList(@RequestBody @Valid AppWhiteQueryVo queryAppWhiteVo) {
        log.info("AppWhiteController#queryList,请求参数信息为queryAppWhiteVo:{}", JsonUtils.toJsonString(queryAppWhiteVo));

        //1、信息转换处理
        SystemAppWhiteQueryDto queryAppWhiteDto = AppWhiteMapper.INSTANCE.queryVo2Dto(queryAppWhiteVo);

        //2、校验租户

        //3、查询处理
        List<AppWhite> viewDtoList = biz.queryList(queryAppWhiteDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AppWhiteGetVo> getVoList = AppWhiteMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询应用白名单详情
     *
     * @param id 应用白名单ID
     * @return 应用白名单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据应用白名单ID查询应用白名单详情")
    public RestResult<AppWhiteGetVo> queryById(@PathVariable String id) {
        log.info("AppWhiteController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        AppWhite viewAppWhiteDto = biz.queryById(id);
        if (viewAppWhiteDto == null) {
            return RestResult.success(null);
        }

        AppWhiteGetVo getAppWhiteVo = AppWhiteMapper.INSTANCE.entity2Vo(viewAppWhiteDto);
        return RestResult.success(getAppWhiteVo);
    }

}
