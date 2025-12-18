package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.PatchworkPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PatchworkPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PatchworkPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PatchworkPriceMaintainViewDto;
import com.cnatii.mom.report.biz.PatchworkPriceMaintainBiz;
import com.cnatii.mom.report.entity.PatchworkPriceMaintain;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.PatchworkPriceMaintainMapper;
import com.cnatii.mom.report.service.PatchworkPriceMaintainService;
import com.cnatii.mom.report.vo.input.PatchworkPriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.PatchworkPriceMaintainPutVo;
import com.cnatii.mom.report.vo.output.PatchworkPriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.PatchworkPriceMaintainQueryVo;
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
 * 补片单价维护表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/patchwork-price-maintain")
@Tag(name = "补片单价维护表")
public class PatchworkPriceMaintainController {

    @Resource
    private PatchworkPriceMaintainBiz biz;

    @Resource
    private PatchworkPriceMaintainService service;


    /**
     * 生成补片单价维护表
     *
     * @param postPatchworkPriceMaintainVo 生成补片单价维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增补片单价维护表")
    public RestResult<String> add(@RequestBody @Valid PatchworkPriceMaintainPostVo postPatchworkPriceMaintainVo) {

        // 1、新增处理
        PatchworkPriceMaintainAddDto addDto = PatchworkPriceMaintainMapper.INSTANCE.postVo2Dto(postPatchworkPriceMaintainVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新补片单价维护表
     *
     * @param putPatchworkPriceMaintainVo 更新补片单价维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新补片单价维护表")
    public RestResult<String> update(@RequestBody @Valid PatchworkPriceMaintainPutVo putPatchworkPriceMaintainVo) {

        // 1、更新处理
        PatchworkPriceMaintainModifyDto modifyDto = PatchworkPriceMaintainMapper.INSTANCE.putVo2Dto(putPatchworkPriceMaintainVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除补片单价维护表
     *
     * @param id 补片单价维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除补片单价维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询补片单价维护表列表
     *
     * @param queryPatchworkPriceMaintainVo 查询补片单价维护表vo
     * @return 补片单价维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询补片单价维护表列表")
    public RestResult<List<PatchworkPriceMaintainGetVo>> queryPage(@RequestBody @Valid PatchworkPriceMaintainQueryVo queryPatchworkPriceMaintainVo) {

        //1、信息转换处理
        PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto = PatchworkPriceMaintainMapper.INSTANCE.queryVo2Dto(queryPatchworkPriceMaintainVo);

        //2、查询处理
        PageInfo<PatchworkPriceMaintainViewDto> pageInfo = biz.queryPatchworkPriceMaintainPage(queryPatchworkPriceMaintainDto);

        List<PatchworkPriceMaintainGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PatchworkPriceMaintainMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询补片单价维护表列表（不分页）
     *
     * @param queryPatchworkPriceMaintainVo 查询补片单价维护表vo
     * @return 补片单价维护表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询补片单价维护表列表")
    public RestResult<List<PatchworkPriceMaintainGetVo>> queryList(@RequestBody @Valid PatchworkPriceMaintainQueryVo queryPatchworkPriceMaintainVo) {

        //1、信息转换处理
        PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto = PatchworkPriceMaintainMapper.INSTANCE.queryVo2Dto(queryPatchworkPriceMaintainVo);

        //2、查询处理
        List<PatchworkPriceMaintain> viewDtoList = biz.queryList(queryPatchworkPriceMaintainDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PatchworkPriceMaintainGetVo> getVoList = PatchworkPriceMaintainMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询补片单价维护表详情
     *
     * @param id 补片单价维护表ID
     * @return 补片单价维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据补片单价维护表ID查询补片单价维护表详情")
    public RestResult<PatchworkPriceMaintainGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PatchworkPriceMaintain viewPatchworkPriceMaintainDto = biz.queryById(id);
        if (viewPatchworkPriceMaintainDto == null) {
            return RestResult.success(null);
        }

        PatchworkPriceMaintainGetVo getPatchworkPriceMaintainVo = PatchworkPriceMaintainMapper.INSTANCE.entity2Vo(viewPatchworkPriceMaintainDto);
        return RestResult.success(getPatchworkPriceMaintainVo);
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
     * 导出excel模板
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcelTemplate")
    @Operation(summary = "导出excel模板")
    public void exportExcelTemplate(@RequestBody PatchworkPriceMaintainQueryVo queryVo, HttpServletResponse response){
        PatchworkPriceMaintainQueryDto queryDto = PatchworkPriceMaintainMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcelTemplate(queryDto, response);
    }


    /**
     * 导出excel
     *
     * @param queryPatchworkPriceMaintainVo 查询拼凑价格维护vo
     * @param response                      响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出表格")
    public void exportExcel(@RequestBody PatchworkPriceMaintainQueryVo queryPatchworkPriceMaintainVo, HttpServletResponse response) {
        PatchworkPriceMaintainQueryDto queryDto = PatchworkPriceMaintainMapper.INSTANCE.queryVo2Dto(queryPatchworkPriceMaintainVo);
        service.exportExcel(queryDto, response);
    }

}
