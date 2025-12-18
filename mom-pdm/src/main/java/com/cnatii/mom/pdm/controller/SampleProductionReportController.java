package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SampleProductionReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleProductionReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleProductionReportViewDto;
import com.cnatii.mom.pdm.biz.SampleProductionReportBiz;
import com.cnatii.mom.pdm.entity.SampleProductionReport;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SampleProductionReportMapper;
import com.cnatii.mom.pdm.service.SampleProductionReportService;
import com.cnatii.mom.pdm.vo.input.SampleProductionReportPostVo;
import com.cnatii.mom.pdm.vo.input.SampleProductionReportPutVo;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportExportGetVo;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportGetVo;
import com.cnatii.mom.pdm.vo.query.SampleProductionReportQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

import static com.alibaba.nacos.api.cmdb.pojo.PreservedEntityTypes.service;

/**
 * <p>
 * 样衣产量报表表 前端控制器
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/sample-production-report")
@Tag(name = "样衣产量报表表")
public class SampleProductionReportController {

    private final SampleProductionReportBiz biz;

private  final SampleProductionReportService service;

@Autowired(required = false)
public SampleProductionReportController(SampleProductionReportBiz biz, SampleProductionReportService service){
        this.biz=biz;
        this.service=service;
        }


    /**
     * 生成样衣产量报表表
     *
     * @param postSampleProductionReportVo 生成样衣产量报表表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增样衣产量报表表")
    public RestResult<String> add(@RequestBody @Valid SampleProductionReportPostVo postSampleProductionReportVo) {

        // 1、新增处理
        SampleProductionReportAddDto addDto = SampleProductionReportMapper.INSTANCE.postVo2Dto(postSampleProductionReportVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新样衣产量报表表
     *
     * @param putSampleProductionReportVo 更新样衣产量报表表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新样衣产量报表表")
    public RestResult<String> update(@RequestBody @Valid SampleProductionReportPutVo putSampleProductionReportVo) {

        // 1、更新处理
        SampleProductionReportModifyDto modifyDto = SampleProductionReportMapper.INSTANCE.putVo2Dto(putSampleProductionReportVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除样衣产量报表表
     *
     * @param id 样衣产量报表表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除样衣产量报表表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询样衣产量报表表列表
     *
     * @param querySampleProductionReportVo 查询样衣产量报表表vo
     * @return 样衣产量报表表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询样衣产量报表表列表")
    public RestResult<List<SampleProductionReportGetVo>> queryPage(@RequestBody @Valid SampleProductionReportQueryVo querySampleProductionReportVo) {

        //1、信息转换处理
        SampleProductionReportQueryDto querySampleProductionReportDto = SampleProductionReportMapper.INSTANCE.queryVo2Dto(querySampleProductionReportVo);

        //2、查询处理
        PageInfo<SampleProductionReportViewDto> pageInfo = biz.querySampleProductionReportPage(querySampleProductionReportDto);

        List<SampleProductionReportGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SampleProductionReportMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询样衣产量报表表列表（不分页）
     *
     * @param querySampleProductionReportVo 查询样衣产量报表表vo
     * @return 样衣产量报表表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询样衣产量报表表列表")
    public RestResult<List<SampleProductionReportGetVo>> queryList(@RequestBody @Valid SampleProductionReportQueryVo querySampleProductionReportVo) {

        //1、信息转换处理
        SampleProductionReportQueryDto querySampleProductionReportDto = SampleProductionReportMapper.INSTANCE.queryVo2Dto(querySampleProductionReportVo);

        //2、查询处理
        List<SampleProductionReport> viewDtoList = biz.queryList(querySampleProductionReportDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SampleProductionReportGetVo> getVoList = SampleProductionReportMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询样衣产量报表表详情
     *
     * @param id 样衣产量报表表ID
     * @return 样衣产量报表表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据样衣产量报表表ID查询样衣产量报表表详情")
    public RestResult<SampleProductionReportGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SampleProductionReport viewSampleProductionReportDto = biz.queryById(id);
        if (viewSampleProductionReportDto == null) {
            return RestResult.success(null);
        }

        SampleProductionReportGetVo getSampleProductionReportVo = SampleProductionReportMapper.INSTANCE.entity2Vo(viewSampleProductionReportDto);
        return RestResult.success(getSampleProductionReportVo);
    }

    /**
     * 款式裁片 excel批量导入
     *
     * @param file 文件
     */
    @PostMapping("/importReportExcel")
    @Operation(summary = "通过excel导入款式裁片数据")
    public RestResult<String> importCsvOrExcel(@RequestParam("file") MultipartFile file) {

        return service.importCsvOrExcel(file);
    }

    /**
     * 导出样衣产量报表表数据为Excel
     *
     * @param querySampleProductionReportVo 查询条件
     * @param response                      HttpServletResponse
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "根据条件导出样衣产量报表表Excel")
    public void exportExcel(@RequestBody @Valid SampleProductionReportQueryVo querySampleProductionReportVo,
                            HttpServletResponse response) {

        // 1、信息转换处理
        SampleProductionReportQueryDto querySampleProductionReportDto = SampleProductionReportMapper.INSTANCE.queryVo2Dto(querySampleProductionReportVo);

        // 2、查询全部数据（注意：这里应调用 biz 的查询列表方法）
        List<SampleProductionReport> dataList = biz.queryList(querySampleProductionReportDto);
        List<SampleProductionReportExportGetVo> getVoList = SampleProductionReportMapper.INSTANCE.entityExportVoList(dataList);
        service.exportExcel(getVoList, response);
    }
    /**
     * 更新样衣产量报表表
     *
     * @param putSampleProductionReportDto 更新样衣产量报表表vo
     * @return 更新结果
     */
    @PostMapping("/updateReport")
    @Operation(summary = "更新样衣产量报表表")
    public boolean updateReport(@RequestBody @Valid SampleProductionReportModifyDto putSampleProductionReportDto) {

        return service.updateReport(putSampleProductionReportDto);
    }

}
