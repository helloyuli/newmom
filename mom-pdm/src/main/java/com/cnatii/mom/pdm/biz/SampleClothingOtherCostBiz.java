package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SampleClothingOtherCost;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingOtherCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingOtherCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingOtherCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingOtherCostViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣核算-其他成本 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
public interface SampleClothingOtherCostBiz extends IService<SampleClothingOtherCost> {

    /**
     * 新增样衣核算-其他成本信息
     *
     * @param addSampleClothingOtherCostDto 新增样衣核算-其他成本信息
     * @return 新增样衣核算-其他成本信息
     */
    Boolean add(SampleClothingOtherCostAddDto addSampleClothingOtherCostDto);


    /**
     * 批量新增样衣核算-其他成本信息
     *
     * @param addSampleClothingOtherCostDtoList 批量新增样衣核算-其他成本信息
     * @return 批量新增样衣核算-其他成本信息
     */
    Boolean batchAdd(List<SampleClothingOtherCostAddDto> addSampleClothingOtherCostDtoList);


    /**
     * 更新样衣核算-其他成本信息
     *
     * @param modifySampleClothingOtherCostDto 更新样衣核算-其他成本信息
     * @return 更新样衣核算-其他成本信息
     */
    Boolean update(SampleClothingOtherCostModifyDto modifySampleClothingOtherCostDto);


    /**
     * 删除样衣核算-其他成本信息
     *
     * @param id 样衣核算-其他成本Id
     * @return 删除样衣核算-其他成本信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣核算-其他成本ID查询样衣核算-其他成本信息
     *
     * @param id 样衣核算-其他成本ID
     * @return 根据样衣核算-其他成本ID查询样衣核算-其他成本信息
     */
    SampleClothingOtherCost queryById(String id);


    /**
     * 根据条件查询样衣核算-其他成本 信息
     *
     * @param querySampleClothingOtherCostDto 查询样衣核算-其他成本dto
     * @return 样衣核算-其他成本 信息
     */
    SampleClothingOtherCost queryByModel(SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto);


    /**
     * 查询样衣核算-其他成本列表（不分页）
     *
     * @param querySampleClothingOtherCostDto 查询样衣核算-其他成本dto
     * @return 样衣核算-其他成本列表
     */
    List<SampleClothingOtherCost> queryList(SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto);


    /**
     * 分页查询样衣核算-其他成本列表
     *
     * @param querySampleClothingOtherCostDto 查询样衣核算-其他成本dto
     * @return 样衣核算-其他成本列表
     */
    PageInfo<SampleClothingOtherCostViewDto> querySampleClothingOtherCostPage(SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto);

}
