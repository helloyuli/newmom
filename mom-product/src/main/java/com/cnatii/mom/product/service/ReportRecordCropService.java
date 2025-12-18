package com.cnatii.mom.product.service;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import com.cnatii.mom.product.vo.input.ReportRecordBagPostVoV2;
import com.cnatii.mom.product.vo.input.ReportRecordCropPutVo;
import com.cnatii.mom.product.vo.input.ReportRecordForPCPostVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ReportRecordCropQueryVo;
import com.cnatii.mom.product.vo.query.ReportRecordMoreQueryVoV2;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 配套线外报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
public interface ReportRecordCropService {

    List<InstructFormPrintViewDto> queryPrintList(ReportRecordQueryDto dto);

    List<BaoGongGetVo> queryProcessList(ReportRecordMoreQueryVoV2 vo);

    Boolean add(ReportRecordBagPostVoV2 vo);


    PageInfo<ReportRecordPTGetVo> queryPage(ReportRecordCropQueryDto queryDto);

    PageInfo<ReportRecordCropViewDto> queryReportRecordPage(ReportRecordCropQueryDto cropQueryDto);

    Boolean addBGForPC(ReportRecordForPCPostVo vo);

    void queryReportRecordPageExport(ReportRecordCropQueryDto cropQueryDto, HttpServletResponse response);

    /**
     * 配套生产报工审核列表(查询领裁顺序号)
     *
     * @param params
     * @return
     */
    RestResult<List<JSONObject>> cropProduceToExamine(String params);

    /**
     * 配套报工工序审核列表(查询审核明细)
     *
     * @param params
     * @return
     */
    RestResult<List<JSONObject>> examineProcessDetailList(String params);

    /**
     * 配套报工工序审核列表(查询审核明细)-表头
     *
     * @param params
     * @return
     */
    RestResult<JSONObject> examineProcessDetailTitle(String params);

    /**
     * 配套报工工序审核列表(查询审核明细)-下一领裁顺序号
     *
     * @param params
     * @return
     */
    Boolean examineProcessNextId(String params);


    /**
     * 配套报工工序审核列表(查询审核明细)-下一领裁顺序号
     *
     * @param localDateList
     * @return
     */
    String examineProcessByDateList(List<LocalDate> localDateList);

    /**
     * 审核配套报工记录
     *
     * @param vo 审核参数
     * @return 是否审核成功
     */
    Boolean auditReportRecord(ReportRecordForPCPostVo vo);

    /**
     * 关联包及工序查询
     *
     * @param vo 审核参数
     * @return
     */
    CombinedPrintProcessVO getCombinedPrintProcess(@Valid String printId, @Valid ReportRecordMoreQueryVoV2 vo);


    /**
     * 配套报工查询
     *
     * @param queryDto 审核参数
     * @return
     */
    PageInfo<ReportRecordPTGetVo> queryNewPage(ReportRecordCropQueryDto queryDto);

    /**
     * 删除我的报工
     *
     * @param id 审核参数
     * @return
     */
    Boolean delete(String id);


    /**
     * 配套生产报工审核列表导出
     *
     * @param params   参数
     * @param response 响应
     * @author lifuhao
     * @date 2025/07/01 09:43:02
     */
    void cropProduceToExamineExport(String params, HttpServletResponse response);

    /**
     * APP-仓库线外报工顺序号查询
     *
     * @param queryVo 查询vo
     * @return {@link List }<{@link ReportRecordCkxwGetVo }>
     * @author lifuhao
     * @date 2025/08/13 10:22:58
     */
    List<ReportRecordCkxwGetVo> warehouseOfflineReporQuery(ReportRecordCropQueryVo queryVo);

    /**
     * APP-仓库线外报工-提交
     *
     * @param queryVo 查询vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/08/14 16:25:41
     */
    Boolean warehouseOfflineReporCreate(ReportRecordCropQueryVo queryVo);

    Boolean batchPass(ReportRecordCropPutVo putVo);

    Boolean batchReject(ReportRecordCropPutVo putVo);

    /**
     * 编辑报工成功
     *
     * @param putVo
     * @return
     */
    Boolean updateNumBGForPC(ReportRecordCropPutVo putVo);

    Boolean addBgForPcExamine(ReportRecordForPCPostVo vo);

    /**
     *  配套报工查询
     *
     * @param cropQueryDto 查询
     * @return {@link PageInfo }<{@link ReportYieldGetVo }>
     */
    PageInfo<ReportYieldGetVo> outPutPage(ReportRecordCropQueryDto cropQueryDto);

    /**
     *  配套报工审核-新增报工-数据初始化
     *
     * @param cropQueryDto 查询
     * @return {@link Boolean }
     */
    Boolean cropReportReviewAdd(ReportRecordCropQueryDto cropQueryDto);

    /**
     *  配套报工审核-未完成报工
     *
     * @param cropQueryDto 查询
     * @return {@link List }<{@link ReportRecordCropGetVo }>
     */
    List<JSONObject> unfinishedRecordCrop(ReportRecordCropQueryDto cropQueryDto);
}
