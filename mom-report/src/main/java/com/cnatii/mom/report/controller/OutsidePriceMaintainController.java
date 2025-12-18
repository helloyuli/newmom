package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.OutsidePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.OutsidePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.OutsidePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.OutsidePriceMaintainViewDto;
import com.cnatii.mom.report.biz.OutsidePriceMaintainBiz;
import com.cnatii.mom.report.entity.OutsidePriceMaintain;
import com.cnatii.mom.report.mapper.OutsidePriceMaintainMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.OutsidePriceMaintainService;
import com.cnatii.mom.report.vo.input.OutsidePriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.OutsidePriceMaintainPutVo;
import com.cnatii.mom.report.vo.output.OutsidePriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.OutsidePriceMaintainQueryVo;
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
 * 线外工序单价维护表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/outside-price-maintain")
@Tag(name = "线外工序单价维护表")
public class OutsidePriceMaintainController {

    @Resource
    private OutsidePriceMaintainBiz biz;

    @Resource
    private OutsidePriceMaintainService service;


    /**
     * 生成线外工序单价维护表
     *
     * @param postOutsidePriceMaintainVo 生成线外工序单价维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增线外工序单价维护表")
    public RestResult<String> add(@RequestBody @Valid OutsidePriceMaintainPostVo postOutsidePriceMaintainVo) {

        // 1、新增处理
        OutsidePriceMaintainAddDto addDto = OutsidePriceMaintainMapper.INSTANCE.postVo2Dto(postOutsidePriceMaintainVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新线外工序单价维护表
     *
     * @param putOutsidePriceMaintainVo 更新线外工序单价维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新线外工序单价维护表")
    public RestResult<String> update(@RequestBody @Valid OutsidePriceMaintainPutVo putOutsidePriceMaintainVo) {

        // 1、更新处理
        OutsidePriceMaintainModifyDto modifyDto = OutsidePriceMaintainMapper.INSTANCE.putVo2Dto(putOutsidePriceMaintainVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除线外工序单价维护表
     *
     * @param id 线外工序单价维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除线外工序单价维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询线外工序单价维护表列表
     *
     * @param queryOutsidePriceMaintainVo 查询线外工序单价维护表vo
     * @return 线外工序单价维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询线外工序单价维护表列表")
    public RestResult<List<OutsidePriceMaintainGetVo>> queryPage(@RequestBody @Valid OutsidePriceMaintainQueryVo queryOutsidePriceMaintainVo) {

        //1、信息转换处理
        OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto = OutsidePriceMaintainMapper.INSTANCE.queryVo2Dto(queryOutsidePriceMaintainVo);

        //2、查询处理
        PageInfo<OutsidePriceMaintainViewDto> pageInfo = biz.queryOutsidePriceMaintainPage(queryOutsidePriceMaintainDto);

        List<OutsidePriceMaintainGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutsidePriceMaintainMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询线外工序单价维护表列表（不分页）
     *
     * @param queryOutsidePriceMaintainVo 查询线外工序单价维护表vo
     * @return 线外工序单价维护表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询线外工序单价维护表列表")
    public RestResult<List<OutsidePriceMaintainGetVo>> queryList(@RequestBody @Valid OutsidePriceMaintainQueryVo queryOutsidePriceMaintainVo) {

        //1、信息转换处理
        OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto = OutsidePriceMaintainMapper.INSTANCE.queryVo2Dto(queryOutsidePriceMaintainVo);

        //2、查询处理
        List<OutsidePriceMaintain> viewDtoList = biz.queryList(queryOutsidePriceMaintainDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OutsidePriceMaintainGetVo> getVoList = OutsidePriceMaintainMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询线外工序单价维护表详情
     *
     * @param id 线外工序单价维护表ID
     * @return 线外工序单价维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据线外工序单价维护表ID查询线外工序单价维护表详情")
    public RestResult<OutsidePriceMaintainGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OutsidePriceMaintain viewOutsidePriceMaintainDto = biz.queryById(id);
        if (viewOutsidePriceMaintainDto == null) {
            return RestResult.success(null);
        }

        OutsidePriceMaintainGetVo getOutsidePriceMaintainVo = OutsidePriceMaintainMapper.INSTANCE.entity2Vo(viewOutsidePriceMaintainDto);
        return RestResult.success(getOutsidePriceMaintainVo);
    }


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入表格")
    public RestResult<String> importExcel(@RequestPart MultipartFile file){
        service.importExcel(file);
        return RestResult.success("导入成功");
    }

    /**
     * 导出excel模板
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcelTemplate")
    @Operation(summary = "导出表格模板")
    public void exportExcelTemplate(@RequestBody OutsidePriceMaintainQueryVo queryVo, HttpServletResponse response) {
        OutsidePriceMaintainQueryDto queryDto = OutsidePriceMaintainMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcelTemplate(queryDto, response);
    }

    /**
     * 导出excel
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出表格")
    public void exportExcel(@RequestBody OutsidePriceMaintainQueryVo queryVo, HttpServletResponse response) {
        OutsidePriceMaintainQueryDto queryDto = OutsidePriceMaintainMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }

}
