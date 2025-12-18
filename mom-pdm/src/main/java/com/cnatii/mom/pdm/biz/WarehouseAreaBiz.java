package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseAreaViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 库区维护表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WarehouseAreaBiz extends IService<WarehouseArea> {

    /**
     * 新增库区维护表信息
     *
     * @param addWarehouseAreaDto 新增库区维护表信息
     * @return 新增库区维护表信息
     */
    Boolean add(WarehouseAreaAddDto addWarehouseAreaDto);


    /**
     * 批量新增库区维护表信息
     *
     * @param addWarehouseAreaDtoList 批量新增库区维护表信息
     * @return 批量新增库区维护表信息
     */
    Boolean batchAdd(List<WarehouseAreaAddDto> addWarehouseAreaDtoList);


    /**
     * 更新库区维护表信息
     *
     * @param modifyWarehouseAreaDto 更新库区维护表信息
     * @return 更新库区维护表信息
     */
    Boolean update(WarehouseAreaModifyDto modifyWarehouseAreaDto);


    /**
     * 删除库区维护表信息
     *
     * @param id 库区维护表Id
     * @return 删除库区维护表信息
     */
    Boolean delete(String id);


    /**
     * 根据库区维护表ID查询库区维护表信息
     *
     * @param id 库区维护表ID
     * @return 根据库区维护表ID查询库区维护表信息
     */
    WarehouseArea queryById(String id);


    /**
     * 根据条件查询库区维护表 信息
     *
     * @param queryWarehouseAreaDto 查询库区维护表dto
     * @return 库区维护表 信息
     */
    WarehouseArea queryByModel(WarehouseAreaQueryDto queryWarehouseAreaDto);


    /**
     * 查询库区维护表列表（不分页）
     *
     * @param queryWarehouseAreaDto 查询库区维护表dto
     * @return 库区维护表列表
     */
    List<WarehouseArea> queryList(WarehouseAreaQueryDto queryWarehouseAreaDto);


    /**
     * 分页查询库区维护表列表
     *
     * @param queryWarehouseAreaDto 查询库区维护表dto
     * @return 库区维护表列表
     */
    PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto);

    int totoalCount();
}
