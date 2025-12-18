package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelTemplateDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.cnatii.mom.product.biz.ModelTemplateDetailBiz;
import com.cnatii.mom.product.entity.ModelTemplateDetail;
import com.cnatii.mom.product.mapper.ModelTemplateDetailMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelTemplateDetailService;
import com.cnatii.mom.product.vo.input.ModelTemplateDetailPostVo;
import com.cnatii.mom.product.vo.input.ModelTemplateDetailPutVo;
import com.cnatii.mom.product.vo.output.ModelTemplateDetailGetVo;
import com.cnatii.mom.product.vo.query.ModelTemplateDetailQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 模板管理明细表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-template-detail")
@Tag(name = "模板管理明细表")
public class ModelTemplateDetailController {

    @Resource
    private ModelTemplateDetailBiz biz;

    @Resource
    private ModelTemplateDetailService service;

    /**
     * 生成模板管理明细表
     *
     * @param postModelTemplateDetailVo 生成模板管理明细表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增模板管理明细表")
    public RestResult<String> add(@RequestBody @Valid ModelTemplateDetailPostVo postModelTemplateDetailVo) {

        // 1、新增处理
        ModelTemplateDetailAddDto addDto = ModelTemplateDetailMapper.INSTANCE.postVo2Dto(postModelTemplateDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新模板管理明细表
     *
     * @param putModelTemplateDetailVo 更新模板管理明细表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新模板管理明细表")
    public RestResult<String> update(@RequestBody @Valid ModelTemplateDetailPutVo putModelTemplateDetailVo) {

        // 1、更新处理
        ModelTemplateDetailModifyDto modifyDto = ModelTemplateDetailMapper.INSTANCE.putVo2Dto(putModelTemplateDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除模板管理明细表
     *
     * @param id 模板管理明细表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除模板管理明细表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询模板管理明细表列表
     *
     * @param queryModelTemplateDetailVo 查询模板管理明细表vo
     * @return 模板管理明细表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询模板管理明细表列表")
    public RestResult<List<ModelTemplateDetailGetVo>> queryPage(@RequestBody @Valid ModelTemplateDetailQueryVo queryModelTemplateDetailVo) {

        //1、信息转换处理
        ModelTemplateDetailQueryDto queryModelTemplateDetailDto = ModelTemplateDetailMapper.INSTANCE.queryVo2Dto(queryModelTemplateDetailVo);

        //2、查询处理
        PageInfo<ModelTemplateDetailViewDto> pageInfo = biz.queryModelTemplateDetailPage(queryModelTemplateDetailDto);

        List<ModelTemplateDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询模板管理明细表列表（不分页）
     *
     * @param queryModelTemplateDetailVo 查询模板管理明细表vo
     * @return 模板管理明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询模板管理明细表列表")
    public RestResult<List<ModelTemplateDetailGetVo>> queryList(@RequestBody @Valid ModelTemplateDetailQueryVo queryModelTemplateDetailVo) {

        //1、信息转换处理
        ModelTemplateDetailQueryDto queryModelTemplateDetailDto = ModelTemplateDetailMapper.INSTANCE.queryVo2Dto(queryModelTemplateDetailVo);

        //2、查询处理
        List<ModelTemplateDetailViewDto> viewDtoList = service.queryList(queryModelTemplateDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelTemplateDetailGetVo> getVoList = ModelTemplateDetailMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询模板管理明细表详情
     *
     * @param id 模板管理明细表ID
     * @return 模板管理明细表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据模板管理明细表ID查询模板管理明细表详情")
    public RestResult<ModelTemplateDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelTemplateDetail viewModelTemplateDetailDto = biz.queryById(id);
        if (viewModelTemplateDetailDto == null) {
            return RestResult.success(null);
        }

        ModelTemplateDetailGetVo getModelTemplateDetailVo = ModelTemplateDetailMapper.INSTANCE.entity2Vo(viewModelTemplateDetailDto);
        return RestResult.success(getModelTemplateDetailVo);
    }


    /**
     * 模板明细报表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelTemplateDetailGetVo }>>
     */
    @PostMapping("/queryReportPage")
    @Operation(summary = "模板明细报表")
    public RestResult<List<ModelTemplateDetailGetVo>> queryReportPage(@RequestBody ModelTemplateDetailQueryVo queryVo){

        //1、信息转换处理
        ModelTemplateDetailQueryDto queryModelTemplateDetailDto = ModelTemplateDetailMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        PageInfo<ModelTemplateDetailViewDto> pageInfo = service.queryReportPage(queryModelTemplateDetailDto);

        List<ModelTemplateDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 导出excel
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportReportExcel")
    @Operation(summary = "导出模板报表")
    public void exportReportExcel(ModelTemplateDetailQueryVo queryVo, HttpServletResponse response) {
        ModelTemplateDetailQueryDto queryDto = ModelTemplateDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportReportExcel(queryDto, response);
    }

}
