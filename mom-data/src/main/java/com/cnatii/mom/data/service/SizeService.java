package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 尺码表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface SizeService {
    /**
     * 同步SAP数据
     *
     */
    void syncSap();

    /**
     * 通过主键查询对应的尺码对象
     *
     * @param id id
     * @return {@link DataSizeViewDto}
     */
    DataSizeViewDto querySizeById(String id);


    /**
     * 查询尺码对象列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataSizeViewDto}>
     */
    List<DataSizeViewDto> querySizeList(DataSizeQueryDto queryDto);


    /**
     * 分页查询尺码对象列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataSizeViewDto}>
     */
    PageInfo<DataSizeViewDto> querySizePage(DataSizeQueryDto queryDto);

    /**
     * 查询子集数据
     * @return
     */
    List<DataSizeViewDto> queryTree();

}
