package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ReportGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.product.entity.ReportGroup;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 报工汇总表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
public interface ReportGroupBiz extends IService<ReportGroup> {

    /**
     * 新增报工汇总表信息
     *
     * @param addReportGroupDto 新增报工汇总表信息
     * @return 新增报工汇总表信息
     */
    Boolean add(ReportGroupAddDto addReportGroupDto);


    /**
     * 批量新增报工汇总表信息
     *
     * @param addReportGroupDtoList 批量新增报工汇总表信息
     * @return 批量新增报工汇总表信息
     */
    Boolean batchAdd(List<ReportGroupAddDto> addReportGroupDtoList);


    /**
     * 更新报工汇总表信息
     *
     * @param modifyReportGroupDto 更新报工汇总表信息
     * @return 更新报工汇总表信息
     */
    Boolean update(ReportGroupModifyDto modifyReportGroupDto);


    /**
     * 删除报工汇总表信息
     *
     * @param id 报工汇总表Id
     * @return 删除报工汇总表信息
     */
    Boolean delete(String id);


    /**
     * 根据报工汇总表ID查询报工汇总表信息
     *
     * @param id 报工汇总表ID
     * @return 根据报工汇总表ID查询报工汇总表信息
     */
    ReportGroup queryById(String id);


    /**
     * 根据条件查询报工汇总表 信息
     *
     * @param queryReportGroupDto 查询报工汇总表dto
     * @return 报工汇总表 信息
     */
    ReportGroup queryByModel(ReportGroupQueryDto queryReportGroupDto);


    /**
     * 查询报工汇总表列表（不分页）
     *
     * @param queryReportGroupDto 查询报工汇总表dto
     * @return 报工汇总表列表
     */
    List<ReportGroup> queryList(ReportGroupQueryDto queryReportGroupDto);


    /**
     * 分页查询报工汇总表列表
     *
     * @param queryReportGroupDto 查询报工汇总表dto
     * @return 报工汇总表列表
     */
    PageInfo<ReportGroupViewDto> queryReportGroupPage(ReportGroupQueryDto queryReportGroupDto);

    Boolean updateStatus(List<String> classAuditIdList, Byte status);

    PageInfo<ReportGroupViewDto> queryReportGroupPageByGroup(ReportGroupQueryDto queryReportGroupDto);

    Long queryCount(ReportGroupQueryDto queryReportGroupDto);

    PageInfo<ReportGroupViewDto> queryByGroupUser(ReportGroupQueryDto queryDto);

    List<ReportGroup> groupByModel(ReportGroupQueryDto groupQueryDto);

    PageInfo<ReportGroupViewDto> queryReportAuditPage(ReportGroupQueryDto queryReportGroupDto);
}
