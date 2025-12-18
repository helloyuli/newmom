package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataWorkshopAddDto;
import com.cnatii.mom.common.data.dto.modify.DataWorkshopModifyDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工段表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface WorkshopService {

    /**
     * 列表查询工段
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataWorkshopViewDto}>
     */
    List<DataWorkshopViewDto> queryList(DataWorkshopQueryDto queryDto);


    /**
     * 分页查询工段
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataWorkshopViewDto}>
     */
    PageInfo<DataWorkshopViewDto> queryPage(DataWorkshopQueryDto queryDto);

    /**
     * 新增工段信息
     *
     * @param addDto
     * @return
     */
    Boolean add(DataWorkshopAddDto addDto);

    /**
     * 更新工段信息
     *
     * @param modifyDto
     * @return
     */
    Boolean update(DataWorkshopModifyDto modifyDto);
}
