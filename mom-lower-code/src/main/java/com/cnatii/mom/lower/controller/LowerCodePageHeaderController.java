package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageHeaderAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageHeaderModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageHeaderQueryDto;
import com.cnatii.mom.lower.biz.LowerCodePageHeaderBiz;
import com.cnatii.mom.lower.mapper.LowerCodePageHeaderMapper;
import com.cnatii.mom.lower.vo.input.LowerCodePageHeaderPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageHeaderPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageHeaderGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageHeaderQueryVo;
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
 * 页面列表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-page-header")
@Tag(name = "页面列表")
public class LowerCodePageHeaderController {

    private final LowerCodePageHeaderBiz service;

    @Autowired(required = false)
    public LowerCodePageHeaderController(LowerCodePageHeaderBiz service) {
        this.service = service;
    }


    /**
     * 生成页面列表
     *
     * @param postLowerCodePageHeaderVo 生成页面列表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增页面列表")
    public RestResult<String> add(@RequestBody @Valid LowerCodePageHeaderPostVo postLowerCodePageHeaderVo) {
        log.info("LowerCodePageHeaderController#add,请求参数信息为postLowerCodePageHeaderVo:{}", JsonUtils.toJsonString(postLowerCodePageHeaderVo));

        // 1、新增处理
        LowerCodePageHeaderAddDto addDto = LowerCodePageHeaderMapper.INSTANCE.postVo2Dto(postLowerCodePageHeaderVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageHeaderController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新页面列表
     *
     * @param putLowerCodePageHeaderVo 更新页面列表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新页面列表")
    public RestResult<String> update(@RequestBody @Valid LowerCodePageHeaderPutVo putLowerCodePageHeaderVo) {
        log.info("LowerCodePageHeaderController#update,请求参数信息为putLowerCodePageHeaderVo:{}", JsonUtils.toJsonString(putLowerCodePageHeaderVo));

        // 1、更新处理
        LowerCodePageHeaderModifyDto modifyDto = LowerCodePageHeaderMapper.INSTANCE.putVo2Dto(putLowerCodePageHeaderVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodePageHeaderController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除页面列表
     *
     * @param id 页面列表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除页面列表")
    public RestResult<String> delete(@PathVariable Long id) {
        log.info("LowerCodePageHeaderController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageHeaderController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询页面列表列表
     *
     * @param queryLowerCodePageHeaderVo 查询页面列表vo
     * @return 页面列表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询页面列表列表")
    public RestResult<List<LowerCodePageHeaderGetVo>> queryPage(@RequestBody @Valid LowerCodePageHeaderQueryVo queryLowerCodePageHeaderVo) {
        log.info("LowerCodePageHeaderController#queryPage,请求参数信息为queryLowerCodePageHeaderVo:{}", JsonUtils.toJsonString(queryLowerCodePageHeaderVo));

        //1、信息转换处理
        LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto = LowerCodePageHeaderMapper.INSTANCE.queryVo2Dto(queryLowerCodePageHeaderVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageHeaderDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        PageInfo<LowerCodePageHeaderViewDto> pageInfo = service.queryPage(queryLowerCodePageHeaderDto);
//
//        List<LowerCodePageHeaderGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = LowerCodePageHeaderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
        return null;
    }


    /**
     * 查询页面列表列表（不分页）
     *
     * @param queryLowerCodePageHeaderVo 查询页面列表vo
     * @return 页面列表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询页面列表列表")
    public RestResult<List<LowerCodePageHeaderGetVo>> queryList(@RequestBody @Valid LowerCodePageHeaderQueryVo queryLowerCodePageHeaderVo) {
        log.info("LowerCodePageHeaderController#queryList,请求参数信息为queryLowerCodePageHeaderVo:{}", JsonUtils.toJsonString(queryLowerCodePageHeaderVo));

        //1、信息转换处理
        LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto = LowerCodePageHeaderMapper.INSTANCE.queryVo2Dto(queryLowerCodePageHeaderVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageHeaderDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        List<LowerCodePageHeaderViewDto> viewDtoList = service.queryList(queryLowerCodePageHeaderDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<LowerCodePageHeaderGetVo> getVoList = LowerCodePageHeaderMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
//        return RestResult.success(getVoList);
        return null;
    }


    /**
     * 查询页面列表详情
     *
     * @param id 页面列表ID
     * @return 页面列表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据页面列表ID查询页面列表详情")
    public RestResult<LowerCodePageHeaderGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodePageHeaderController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
//        LowerCodePageHeaderViewDto viewLowerCodePageHeaderDto = service.queryById(id);
//        if (viewLowerCodePageHeaderDto == null) {
//            return RestResult.success(null);
//        }
//
//        LowerCodePageHeaderGetVo getLowerCodePageHeaderVo = LowerCodePageHeaderMapper.INSTANCE.viewDto2Vo(viewLowerCodePageHeaderDto);
//        return RestResult.success(getLowerCodePageHeaderVo);
        return null;
    }

}
