package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.PurchaseUnit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.PurchaseUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.PurchaseUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.PurchaseUnitViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 计量单位采购单位关联表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
public interface PurchaseUnitBiz extends IService<PurchaseUnit> {

    /**
     * 新增计量单位采购单位关联表信息
     *
     * @param addPurchaseUnitDto 新增计量单位采购单位关联表信息
     * @return 新增计量单位采购单位关联表信息
     */
    Boolean add(PurchaseUnitAddDto addPurchaseUnitDto);


    /**
     * 批量新增计量单位采购单位关联表信息
     *
     * @param addPurchaseUnitDtoList 批量新增计量单位采购单位关联表信息
     * @return 批量新增计量单位采购单位关联表信息
     */
    Boolean batchAdd(List<PurchaseUnitAddDto> addPurchaseUnitDtoList);


    /**
     * 更新计量单位采购单位关联表信息
     *
     * @param modifyPurchaseUnitDto 更新计量单位采购单位关联表信息
     * @return 更新计量单位采购单位关联表信息
     */
    Boolean update(PurchaseUnitModifyDto modifyPurchaseUnitDto);


    /**
     * 删除计量单位采购单位关联表信息
     *
     * @param id 计量单位采购单位关联表Id
     * @return 删除计量单位采购单位关联表信息
     */
    Boolean delete(String id);


    /**
     * 根据计量单位采购单位关联表ID查询计量单位采购单位关联表信息
     *
     * @param id 计量单位采购单位关联表ID
     * @return 根据计量单位采购单位关联表ID查询计量单位采购单位关联表信息
     */
    PurchaseUnit queryById(String id);


    /**
     * 根据条件查询计量单位采购单位关联表 信息
     *
     * @param queryPurchaseUnitDto 查询计量单位采购单位关联表dto
     * @return 计量单位采购单位关联表 信息
     */
    PurchaseUnit queryByModel(PurchaseUnitQueryDto queryPurchaseUnitDto);


    /**
     * 查询计量单位采购单位关联表列表（不分页）
     *
     * @param queryPurchaseUnitDto 查询计量单位采购单位关联表dto
     * @return 计量单位采购单位关联表列表
     */
    List<PurchaseUnit> queryList(PurchaseUnitQueryDto queryPurchaseUnitDto);


    /**
     * 分页查询计量单位采购单位关联表列表
     *
     * @param queryPurchaseUnitDto 查询计量单位采购单位关联表dto
     * @return 计量单位采购单位关联表列表
     */
    PageInfo<PurchaseUnitViewDto> queryPurchaseUnitPage(PurchaseUnitQueryDto queryPurchaseUnitDto);

}
