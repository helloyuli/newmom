package com.cnatii.mom.report.service;

import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveOutLineUndoneDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSumViewDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.report.vo.input.*;
import com.cnatii.mom.report.vo.output.YieldApproveGetUndoneVo;
import com.cnatii.mom.report.vo.output.YieldApproveSummaryReportVo;
import com.cnatii.mom.report.vo.query.YieldApproveQueryUndoneVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryReportQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
public interface YieldApproveService {
    /**
     * 自动提交
     */
    void autoCommit();

    /**
     * 获取未报工的数据
     *
     * @return
     */
    PageInfo<YieldApproveGetUndoneVo> getUndoneList(YieldApproveQueryUndoneVo vo);
    /**
     * 获取未报工的数据
     *
     * @return
     */
    List<YieldApproveOutLineUndoneDto> getOutLineUndoneList(YieldApproveQueryUndoneVo vo);

    /**
     * 新增产量上报
     *
     * @param addVo
     * @return
     */
    Boolean addYieldApprove(YieldApproveAddVo addVo);

    /**
     * 复制产量上报
     *
     * @param postVo
     * @return
     */
    Boolean copyYieldApprove(YieldApproveCopyVo postVo);


    /**
     * 分页查询吊挂产量上报数据
     *
     * @param queryDto
     * @return
     */
    PageInfo<YieldApproveViewDto> queryYieldApprovePage(YieldApproveQueryDto queryDto);

    /**
     * 分页查询吊挂产量上报数据
     *
     * @param queryDto
     * @return
     */
    PageInfo<YieldApproveViewDto> queryReportPage(YieldApproveQueryDto queryDto);

    /**
     * 查询吊挂产量上报汇总
     *
     * @param queryDto
     * @return
     */
    List<YieldApproveSummaryReportVo> querySummaryReport(YieldApproveSummaryReportQueryVo queryDto);


    /**
     * 查询吊挂产量上报汇总-APP
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldApproveSummaryReportVo }>
     */
    PageInfo<YieldApproveViewDto> queryAppSummaryReport(YieldApproveQueryDto queryDto);

    /**
     * 查询吊挂产量上报数量
     *
     * @param queryDto
     * @return
     */
    List<YieldApproveViewDto> queryList(YieldApproveQueryDto queryDto);

    /**
     * 审核产量
     *
     * @param vo
     * @return
     */
    void reviewData(YieldApproveModifyStateVo vo);

    /**
     * 修改线内状态
     *
     * @param vo vo
     */
    void modifyInLineState(YieldApproveModifyStateVo vo);

    /**
     * 修改线外状态
     *
     * @param vo vo
     */
    void modifyOutLineState(YieldApproveModifyStateVo vo);

    /**
     * 修改产量
     *
     * @param modifyDto
     * @return
     */
    Boolean updatePresentNum(YieldApprovePutVo modifyDto);

    /**
     * @return
     */
    Object queryLineListAudit();

    /**
     * 根据条件查询产量列表
     *
     * @param queryYieldApproveDto
     * @return
     */
    PageInfo<YieldApproveViewDto> queryListAudit(YieldApproveQueryDto queryYieldApproveDto);

    /**
     * 导出产量上报表
     *
     * @param param
     * @param response
     */
    void exportYieldApprove(YieldApproveQueryDto param, HttpServletResponse response);

    /**
     * 导出产量上报表
     *
     * @param param
     * @param response
     */
    void exportSummaryReport(YieldApproveSummaryReportQueryVo param, HttpServletResponse response);

    /**
     * 车缝线外产量上报分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link YieldApproveViewDto }>
     */
    PageInfo<YieldApproveSumViewDto> queryOutLinePage(YieldApproveQueryDto queryDto);


    /**
     * 车缝线外产量上报导出
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportOutLineApprove(YieldApproveQueryDto queryDto, HttpServletResponse response);


    /**
     * 查询顺序号列表
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray }
     */
    JSONArray queryPrintNextIdList(YieldApproveQueryDto queryDto);


    /**
     * 获取货号列表
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray }
     */
    JSONArray queryArticleNoList(YieldApproveQueryDto queryDto);

    /**
     * 获取顺序号列表(已完成)
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray }
     */
    JSONArray queryFinishPrintNextIdList(YieldApproveQueryDto queryDto);


    /**
     * 批量保存
     *
     * @param addVo 添加vo
     */
    void batchSave(YieldApproveBatchAddVo addVo);

    /**
     *  分页查询吊挂产量上报汇总
     *
     * @param queryParam 查询参数
     * @return {@link List }<{@link YieldApproveSummaryReportVo }>
     */
    PageInfo<YieldApproveSummaryReportVo> querySummaryReportPage(YieldApproveSummaryReportQueryVo queryParam);

    /**
     *  导出线外产量上报
     *
     * @param yieldApproveQueryDto 查询参数
     * @param response 响应
     */
    void exportOutLineReport(YieldApproveQueryDto yieldApproveQueryDto, HttpServletResponse response);

    /**
     *  导出未报工数据
     *
     * @param vo  vo
     * @param response 响应
     */
    void exportUndoneList(YieldApproveQueryUndoneVo vo, HttpServletResponse response);
}
