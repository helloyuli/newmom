package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SampleClothingProduceCost;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingProduceCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingProduceCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProduceCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProduceCostViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣核算-生产成本 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
public interface SampleClothingProduceCostBiz extends IService<SampleClothingProduceCost> {

    /**
     * 新增样衣核算-生产成本信息
     *
     * @param addSampleClothingProduceCostDto 新增样衣核算-生产成本信息
     * @return 新增样衣核算-生产成本信息
     */
    Boolean add(SampleClothingProduceCostAddDto addSampleClothingProduceCostDto);


    /**
     * 批量新增样衣核算-生产成本信息
     *
     * @param addSampleClothingProduceCostDtoList 批量新增样衣核算-生产成本信息
     * @return 批量新增样衣核算-生产成本信息
     */
    Boolean batchAdd(List<SampleClothingProduceCostAddDto> addSampleClothingProduceCostDtoList);


    /**
     * 更新样衣核算-生产成本信息
     *
     * @param modifySampleClothingProduceCostDto 更新样衣核算-生产成本信息
     * @return 更新样衣核算-生产成本信息
     */
    Boolean update(SampleClothingProduceCostModifyDto modifySampleClothingProduceCostDto);


    /**
     * 删除样衣核算-生产成本信息
     *
     * @param id 样衣核算-生产成本Id
     * @return 删除样衣核算-生产成本信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣核算-生产成本ID查询样衣核算-生产成本信息
     *
     * @param id 样衣核算-生产成本ID
     * @return 根据样衣核算-生产成本ID查询样衣核算-生产成本信息
     */
    SampleClothingProduceCost queryById(String id);


    /**
     * 根据条件查询样衣核算-生产成本 信息
     *
     * @param querySampleClothingProduceCostDto 查询样衣核算-生产成本dto
     * @return 样衣核算-生产成本 信息
     */
    SampleClothingProduceCost queryByModel(SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto);


    /**
     * 查询样衣核算-生产成本列表（不分页）
     *
     * @param querySampleClothingProduceCostDto 查询样衣核算-生产成本dto
     * @return 样衣核算-生产成本列表
     */
    List<SampleClothingProduceCost> queryList(SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto);


    /**
     * 分页查询样衣核算-生产成本列表
     *
     * @param querySampleClothingProduceCostDto 查询样衣核算-生产成本dto
     * @return 样衣核算-生产成本列表
     */
    PageInfo<SampleClothingProduceCostViewDto> querySampleClothingProduceCostPage(SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto);

}
