package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisComponentBiz;
import com.cnatii.mom.product.entity.ModelAnalysisComponent;
import com.cnatii.mom.product.mapper.ModelAnalysisComponentMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelAnalysisComponentService;
import com.cnatii.mom.product.vo.input.ModelAnalysisComponentPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisComponentPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisComponentGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisComponentQueryVo;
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
 * 款式工序法分析部件表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelAnalysisComponent")
@Tag(name = "款式工序法分析部件表")
public class ModelAnalysisComponentController {

    private final ModelAnalysisComponentBiz biz;

    private final ModelAnalysisComponentService service;

    @Autowired(required = false)
    public ModelAnalysisComponentController(ModelAnalysisComponentBiz biz, ModelAnalysisComponentService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成款式工序法分析部件表
     *
     * @param postModelAnalysisComponentVo 生成款式工序法分析部件表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式工序法分析部件表")
    public RestResult<String> add(@RequestBody @Valid ModelAnalysisComponentPostVo postModelAnalysisComponentVo) {
        log.info("ModelAnalysisComponentController#add,请求参数信息为postModelAnalysisComponentVo:{}", JsonUtils.toJsonString(postModelAnalysisComponentVo));

        // 1、新增处理
        ModelAnalysisComponentAddDto addDto = ModelAnalysisComponentMapper.INSTANCE.postVo2Dto(postModelAnalysisComponentVo);

        Boolean addFlg = service.addComponent(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 删除款式工序法分析部件表
     *
     * @param id 款式工序法分析部件表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式工序法分析部件表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ModelAnalysisComponentController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = service.removeComponent(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式工序法分析部件表列表
     *
     * @param queryModelAnalysisComponentVo 查询款式工序法分析部件表vo
     * @return 款式工序法分析部件表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式工序法分析部件表列表")
    public RestResult<List<ModelAnalysisComponentGetVo>> queryPage(@RequestBody @Valid ModelAnalysisComponentQueryVo queryModelAnalysisComponentVo) {
        log.info("ModelAnalysisComponentController#queryPage,请求参数信息为queryModelAnalysisComponentVo:{}", JsonUtils.toJsonString(queryModelAnalysisComponentVo));

        //1、信息转换处理
        ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto = ModelAnalysisComponentMapper.INSTANCE.queryVo2Dto(queryModelAnalysisComponentVo);

        //2、查询处理
        PageInfo<ModelAnalysisComponentViewDto> pageInfo = service.queryPage(queryModelAnalysisComponentDto);

        List<ModelAnalysisComponentGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisComponentMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式工序法分析部件表列表（不分页）
     *
     * @param queryModelAnalysisComponentVo 查询款式工序法分析部件表vo
     * @return 款式工序法分析部件表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式工序法分析部件表列表")
    public RestResult<List<ModelAnalysisComponentGetVo>> queryList(@RequestBody @Valid ModelAnalysisComponentQueryVo queryModelAnalysisComponentVo) {
        log.info("ModelAnalysisComponentController#queryList,请求参数信息为queryModelAnalysisComponentVo:{}", JsonUtils.toJsonString(queryModelAnalysisComponentVo));

        //1、信息转换处理
        ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto = ModelAnalysisComponentMapper.INSTANCE.queryVo2Dto(queryModelAnalysisComponentVo);

        //2、查询处理
        List<ModelAnalysisComponent> viewDtoList = biz.queryList(queryModelAnalysisComponentDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisComponentGetVo> getVoList = ModelAnalysisComponentMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式工序法分析部件表详情
     *
     * @param id 款式工序法分析部件表ID
     * @return 款式工序法分析部件表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式工序法分析部件表ID查询款式工序法分析部件表详情")
    public RestResult<ModelAnalysisComponentGetVo> queryById(@PathVariable String id) {
        log.info("ModelAnalysisComponentController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ModelAnalysisComponent viewModelAnalysisComponentDto = biz.queryById(id);
        if (viewModelAnalysisComponentDto == null) {
            return RestResult.success(null);
        }

        ModelAnalysisComponentGetVo getModelAnalysisComponentVo = ModelAnalysisComponentMapper.INSTANCE.entity2Vo(viewModelAnalysisComponentDto);
        return RestResult.success(getModelAnalysisComponentVo);
    }

    @PostMapping("/updateSortNumber")
    @Operation(summary = "修改款式工序法分析部件-顺序")
    public RestResult<String> updateSortNumber(@RequestBody ModelAnalysisComponentPutVo modelAnalysisComponentPutVo) {
        log.info("ModelAnalysisComponentController#updateSortNumber,请求参数信息为modelAnalysisComponentPutVo:{}", JsonUtils.toJsonString(modelAnalysisComponentPutVo));

        // 1、更新处理
        ModelAnalysisComponentModifyDto componentModifyDto = ModelAnalysisComponentModifyDto.builder().build();
        componentModifyDto.setId(modelAnalysisComponentPutVo.getId());
        componentModifyDto.setSortNumber(modelAnalysisComponentPutVo.getSortNumber());

        Boolean addFlg = biz.update(componentModifyDto);

        return addFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

}
