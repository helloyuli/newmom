package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.LineUsageSummaryAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageSummaryModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageSummaryQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageSummaryViewDto;
import com.cnatii.mom.product.entity.LineUsageSummary;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线用量核算 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
public interface LineUsageSummaryBiz extends IService<LineUsageSummary> {

    /**
     * 新增线用量核算信息
     *
     * @param addLineUsageSummaryDto 新增线用量核算信息
     * @return 新增线用量核算信息
     */
    Boolean add(LineUsageSummaryAddDto addLineUsageSummaryDto);


    /**
     * 批量新增线用量核算信息
     *
     * @param addLineUsageSummaryDtoList 批量新增线用量核算信息
     * @return 批量新增线用量核算信息
     */
    Boolean batchAdd(List<LineUsageSummaryAddDto> addLineUsageSummaryDtoList);


    /**
     * 更新线用量核算信息
     *
     * @param modifyLineUsageSummaryDto 更新线用量核算信息
     * @return 更新线用量核算信息
     */
    Boolean update(LineUsageSummaryModifyDto modifyLineUsageSummaryDto);


    /**
     * 删除线用量核算信息
     *
     * @param id 线用量核算Id
     * @return 删除线用量核算信息
     */
    Boolean delete(String id);


    /**
     * 根据线用量核算ID查询线用量核算信息
     *
     * @param id 线用量核算ID
     * @return 根据线用量核算ID查询线用量核算信息
     */
    LineUsageSummary queryById(String id);


    /**
     * 根据条件查询线用量核算 信息
     *
     * @param queryLineUsageSummaryDto 查询线用量核算dto
     * @return 线用量核算 信息
     */
    LineUsageSummary queryByModel(LineUsageSummaryQueryDto queryLineUsageSummaryDto);


    /**
     * 查询线用量核算列表（不分页）
     *
     * @param queryLineUsageSummaryDto 查询线用量核算dto
     * @return 线用量核算列表
     */
    List<LineUsageSummary> queryList(LineUsageSummaryQueryDto queryLineUsageSummaryDto);


    /**
     * 分页查询线用量核算列表
     *
     * @param queryLineUsageSummaryDto 查询线用量核算dto
     * @return 线用量核算列表
     */
    PageInfo<LineUsageSummaryViewDto> queryLineUsageSummaryPage(LineUsageSummaryQueryDto queryLineUsageSummaryDto);


}
