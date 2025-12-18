package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageButtonAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageButtonModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
import com.cnatii.mom.lower.biz.LowerCodePageButtonBiz;
import com.cnatii.mom.lower.entity.CodePageButton;
import com.cnatii.mom.lower.mapper.LowerCodePageButtonMapper;
import com.cnatii.mom.lower.mapper.PageMapper;
import com.cnatii.mom.lower.vo.input.LowerCodePageButtonPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageButtonPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageButtonGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageButtonQueryVo;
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
 * 页面按钮表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-page-button")
@Tag(name = "页面按钮表")
public class LowerCodePageButtonController {

    private final LowerCodePageButtonBiz service;

    @Autowired(required = false)
    public LowerCodePageButtonController(LowerCodePageButtonBiz service) {
        this.service = service;
    }


    /**
     * 生成页面按钮表
     *
     * @param postLowerCodePageButtonVo 生成页面按钮表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增页面按钮表")
    public RestResult<String> add(@RequestBody @Valid LowerCodePageButtonPostVo postLowerCodePageButtonVo) {
        log.info("LowerCodePageButtonController#add,请求参数信息为postLowerCodePageButtonVo:{}", JsonUtils.toJsonString(postLowerCodePageButtonVo));

        // 1、新增处理
        LowerCodePageButtonAddDto addDto = LowerCodePageButtonMapper.INSTANCE.postVo2Dto(postLowerCodePageButtonVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageButtonController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新页面按钮表
     *
     * @param putLowerCodePageButtonVo 更新页面按钮表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新页面按钮表")
    public RestResult<String> update(@RequestBody @Valid LowerCodePageButtonPutVo putLowerCodePageButtonVo) {
        log.info("LowerCodePageButtonController#update,请求参数信息为putLowerCodePageButtonVo:{}", JsonUtils.toJsonString(putLowerCodePageButtonVo));

        // 1、更新处理
        LowerCodePageButtonModifyDto modifyDto = LowerCodePageButtonMapper.INSTANCE.putVo2Dto(putLowerCodePageButtonVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodePageButtonController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除页面按钮表
     *
     * @param id 页面按钮表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除页面按钮表")
    public RestResult<String> delete(@PathVariable Long id) {
        log.info("LowerCodePageButtonController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodePageButtonController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询页面按钮表列表
     *
     * @param queryLowerCodePageButtonVo 查询页面按钮表vo
     * @return 页面按钮表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询页面按钮表列表")
    public RestResult<List<LowerCodePageButtonGetVo>> queryPage(@RequestBody @Valid LowerCodePageButtonQueryVo queryLowerCodePageButtonVo) {
        log.info("LowerCodePageButtonController#queryPage,请求参数信息为queryLowerCodePageButtonVo:{}", JsonUtils.toJsonString(queryLowerCodePageButtonVo));

        //1、信息转换处理
        LowerCodePageButtonQueryDto queryLowerCodePageButtonDto = LowerCodePageButtonMapper.INSTANCE.queryVo2Dto(queryLowerCodePageButtonVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageButtonDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<LowerCodePageButtonViewDto> pageInfo = service.queryLowerCodePageButtonPage(queryLowerCodePageButtonDto);

        List<LowerCodePageButtonGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = LowerCodePageButtonMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
//        return null;
    }


    /**
     * 查询页面按钮表列表（不分页）
     *
     * @param queryLowerCodePageButtonVo 查询页面按钮表vo
     * @return 页面按钮表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询页面按钮表列表")
    public RestResult<List<LowerCodePageButtonGetVo>> queryList(@RequestBody @Valid LowerCodePageButtonQueryVo queryLowerCodePageButtonVo) {
        log.info("LowerCodePageButtonController#queryList,请求参数信息为queryLowerCodePageButtonVo:{}", JsonUtils.toJsonString(queryLowerCodePageButtonVo));

        //1、信息转换处理
        LowerCodePageButtonQueryDto queryLowerCodePageButtonDto = LowerCodePageButtonMapper.INSTANCE.queryVo2Dto(queryLowerCodePageButtonVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodePageButtonDto.setTenantId(user.getTenantId());
//        }

//        3、查询处理
        List<CodePageButton> codePageButtons = service.queryList(queryLowerCodePageButtonDto);

        if (CollUtil.isEmpty(codePageButtons)) {
            return RestResult.success(null);
        }
        List<LowerCodePageButtonGetVo> getVoList = LowerCodePageButtonMapper.INSTANCE.entityList2VoList(codePageButtons);
        return RestResult.success(getVoList);
//        return null;
    }


    /**
     * 查询页面按钮表详情
     *
     * @param id 页面按钮表ID
     * @return 页面按钮表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据页面按钮表ID查询页面按钮表详情")
    public RestResult<LowerCodePageButtonGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodePageButtonController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        CodePageButton codePageButton = service.queryById(id);
        if (codePageButton == null) {
            return RestResult.success(null);
        }

        LowerCodePageButtonGetVo getLowerCodePageButtonVo = LowerCodePageButtonMapper.INSTANCE.entity2Vo(codePageButton);
        return RestResult.success(getLowerCodePageButtonVo);
//        return null;
    }

}
