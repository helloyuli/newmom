package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.add.ModelComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelComponentViewDto;
import com.cnatii.mom.product.biz.ModelComponentBiz;
import com.cnatii.mom.product.entity.ModelComponent;
import com.cnatii.mom.product.mapper.ModelComponentMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelComponentService;
import com.cnatii.mom.product.vo.input.ModelComponentPostVo;
import com.cnatii.mom.product.vo.input.ModelComponentPutVo;
import com.cnatii.mom.product.vo.output.ModelComponentGetVo;
import com.cnatii.mom.product.vo.query.ModelComponentQueryVo;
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
 * 款式基础信息-部件表 前端控制器
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelComponent")
@Tag(name = "款式基础信息-部件表")
public class ModelComponentController {

    private final ModelComponentBiz biz;

    private final ModelComponentService service;

    @Autowired(required = false)
    public ModelComponentController(ModelComponentBiz biz, ModelComponentService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成款式基础信息-部件表
     *
     * @param postModelComponentVo 生成款式基础信息-部件表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式基础信息-部件表")
    public RestResult<String> add(@RequestBody @Valid ModelComponentPostVo postModelComponentVo) {
        log.info("ModelComponentController#add,请求参数信息为postModelComponentVo:{}", JsonUtils.toJsonString(postModelComponentVo));

        // 1、新增处理
        ModelComponentAddDto addDto = ModelComponentMapper.INSTANCE.postVo2Dto(postModelComponentVo);


        Boolean addFlg = service.createModelComponent(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式基础信息-部件表
     *
     * @param putModelComponentVo 更新款式基础信息-部件表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式基础信息-部件表")
    public RestResult<String> update(@RequestBody @Valid ModelComponentPutVo putModelComponentVo) {
        log.info("ModelComponentController#update,请求参数信息为putModelComponentVo:{}", JsonUtils.toJsonString(putModelComponentVo));

        // 1、更新处理
        ModelComponentModifyDto modifyDto = ModelComponentMapper.INSTANCE.putVo2Dto(putModelComponentVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式基础信息-部件表
     *
     * @param id 款式基础信息-部件表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式基础信息-部件表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ModelComponentController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式基础信息-部件表列表
     *
     * @param queryModelComponentVo 查询款式基础信息-部件表vo
     * @return 款式基础信息-部件表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式基础信息-部件表列表")
    public RestResult<List<ModelComponentGetVo>> queryPage(@RequestBody @Valid ModelComponentQueryVo queryModelComponentVo) {
        log.info("ModelComponentController#queryPage,请求参数信息为queryModelComponentVo:{}", JsonUtils.toJsonString(queryModelComponentVo));

        //1、信息转换处理
        ModelComponentQueryDto queryModelComponentDto = ModelComponentMapper.INSTANCE.queryVo2Dto(queryModelComponentVo);

        //2、校验租户

        queryModelComponentDto.setSortColumn("+sortNumber,-createTime,-id");
        //3、查询处理
        PageInfo<ModelComponentViewDto> pageInfo = service.queryPage(queryModelComponentDto);

        List<ModelComponentGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelComponentMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式基础信息-部件表列表（不分页）
     *
     * @param queryModelComponentVo 查询款式基础信息-部件表vo
     * @return 款式基础信息-部件表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式基础信息-部件表列表")
    public RestResult<List<ModelComponentGetVo>> queryList(@RequestBody @Valid ModelComponentQueryVo queryModelComponentVo) {
        log.info("ModelComponentController#queryList,请求参数信息为queryModelComponentVo:{}", JsonUtils.toJsonString(queryModelComponentVo));

        //1、信息转换处理
        ModelComponentQueryDto queryModelComponentDto = ModelComponentMapper.INSTANCE.queryVo2Dto(queryModelComponentVo);

        //2、校验租户

        //3、查询处理
        List<ModelComponent> viewDtoList = biz.queryList(queryModelComponentDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelComponentGetVo> getVoList = ModelComponentMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式基础信息-部件表详情
     *
     * @param id 款式基础信息-部件表ID
     * @return 款式基础信息-部件表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式基础信息-部件表ID查询款式基础信息-部件表详情")
    public RestResult<ModelComponentGetVo> queryById(@PathVariable String id) {
        log.info("ModelComponentController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ModelComponent viewModelComponentDto = biz.queryById(id);
        if (viewModelComponentDto == null) {
            return RestResult.success(null);
        }

        ModelComponentGetVo getModelComponentVo = ModelComponentMapper.INSTANCE.entity2Vo(viewModelComponentDto);
        return RestResult.success(getModelComponentVo);
    }

}
