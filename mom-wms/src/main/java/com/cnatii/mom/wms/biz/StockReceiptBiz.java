package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.StockReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.StockReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS库存表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
public interface StockReceiptBiz extends IService<StockReceipt> {

    /**
     * 新增WMS库存表信息
     *
     * @param addStockReceiptDto 新增WMS库存表信息
     * @return 新增WMS库存表信息
     */
    StockReceipt add(StockReceiptAddDto addStockReceiptDto);


    /**
     * 批量新增WMS库存表信息
     *
     * @param addStockReceiptDtoList 批量新增WMS库存表信息
     * @return 批量新增WMS库存表信息
     */
    Boolean batchAdd(List<StockReceiptAddDto> addStockReceiptDtoList);


    /**
     * 更新WMS库存表信息
     *
     * @param modifyStockReceiptDto 更新WMS库存表信息
     * @return 更新WMS库存表信息
     */
    Boolean update(StockReceiptModifyDto modifyStockReceiptDto);


    /**
     * 删除WMS库存表信息
     *
     * @param id WMS库存表Id
     * @return 删除WMS库存表信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS库存表ID查询WMS库存表信息
     *
     * @param id WMS库存表ID
     * @return 根据WMS库存表ID查询WMS库存表信息
     */
    StockReceipt queryById(String id);


    /**
     * 根据条件查询WMS库存表 信息
     *
     * @param queryStockReceiptDto 查询WMS库存表dto
     * @return WMS库存表 信息
     */
    StockReceipt queryByModel(StockReceiptQueryDto queryStockReceiptDto);


    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptDto 查询WMS库存表dto
     * @return WMS库存表列表
     */
    List<StockReceipt> queryList(StockReceiptQueryDto queryStockReceiptDto);


    /**
     * 分页查询WMS库存表列表
     *
     * @param queryStockReceiptDto 查询WMS库存表dto
     * @return WMS库存表列表
     */
    PageInfo<StockReceiptViewDto> queryStockReceiptPage(StockReceiptQueryDto queryStockReceiptDto);
}
