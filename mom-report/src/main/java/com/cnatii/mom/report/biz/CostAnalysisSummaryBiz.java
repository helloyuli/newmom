package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.CostAnalysisSummary;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.CostAnalysisSummaryAddDto;
import com.cnatii.mom.common.report.dto.modify.CostAnalysisSummaryModifyDto;
import com.cnatii.mom.common.report.dto.query.CostAnalysisSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.CostAnalysisSummaryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 成本分析汇总表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
public interface CostAnalysisSummaryBiz extends IService<CostAnalysisSummary> {

    /**
     * 新增成本分析汇总表信息
     *
     * @param addCostAnalysisSummaryDto 新增成本分析汇总表信息
     * @return 新增成本分析汇总表信息
     */
    Boolean add(CostAnalysisSummaryAddDto addCostAnalysisSummaryDto);


    /**
     * 批量新增成本分析汇总表信息
     *
     * @param addCostAnalysisSummaryDtoList 批量新增成本分析汇总表信息
     * @return 批量新增成本分析汇总表信息
     */
    Boolean batchAdd(List<CostAnalysisSummaryAddDto> addCostAnalysisSummaryDtoList);


    /**
     * 更新成本分析汇总表信息
     *
     * @param modifyCostAnalysisSummaryDto 更新成本分析汇总表信息
     * @return 更新成本分析汇总表信息
     */
    Boolean update(CostAnalysisSummaryModifyDto modifyCostAnalysisSummaryDto);


    /**
     * 删除成本分析汇总表信息
     *
     * @param id 成本分析汇总表Id
     * @return 删除成本分析汇总表信息
     */
    Boolean delete(String id);


    /**
     * 根据成本分析汇总表ID查询成本分析汇总表信息
     *
     * @param id 成本分析汇总表ID
     * @return 根据成本分析汇总表ID查询成本分析汇总表信息
     */
    CostAnalysisSummary queryById(String id);


    /**
     * 根据条件查询成本分析汇总表 信息
     *
     * @param queryCostAnalysisSummaryDto 查询成本分析汇总表dto
     * @return 成本分析汇总表 信息
     */
    CostAnalysisSummary queryByModel(CostAnalysisSummaryQueryDto queryCostAnalysisSummaryDto);


    /**
     * 查询成本分析汇总表列表（不分页）
     *
     * @param queryCostAnalysisSummaryDto 查询成本分析汇总表dto
     * @return 成本分析汇总表列表
     */
    List<CostAnalysisSummary> queryList(CostAnalysisSummaryQueryDto queryCostAnalysisSummaryDto);


    /**
     * 分页查询成本分析汇总表列表
     *
     * @param queryCostAnalysisSummaryDto 查询成本分析汇总表dto
     * @return 成本分析汇总表列表
     */
    PageInfo<CostAnalysisSummaryViewDto> queryCostAnalysisSummaryPage(CostAnalysisSummaryQueryDto queryCostAnalysisSummaryDto);

}
