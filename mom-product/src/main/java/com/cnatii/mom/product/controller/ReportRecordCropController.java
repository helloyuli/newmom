package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import com.cnatii.mom.product.biz.ReportRecordCropBiz;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportGroupMapper;
import com.cnatii.mom.product.mapper.ReportRecordCropMapper;
import com.cnatii.mom.product.service.ReportRecordCropService;
import com.cnatii.mom.product.vo.input.ReportRecordCropPutVo;
import com.cnatii.mom.product.vo.input.ReportRecordForPCPostVo;
import com.cnatii.mom.product.vo.output.ReportRecordCropGetVo;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import com.cnatii.mom.product.vo.query.ReportGroupQueryVo;
import com.cnatii.mom.product.vo.query.ReportRecordCropQueryVo;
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
import java.util.List;

/**
 * <p>
 * 配套线外报工记录表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/report-record-crop")
@Tag(name = "配套线外报工记录表")
public class ReportRecordCropController {

    private final ReportRecordCropBiz biz;
    private final ReportRecordCropService recordCropService;

    @Autowired(required = false)
    public ReportRecordCropController(ReportRecordCropBiz biz, ReportRecordCropService recordCropService) {
        this.biz = biz;
        this.recordCropService = recordCropService;
    }

    @PostMapping("/queryReport")
    @Operation(summary = "配套报工明细")
    public RestResult<List<ReportRecordCropGetVo>> queryReport(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {
        //1、信息转换处理
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropMapper.INSTANCE.queryVo2Dto(queryVo);
        // 只查询车缝线外报工的数据
        cropQueryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        //3、查询处理
        PageInfo<ReportRecordCropViewDto> pageInfo = recordCropService.queryReportRecordPage(cropQueryDto);

        List<ReportRecordCropGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) {
            for (ReportRecordCropViewDto dto : pageInfo.getList()) {
                ReportRecordCropGetVo vo = ReportRecordCropMapper.INSTANCE.viewDto2Vo(dto);
                vo.setBtnsStatus(dto.getAuditStatus() == null || dto.getAuditStatus() == 0 ? 0 : 1); // 手动设置 btnsStatus
                getVoList.add(vo);
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        List<TotalVO> totalList = new ArrayList<>(1);
        if (CollUtil.isNotEmpty(getVoList)) {
            totalList.add(TotalVO.builder()
                    .title("报工总计")
                    .number(String.valueOf(getVoList.stream().filter(f -> f.getReportCount() != null).mapToInt(ReportRecordCropGetVo::getReportCount).sum()))
                    .build());
        }
        if (CollUtil.isNotEmpty(getVoList)) {
            totalList.add(TotalVO.builder()
                    .title("款合计")
                    .number(String.valueOf(getVoList.stream().map(ReportRecordCropGetVo::getModelId).distinct().toList().size()))
                    .build());
        }
        if (CollUtil.isNotEmpty(getVoList)) {
            totalList.add(TotalVO.builder()
                    .title("货号合计")
                    .number(String.valueOf(getVoList.stream().map(ReportRecordCropGetVo::getArticleNo).distinct().toList().size()))
                    .build());
        }
        return RestResult.success(getVoList, page, totalList);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除配套线外报工记录表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/create/pc")
    @Operation(summary = "PC-配套报工明细-新增报工")
    @RepeatSubmit
    public RestResult<String> addBGForPC(@RequestBody ReportRecordForPCPostVo vo) {

        Boolean addFlg = recordCropService.addBGForPC(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/create/pcExamine")
    @Operation(summary = "PC-线外报工审核-配套报工明细-新增报工")
    @RepeatSubmit
    public RestResult<String> addBgForPcExamine(@RequestBody ReportRecordForPCPostVo vo) {

        Boolean addFlg = recordCropService.addBgForPcExamine(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/updateNumBGForPC")
    @Operation(summary = "PC-配套报工明细-编辑报工")
    public RestResult<String> updateNumBGForPC(@RequestBody ReportRecordCropPutVo putVo) {

        Boolean addFlg = recordCropService.updateNumBGForPC(putVo);

        return addFlg ? RestResult.success("编辑成功") : RestResult.fail("编辑失败失败");
    }

    @PostMapping("/queryReport/export")
    @Operation(summary = "配套报工明细导出")
    public void queryReportExport(@RequestBody @Valid ReportRecordCropQueryVo queryVo, HttpServletResponse response) {
        //1、信息转换处理
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropMapper.INSTANCE.queryVo2Dto(queryVo);
        // 只查询车缝线外报工的数据
        cropQueryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        //3、查询处理
        recordCropService.queryReportRecordPageExport(cropQueryDto, response);

    }


    /**
     * 配套生产报工审核列表(双周日计划数量)
     * @param params
     */
    @PostMapping("/cropProduceToExamine")
    @Operation(summary = "配套生产报工审核列表")
    public RestResult<List<JSONObject>> cropProduceToExamine(@RequestBody String params) {
        //3、查询处理
      return recordCropService.cropProduceToExamine(params);
    }


    /**
     * 配套生产报工审核列表导出
     *
     * @param params   参数
     * @param response 响应
     * @author lifuhao
     * @date 2025/07/01 09:44:11
     */
    @PostMapping("/cropProduceToExamineExport")
    @Operation(summary = "配套生产报工审核列表导出")
    public void cropProduceToExamineExport(@RequestBody String params, HttpServletResponse response) {
        recordCropService.cropProduceToExamineExport(params, response);
    }


    /**
     * 审核工序明细列表数据
     * @param params
     */
    @PostMapping("/examineProcessDetailTitle")
    @Operation(summary = "审核工序明细列表数据-表头")
    public RestResult<JSONObject> examineProcessDetailTitle(@RequestBody String params) {
        //3、查询处理
        return recordCropService.examineProcessDetailTitle(params);
    }

    /**
     * 审核工序明细列表数据
     * @param params
     */
    @PostMapping("/examineProcessDetailList")
    @Operation(summary = "审核工序明细列表数据")
    public RestResult<List<JSONObject>> examineProcessDetailList(@RequestBody String params) {
        //3、查询处理
        return recordCropService.examineProcessDetailList(params);
    }



    /**
     * 审核工序明细列表数据
     * @param params
     */
    @PostMapping("/examineProcessNextId")
    @Operation(summary = "审核工序顺序号报工数据")
    public RestResult<String> examineProcessNextId(@RequestBody String params) {
        //3、查询处理
        Boolean examinFlag = recordCropService.examineProcessNextId(params);

        return examinFlag ? RestResult.success("审核成功") : RestResult.fail("审核失败");

    }

    /**
     * 审核配套报工记录状态
     * @param vo 前端传入的审核参数（如报工ID、审核状态等）
     * @return 审核结果
     */
    @PostMapping("/audit")
    @Operation(summary = "PC-配套报工明细-状态审核")
    @RepeatSubmit
    public RestResult<String> auditReportRecord(@RequestBody ReportRecordForPCPostVo vo) {
        Boolean auditFlag = recordCropService.auditReportRecord(vo);

        return auditFlag ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PostMapping({"/batchPass"})
    @Operation(summary = "配套线外报工批量通过")
    public RestResult<String> batchPass(@RequestBody @Valid ReportRecordCropPutVo putVo) {

        Boolean passFlg = recordCropService.batchPass(putVo);

        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping({"/batchReject"})
    @Operation(summary = "配套线外报工批量驳回")
    public RestResult<String> batchReject(@RequestBody @Valid ReportRecordCropPutVo putVo) {

        Boolean passFlg = recordCropService.batchReject(putVo);

        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping({"/pass"})
    @Operation(summary = "配套线外报工批量通过")
    public RestResult<String> pass(@RequestBody @Valid ReportRecordCropPutVo putVo) {
        putVo.setIdList(List.of(putVo.getId()));
        Boolean passFlg = recordCropService.batchPass(putVo);

        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping({"/reject"})
    @Operation(summary = "配套线外报工驳回")
    public RestResult<String> reject(@RequestBody @Valid ReportRecordCropPutVo putVo) {
        putVo.setIdList(List.of(putVo.getId()));
        Boolean passFlg = recordCropService.batchReject(putVo);

        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }



    /**
     * 分页查询报工汇总表列表
     *
     * @param queryVo 查询报工汇总表vo
     * @return 报工汇总表列表
     */
    @PostMapping({"/outPutPage"})
    @Operation(summary = "配套产量上报（新）-列表")
    public RestResult<List<ReportYieldGetVo>> outputPage(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {
        //1、信息转换处理
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropMapper.INSTANCE.queryVo2Dto(queryVo);

        //3、查询处理
        PageInfo<ReportYieldGetVo> pageInfo = recordCropService.outPutPage(cropQueryDto);

        List<ReportYieldGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) {
            getVoList = pageInfo.getList();
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     *  配套报工审核-新增报工-数据初始化
     *
     * @param queryVo 查询报工汇总表vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/cropReportReviewAdd")
    @Operation(summary = "配套报工审核-新增报工-数据初始化")
    public RestResult<String> cropReportReviewAdd(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {
        //1、信息转换处理
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropMapper.INSTANCE.queryVo2Dto(queryVo);

        //3、查询处理
         Boolean addFlag =recordCropService.cropReportReviewAdd(cropQueryDto);

        return addFlag ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     *  未齐套报工数据
     *
     * @param queryVo 查询报工汇总表vo
     * @return {@link RestResult }<{@link List }<{@link ReportRecordCropGetVo }>>
     */
    @PostMapping({"/unfinishedRecordCrop"})
    @Operation(summary = "未齐套报工数据")
    public RestResult<List<JSONObject>> unfinishedRecordCrop(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {
        // 1、信息转换处理
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropMapper.INSTANCE.queryVo2Dto(queryVo);

        //3、查询处理
        List<JSONObject> getVoList = recordCropService.unfinishedRecordCrop(cropQueryDto);

        return RestResult.success(getVoList);
    }


}
