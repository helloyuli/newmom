package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.add.LowerCodeModelAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeModelModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeModelQueryDto;
import com.cnatii.mom.lower.biz.LowerCodeModelBiz;
import com.cnatii.mom.lower.mapper.LowerCodeModelMapper;
import com.cnatii.mom.lower.vo.input.LowerCodeModelPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodeModelPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodeModelGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodeModelQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 页面模块表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-model")
@Tag(name = "页面模块表")
public class LowerCodeModelController {

    private final LowerCodeModelBiz service;

    @Autowired(required = false)
    public LowerCodeModelController(LowerCodeModelBiz service) {
        this.service = service;
    }


    /**
     * 生成页面模块表
     *
     * @param postLowerCodeModelVo 生成页面模块表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增页面模块表")
    public RestResult<String> add(@RequestBody @Valid LowerCodeModelPostVo postLowerCodeModelVo) {
        log.info("LowerCodeModelController#add,请求参数信息为postLowerCodeModelVo:{}", JsonUtils.toJsonString(postLowerCodeModelVo));

        // 1、新增处理
        LowerCodeModelAddDto addDto = LowerCodeModelMapper.INSTANCE.postVo2Dto(postLowerCodeModelVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodeModelController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新页面模块表
     *
     * @param putLowerCodeModelVo 更新页面模块表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新页面模块表")
    public RestResult<String> update(@RequestBody @Valid LowerCodeModelPutVo putLowerCodeModelVo) {
        log.info("LowerCodeModelController#update,请求参数信息为putLowerCodeModelVo:{}", JsonUtils.toJsonString(putLowerCodeModelVo));

        // 1、更新处理
        LowerCodeModelModifyDto modifyDto = LowerCodeModelMapper.INSTANCE.putVo2Dto(putLowerCodeModelVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodeModelController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除页面模块表
     *
     * @param id 页面模块表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除页面模块表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("LowerCodeModelController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodeModelController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询页面模块表列表
     *
     * @param queryLowerCodeModelVo 查询页面模块表vo
     * @return 页面模块表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询页面模块表列表")
    public RestResult<List<LowerCodeModelGetVo>> queryPage(@RequestBody @Valid LowerCodeModelQueryVo queryLowerCodeModelVo) {
        log.info("LowerCodeModelController#queryPage,请求参数信息为queryLowerCodeModelVo:{}", JsonUtils.toJsonString(queryLowerCodeModelVo));

        //1、信息转换处理
        LowerCodeModelQueryDto queryLowerCodeModelDto = LowerCodeModelMapper.INSTANCE.queryVo2Dto(queryLowerCodeModelVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodeModelDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        PageInfo<LowerCodeModelViewDto> pageInfo = service.queryPage(queryLowerCodeModelDto);
//
//        List<LowerCodeModelGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = LowerCodeModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
        return null;
    }


    /**
     * 查询页面模块表列表（不分页）
     *
     * @param queryLowerCodeModelVo 查询页面模块表vo
     * @return 页面模块表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询页面模块表列表")
    public RestResult<List<LowerCodeModelGetVo>> queryList(@RequestBody @Valid LowerCodeModelQueryVo queryLowerCodeModelVo) {
        log.info("LowerCodeModelController#queryList,请求参数信息为queryLowerCodeModelVo:{}", JsonUtils.toJsonString(queryLowerCodeModelVo));

        //1、信息转换处理
        LowerCodeModelQueryDto queryLowerCodeModelDto = LowerCodeModelMapper.INSTANCE.queryVo2Dto(queryLowerCodeModelVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodeModelDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        List<LowerCodeModelViewDto> viewDtoList = service.queryList(queryLowerCodeModelDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<LowerCodeModelGetVo> getVoList = LowerCodeModelMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
//        return RestResult.success(getVoList);
        return null;
    }


    /**
     * 查询页面模块表详情
     *
     * @param id 页面模块表ID
     * @return 页面模块表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据页面模块表ID查询页面模块表详情")
    public RestResult<LowerCodeModelGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodeModelController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
//        LowerCodeModelViewDto viewLowerCodeModelDto = service.queryById(id);
//        if (viewLowerCodeModelDto == null) {
//            return RestResult.success(null);
//        }
//
//        LowerCodeModelGetVo getLowerCodeModelVo = LowerCodeModelMapper.INSTANCE.viewDto2Vo(viewLowerCodeModelDto);
//        return RestResult.success(getLowerCodeModelVo);
        return null;
    }

}
