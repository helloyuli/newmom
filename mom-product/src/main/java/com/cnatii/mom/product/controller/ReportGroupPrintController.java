package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ReportGroupPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupPrintViewDto;
import com.cnatii.mom.product.biz.ReportGroupPrintBiz;
import com.cnatii.mom.product.entity.ReportGroupPrint;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportGroupPrintMapper;
import com.cnatii.mom.product.vo.input.ReportGroupPrintPostVo;
import com.cnatii.mom.product.vo.input.ReportGroupPrintPutVo;
import com.cnatii.mom.product.vo.output.ReportGroupPrintGetVo;
import com.cnatii.mom.product.vo.query.ReportGroupPrintQueryVo;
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
 * 报工汇总查询表 前端控制器
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/report-group-print")
@Tag(name = "报工汇总查询表")
public class ReportGroupPrintController {

    private final ReportGroupPrintBiz biz;

    @Autowired(required = false)
    public ReportGroupPrintController(ReportGroupPrintBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成报工汇总查询表
     *
     * @param postReportGroupPrintVo 生成报工汇总查询表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增报工汇总查询表")
    public RestResult<String> add(@RequestBody @Valid ReportGroupPrintPostVo postReportGroupPrintVo) {

        // 1、新增处理
        ReportGroupPrintAddDto addDto = ReportGroupPrintMapper.INSTANCE.postVo2Dto(postReportGroupPrintVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新报工汇总查询表
     *
     * @param putReportGroupPrintVo 更新报工汇总查询表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新报工汇总查询表")
    public RestResult<String> update(@RequestBody @Valid ReportGroupPrintPutVo putReportGroupPrintVo) {

        // 1、更新处理
        ReportGroupPrintModifyDto modifyDto = ReportGroupPrintMapper.INSTANCE.putVo2Dto(putReportGroupPrintVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除报工汇总查询表
     *
     * @param id 报工汇总查询表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除报工汇总查询表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询报工汇总查询表列表
     *
     * @param queryReportGroupPrintVo 查询报工汇总查询表vo
     * @return 报工汇总查询表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询报工汇总查询表列表")
    public RestResult<List<ReportGroupPrintGetVo>> queryPage(@RequestBody @Valid ReportGroupPrintQueryVo queryReportGroupPrintVo) {

        //1、信息转换处理
        ReportGroupPrintQueryDto queryReportGroupPrintDto = ReportGroupPrintMapper.INSTANCE.queryVo2Dto(queryReportGroupPrintVo);

        //2、查询处理
        PageInfo<ReportGroupPrintViewDto> pageInfo = biz.queryReportGroupPrintPage(queryReportGroupPrintDto);

        List<ReportGroupPrintGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportGroupPrintMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询报工汇总查询表列表（不分页）
     *
     * @param queryReportGroupPrintVo 查询报工汇总查询表vo
     * @return 报工汇总查询表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询报工汇总查询表列表")
    public RestResult<List<ReportGroupPrintGetVo>> queryList(@RequestBody @Valid ReportGroupPrintQueryVo queryReportGroupPrintVo) {

        //1、信息转换处理
        ReportGroupPrintQueryDto queryReportGroupPrintDto = ReportGroupPrintMapper.INSTANCE.queryVo2Dto(queryReportGroupPrintVo);

        //2、查询处理
        List<ReportGroupPrint> viewDtoList = biz.queryList(queryReportGroupPrintDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReportGroupPrintGetVo> getVoList = ReportGroupPrintMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询报工汇总查询表详情
     *
     * @param id 报工汇总查询表ID
     * @return 报工汇总查询表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据报工汇总查询表ID查询报工汇总查询表详情")
    public RestResult<ReportGroupPrintGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ReportGroupPrint viewReportGroupPrintDto = biz.queryById(id);
        if (viewReportGroupPrintDto == null) {
            return RestResult.success(null);
        }

        ReportGroupPrintGetVo getReportGroupPrintVo = ReportGroupPrintMapper.INSTANCE.entity2Vo(viewReportGroupPrintDto);
        return RestResult.success(getReportGroupPrintVo);
    }

}
