package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SampleClothingCost;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingCostViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣核算成本 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
public interface SampleClothingCostBiz extends IService<SampleClothingCost> {

    /**
     * 新增样衣核算成本信息
     *
     * @param addSampleClothingCostDto 新增样衣核算成本信息
     * @return 新增样衣核算成本信息
     */
    Boolean add(SampleClothingCostAddDto addSampleClothingCostDto);


    /**
     * 批量新增样衣核算成本信息
     *
     * @param addSampleClothingCostDtoList 批量新增样衣核算成本信息
     * @return 批量新增样衣核算成本信息
     */
    Boolean batchAdd(List<SampleClothingCostAddDto> addSampleClothingCostDtoList);


    /**
     * 更新样衣核算成本信息
     *
     * @param modifySampleClothingCostDto 更新样衣核算成本信息
     * @return 更新样衣核算成本信息
     */
    Boolean update(SampleClothingCostModifyDto modifySampleClothingCostDto);


    /**
     * 删除样衣核算成本信息
     *
     * @param id 样衣核算成本Id
     * @return 删除样衣核算成本信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣核算成本ID查询样衣核算成本信息
     *
     * @param id 样衣核算成本ID
     * @return 根据样衣核算成本ID查询样衣核算成本信息
     */
    SampleClothingCost queryById(String id);


    /**
     * 根据条件查询样衣核算成本 信息
     *
     * @param querySampleClothingCostDto 查询样衣核算成本dto
     * @return 样衣核算成本 信息
     */
    SampleClothingCost queryByModel(SampleClothingCostQueryDto querySampleClothingCostDto);


    /**
     * 查询样衣核算成本列表（不分页）
     *
     * @param querySampleClothingCostDto 查询样衣核算成本dto
     * @return 样衣核算成本列表
     */
    List<SampleClothingCost> queryList(SampleClothingCostQueryDto querySampleClothingCostDto);


    /**
     * 分页查询样衣核算成本列表
     *
     * @param querySampleClothingCostDto 查询样衣核算成本dto
     * @return 样衣核算成本列表
     */
    PageInfo<SampleClothingCostViewDto> querySampleClothingCostPage(SampleClothingCostQueryDto querySampleClothingCostDto);

}
