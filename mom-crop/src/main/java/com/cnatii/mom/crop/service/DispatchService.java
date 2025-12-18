package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropDispatchAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropDispatchModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.crop.vo.output.DispatchListSummaryVo;
import com.cnatii.mom.crop.vo.output.DispatchMsgGetVo;
import com.cnatii.mom.crop.vo.query.DispatchQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 裁片收发 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
public interface DispatchService {
    /**
     * 新增
     *
     * @param addDto
     * @return
     */
    Boolean add(CropDispatchAddDto addDto);

    /**
     * 配套统计
     *
     * @param queryDto
     * @return
     */
    List<MatingStatisticViewDto> matingStatistic(MatingStatisticQueryDto queryDto);

    /**
     * 裁片批量批量外发
     *
     * @param addDtos 生成vo
     * @return 新增结果
     */
    List<DispatchMsgGetVo> batchAdd(List<CropDispatchAddDto> addDtos);

    /**
     * 批量裁片回收
     *
     * @param modifyDtos
     * @return
     */
    Boolean batchUpdate(List<CropDispatchModifyDto> modifyDtos);

    /**
     * 裁片外发数据校验
     *
     * @param addDto 生成vo
     * @return 校验结果
     */
    RestResult<Object> check(CropDispatchAddDto addDto);

    /**
     * 裁片收发统计导出
     *
     * @param queryDispatchDto
     * @param response
     */
    void exportDispatch(CropDispatchQueryDto queryDispatchDto, HttpServletResponse response);

    /**
     * 查询列表汇总统计
     *
     * @param queryDispatchDto
     * @return
     */
    DispatchListSummaryVo queryListSummary(CropDispatchQueryDto queryDispatchDto);

    DynamicTableTitleVo queryDetailTableTitleByDispatch(DispatchQueryVo queryDispatchVo);


    List<Object> queryDetailByDispatch(DispatchQueryVo queryDispatchVo);

    /**
     * 印绣花明细表-报表
     * @param dispatchQueryDto
     * @return
     */
    PageInfo<ObjectNode> queryDispatchReportList(CropDispatchQueryDto dispatchQueryDto,ObjectNode mergeNode);

    /**
     * 查询裁片收发印绣花明细列表
     * @param dispatchQueryDto
     * @return
     */
    List<ObjectNode> queryDispatchReportListDetail(CropDispatchQueryDto dispatchQueryDto);


    DynamicTableTitleVo queryDispatchReportTableTitle(DispatchQueryVo queryDispatchVo);

    List<CropDispatchViewDto> queryList(CropDispatchQueryDto queryDispatchDto);

    PageInfo<CropDispatchViewDto> queryDispatchPage(CropDispatchQueryDto queryDispatchDto);

    /**
     * 更新裁片收发工段
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean updateWorkshop(CropDispatchModifyDto modifyDto);
}
