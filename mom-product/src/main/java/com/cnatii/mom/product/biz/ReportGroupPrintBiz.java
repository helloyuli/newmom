package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ReportGroupPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupPrintViewDto;
import com.cnatii.mom.product.entity.ReportGroupPrint;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 报工汇总查询表 服务类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
public interface ReportGroupPrintBiz extends IService<ReportGroupPrint> {

    /**
     * 新增报工汇总查询表信息
     *
     * @param addReportGroupPrintDto 新增报工汇总查询表信息
     * @return 新增报工汇总查询表信息
     */
    Boolean add(ReportGroupPrintAddDto addReportGroupPrintDto);


    /**
     * 批量新增报工汇总查询表信息
     *
     * @param addReportGroupPrintDtoList 批量新增报工汇总查询表信息
     * @return 批量新增报工汇总查询表信息
     */
    Boolean batchAdd(List<ReportGroupPrintAddDto> addReportGroupPrintDtoList);


    /**
     * 更新报工汇总查询表信息
     *
     * @param modifyReportGroupPrintDto 更新报工汇总查询表信息
     * @return 更新报工汇总查询表信息
     */
    Boolean update(ReportGroupPrintModifyDto modifyReportGroupPrintDto);


    /**
     * 删除报工汇总查询表信息
     *
     * @param id 报工汇总查询表Id
     * @return 删除报工汇总查询表信息
     */
    Boolean delete(String id);


    /**
     * 根据报工汇总查询表ID查询报工汇总查询表信息
     *
     * @param id 报工汇总查询表ID
     * @return 根据报工汇总查询表ID查询报工汇总查询表信息
     */
    ReportGroupPrint queryById(String id);


    /**
     * 根据条件查询报工汇总查询表 信息
     *
     * @param queryReportGroupPrintDto 查询报工汇总查询表dto
     * @return 报工汇总查询表 信息
     */
    ReportGroupPrint queryByModel(ReportGroupPrintQueryDto queryReportGroupPrintDto);


    /**
     * 查询报工汇总查询表列表（不分页）
     *
     * @param queryReportGroupPrintDto 查询报工汇总查询表dto
     * @return 报工汇总查询表列表
     */
    List<ReportGroupPrint> queryList(ReportGroupPrintQueryDto queryReportGroupPrintDto);


    /**
     * 分页查询报工汇总查询表列表
     *
     * @param queryReportGroupPrintDto 查询报工汇总查询表dto
     * @return 报工汇总查询表列表
     */
    PageInfo<ReportGroupPrintViewDto> queryReportGroupPrintPage(ReportGroupPrintQueryDto queryReportGroupPrintDto);

    PageInfo<ReportGroupPrintViewDto> queryPageGroupOne(ReportGroupPrintQueryDto printQueryDto);

}
