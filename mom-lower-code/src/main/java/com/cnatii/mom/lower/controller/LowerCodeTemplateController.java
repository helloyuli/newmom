package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.add.LowerCodeTemplateAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeTemplateModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeTemplateQueryDto;
import com.cnatii.mom.lower.biz.LowerCodeTemplateBiz;
import com.cnatii.mom.lower.mapper.LowerCodeTemplateMapper;
import com.cnatii.mom.lower.vo.input.LowerCodeTemplatePostVo;
import com.cnatii.mom.lower.vo.input.LowerCodeTemplatePutVo;
import com.cnatii.mom.lower.vo.output.LowerCodeTemplateGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodeTemplateQueryVo;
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
 * 导入模板表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-template")
@Tag(name = "导入模板表")
public class LowerCodeTemplateController {

    private final LowerCodeTemplateBiz templateBiz;

    @Autowired(required = false)
    public LowerCodeTemplateController(LowerCodeTemplateBiz templateBiz) {
        this.templateBiz = templateBiz;
    }


    /**
     * 生成导入模板表
     *
     * @param postLowerCodeTemplateVo 生成导入模板表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增导入模板表")
    public RestResult<String> add(@RequestBody @Valid LowerCodeTemplatePostVo postLowerCodeTemplateVo) {
        log.info("LowerCodeTemplateController#add,请求参数信息为postLowerCodeTemplateVo:{}", JsonUtils.toJsonString(postLowerCodeTemplateVo));

        // 1、新增处理
        LowerCodeTemplateAddDto addDto = LowerCodeTemplateMapper.INSTANCE.postVo2Dto(postLowerCodeTemplateVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodeTemplateController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = templateBiz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新导入模板表
     *
     * @param putLowerCodeTemplateVo 更新导入模板表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新导入模板表")
    public RestResult<String> update(@RequestBody @Valid LowerCodeTemplatePutVo putLowerCodeTemplateVo) {
        log.info("LowerCodeTemplateController#update,请求参数信息为putLowerCodeTemplateVo:{}", JsonUtils.toJsonString(putLowerCodeTemplateVo));

        // 1、更新处理
        LowerCodeTemplateModifyDto modifyDto = LowerCodeTemplateMapper.INSTANCE.putVo2Dto(putLowerCodeTemplateVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodeTemplateController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());

        Boolean updateFlg = templateBiz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除导入模板表
     *
     * @param id 导入模板表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除导入模板表")
    public RestResult<String> delete(@PathVariable Long id) {
        log.info("LowerCodeTemplateController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodeTemplateController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());

        Boolean deleteFlg = templateBiz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询导入模板表列表
     *
     * @param queryLowerCodeTemplateVo 查询导入模板表vo
     * @return 导入模板表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询导入模板表列表")
    public RestResult<List<LowerCodeTemplateGetVo>> queryPage(@RequestBody @Valid LowerCodeTemplateQueryVo queryLowerCodeTemplateVo) {
        log.info("LowerCodeTemplateController#queryPage,请求参数信息为queryLowerCodeTemplateVo:{}", JsonUtils.toJsonString(queryLowerCodeTemplateVo));

        //1、信息转换处理
        LowerCodeTemplateQueryDto queryLowerCodeTemplateDto = LowerCodeTemplateMapper.INSTANCE.queryVo2Dto(queryLowerCodeTemplateVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null) {
//            queryLowerCodeTemplateDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        PageInfo<LowerCodeTemplateViewDto> pageInfo = templateBiz.queryPage(queryLowerCodeTemplateDto);
//
//        List<LowerCodeTemplateGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = LowerCodeTemplateMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
        return null;
    }


    /**
     * 查询导入模板表列表（不分页）
     *
     * @param queryLowerCodeTemplateVo 查询导入模板表vo
     * @return 导入模板表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询导入模板表列表")
    public RestResult<List<LowerCodeTemplateGetVo>> queryList(@RequestBody @Valid LowerCodeTemplateQueryVo queryLowerCodeTemplateVo) {
        log.info("LowerCodeTemplateController#queryList,请求参数信息为queryLowerCodeTemplateVo:{}", JsonUtils.toJsonString(queryLowerCodeTemplateVo));

        //1、信息转换处理
        LowerCodeTemplateQueryDto queryLowerCodeTemplateDto = LowerCodeTemplateMapper.INSTANCE.queryVo2Dto(queryLowerCodeTemplateVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null) {
//            queryLowerCodeTemplateDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        List<LowerCodeTemplateViewDto> viewDtoList = service.queryList(queryLowerCodeTemplateDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<LowerCodeTemplateGetVo> getVoList = LowerCodeTemplateMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
//        return RestResult.success(getVoList);
        return null;
    }


    /**
     * 查询导入模板表详情
     *
     * @param id 导入模板表ID
     * @return 导入模板表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据导入模板表ID查询导入模板表详情")
    public RestResult<LowerCodeTemplateGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodeTemplateController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
//        LowerCodeTemplateViewDto viewLowerCodeTemplateDto = service.queryById(id);
//        if (viewLowerCodeTemplateDto == null) {
//            return RestResult.success(null);
//        }
//
//        LowerCodeTemplateGetVo getLowerCodeTemplateVo = LowerCodeTemplateMapper.INSTANCE.viewDto2Vo(viewLowerCodeTemplateDto);
//        return RestResult.success(getLowerCodeTemplateVo);
        return null;
    }

}
