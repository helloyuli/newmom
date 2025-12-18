package com.cnatii.mom.product.service;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupCheckViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import com.cnatii.mom.product.vo.query.ReportRecordMoreQueryVoV2;
import com.cnatii.mom.product.vo.query.ReportRecordQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
public interface ReportRecordService {
    /**
     * @param queryDto
     * @return
     */
    List<MatingStatisticViewDto> matingStatistic(MatingStatisticQueryDto queryDto);

    List<ReportRecordViewDto> listByReportGroupId(String reportGroupId);


    PageInfo<ReportRecordViewDto> queryReportRecordPage(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 导出报工记录
     *
     * @param queryVo
     * @param response
     */
    void exportReport(ReportRecordQueryDto queryVo, HttpServletResponse response);

    List<ReportRecordViewDto> listDetail(ReportRecordQueryDto queryReportRecordDto);

    Boolean addFenBao(ReportRecordFenbaoPostVo vo);



    Boolean addCrop(ReportRecordAddDto addReportRecordDto);


    List<ReportRecordViewDto> queryListProcess(ReportRecordQueryDto queryReportRecordDto);


    Boolean addBianHao(ReportRecordBagPostVoV2 vo);

    Boolean taAddBianHao(ReportRecordBianHaoPostVo vo);

    /**
     * 同步线外任务报工
     *
     * @param localDate
     * @return
     */
    Boolean reportRecordAddSummary(LocalDate localDate);

    /**
     * 车缝线外报工提交
     *
     * @param vo vo
     * @return {@link Boolean }
     */
    Boolean hangerReportAdd(ReportRecordBagPostVoV2 vo);

    /**
     * 线外报工派工工序报工提交
     * @param vo
     * @return
     */
    Boolean hangerDispatchReportAdd( ReportRecordBagPostVoV3 vo);

    List<BaoGongGetVo> queryHangerProcessList(ReportRecordMoreQueryVoV2 vo);

    List<InstructFormPrintViewDto> queryPrintListOther(ReportRecordQueryDto dto);

    List<InstructFormPrintViewDto> queryPrintBianHaoList(ReportRecordQueryDto queryReportRecordDto);

    Boolean addCropBatch(List<ReportRecordAddDto> list);

    PageInfo<ReportRecordBHGetVo> queryPageBianHao(ReportRecordQueryDto queryReportRecordDto);

    PageInfo<ReportRecordGetVo> queryPageTaBianHao(ReportRecordQueryDto queryReportRecordDto);

    PageInfo<ReportRecordBHGetVo> queryPageHanger(ReportRecordQueryDto queryReportRecordDto);

    PageInfo<ObjectNode> queryReportRecordListByType(ReportRecordQueryDto recordQueryDto, ObjectNode mergeNode);

    DynamicTableTitleVo queryReportRecordListByTypeTableTitle(ReportRecordQueryVo queryVo);

    PageInfo<InstructFormPrintViewDto> queryPageProcess(ReportRecordQueryDto queryReportRecordDto);

    List<ReportRecordViewDto> queryPageProcessDetail(ReportRecordQueryDto queryReportRecordDto);

    Boolean addBGForPC(ReportRecordForPCPostVo vo);

    /**
     * 编号报工->表头
     *
     * @param queryReportRecordDto
     * @return
     */
    DynamicTableTitleVo queryReportRecordTableTitle(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 查询编号报工详情数据
     *
     * @param queryReportRecordDto
     * @return
     */
    List<ObjectNode> queryReportRecordDetail(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 查询编号报工报表列表数据
     *
     * @param queryReportRecordDto
     * @param mergeNode
     * @return
     */
    PageInfo<ObjectNode> queryReportRecord(ReportRecordQueryDto queryReportRecordDto, ObjectNode mergeNode);

    /**
     * 导出编号报工列表
     *
     * @param queryReportRecordDto
     * @param response
     */
    void exportReportRecord(ReportRecordQueryDto queryReportRecordDto, HttpServletResponse response);

    void queryReportExport(ReportRecordQueryDto queryReportRecordDto, HttpServletResponse response);


    /**
     * @Description: 编号报工明细表-裁片维度
     * @Author: sxm
     * @Date: 2024/7/17 9:31
     */
    PageInfo<ReportRecordViewDto> queryReportRecordGroupByPart(ReportRecordQueryDto queryReportRecordDto, JSONObject totalJb,List<TotalVO> totalNum);

    void exportReportRecordGroupByPart(ReportRecordQueryDto queryReportRecordDto, HttpServletResponse response);


    /**
     * 查询当天车缝线外报工明细
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordBHGetVo }>
     */
    List<ReportRecordBHGetVo> queryTodayOutLineReportRecord(ReportRecordQueryDto queryDto);

    /**
     * 提交配片报工
     *
     * @param addDto 添加dto
     */
    void submitPartFitting(ReportRecordAddDto addDto);

    /**
     * 查询报工记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    List<ReportRecordViewDto> queryReportList(ReportRecordQueryDto queryDto);

    /**
     * 删除报工记录
     *
     * @param id id
     * @return {@link Boolean }
     */
    Boolean delete(String id);
    /**
     * 查询报工记录
     *
     * @param queryDto
     * @return {@link Boolean }
     */
    List<ReportGroupCheckViewDto> queryGroupVsTotalCheck(ReportRecordQueryDto queryDto);

    PageInfo<ReportRecordViewDto> queryReportRecordDetailPage(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 删除报工数据
     * @param id
     * @return
     */
    Boolean deleteById(String id);

    /**
     * 批量通过
     * @param putVo
     * @return
     */
    Boolean batchPass(ReportRecordPutVo putVo);

    /**
     * 批量驳回
     * @param putVo
     * @return
     */
    Boolean batchReject(ReportRecordPutVo putVo);


    /**
     * 查询车缝线外报工派工记录
     * @param queryReportRecordDto
     * @return
     */
    DispatchBaoGongGetVo queryDispatchHanger(ReportRecordQueryDto queryReportRecordDto);


    /**
     * 查询车缝线外报工派工明细
     * @param queryReportRecordDto
     * @return
     */
    List<ReportRecordNewGetVo> listDispatchHangerDetail(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 重新提交报工
     * @param recordModifyDto
     * @return
     */
    Boolean resubmit(ReportRecordModifyDto recordModifyDto);

    /**
     * 查询车缝线外报工派工明细
     * @param queryReportRecordDto
     * @return
     */
    PageInfo<ReportRecordNewGetVo> pageDispatchHangerDetail(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 同安查询当天车缝线外报工明细
     * @param queryReportRecordDto
     * @return
     */
    List<ReportRecordNewGetVo> taQueryTodayOutLineReportRecord(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 同安查询车缝线外报工派工记录
     * @param queryReportRecordDto
     * @return
     */
    PageInfo<ReportRecordTaHangerGetVo> taQueryPageHanger(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 同安查询报工记录
     * @param queryReportRecordDto
     * @return
     */
    PageInfo<ReportRecordViewDto> taQueryReportPage(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 同安取消报工
     * @param recordModifyDto
     * @return
     */
    Boolean recordCancel(ReportRecordModifyDto recordModifyDto);

    /**
     * APP-车缝线外报工-报工提交二次校验
     * @param vo
     * @return
     */
    ObjectNode hangerReportPrompt(ReportRecordBagPostVoV2 vo);

    /**
     *  扫码编号查询
     *
     * @param queryReportRecordDto 查询报工记录dto
     * @return {@link List }<{@link InstructFormPrintViewDto }>
     */
    List<InstructFormPrintViewDto> refQueryPrintList(ReportRecordQueryDto queryReportRecordDto);
}
