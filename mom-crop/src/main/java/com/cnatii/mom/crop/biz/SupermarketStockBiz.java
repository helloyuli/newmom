package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.SupermarketStockAddDto;
import com.cnatii.mom.common.crop.dto.modify.SupermarketStockModifyDto;
import com.cnatii.mom.common.crop.dto.query.SupermarketStockQueryDto;
import com.cnatii.mom.common.crop.dto.view.SupermarketStockViewDto;
import com.cnatii.mom.crop.entity.SupermarketStock;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片库存表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
public interface SupermarketStockBiz extends IService<SupermarketStock> {

    /**
     * 新增裁片库存表信息
     *
     * @param addSupermarketStockDto 新增裁片库存表信息
     * @return 新增裁片库存表信息
     */
    Boolean add(SupermarketStockAddDto addSupermarketStockDto);


    /**
     * 批量新增裁片库存表信息
     *
     * @param addSupermarketStockDtoList 批量新增裁片库存表信息
     * @return 批量新增裁片库存表信息
     */
    Boolean batchAdd(List<SupermarketStockAddDto> addSupermarketStockDtoList);


    /**
     * 更新裁片库存表信息
     *
     * @param modifySupermarketStockDto 更新裁片库存表信息
     * @return 更新裁片库存表信息
     */
    Boolean update(SupermarketStockModifyDto modifySupermarketStockDto);


    /**
     * 删除裁片库存表信息
     *
     * @param id 裁片库存表Id
     * @return 删除裁片库存表信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片库存表ID查询裁片库存表信息
     *
     * @param id 裁片库存表ID
     * @return 根据裁片库存表ID查询裁片库存表信息
     */
    SupermarketStock queryById(String id);


    /**
     * 根据条件查询裁片库存表 信息
     *
     * @param querySupermarketStockDto 查询裁片库存表dto
     * @return 裁片库存表 信息
     */
    SupermarketStock queryByModel(SupermarketStockQueryDto querySupermarketStockDto);


    /**
     * 查询裁片库存表列表（不分页）
     *
     * @param querySupermarketStockDto 查询裁片库存表dto
     * @return 裁片库存表列表
     */
    List<SupermarketStock> queryList(SupermarketStockQueryDto querySupermarketStockDto);


    /**
     * 分页查询裁片库存表列表
     *
     * @param querySupermarketStockDto 查询裁片库存表dto
     * @return 裁片库存表列表
     */
    PageInfo<SupermarketStockViewDto> querySupermarketStockPage(SupermarketStockQueryDto querySupermarketStockDto);

    /**
     * 批量变更裁片库存表信息
     *
     * @param updateStockDtoList 批量变更裁片库存表信息
     * @return 批量变更裁片库存表信息
     */
    Boolean batchUpdate(List<SupermarketStockModifyDto> updateStockDtoList);
}
