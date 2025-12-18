package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.MatchingDaySummary;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import com.cnatii.mom.common.report.dto.modify.MatchingDaySummaryModifyDto;
import com.cnatii.mom.common.report.dto.query.MatchingDaySummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.MatchingDaySummaryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 配套日产量报表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
public interface MatchingDaySummaryBiz extends IService<MatchingDaySummary> {

    /**
     * 新增配套日产量报表信息
     *
     * @param addMatchingDaySummaryDto 新增配套日产量报表信息
     * @return 新增配套日产量报表信息
     */
    Boolean add(MatchingDaySummaryAddDto addMatchingDaySummaryDto);


    /**
     * 批量新增配套日产量报表信息
     *
     * @param addMatchingDaySummaryDtoList 批量新增配套日产量报表信息
     * @return 批量新增配套日产量报表信息
     */
    Boolean batchAdd(List<MatchingDaySummaryAddDto> addMatchingDaySummaryDtoList);


    /**
     * 更新配套日产量报表信息
     *
     * @param modifyMatchingDaySummaryDto 更新配套日产量报表信息
     * @return 更新配套日产量报表信息
     */
    Boolean update(MatchingDaySummaryModifyDto modifyMatchingDaySummaryDto);


    /**
     * 删除配套日产量报表信息
     *
     * @param id 配套日产量报表Id
     * @return 删除配套日产量报表信息
     */
    Boolean delete(String id);


    /**
     * 根据配套日产量报表ID查询配套日产量报表信息
     *
     * @param id 配套日产量报表ID
     * @return 根据配套日产量报表ID查询配套日产量报表信息
     */
    MatchingDaySummary queryById(String id);


    /**
     * 根据条件查询配套日产量报表 信息
     *
     * @param queryMatchingDaySummaryDto 查询配套日产量报表dto
     * @return 配套日产量报表 信息
     */
    MatchingDaySummary queryByModel(MatchingDaySummaryQueryDto queryMatchingDaySummaryDto);


    /**
     * 查询配套日产量报表列表（不分页）
     *
     * @param queryMatchingDaySummaryDto 查询配套日产量报表dto
     * @return 配套日产量报表列表
     */
    List<MatchingDaySummary> queryList(MatchingDaySummaryQueryDto queryMatchingDaySummaryDto);


    /**
     * 分页查询配套日产量报表列表
     *
     * @param queryMatchingDaySummaryDto 查询配套日产量报表dto
     * @return 配套日产量报表列表
     */
    PageInfo<MatchingDaySummaryViewDto> queryMatchingDaySummaryPage(MatchingDaySummaryQueryDto queryMatchingDaySummaryDto);

}
