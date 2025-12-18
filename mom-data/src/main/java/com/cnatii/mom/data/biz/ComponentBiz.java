package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataComponentAddDto;
import com.cnatii.mom.common.data.dto.modify.DataComponentModifyDto;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.data.entity.Component;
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
public interface ComponentBiz extends IService<Component> {

    /**
     * 新增部件信息
     *
     * @param addComponentDto 新增部件信息
     * @return 新增部件信息
     */
    Boolean add(DataComponentAddDto addComponentDto);


    /**
     * 批量新增部件信息
     *
     * @param addComponentDtoList 批量新增部件信息
     * @return 批量新增部件信息
     */
    Boolean batchAdd(List<DataComponentAddDto> addComponentDtoList);


    /**
     * 更新部件信息
     *
     * @param modifyComponentDto 更新部件信息
     * @return 更新部件信息
     */
    Boolean update(DataComponentModifyDto modifyComponentDto);


    /**
     * 删除部件信息
     *
     * @param id 部件Id
     * @return 删除部件信息
     */
    Boolean delete(String id);


    /**
     * 根据部件ID查询部件信息
     *
     * @param id 部件ID
     * @return 根据部件ID查询部件信息
     */
    Component queryById(String id);


    /**
     * 根据条件查询部件 信息
     *
     * @param queryComponentDto 查询部件dto
     * @return 部件 信息
     */
    Component queryByModel(DataComponentQueryDto queryComponentDto);


    /**
     * 查询部件列表（不分页）
     *
     * @param queryComponentDto 查询部件dto
     * @return 部件列表
     */
    List<Component> queryList(DataComponentQueryDto queryComponentDto);


    /**
     * 分页查询部件列表
     *
     * @param queryComponentDto 查询部件dto
     * @return 部件列表
     */
    PageInfo<DataComponentViewDto> queryComponentPage(DataComponentQueryDto queryComponentDto);

}
