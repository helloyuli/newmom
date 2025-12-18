package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataComponentAddDto;
import com.cnatii.mom.common.data.dto.modify.DataComponentModifyDto;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.biz.ComponentBiz;
import com.cnatii.mom.data.entity.Component;
import com.cnatii.mom.data.mapper.ComponentMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.ComponentService;
import com.cnatii.mom.data.vo.input.ComponentPostVo;
import com.cnatii.mom.data.vo.input.ComponentPutVo;
import com.cnatii.mom.data.vo.output.ComponentGetVo;
import com.cnatii.mom.data.vo.query.ComponentQueryVo;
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
 * 部件 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/component")
@Tag(name = "部件")
public class ComponentController {

    private final ComponentBiz biz;

    private final ComponentService service;

    @Autowired(required = false)
    public ComponentController(ComponentBiz biz, ComponentService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成部件
     *
     * @param postComponentVo 生成部件vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增部件")
    public RestResult<String> add(@RequestBody @Valid ComponentPostVo postComponentVo) {
        log.info("ComponentController#add,请求参数信息为postComponentVo:{}", JsonUtils.toJsonString(postComponentVo));

        // 1、新增处理
        DataComponentAddDto addDto = ComponentMapper.INSTANCE.postVo2Dto(postComponentVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.createComponent(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新部件
     *
     * @param putComponentVo 更新部件vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新部件")
    public RestResult<String> update(@RequestBody @Valid ComponentPutVo putComponentVo) {
        log.info("ComponentController#update,请求参数信息为putComponentVo:{}", JsonUtils.toJsonString(putComponentVo));

        // 1、更新处理
        DataComponentModifyDto modifyDto = ComponentMapper.INSTANCE.putVo2Dto(putComponentVo);
        Boolean updateFlg = service.modifyComponent(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除部件
     *
     * @param id 部件Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除部件")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ComponentController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("ComponentController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询部件列表
     *
     * @param queryComponentVo 查询部件vo
     * @return 部件列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询部件列表")
    public RestResult<List<ComponentGetVo>> queryPage(@RequestBody @Valid ComponentQueryVo queryComponentVo) {
        log.info("ComponentController#queryPage,请求参数信息为queryComponentVo:{}", JsonUtils.toJsonString(queryComponentVo));

        //1、信息转换处理
        DataComponentQueryDto queryComponentDto = ComponentMapper.INSTANCE.queryVo2Dto(queryComponentVo);
        queryComponentDto.setSortColumn("+sort");

        //3、查询处理
        PageInfo<DataComponentViewDto> pageInfo = service.queryPage(queryComponentDto);

        List<ComponentGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ComponentMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询部件列表（不分页）
     *
     * @param queryComponentVo 查询部件vo
     * @return 部件列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询部件列表")
    public RestResult<List<ComponentGetVo>> queryList(@RequestBody @Valid ComponentQueryVo queryComponentVo) {
        log.info("ComponentController#queryList,请求参数信息为queryComponentVo:{}", JsonUtils.toJsonString(queryComponentVo));

        //1、信息转换处理
        DataComponentQueryDto queryComponentDto = ComponentMapper.INSTANCE.queryVo2Dto(queryComponentVo);
        queryComponentDto.setSortColumn("+sort");

        //3、查询处理
        List<DataComponentViewDto> viewDtoList = service.queryList(queryComponentDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ComponentGetVo> getVoList = ComponentMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询部件详情
     *
     * @param id 部件ID
     * @return 部件信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据部件ID查询部件详情")
    public RestResult<ComponentGetVo> queryById(@PathVariable String id) {
        log.info("ComponentController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Component viewComponentDto = biz.queryById(id);
        if (viewComponentDto == null) {
            return RestResult.success(null);
        }

        ComponentGetVo getComponentVo = ComponentMapper.INSTANCE.entity2Vo(viewComponentDto);
        return RestResult.success(getComponentVo);
    }

}
