package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.ReportRecordFlow;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.ReportRecordFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ReportRecordFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReportRecordFlowViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线外单件流报工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
public interface ReportRecordFlowBiz extends IService<ReportRecordFlow> {

    /**
     * 新增线外单件流报工表信息
     *
     * @param addReportRecordFlowDto 新增线外单件流报工表信息
     * @return 新增线外单件流报工表信息
     */
    Boolean add(ReportRecordFlowAddDto addReportRecordFlowDto);


    /**
     * 批量新增线外单件流报工表信息
     *
     * @param addReportRecordFlowDtoList 批量新增线外单件流报工表信息
     * @return 批量新增线外单件流报工表信息
     */
    Boolean batchAdd(List<ReportRecordFlowAddDto> addReportRecordFlowDtoList);


    /**
     * 更新线外单件流报工表信息
     *
     * @param modifyReportRecordFlowDto 更新线外单件流报工表信息
     * @return 更新线外单件流报工表信息
     */
    Boolean update(ReportRecordFlowModifyDto modifyReportRecordFlowDto);


    /**
     * 删除线外单件流报工表信息
     *
     * @param id 线外单件流报工表Id
     * @return 删除线外单件流报工表信息
     */
    Boolean delete(String id);


    /**
     * 根据线外单件流报工表ID查询线外单件流报工表信息
     *
     * @param id 线外单件流报工表ID
     * @return 根据线外单件流报工表ID查询线外单件流报工表信息
     */
    ReportRecordFlow queryById(String id);


    /**
     * 根据条件查询线外单件流报工表 信息
     *
     * @param queryReportRecordFlowDto 查询线外单件流报工表dto
     * @return 线外单件流报工表 信息
     */
    ReportRecordFlow queryByModel(ReportRecordFlowQueryDto queryReportRecordFlowDto);


    /**
     * 查询线外单件流报工表列表（不分页）
     *
     * @param queryReportRecordFlowDto 查询线外单件流报工表dto
     * @return 线外单件流报工表列表
     */
    List<ReportRecordFlow> queryList(ReportRecordFlowQueryDto queryReportRecordFlowDto);


    /**
     * 分页查询线外单件流报工表列表
     *
     * @param queryReportRecordFlowDto 查询线外单件流报工表dto
     * @return 线外单件流报工表列表
     */
    PageInfo<ReportRecordFlowViewDto> queryReportRecordFlowPage(ReportRecordFlowQueryDto queryReportRecordFlowDto);

    /**
     * 查询当日报工数量
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordFlow }
     */
    ReportRecordFlow queryTodayReportNum(ReportRecordFlowQueryDto queryDto);

    /**
     * 查询对应日期的报工数据
     * @param reportRecordFlowQueryDto
     * @return
     */
    PageInfo<ReportRecordFlowViewDto> queryRecordFlowPageGroup(ReportRecordFlowQueryDto reportRecordFlowQueryDto);

    /**
     * 查询对应货号对应的报工数据
     * @param queryDto
     * @return
     */
    List<ReportRecordFlowViewDto> queryRecordFlowList(ReportRecordFlowQueryDto queryDto);
}
