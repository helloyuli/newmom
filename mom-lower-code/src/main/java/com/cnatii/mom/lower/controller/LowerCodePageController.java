package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.lower.biz.LowerCodePageBiz;
import com.cnatii.mom.lower.mapper.LowerCodePageMapper;
import com.cnatii.mom.lower.vo.input.LowerCodePagePostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePagePutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageQueryVo;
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
 * 页面表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-page")
@Tag(name = "页面表")
public class LowerCodePageController {

    private final LowerCodePageBiz service;

    @Autowired(required = false)
    public LowerCodePageController(LowerCodePageBiz service) {
        this.service = service;
    }


    /**
     * 生成页面表
     *
     * @param postLowerCodePageVo 生成页面表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增页面表")
    public RestResult<String> add(@RequestBody @Valid LowerCodePagePostVo postLowerCodePageVo) {
        log.info("LowerCodePageController#add,请求参数信息为postLowerCodePageVo:{}", JsonUtils.toJsonString(postLowerCodePageVo));

        // 1、新增处理
        LowerCodePageAddDto addDto = LowerCodePageMapper.INSTANCE.postVo2Dto(postLowerCodePageVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新页面表
     *
     * @param putLowerCodePageVo 更新页面表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新页面表")
    public RestResult<String> update(@RequestBody @Valid LowerCodePagePutVo putLowerCodePageVo) {
        log.info("LowerCodePageController#update,请求参数信息为putLowerCodePageVo:{}", JsonUtils.toJsonString(putLowerCodePageVo));

        // 1、更新处理
        LowerCodePageModifyDto modifyDto = LowerCodePageMapper.INSTANCE.putVo2Dto(putLowerCodePageVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodePageController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除页面表
     *
     * @param id 页面表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除页面表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("LowerCodePageController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询页面表列表
     *
     * @param queryLowerCodePageVo 查询页面表vo
     * @return 页面表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询页面表列表")
    public RestResult<List<LowerCodePageGetVo>> queryPage(@RequestBody @Valid LowerCodePageQueryVo queryLowerCodePageVo) {
        log.info("LowerCodePageController#queryPage,请求参数信息为queryLowerCodePageVo:{}", JsonUtils.toJsonString(queryLowerCodePageVo));

        //1、信息转换处理
        LowerCodePageQueryDto queryLowerCodePageDto = LowerCodePageMapper.INSTANCE.queryVo2Dto(queryLowerCodePageVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        PageInfo<LowerCodePageViewDto> pageInfo = service.queryPage(queryLowerCodePageDto);
//
//        List<LowerCodePageGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = LowerCodePageMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
        return null;
    }


    /**
     * 查询页面表列表（不分页）
     *
     * @param queryLowerCodePageVo 查询页面表vo
     * @return 页面表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询页面表列表")
    public RestResult<List<LowerCodePageGetVo>> queryList(@RequestBody @Valid LowerCodePageQueryVo queryLowerCodePageVo) {
        log.info("LowerCodePageController#queryList,请求参数信息为queryLowerCodePageVo:{}", JsonUtils.toJsonString(queryLowerCodePageVo));

        //1、信息转换处理
        LowerCodePageQueryDto queryLowerCodePageDto = LowerCodePageMapper.INSTANCE.queryVo2Dto(queryLowerCodePageVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        List<LowerCodePageViewDto> viewDtoList = service.queryList(queryLowerCodePageDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<LowerCodePageGetVo> getVoList = LowerCodePageMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
//        return RestResult.success(getVoList);
        return null;
    }


    /**
     * 查询页面表详情
     *
     * @param id 页面表ID
     * @return 页面表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据页面表ID查询页面表详情")
    public RestResult<LowerCodePageGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodePageController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
//        LowerCodePageViewDto viewLowerCodePageDto = service.queryById(id);
//        if (viewLowerCodePageDto == null) {
//            return RestResult.success(null);
//        }
//
//        LowerCodePageGetVo getLowerCodePageVo = LowerCodePageMapper.INSTANCE.viewDto2Vo(viewLowerCodePageDto);
//        return RestResult.success(getLowerCodePageVo);
        return null;
    }

}
