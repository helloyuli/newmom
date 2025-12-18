package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.lower.dto.add.LowerCodeInterfaceAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeInterfaceModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeInterfaceQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeInterfaceViewDto;
import com.cnatii.mom.lower.biz.LowerCodeInterfaceBiz;
import com.cnatii.mom.lower.mapper.LowerCodeInterfaceMapper;
import com.cnatii.mom.lower.mapper.PageMapper;
import com.cnatii.mom.lower.service.LowerCodeInterfaceService;
import com.cnatii.mom.lower.vo.input.LowerCodeInterfacePostVo;
import com.cnatii.mom.lower.vo.input.LowerCodeInterfacePutVo;
import com.cnatii.mom.lower.vo.output.LowerCodeInterfaceGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodeInterfaceQueryVo;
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
 * 页面接口表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/lower-code-interface")
@Tag(name = "页面接口表")
public class LowerCodeInterfaceController {

    private final LowerCodeInterfaceBiz interfaceBiz;

    private final LowerCodeInterfaceService interfaceService;

    @Autowired
    public LowerCodeInterfaceController(LowerCodeInterfaceBiz interfaceBiz, LowerCodeInterfaceService interfaceService) {
        this.interfaceBiz = interfaceBiz;
        this.interfaceService = interfaceService;
    }


    /**
     * 生成页面接口表
     *
     * @param postLowerCodeInterfaceVo 生成页面接口表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增页面接口表")
    public RestResult<String> add(@RequestBody @Valid LowerCodeInterfacePostVo postLowerCodeInterfaceVo) {
        log.info("LowerCodeInterfaceController#add,请求参数信息为postLowerCodeInterfaceVo:{}", JsonUtils.toJsonString(postLowerCodeInterfaceVo));

        // 1、新增处理
        LowerCodeInterfaceAddDto addDto = LowerCodeInterfaceMapper.INSTANCE.postVo2Dto(postLowerCodeInterfaceVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodeInterfaceController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = interfaceBiz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新页面接口表
     *
     * @param putLowerCodeInterfaceVo 更新页面接口表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新页面接口表")
    public RestResult<String> update(@RequestBody @Valid LowerCodeInterfacePutVo putLowerCodeInterfaceVo) {
        log.info("LowerCodeInterfaceController#update,请求参数信息为putLowerCodeInterfaceVo:{}", JsonUtils.toJsonString(putLowerCodeInterfaceVo));

        // 1、更新处理
        LowerCodeInterfaceModifyDto modifyDto = LowerCodeInterfaceMapper.INSTANCE.putVo2Dto(putLowerCodeInterfaceVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("LowerCodeInterfaceController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = interfaceBiz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除页面接口表
     *
     * @param id 页面接口表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除页面接口表")
    public RestResult<String> delete(@PathVariable Long id) {
        log.info("LowerCodeInterfaceController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("LowerCodeInterfaceController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = interfaceBiz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询页面接口表列表
     *
     * @param queryLowerCodeInterfaceVo 查询页面接口表vo
     * @return 页面接口表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询页面接口表列表")
    public RestResult<List<LowerCodeInterfaceGetVo>> queryPage(@RequestBody @Valid LowerCodeInterfaceQueryVo queryLowerCodeInterfaceVo) {
        log.info("LowerCodeInterfaceController#queryPage,请求参数信息为queryLowerCodeInterfaceVo:{}", JsonUtils.toJsonString(queryLowerCodeInterfaceVo));

        //1、信息转换处理
        LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto = LowerCodeInterfaceMapper.INSTANCE.queryVo2Dto(queryLowerCodeInterfaceVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodeInterfaceDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<LowerCodeInterfaceViewDto> pageInfo = interfaceBiz.queryLowerCodeInterfacePage(queryLowerCodeInterfaceDto);

        List<LowerCodeInterfaceGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = LowerCodeInterfaceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询页面接口表列表（不分页）
     *
     * @param queryLowerCodeInterfaceVo 查询页面接口表vo
     * @return 页面接口表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询页面接口表列表")
    public RestResult<List<LowerCodeInterfaceGetVo>> queryList(@RequestBody @Valid LowerCodeInterfaceQueryVo queryLowerCodeInterfaceVo) {
        log.info("LowerCodeInterfaceController#queryList,请求参数信息为queryLowerCodeInterfaceVo:{}", JsonUtils.toJsonString(queryLowerCodeInterfaceVo));

        //1、信息转换处理
        LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto = LowerCodeInterfaceMapper.INSTANCE.queryVo2Dto(queryLowerCodeInterfaceVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null){
//            queryLowerCodeInterfaceDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
//        List<LowerCodeInterfaceViewDto> viewDtoList = service.queryList(queryLowerCodeInterfaceDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<LowerCodeInterfaceGetVo> getVoList = LowerCodeInterfaceMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
//        return RestResult.success(getVoList);
        return RestResult.success();
    }


    /**
     * 查询页面接口表详情
     *
     * @param id 页面接口表ID
     * @return 页面接口表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据页面接口表ID查询页面接口表详情")
    public RestResult<LowerCodeInterfaceGetVo> queryById(@PathVariable Long id) {
        log.info("LowerCodeInterfaceController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
//        LowerCodeInterfaceViewDto viewLowerCodeInterfaceDto = service.queryById(id);
//        if (viewLowerCodeInterfaceDto == null) {
//            return RestResult.success(null);
//        }
//
//        LowerCodeInterfaceGetVo getLowerCodeInterfaceVo = LowerCodeInterfaceMapper.INSTANCE.viewDto2Vo(viewLowerCodeInterfaceDto);
//        return RestResult.success(getLowerCodeInterfaceVo);
        return RestResult.success();
    }

}
