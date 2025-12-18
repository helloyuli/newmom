package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.PriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PriceMaintainViewDto;
import com.cnatii.mom.report.biz.PriceMaintainBiz;
import com.cnatii.mom.report.entity.PriceMaintain;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.PriceMaintainMapper;
import com.cnatii.mom.report.service.PriceMaintainService;
import com.cnatii.mom.report.vo.input.PriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.PriceMaintainPutVo;
import com.cnatii.mom.report.vo.output.PriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.PriceMaintainQueryVo;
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
 * 验片单价维护表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/price-maintain")
@Tag(name = "验片单价维护表")
public class PriceMaintainController {

    @Resource
    private PriceMaintainBiz biz;

    @Resource
    private PriceMaintainService service;


    /**
     * 生成验片单价维护表
     *
     * @param postPriceMaintainVo 生成验片单价维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增验片单价维护表")
    public RestResult<String> add(@RequestBody @Valid PriceMaintainPostVo postPriceMaintainVo) {

        // 1、新增处理
        PriceMaintainAddDto addDto = PriceMaintainMapper.INSTANCE.postVo2Dto(postPriceMaintainVo);
        Boolean addFlg = biz.add(addDto);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新验片单价维护表
     *
     * @param putPriceMaintainVo 更新验片单价维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新验片单价维护表")
    public RestResult<String> update(@RequestBody @Valid PriceMaintainPutVo putPriceMaintainVo) {

        // 1、更新处理
        PriceMaintainModifyDto modifyDto = PriceMaintainMapper.INSTANCE.putVo2Dto(putPriceMaintainVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除验片单价维护表
     *
     * @param id 验片单价维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除验片单价维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询验片单价维护表列表
     *
     * @param queryPriceMaintainVo 查询验片单价维护表vo
     * @return 验片单价维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询验片单价维护表列表")
    public RestResult<List<PriceMaintainGetVo>> queryPage(@RequestBody @Valid PriceMaintainQueryVo queryPriceMaintainVo) {

        //1、信息转换处理
        PriceMaintainQueryDto queryPriceMaintainDto = PriceMaintainMapper.INSTANCE.queryVo2Dto(queryPriceMaintainVo);

        //2、查询处理
        PageInfo<PriceMaintainViewDto> pageInfo = biz.queryPriceMaintainPage(queryPriceMaintainDto);

        List<PriceMaintainGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PriceMaintainMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询验片单价维护表列表（不分页）
     *
     * @param queryPriceMaintainVo 查询验片单价维护表vo
     * @return 验片单价维护表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询验片单价维护表列表")
    public RestResult<List<PriceMaintainGetVo>> queryList(@RequestBody @Valid PriceMaintainQueryVo queryPriceMaintainVo) {

        //1、信息转换处理
        PriceMaintainQueryDto queryPriceMaintainDto = PriceMaintainMapper.INSTANCE.queryVo2Dto(queryPriceMaintainVo);

        //2、查询处理
        List<PriceMaintain> viewDtoList = biz.queryList(queryPriceMaintainDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PriceMaintainGetVo> getVoList = PriceMaintainMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询验片单价维护表详情
     *
     * @param id 验片单价维护表ID
     * @return 验片单价维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据验片单价维护表ID查询验片单价维护表详情")
    public RestResult<PriceMaintainGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PriceMaintain viewPriceMaintainDto = biz.queryById(id);
        if (viewPriceMaintainDto == null) {
            return RestResult.success(null);
        }

        PriceMaintainGetVo getPriceMaintainVo = PriceMaintainMapper.INSTANCE.entity2Vo(viewPriceMaintainDto);
        return RestResult.success(getPriceMaintainVo);
    }


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入表格")
    public RestResult<String> importExcel(@RequestPart("file")MultipartFile file){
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
    public void exportExcelTemplate(@RequestBody PriceMaintainQueryVo queryVo, HttpServletResponse response){
        PriceMaintainQueryDto queryDto = PriceMaintainMapper.INSTANCE.queryVo2Dto(queryVo);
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
    public void exportExcel(@RequestBody PriceMaintainQueryVo queryVo, HttpServletResponse response){
        PriceMaintainQueryDto queryDto = PriceMaintainMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }
}
