package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageComponentAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageComponentModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageComponentQueryDto;
import com.cnatii.mom.lower.biz.LowerCodePageComponentBiz;
import com.cnatii.mom.lower.mapper.LowerCodePageComponentMapper;
import com.cnatii.mom.lower.vo.input.LowerCodePageComponentPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageComponentPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageComponentGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageComponentQueryVo;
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
 * 页面组件表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-page-component")
@Tag(name = "页面组件表")
public class LowerCodePageComponentController {

    private final LowerCodePageComponentBiz service;

    @Autowired(required = false)
    public LowerCodePageComponentController(LowerCodePageComponentBiz service) {
        this.service = service;
    }


    /**
     * 生成页面组件表
     *
     * @param postLowerCodePageComponentVo 生成页面组件表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增页面组件表")
    public RestResult<String> add(@RequestBody @Valid LowerCodePageComponentPostVo postLowerCodePageComponentVo) {
        log.info("LowerCodePageComponentController#add,请求参数信息为postLowerCodePageComponentVo:{}", JsonUtils.toJsonString(postLowerCodePageComponentVo));

        // 1、新增处理
        LowerCodePageComponentAddDto addDto = LowerCodePageComponentMapper.INSTANCE.postVo2Dto(postLowerCodePageComponentVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageComponentController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新页面组件表
     *
     * @param putLowerCodePageComponentVo 更新页面组件表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新页面组件表")
    public RestResult<String> update(@RequestBody @Valid LowerCodePageComponentPutVo putLowerCodePageComponentVo) {
        log.info("LowerCodePageComponentController#update,请求参数信息为putLowerCodePageComponentVo:{}", JsonUtils.toJsonString(putLowerCodePageComponentVo));

        // 1、更新处理
        LowerCodePageComponentModifyDto modifyDto = LowerCodePageComponentMapper.INSTANCE.putVo2Dto(putLowerCodePageComponentVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodePageComponentController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除页面组件表
     *
     * @param id 页面组件表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除页面组件表")
    public RestResult<String> delete(@PathVariable Long id) {
        log.info("LowerCodePageComponentController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageComponentController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询页面组件表列表
     *
     * @param queryLowerCodePageComponentVo 查询页面组件表vo
     * @return 页面组件表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询页面组件表列表")
    public RestResult<List<LowerCodePageComponentGetVo>> queryPage(@RequestBody @Valid LowerCodePageComponentQueryVo queryLowerCodePageComponentVo) {
        log.info("LowerCodePageComponentController#queryPage,请求参数信息为queryLowerCodePageComponentVo:{}", JsonUtils.toJsonString(queryLowerCodePageComponentVo));

        //1、信息转换处理
        LowerCodePageComponentQueryDto queryLowerCodePageComponentDto = LowerCodePageComponentMapper.INSTANCE.queryVo2Dto(queryLowerCodePageComponentVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageComponentDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        PageInfo<LowerCodePageComponentViewDto> pageInfo = service.queryPage(queryLowerCodePageComponentDto);
//
//        List<LowerCodePageComponentGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = LowerCodePageComponentMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
        return null;
    }


    /**
     * 查询页面组件表列表（不分页）
     *
     * @param queryLowerCodePageComponentVo 查询页面组件表vo
     * @return 页面组件表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询页面组件表列表")
    public RestResult<List<LowerCodePageComponentGetVo>> queryList(@RequestBody @Valid LowerCodePageComponentQueryVo queryLowerCodePageComponentVo) {
        log.info("LowerCodePageComponentController#queryList,请求参数信息为queryLowerCodePageComponentVo:{}", JsonUtils.toJsonString(queryLowerCodePageComponentVo));

        //1、信息转换处理
        LowerCodePageComponentQueryDto queryLowerCodePageComponentDto = LowerCodePageComponentMapper.INSTANCE.queryVo2Dto(queryLowerCodePageComponentVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageComponentDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        List<LowerCodePageComponentViewDto> viewDtoList = service.queryList(queryLowerCodePageComponentDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<LowerCodePageComponentGetVo> getVoList = LowerCodePageComponentMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
//        return RestResult.success(getVoList);
        return null;
    }


    /**
     * 查询页面组件表详情
     *
     * @param id 页面组件表ID
     * @return 页面组件表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据页面组件表ID查询页面组件表详情")
    public RestResult<LowerCodePageComponentGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodePageComponentController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
//        LowerCodePageComponentViewDto viewLowerCodePageComponentDto = service.queryById(id);
//        if (viewLowerCodePageComponentDto == null) {
//            return RestResult.success(null);
//        }
//
//        LowerCodePageComponentGetVo getLowerCodePageComponentVo = LowerCodePageComponentMapper.INSTANCE.viewDto2Vo(viewLowerCodePageComponentDto);
//        return RestResult.success(getLowerCodePageComponentVo);
        return null;
    }

}
