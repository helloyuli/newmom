package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.YieldApproveAddDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.vo.output.YieldApproveSummaryReportVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryReportQueryVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
public interface YieldApproveBiz extends IService<YieldApprove> {


    /**
     * 批量新增吊挂产量上报表信息
     *
     * @param addYieldApproveDtoList 批量新增吊挂产量上报表信息
     * @return 批量新增吊挂产量上报表信息
     */
    Boolean batchAdd(List<YieldApproveAddDto> addYieldApproveDtoList);

    /**
     * 批量新增吊挂产量上报表信息
     *
     * @param addYieldApproveDtoList 批量新增吊挂产量上报表信息
     * @return 批量新增吊挂产量上报表信息
     */
    Boolean batchAddBySpecial(List<YieldApproveAddDto> addYieldApproveDtoList);


    /**
     * 删除吊挂产量上报表信息
     *
     * @param id 吊挂产量上报表Id
     * @return 删除吊挂产量上报表信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂产量上报表ID查询吊挂产量上报表信息
     *
     * @param id 吊挂产量上报表ID
     * @return 根据吊挂产量上报表ID查询吊挂产量上报表信息
     */
    YieldApprove queryById(String id);


    /**
     * 根据条件查询吊挂产量上报表 信息
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表 信息
     */
    YieldApprove queryByModel(YieldApproveQueryDto queryYieldApproveDto);


    /**
     * 查询吊挂产量上报表列表（不分页）
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表列表
     */
    List<YieldApprove> queryList(YieldApproveQueryDto queryYieldApproveDto);


    /**
     * 分页查询吊挂产量上报表列表
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表列表
     */
    PageInfo<YieldApproveViewDto> queryYieldApprovePage(YieldApproveQueryDto queryYieldApproveDto);

    /**
     * 分页查询吊挂产量上报汇总
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表列表
     */
    List<YieldApproveSummaryReportVo> querySummaryReport(YieldApproveSummaryReportQueryVo queryYieldApproveDto);


    /**
     * 分页查询吊挂产量上报汇总
     *
     * @param queryYieldApproveDto 查询吊挂产量上报表dto
     * @return 吊挂产量上报表列表
     */
    PageInfo<YieldApproveSummaryReportVo> querySummaryReportPage(YieldApproveSummaryReportQueryVo queryYieldApproveDto);


    /**
     * 根据款式ID查询每个款的报工汇总
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldApproveViewDto }>
     */
    PageInfo<YieldApproveViewDto> querySumByModelId(YieldApproveQueryDto queryDto);


    /**
     * 按流程代码查询总和
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldApproveViewDto }>
     */
    List<YieldApproveViewDto> querySumByProcessCode(YieldApproveQueryDto queryDto);


    /**
     * 查询没有报工的顺序号
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link Integer }>
     */
    List<YieldApprove> queryNotReportNextId(YieldApproveQueryDto queryDto);
}
