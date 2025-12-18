package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序等级 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface ProcessLevelService {

    /**
     * 查询工序等级列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataProcessLevelViewDto}>
     */
    List<DataProcessLevelViewDto> queryList(DataProcessLevelQueryDto queryDto);


    /**
     * 分页查询工序等级
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataProcessLevelViewDto}>
     */
    PageInfo<DataProcessLevelViewDto> queryPage(DataProcessLevelQueryDto queryDto);
}
