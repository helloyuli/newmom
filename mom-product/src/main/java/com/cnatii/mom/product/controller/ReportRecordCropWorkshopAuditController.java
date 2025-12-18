package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ReportRecordCropWorkshopAuditBiz;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropWorkshopAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropWorkshopAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropWorkshopAuditViewDto;
import com.cnatii.mom.product.entity.ReportRecordCropWorkshopAudit;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportRecordCropWorkshopAuditMapper;
import com.cnatii.mom.product.vo.input.ReportRecordCropWorkshopAuditPostVo;
import com.cnatii.mom.product.vo.input.ReportRecordCropWorkshopAuditPutVo;
import com.cnatii.mom.product.vo.output.ReportRecordCropWorkshopAuditGetVo;
import com.cnatii.mom.product.vo.query.ReportRecordCropWorkshopAuditQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 配套报工审核表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/report-record-crop-workshop-audit")
@Tag(name = "配套报工审核表")
public class ReportRecordCropWorkshopAuditController {

    private final ReportRecordCropWorkshopAuditBiz biz;

    @Autowired(required = false)
    public ReportRecordCropWorkshopAuditController(ReportRecordCropWorkshopAuditBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成配套报工审核表
     *
     * @param postReportRecordCropWorkshopAuditVo 生成配套报工审核表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增配套报工审核表")
    public RestResult<String> add(@RequestBody @Valid ReportRecordCropWorkshopAuditPostVo postReportRecordCropWorkshopAuditVo) {

        // 1、新增处理
        ReportRecordCropWorkshopAuditAddDto addDto = ReportRecordCropWorkshopAuditMapper.INSTANCE.postVo2Dto(postReportRecordCropWorkshopAuditVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新配套报工审核表
     *
     * @param putReportRecordCropWorkshopAuditVo 更新配套报工审核表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新配套报工审核表")
    public RestResult<String> update(@RequestBody @Valid ReportRecordCropWorkshopAuditPutVo putReportRecordCropWorkshopAuditVo) {

        // 1、更新处理
        ReportRecordCropWorkshopAuditModifyDto modifyDto = ReportRecordCropWorkshopAuditMapper.INSTANCE.putVo2Dto(putReportRecordCropWorkshopAuditVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除配套报工审核表
     *
     * @param id 配套报工审核表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除配套报工审核表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询配套报工审核表列表
     *
     * @param queryReportRecordCropWorkshopAuditVo 查询配套报工审核表vo
     * @return 配套报工审核表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询配套报工审核表列表")
    public RestResult<List<ReportRecordCropWorkshopAuditGetVo>> queryPage(@RequestBody @Valid ReportRecordCropWorkshopAuditQueryVo queryReportRecordCropWorkshopAuditVo) {

        //1、信息转换处理
        ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto = ReportRecordCropWorkshopAuditMapper.INSTANCE.queryVo2Dto(queryReportRecordCropWorkshopAuditVo);

        //2、查询处理
        PageInfo<ReportRecordCropWorkshopAuditViewDto> pageInfo = biz.queryReportRecordCropWorkshopAuditPage(queryReportRecordCropWorkshopAuditDto);

        List<ReportRecordCropWorkshopAuditGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportRecordCropWorkshopAuditMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询配套报工审核表列表（不分页）
     *
     * @param queryReportRecordCropWorkshopAuditVo 查询配套报工审核表vo
     * @return 配套报工审核表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询配套报工审核表列表")
    public RestResult<List<ReportRecordCropWorkshopAuditGetVo>> queryList(@RequestBody @Valid ReportRecordCropWorkshopAuditQueryVo queryReportRecordCropWorkshopAuditVo) {

        //1、信息转换处理
        ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto = ReportRecordCropWorkshopAuditMapper.INSTANCE.queryVo2Dto(queryReportRecordCropWorkshopAuditVo);

        //2、查询处理
        List<ReportRecordCropWorkshopAudit> viewDtoList = biz.queryList(queryReportRecordCropWorkshopAuditDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReportRecordCropWorkshopAuditGetVo> getVoList = ReportRecordCropWorkshopAuditMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询配套报工审核表详情
     *
     * @param id 配套报工审核表ID
     * @return 配套报工审核表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据配套报工审核表ID查询配套报工审核表详情")
    public RestResult<ReportRecordCropWorkshopAuditGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ReportRecordCropWorkshopAudit viewReportRecordCropWorkshopAuditDto = biz.queryById(id);
        if (viewReportRecordCropWorkshopAuditDto == null) {
            return RestResult.success(null);
        }

        ReportRecordCropWorkshopAuditGetVo getReportRecordCropWorkshopAuditVo = ReportRecordCropWorkshopAuditMapper.INSTANCE.entity2Vo(viewReportRecordCropWorkshopAuditDto);
        return RestResult.success(getReportRecordCropWorkshopAuditVo);
    }

}
