package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.LineUsageAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageViewDto;
import com.cnatii.mom.product.entity.LineUsage;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线用量 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
public interface LineUsageBiz extends IService<LineUsage> {

    /**
     * 新增线用量信息
     *
     * @param addLineUsageDto 新增线用量信息
     * @return 新增线用量信息
     */
    Boolean add(LineUsageAddDto addLineUsageDto);


    /**
     * 批量新增线用量信息
     *
     * @param addLineUsageDtoList 批量新增线用量信息
     * @return 批量新增线用量信息
     */
    Boolean batchAdd(List<LineUsageAddDto> addLineUsageDtoList);


    /**
     * 更新线用量信息
     *
     * @param modifyLineUsageDto 更新线用量信息
     * @return 更新线用量信息
     */
    Boolean update(LineUsageModifyDto modifyLineUsageDto);


    /**
     * 删除线用量信息
     *
     * @param id 线用量Id
     * @return 删除线用量信息
     */
    Boolean delete(String id);


    /**
     * 根据线用量ID查询线用量信息
     *
     * @param id 线用量ID
     * @return 根据线用量ID查询线用量信息
     */
    LineUsage queryById(String id);


    /**
     * 根据条件查询线用量 信息
     *
     * @param queryLineUsageDto 查询线用量dto
     * @return 线用量 信息
     */
    LineUsage queryByModel(LineUsageQueryDto queryLineUsageDto);


    /**
     * 查询线用量列表（不分页）
     *
     * @param queryLineUsageDto 查询线用量dto
     * @return 线用量列表
     */
    List<LineUsage> queryList(LineUsageQueryDto queryLineUsageDto);


    /**
     * 分页查询线用量列表
     *
     * @param queryLineUsageDto 查询线用量dto
     * @return 线用量列表
     */
    PageInfo<LineUsageViewDto> queryLineUsagePage(LineUsageQueryDto queryLineUsageDto);


}
