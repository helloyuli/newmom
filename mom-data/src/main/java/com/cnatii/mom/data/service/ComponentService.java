package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataComponentAddDto;
import com.cnatii.mom.common.data.dto.modify.DataComponentModifyDto;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 部件 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface ComponentService {


    Boolean createComponent(DataComponentAddDto addDto);


    Boolean modifyComponent(DataComponentModifyDto modifyDto);


    /**
     * 列表查询部件
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataComponentViewDto}>
     */
    List<DataComponentViewDto> queryList(DataComponentQueryDto queryDto);

    /**
     * 分页查询部件
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataComponentViewDto}>
     */
    PageInfo<DataComponentViewDto> queryPage(DataComponentQueryDto queryDto);
}
