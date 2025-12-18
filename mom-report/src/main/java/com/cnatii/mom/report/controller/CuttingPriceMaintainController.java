package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.CuttingPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.CuttingPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.CuttingPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.CuttingPriceMaintainViewDto;
import com.cnatii.mom.report.biz.CuttingPriceMaintainBiz;
import com.cnatii.mom.report.entity.CuttingPriceMaintain;
import com.cnatii.mom.report.mapper.CuttingPriceMaintainMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.CuttingPriceMaintainService;
import com.cnatii.mom.report.vo.input.CuttingPriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.CuttingPriceMaintainPutVo;
import com.cnatii.mom.report.vo.output.CuttingPriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.CuttingPriceMaintainQueryVo;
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
 * 裁剪单价维护表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/cutting-price-maintain")
@Tag(name = "裁剪单价维护表")
public class CuttingPriceMaintainController {

    @Resource
    private CuttingPriceMaintainBiz biz;

    @Resource
    private CuttingPriceMaintainService service;


    /**
     * 生成裁剪单价维护表
     *
     * @param postCuttingPriceMaintainVo 生成裁剪单价维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁剪单价维护表")
    public RestResult<String> add(@RequestBody @Valid CuttingPriceMaintainPostVo postCuttingPriceMaintainVo) {

        // 1、新增处理
        CuttingPriceMaintainAddDto addDto = CuttingPriceMaintainMapper.INSTANCE.postVo2Dto(postCuttingPriceMaintainVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪单价维护表
     *
     * @param putCuttingPriceMaintainVo 更新裁剪单价维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪单价维护表")
    public RestResult<String> update(@RequestBody @Valid CuttingPriceMaintainPutVo putCuttingPriceMaintainVo) {

        // 1、更新处理
        CuttingPriceMaintainModifyDto modifyDto = CuttingPriceMaintainMapper.INSTANCE.putVo2Dto(putCuttingPriceMaintainVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪单价维护表
     *
     * @param id 裁剪单价维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪单价维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪单价维护表列表
     *
     * @param queryCuttingPriceMaintainVo 查询裁剪单价维护表vo
     * @return 裁剪单价维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪单价维护表列表")
    public RestResult<List<CuttingPriceMaintainGetVo>> queryPage(@RequestBody @Valid CuttingPriceMaintainQueryVo queryCuttingPriceMaintainVo) {

        //1、信息转换处理
        CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto = CuttingPriceMaintainMapper.INSTANCE.queryVo2Dto(queryCuttingPriceMaintainVo);

        //2、查询处理
        PageInfo<CuttingPriceMaintainViewDto> pageInfo = biz.queryCuttingPriceMaintainPage(queryCuttingPriceMaintainDto);

        List<CuttingPriceMaintainGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CuttingPriceMaintainMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪单价维护表列表（不分页）
     *
     * @param queryCuttingPriceMaintainVo 查询裁剪单价维护表vo
     * @return 裁剪单价维护表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪单价维护表列表")
    public RestResult<List<CuttingPriceMaintainGetVo>> queryList(@RequestBody @Valid CuttingPriceMaintainQueryVo queryCuttingPriceMaintainVo) {

        //1、信息转换处理
        CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto = CuttingPriceMaintainMapper.INSTANCE.queryVo2Dto(queryCuttingPriceMaintainVo);

        //2、查询处理
        List<CuttingPriceMaintain> viewDtoList = biz.queryList(queryCuttingPriceMaintainDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CuttingPriceMaintainGetVo> getVoList = CuttingPriceMaintainMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪单价维护表详情
     *
     * @param id 裁剪单价维护表ID
     * @return 裁剪单价维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪单价维护表ID查询裁剪单价维护表详情")
    public RestResult<CuttingPriceMaintainGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        CuttingPriceMaintain viewCuttingPriceMaintainDto = biz.queryById(id);
        if (viewCuttingPriceMaintainDto == null) {
            return RestResult.success(null);
        }

        CuttingPriceMaintainGetVo getCuttingPriceMaintainVo = CuttingPriceMaintainMapper.INSTANCE.entity2Vo(viewCuttingPriceMaintainDto);
        return RestResult.success(getCuttingPriceMaintainVo);
    }

    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入excel")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file) {
        service.importExcel(file);
        return RestResult.success("导入成功");
    }

    /**
     * 导出excel模板
     *
     * @param queryVo  查询vo
     * @param response 响应
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/exportExcelTemplate")
    @Operation(summary = "导出excel模板")
    public void exportExcelTemplate(@RequestBody CuttingPriceMaintainQueryVo queryVo, HttpServletResponse response){
        CuttingPriceMaintainQueryDto queryDto = CuttingPriceMaintainMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcelTemplate(queryDto, response);
    }


    /**
     * 导出excel
     *
     * @param queryCuttingPriceMaintainVo 查询降价维护vo
     * @param response                    响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出excel")
    public void exportExcel(@RequestBody CuttingPriceMaintainQueryVo queryCuttingPriceMaintainVo, HttpServletResponse response) {
        CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto = CuttingPriceMaintainMapper.INSTANCE.queryVo2Dto(queryCuttingPriceMaintainVo);
        service.exportExcel(queryCuttingPriceMaintainDto, response);
    }
}
