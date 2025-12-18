package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.ModelPriceStatisticsAddDto;
import com.cnatii.mom.common.report.dto.modify.ModelPriceStatisticsModifyDto;
import com.cnatii.mom.common.report.dto.query.ModelPriceStatisticsQueryDto;
import com.cnatii.mom.common.report.dto.view.ModelPriceStatisticsViewDto;
import com.cnatii.mom.report.biz.ModelPriceStatisticsBiz;
import com.cnatii.mom.report.entity.ModelPriceStatistics;
import com.cnatii.mom.report.mapper.ModelPriceStatisticsMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.ModelPriceStatisticsService;
import com.cnatii.mom.report.vo.input.ModelPriceStatisticsPostVo;
import com.cnatii.mom.report.vo.input.ModelPriceStatisticsPutVo;
import com.cnatii.mom.report.vo.output.ModelPriceStatisticsGetVo;
import com.cnatii.mom.report.vo.query.ModelPriceStatisticsQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 货号工价统计表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-price-statistics")
@Tag(name = "货号工价统计表")
public class ModelPriceStatisticsController {

    @Resource
    private ModelPriceStatisticsBiz biz;

    @Resource
    private ModelPriceStatisticsService service;

    /**
     * 生成货号工价统计表
     *
     * @param postModelPriceStatisticsVo 生成货号工价统计表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增货号工价统计表")
    public RestResult<String> add(@RequestBody @Valid ModelPriceStatisticsPostVo postModelPriceStatisticsVo) {

        // 1、新增处理
        ModelPriceStatisticsAddDto addDto = ModelPriceStatisticsMapper.INSTANCE.postVo2Dto(postModelPriceStatisticsVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新货号工价统计表
     *
     * @param putModelPriceStatisticsVo 更新货号工价统计表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新货号工价统计表")
    public RestResult<String> update(@RequestBody @Valid ModelPriceStatisticsPutVo putModelPriceStatisticsVo) {

        // 1、更新处理
        ModelPriceStatisticsModifyDto modifyDto = ModelPriceStatisticsMapper.INSTANCE.putVo2Dto(putModelPriceStatisticsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除货号工价统计表
     *
     * @param id 货号工价统计表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除货号工价统计表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询货号工价统计表列表
     *
     * @param queryModelPriceStatisticsVo 查询货号工价统计表vo
     * @return 货号工价统计表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询货号工价统计表列表")
    public RestResult<List<ModelPriceStatisticsGetVo>> queryPage(@RequestBody @Valid ModelPriceStatisticsQueryVo queryModelPriceStatisticsVo) {

        //1、信息转换处理
        ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto = ModelPriceStatisticsMapper.INSTANCE.queryVo2Dto(queryModelPriceStatisticsVo);

        //2、查询处理
        PageInfo<ModelPriceStatisticsViewDto> pageInfo = biz.queryModelPriceStatisticsPage(queryModelPriceStatisticsDto);

        List<ModelPriceStatisticsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelPriceStatisticsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询货号工价统计表列表（不分页）
     *
     * @param queryModelPriceStatisticsVo 查询货号工价统计表vo
     * @return 货号工价统计表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询货号工价统计表列表")
    public RestResult<List<ModelPriceStatisticsGetVo>> queryList(@RequestBody @Valid ModelPriceStatisticsQueryVo queryModelPriceStatisticsVo) {

        //1、信息转换处理
        ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto = ModelPriceStatisticsMapper.INSTANCE.queryVo2Dto(queryModelPriceStatisticsVo);

        //2、查询处理
        List<ModelPriceStatistics> viewDtoList = biz.queryList(queryModelPriceStatisticsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelPriceStatisticsGetVo> getVoList = ModelPriceStatisticsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询货号工价统计表详情
     *
     * @param id 货号工价统计表ID
     * @return 货号工价统计表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据货号工价统计表ID查询货号工价统计表详情")
    public RestResult<ModelPriceStatisticsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelPriceStatistics viewModelPriceStatisticsDto = biz.queryById(id);
        if (viewModelPriceStatisticsDto == null) {
            return RestResult.success(null);
        }

        ModelPriceStatisticsGetVo getModelPriceStatisticsVo = ModelPriceStatisticsMapper.INSTANCE.entity2Vo(viewModelPriceStatisticsDto);
        return RestResult.success(getModelPriceStatisticsVo);
    }


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入表格")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file) {
        service.importExcel(file);
        return RestResult.success("导入成功");
    }

    /**
     * 导出excel
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出excel")
    public void exportExcel(@RequestBody ModelPriceStatisticsQueryVo queryVo, HttpServletResponse response) {
        ModelPriceStatisticsQueryDto queryDto = ModelPriceStatisticsMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }


    /**
     * 同步工价信息
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @Operation(summary = "同步工价信息")
    @PostMapping("/synchronizeLaborPriceInformation")
    public RestResult<String> synchronizeLaborPriceInformation(@RequestBody ModelPriceStatisticsQueryVo queryVo) {
        ModelPriceStatisticsQueryDto queryDto = ModelPriceStatisticsMapper.INSTANCE.queryVo2Dto(queryVo);
        service.synchronizeLaborPriceInformation(queryDto);
        return RestResult.success("同步成功");
    }


}
