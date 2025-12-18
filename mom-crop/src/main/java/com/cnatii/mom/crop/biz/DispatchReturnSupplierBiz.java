package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.DispatchReturnSupplier;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.DispatchReturnSupplierAddDto;
import com.cnatii.mom.common.crop.dto.modify.DispatchReturnSupplierModifyDto;
import com.cnatii.mom.common.crop.dto.query.DispatchReturnSupplierQueryDto;
import com.cnatii.mom.common.crop.dto.view.DispatchReturnSupplierViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片验片退供应商 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
public interface DispatchReturnSupplierBiz extends IService<DispatchReturnSupplier> {

    /**
     * 新增裁片验片退供应商信息
     *
     * @param addDispatchReturnSupplierDto 新增裁片验片退供应商信息
     * @return 新增裁片验片退供应商信息
     */
    Boolean add(DispatchReturnSupplierAddDto addDispatchReturnSupplierDto);


    /**
     * 批量新增裁片验片退供应商信息
     *
     * @param addDispatchReturnSupplierDtoList 批量新增裁片验片退供应商信息
     * @return 批量新增裁片验片退供应商信息
     */
    Boolean batchAdd(List<DispatchReturnSupplierAddDto> addDispatchReturnSupplierDtoList);


    /**
     * 更新裁片验片退供应商信息
     *
     * @param modifyDispatchReturnSupplierDto 更新裁片验片退供应商信息
     * @return 更新裁片验片退供应商信息
     */
    Boolean update(DispatchReturnSupplierModifyDto modifyDispatchReturnSupplierDto);


    /**
     * 删除裁片验片退供应商信息
     *
     * @param id 裁片验片退供应商Id
     * @return 删除裁片验片退供应商信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片验片退供应商ID查询裁片验片退供应商信息
     *
     * @param id 裁片验片退供应商ID
     * @return 根据裁片验片退供应商ID查询裁片验片退供应商信息
     */
    DispatchReturnSupplier queryById(String id);


    /**
     * 根据条件查询裁片验片退供应商 信息
     *
     * @param queryDispatchReturnSupplierDto 查询裁片验片退供应商dto
     * @return 裁片验片退供应商 信息
     */
    DispatchReturnSupplier queryByModel(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto);


    /**
     * 查询裁片验片退供应商列表（不分页）
     *
     * @param queryDispatchReturnSupplierDto 查询裁片验片退供应商dto
     * @return 裁片验片退供应商列表
     */
    List<DispatchReturnSupplier> queryList(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto);


    /**
     * 分页查询裁片验片退供应商列表
     *
     * @param queryDispatchReturnSupplierDto 查询裁片验片退供应商dto
     * @return 裁片验片退供应商列表
     */
    PageInfo<DispatchReturnSupplierViewDto> queryDispatchReturnSupplierPage(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto);

}
