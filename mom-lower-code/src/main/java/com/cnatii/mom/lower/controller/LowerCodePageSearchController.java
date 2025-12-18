package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageSearchAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageSearchModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageSearchQueryDto;
import com.cnatii.mom.lower.biz.LowerCodePageSearchBiz;
import com.cnatii.mom.lower.mapper.LowerCodePageSearchMapper;
import com.cnatii.mom.lower.vo.input.LowerCodePageSearchPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageSearchPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageSearchGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageSearchQueryVo;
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
 * 页面选项表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-page-search")
@Tag(name = "页面选项表")
public class LowerCodePageSearchController {

    private final LowerCodePageSearchBiz service;

    @Autowired(required = false)
    public LowerCodePageSearchController(LowerCodePageSearchBiz service) {
        this.service = service;
    }


    /**
     * 生成页面选项表
     *
     * @param postLowerCodePageSearchVo 生成页面选项表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增页面选项表")
    public RestResult<String> add(@RequestBody @Valid LowerCodePageSearchPostVo postLowerCodePageSearchVo) {
        log.info("LowerCodePageSearchController#add,请求参数信息为postLowerCodePageSearchVo:{}", JsonUtils.toJsonString(postLowerCodePageSearchVo));

        // 1、新增处理
        LowerCodePageSearchAddDto addDto = LowerCodePageSearchMapper.INSTANCE.postVo2Dto(postLowerCodePageSearchVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageSearchController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新页面选项表
     *
     * @param putLowerCodePageSearchVo 更新页面选项表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新页面选项表")
    public RestResult<String> update(@RequestBody @Valid LowerCodePageSearchPutVo putLowerCodePageSearchVo) {
        log.info("LowerCodePageSearchController#update,请求参数信息为putLowerCodePageSearchVo:{}", JsonUtils.toJsonString(putLowerCodePageSearchVo));

        // 1、更新处理
        LowerCodePageSearchModifyDto modifyDto = LowerCodePageSearchMapper.INSTANCE.putVo2Dto(putLowerCodePageSearchVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodePageSearchController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除页面选项表
     *
     * @param id 页面选项表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除页面选项表")
    public RestResult<String> delete(@PathVariable Long id) {
        log.info("LowerCodePageSearchController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageSearchController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询页面选项表列表
     *
     * @param queryLowerCodePageSearchVo 查询页面选项表vo
     * @return 页面选项表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询页面选项表列表")
    public RestResult<List<LowerCodePageSearchGetVo>> queryPage(@RequestBody @Valid LowerCodePageSearchQueryVo queryLowerCodePageSearchVo) {
        log.info("LowerCodePageSearchController#queryPage,请求参数信息为queryLowerCodePageSearchVo:{}", JsonUtils.toJsonString(queryLowerCodePageSearchVo));

        //1、信息转换处理
        LowerCodePageSearchQueryDto queryLowerCodePageSearchDto = LowerCodePageSearchMapper.INSTANCE.queryVo2Dto(queryLowerCodePageSearchVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageSearchDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        PageInfo<LowerCodePageSearchViewDto> pageInfo = service.queryPage(queryLowerCodePageSearchDto);
//
//        List<LowerCodePageSearchGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = LowerCodePageSearchMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
        return null;
    }


    /**
     * 查询页面选项表列表（不分页）
     *
     * @param queryLowerCodePageSearchVo 查询页面选项表vo
     * @return 页面选项表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询页面选项表列表")
    public RestResult<List<LowerCodePageSearchGetVo>> queryList(@RequestBody @Valid LowerCodePageSearchQueryVo queryLowerCodePageSearchVo) {
        log.info("LowerCodePageSearchController#queryList,请求参数信息为queryLowerCodePageSearchVo:{}", JsonUtils.toJsonString(queryLowerCodePageSearchVo));

        //1、信息转换处理
        LowerCodePageSearchQueryDto queryLowerCodePageSearchDto = LowerCodePageSearchMapper.INSTANCE.queryVo2Dto(queryLowerCodePageSearchVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageSearchDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        List<LowerCodePageSearchViewDto> viewDtoList = service.queryList(queryLowerCodePageSearchDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<LowerCodePageSearchGetVo> getVoList = LowerCodePageSearchMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
//        return RestResult.success(getVoList);
        return null;
    }


    /**
     * 查询页面选项表详情
     *
     * @param id 页面选项表ID
     * @return 页面选项表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据页面选项表ID查询页面选项表详情")
    public RestResult<LowerCodePageSearchGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodePageSearchController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
//        LowerCodePageSearchViewDto viewLowerCodePageSearchDto = service.queryById(id);
//        if (viewLowerCodePageSearchDto == null) {
//            return RestResult.success(null);
//        }
//
//        LowerCodePageSearchGetVo getLowerCodePageSearchVo = LowerCodePageSearchMapper.INSTANCE.viewDto2Vo(viewLowerCodePageSearchDto);
//        return RestResult.success(getLowerCodePageSearchVo);
        return null;
    }

}
