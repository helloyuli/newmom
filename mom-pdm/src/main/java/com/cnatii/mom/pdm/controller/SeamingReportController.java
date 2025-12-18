package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportViewDto;
import com.cnatii.mom.pdm.biz.SeamingReportBiz;
import com.cnatii.mom.pdm.entity.SeamingReport;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SeamingReportMapper;
import com.cnatii.mom.pdm.service.SeamingReportService;
import com.cnatii.mom.pdm.vo.input.SeamingReportPostVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportExportVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 缝制报工表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/seaming-report")
@Tag(name = "缝制报工表")
public class SeamingReportController {

    private final SeamingReportBiz biz;

    private final SeamingReportService service;

    @Autowired(required = false)
    public SeamingReportController(SeamingReportBiz biz, SeamingReportService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成缝制报工表
     *
     * @param postSeamingReportVo 生成缝制报工表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增缝制报工表")
    public RestResult<String> add(@RequestBody @Valid SeamingReportPostVo postSeamingReportVo) {

        // 1、新增处理
        SeamingReportAddDto addDto = SeamingReportMapper.INSTANCE.postVo2Dto(postSeamingReportVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新缝制报工表
     *
     * @param putSeamingReportVo 更新缝制报工表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新缝制报工表")
    public RestResult<String> update(@RequestBody @Valid SeamingReportPutVo putSeamingReportVo) {

        // 1、更新处理
        SeamingReportModifyDto modifyDto = SeamingReportMapper.INSTANCE.putVo2Dto(putSeamingReportVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除缝制报工表
     *
     * @param id 缝制报工表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除缝制报工表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询缝制报工表列表
     *
     * @param querySeamingReportVo 查询缝制报工表vo
     * @return 缝制报工表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询缝制报工表列表")
    public RestResult<List<SeamingReportGetVo>> queryPage(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {

        //1、信息转换处理
        SeamingReportQueryDto querySeamingReportDto = SeamingReportMapper.INSTANCE.queryVo2Dto(querySeamingReportVo);

        //2、查询处理
        PageInfo<SeamingReportViewDto> pageInfo = biz.querySeamingReportPage(querySeamingReportDto);

        List<SeamingReportGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SeamingReportMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询缝制报工表列表（不分页）
     *
     * @param querySeamingReportVo 查询缝制报工表vo
     * @return 缝制报工表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询缝制报工表列表")
    public RestResult<List<SeamingReportGetVo>> queryList(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {

        //1、信息转换处理
        SeamingReportQueryDto querySeamingReportDto = SeamingReportMapper.INSTANCE.queryVo2Dto(querySeamingReportVo);

        //2、查询处理
        List<SeamingReport> viewDtoList = biz.queryList(querySeamingReportDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SeamingReportGetVo> getVoList = SeamingReportMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询缝制报工表详情
     *
     * @param id 缝制报工表ID
     * @return 缝制报工表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据缝制报工表ID查询缝制报工表详情")
    public RestResult<SeamingReportGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SeamingReport viewSeamingReportDto = biz.queryById(id);
        if (viewSeamingReportDto == null) {
            return RestResult.success(null);
        }

        SeamingReportGetVo getSeamingReportVo = SeamingReportMapper.INSTANCE.entity2Vo(viewSeamingReportDto);
        return RestResult.success(getSeamingReportVo);
    }
    @PostMapping("/queryReportPersonName")
    @Operation(summary = "查询样衣报工人姓名")
    public RestResult<List<SeamingReportGetVo>> queryReportPersonName(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {


        List<SeamingReportGetVo> seamingReportGetVos = service.queryReportPersonName(querySeamingReportVo);

        return RestResult.success(seamingReportGetVos);
    }



    /**
     * 根据条件查询样衣报工明细
     *
     * @param querySeamingReportVo 查询样衣报工明细vo
     * @return 缝制报工表列表
     */
    @PostMapping("/taPage")
    @Operation(summary = "根据条件查询样衣报工明细列表")
    public RestResult<List<SeamingReportGetVo>> taPage(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {

        //1、信息转换处理
        SeamingReportQueryDto querySeamingReportDto = SeamingReportMapper.INSTANCE.queryVo2Dto(querySeamingReportVo);

        //2、查询处理
        PageInfo<SeamingReportViewDto> pageInfo = service.querySeamingReportDetailPage(querySeamingReportDto);

        List<SeamingReportGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SeamingReportMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 导出样衣报工明细
     *
     * @param querySeamingReportVo 查询样衣报工明细vo
     * @param response             HTTP响应对象
     */
    @PostMapping("/export")
    @Operation(summary = "导出样衣报工明细")
    public void export(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo, HttpServletResponse response) {
        //1、信息转换处理
        SeamingReportQueryDto querySeamingReportDto = SeamingReportMapper.INSTANCE.queryVo2Dto(querySeamingReportVo);

        //2、调用service处理导出逻辑
        List<SeamingReportExportVo> exportVoList = service.exportSeamingReportDetail(querySeamingReportDto);

        //3、导出数据
        ExcelUtil.exportExcel(exportVoList, "样衣报工明细数据" + DateUtil.format(new Date(), DatePattern.PURE_DATETIME_FORMATTER), SeamingReportExportVo.class, response);
    }
}
