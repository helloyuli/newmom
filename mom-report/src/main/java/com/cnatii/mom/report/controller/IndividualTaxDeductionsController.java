package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.IndividualTaxDeductionsAddDto;
import com.cnatii.mom.common.report.dto.modify.IndividualTaxDeductionsModifyDto;
import com.cnatii.mom.common.report.dto.query.IndividualTaxDeductionsQueryDto;
import com.cnatii.mom.common.report.dto.view.IndividualTaxDeductionsViewDto;
import com.cnatii.mom.report.biz.IndividualTaxDeductionsBiz;
import com.cnatii.mom.report.entity.IndividualTaxDeductions;
import com.cnatii.mom.report.mapper.IndividualTaxDeductionsMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.IndividualTaxDeductionsService;
import com.cnatii.mom.report.vo.input.IndividualTaxDeductionsPostVo;
import com.cnatii.mom.report.vo.input.IndividualTaxDeductionsPutVo;
import com.cnatii.mom.report.vo.output.IndividualTaxDeductionsGetVo;
import com.cnatii.mom.report.vo.query.IndividualTaxDeductionsQueryVo;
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
 * 个税附加专项扣除表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/individual-tax-deductions")
@Tag(name = "个税附加专项扣除表")
public class IndividualTaxDeductionsController {

    @Resource
    private IndividualTaxDeductionsBiz biz;

    @Resource
    private IndividualTaxDeductionsService service;

    /**
     * 生成个税附加专项扣除表
     *
     * @param postIndividualTaxDeductionsVo 生成个税附加专项扣除表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增个税附加专项扣除表")
    public RestResult<String> add(@RequestBody @Valid IndividualTaxDeductionsPostVo postIndividualTaxDeductionsVo) {

        // 1、新增处理
        IndividualTaxDeductionsAddDto addDto = IndividualTaxDeductionsMapper.INSTANCE.postVo2Dto(postIndividualTaxDeductionsVo);
        addDto.setWorkNoName(postIndividualTaxDeductionsVo.getWorkNo() + postIndividualTaxDeductionsVo.getName());
        addDto.setImportDate(LocalDateTimeUtil.format(LocalDateTimeUtil.now(), "yyyy-MM"));
        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新个税附加专项扣除表
     *
     * @param putIndividualTaxDeductionsVo 更新个税附加专项扣除表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新个税附加专项扣除表")
    public RestResult<String> update(@RequestBody @Valid IndividualTaxDeductionsPutVo putIndividualTaxDeductionsVo) {

        // 1、更新处理
        IndividualTaxDeductionsModifyDto modifyDto = IndividualTaxDeductionsMapper.INSTANCE.putVo2Dto(putIndividualTaxDeductionsVo);
        service.update(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 删除个税附加专项扣除表
     *
     * @param putVo 请求对象
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除个税附加专项扣除表")
    public RestResult<String> delete(@RequestBody IndividualTaxDeductionsPutVo putVo) {

        Boolean deleteFlg = biz.delete(putVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询个税附加专项扣除表列表
     *
     * @param queryIndividualTaxDeductionsVo 查询个税附加专项扣除表vo
     * @return 个税附加专项扣除表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询个税附加专项扣除表列表")
    public RestResult<List<IndividualTaxDeductionsGetVo>> queryPage(@RequestBody @Valid IndividualTaxDeductionsQueryVo queryIndividualTaxDeductionsVo) {

        //1、信息转换处理
        IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto = IndividualTaxDeductionsMapper.INSTANCE.queryVo2Dto(queryIndividualTaxDeductionsVo);
        queryIndividualTaxDeductionsDto.setSortColumn("+sortNumber");
        //2、查询处理
        PageInfo<IndividualTaxDeductionsViewDto> pageInfo = biz.queryIndividualTaxDeductionsPage(queryIndividualTaxDeductionsDto);

        List<IndividualTaxDeductionsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = IndividualTaxDeductionsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询个税附加专项扣除表列表（不分页）
     *
     * @param queryIndividualTaxDeductionsVo 查询个税附加专项扣除表vo
     * @return 个税附加专项扣除表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询个税附加专项扣除表列表")
    public RestResult<List<IndividualTaxDeductionsGetVo>> queryList(@RequestBody @Valid IndividualTaxDeductionsQueryVo queryIndividualTaxDeductionsVo) {

        //1、信息转换处理
        IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto = IndividualTaxDeductionsMapper.INSTANCE.queryVo2Dto(queryIndividualTaxDeductionsVo);

        //2、查询处理
        List<IndividualTaxDeductions> viewDtoList = biz.queryList(queryIndividualTaxDeductionsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<IndividualTaxDeductionsGetVo> getVoList = IndividualTaxDeductionsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询个税附加专项扣除表详情
     *
     * @param id 个税附加专项扣除表ID
     * @return 个税附加专项扣除表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据个税附加专项扣除表ID查询个税附加专项扣除表详情")
    public RestResult<IndividualTaxDeductionsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        IndividualTaxDeductions viewIndividualTaxDeductionsDto = biz.queryById(id);
        if (viewIndividualTaxDeductionsDto == null) {
            return RestResult.success(null);
        }

        IndividualTaxDeductionsGetVo getIndividualTaxDeductionsVo = IndividualTaxDeductionsMapper.INSTANCE.entity2Vo(viewIndividualTaxDeductionsDto);
        return RestResult.success(getIndividualTaxDeductionsVo);
    }

    /**
     * 导入excel
     *
     * @param file       文件
     * @param importDate 进口日期
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入个税附加专项扣除表")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file,
                                          @RequestParam("importDate") String importDate){
        service.importExcel(file,importDate);
        return RestResult.success("导入成功");
    }

    /**
     * 导出excel
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出个税附加专项扣除表")
    public void exportExcel(@RequestBody IndividualTaxDeductionsQueryVo queryVo, HttpServletResponse response){
        IndividualTaxDeductionsQueryDto queryDto = IndividualTaxDeductionsMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setSortColumn("+sortNumber");
        service.exportExcel(queryDto,response);
    }
}
