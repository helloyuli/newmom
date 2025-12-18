package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.Supplier;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataSupplierAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSupplierModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 供应商信息维护 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
public interface DataSupplierBiz extends IService<Supplier> {

    /**
     * 新增供应商信息维护信息
     *
     * @param addDataSupplierDto 新增供应商信息维护信息
     * @return 新增供应商信息维护信息
     */
    Boolean add(DataSupplierAddDto addDataSupplierDto);


    /**
     * 批量新增供应商信息维护信息
     *
     * @param addDataSupplierDtoList 批量新增供应商信息维护信息
     * @return 批量新增供应商信息维护信息
     */
    Boolean batchAdd(List<DataSupplierAddDto> addDataSupplierDtoList);


    /**
     * 更新供应商信息维护信息
     *
     * @param modifyDataSupplierDto 更新供应商信息维护信息
     * @return 更新供应商信息维护信息
     */
    Boolean update(DataSupplierModifyDto modifyDataSupplierDto);


    /**
     * 删除供应商信息维护信息
     *
     * @param id 供应商信息维护Id
     * @return 删除供应商信息维护信息
     */
    Boolean delete(String id);


    /**
     * 根据供应商信息维护ID查询供应商信息维护信息
     *
     * @param id 供应商信息维护ID
     * @return 根据供应商信息维护ID查询供应商信息维护信息
     */
    Supplier queryById(String id);


    /**
     * 根据条件查询供应商信息维护 信息
     *
     * @param queryDataSupplierDto 查询供应商信息维护dto
     * @return 供应商信息维护 信息
     */
    Supplier queryByModel(DataSupplierQueryDto queryDataSupplierDto);


    /**
     * 查询供应商信息维护列表（不分页）
     *
     * @param queryDataSupplierDto 查询供应商信息维护dto
     * @return 供应商信息维护列表
     */
    List<Supplier> queryList(DataSupplierQueryDto queryDataSupplierDto);


    /**
     * 分页查询供应商信息维护列表
     *
     * @param queryDataSupplierDto 查询供应商信息维护dto
     * @return 供应商信息维护列表
     */
    PageInfo<DataSupplierViewDto> queryDataSupplierPage(DataSupplierQueryDto queryDataSupplierDto);

}
