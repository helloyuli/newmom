package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanItem;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 双周计划明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
public interface BiweeklyPlanItemBiz extends IService<BiweeklyPlanItem> {

    /**
     * 新增双周计划明细表信息
     *
     * @param addBiweeklyPlanItemDto 新增双周计划明细表信息
     * @return 新增双周计划明细表信息
     */
    Boolean add(BiweeklyPlanItemAddDto addBiweeklyPlanItemDto);




    /**
     * 批量新增双周计划明细表信息
     *
     * @param addBiweeklyPlanItemDtoList 批量新增双周计划明细表信息
     * @return 批量新增双周计划明细表信息
     */
    Boolean batchAdd(List<BiweeklyPlanItemAddDto> addBiweeklyPlanItemDtoList);


    /**
     * 更新双周计划明细表信息
     *
     * @param modifyBiweeklyPlanItemDto 更新双周计划明细表信息
     * @return 更新双周计划明细表信息
     */
    Boolean update(BiweeklyPlanItemModifyDto modifyBiweeklyPlanItemDto);


    /**
     * 删除双周计划明细表信息
     *
     * @param id 双周计划明细表Id
     * @return 删除双周计划明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据双周计划明细表ID查询双周计划明细表信息
     *
     * @param id 双周计划明细表ID
     * @return 根据双周计划明细表ID查询双周计划明细表信息
     */
    BiweeklyPlanItem queryById(String id);


    /**
     * 根据条件查询双周计划明细表 信息
     *
     * @param queryBiweeklyPlanItemDto 查询双周计划明细表dto
     * @return 双周计划明细表 信息
     */
    BiweeklyPlanItem queryByModel(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto);


    /**
     * 查询双周计划明细表列表（不分页）
     *
     * @param queryBiweeklyPlanItemDto 查询双周计划明细表dto
     * @return 双周计划明细表列表
     */
    List<BiweeklyPlanItem> queryList(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto);

    /**
     * 查询统计数量
     * @param queryBiweeklyPlanItemDto
     * @return
     */
    int count(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto);

    /**
     * 分页查询双周计划明细表列表
     *
     * @param queryBiweeklyPlanItemDto 查询双周计划明细表dto
     * @return 双周计划明细表列表
     */
    PageInfo<BiweeklyPlanItemViewDto> queryBiweeklyPlanItemPage(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto);


    /**
     * 配送表分页查询数据
     * @param queryDto
     * @return
     */
    PageInfo<BiweeklyPlanItem> deliveryStatisticPage(BiweeklyPlanItemQueryDto queryDto);



}
