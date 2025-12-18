package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportViewDto;
import com.cnatii.mom.pdm.vo.output.SeamingReportExportVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportPostVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportAndBarcodeGetVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 缝制报工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SeamingReportService {

    /**
     * 查询缝制报工列表
     * @param querySeamingReportVo
     * @return
     */
    List<SeamingReportAndBarcodeGetVo> querySewReportList(SeamingReportQueryVo querySeamingReportVo);

    /**
     * 提交新增缝制报工
     * @param addDto
     * @return
     */
    Boolean submitCreate(SeamingReportAddDto addDto);

    /**
     * 提交新增缝制报工(同安)
     * @param addDto
     * @return
     */
    Boolean taSubmitCreate(SeamingReportAddDto addDto);

    /**
     * 批量提交新增缝制报工(同安)
     * @param postSeamingReportVo
     * @return
     */
    Boolean taBatchSubmitCreate(SeamingReportAddDto postSeamingReportVo);

    /**
     * 多选勾中批量选择提交新增缝制报工(同安)
     * @param addDto
     * @return
     */
    Boolean taSelectBatchSubmitCreate(SeamingReportAddDto addDto);

    /**
     * 批量审核
     * @param modifyDtoList
     * @return
     */
    Boolean batchExamine(List<SeamingReportModifyDto> modifyDtoList,Boolean syncUserSummary);

    /**
     * 查询报工审核列表
     * @param querySeamingReportVo
     * @return
     */
    List<SeamingReportGetVo> queryReportExamineList(SeamingReportQueryVo querySeamingReportVo);

    /**
     * 查询报工用户记录列表
     * @param querySeamingReportVo
     * @return
     */
    List<SeamingReportGetVo> queryReportRecordList(SeamingReportQueryVo querySeamingReportVo);

    /**
     * 提交指定分配
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/11/29 16:21:14
     */
    Boolean submitSpecifyAllocation(SeamingReportAddDto addDto);


    /**
     * (同安)查询缝制报工列表
     * @param querySeamingReportVo
     * @return
     */
    List<SeamingReportAndBarcodeGetVo> taQueryReportList(SeamingReportQueryVo querySeamingReportVo);

    /**
     * (同安)查询报工用户记录汇总列表
     * @param querySeamingReportVo
     * @return
     */
    List<SeamingReportGetVo> queryReportRecordCountList(SeamingReportQueryVo querySeamingReportVo);

    /**
     * 查询报工用户记录
     * @param querySeamingReportVo
     * @return
     */
    List<SeamingReportGetVo> queryReportPersonName(SeamingReportQueryVo querySeamingReportVo);

    /**
     * 查询报工用户列表
     * @param querySeamingReportVo
     * @return
     */
    List<JSONObject> queryUserList(SeamingReportQueryVo querySeamingReportVo);

    /**
     * 删除报工记录(同安)
     * @param querySeamingReportVo
     * @return
     */
    Boolean taDeleteSeamingReport(SeamingReportQueryVo querySeamingReportVo);

    /**
     * 根据条件查询样衣报工明细
     * @param querySeamingReportDto
     * @return
     */
    PageInfo<SeamingReportViewDto> querySeamingReportDetailPage(SeamingReportQueryDto querySeamingReportDto);

    /**
     * 导出样衣报工明细
     * @param querySeamingReportDto 查询条件
     * @return 导出数据列表
     */
    List<SeamingReportExportVo> exportSeamingReportDetail(SeamingReportQueryDto querySeamingReportDto);
}
