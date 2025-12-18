package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.product.entity.ReportRecord;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
public interface ReportRecordBiz extends IService<ReportRecord> {

    /**
     * 新增报工记录表信息
     *
     * @param addReportRecordDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    Boolean add(ReportRecordAddDto addReportRecordDto);


    /**
     * 批量新增报工记录表信息
     *
     * @param addReportRecordDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    Boolean batchAdd(List<ReportRecordAddDto> addReportRecordDtoList);


    /**
     * 更新报工记录表信息
     *
     * @param modifyReportRecordDto 更新报工记录表信息
     * @return 更新报工记录表信息
     */
    Boolean update(ReportRecordModifyDto modifyReportRecordDto);


    /**
     * 删除报工记录表信息
     *
     * @param id 报工记录表Id
     * @return 删除报工记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    ReportRecord queryById(String id);


    /**
     * 根据条件查询报工记录表 信息
     *
     * @param queryReportRecordDto 查询报工记录表dto
     * @return 报工记录表 信息
     */
    ReportRecord queryByModel(ReportRecordQueryDto queryReportRecordDto);


    /**
     * 查询报工记录表列表（不分页）
     *
     * @param queryReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    List<ReportRecord> queryList(ReportRecordQueryDto queryReportRecordDto);

    List<ReportRecord> querySomeColumnList(ReportRecordQueryDto queryDto);

    /**
     * 根据条件查询报工数量并按照工序代码分组
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecord }>
     */
    List<ReportRecord> queryCountByProcessCode(ReportRecordQueryDto queryDto);


    /**
     * 分页查询报工记录表列表
     *
     * @param queryReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    PageInfo<ReportRecordViewDto> queryReportRecordPage(ReportRecordQueryDto queryReportRecordDto);

    List<ReportRecord> groupByData(String date, boolean flag);

    List<ReportRecordViewDto> queryReportRecordPageGroupBH(ReportRecordQueryDto queryReportRecordDto);

    PageInfo<ReportRecordViewDto> queryRecordPageGroupBHOne(ReportRecordQueryDto queryReportRecordDto);

    List<ReportRecord> queryGroup(ReportRecordQueryDto recordQueryDto);

    PageInfo<ReportRecordViewDto> queryPageGroupOne(ReportRecordQueryDto queryReportRecordDto);

    List<ReportRecord> queryPageGroupTwo(ReportRecordQueryDto cropQueryDto);

    PageInfo<ReportRecordViewDto> queryReportRecordGroupByPart(ReportRecordQueryDto queryReportRecordDto);

    List<ReportRecordViewDto> queryReportRecordListGroupByPart(ReportRecordQueryDto queryReportRecordDto);

    /**
     * 按款查询报工总计
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    List<ReportRecordViewDto> querySumCountByModelId(ReportRecordQueryDto queryDto);


    /**
     * 查询指定工序报工总计
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordViewDto }
     */
    ReportRecordViewDto querySumCountByProcess(ReportRecordQueryDto queryDto);
}
