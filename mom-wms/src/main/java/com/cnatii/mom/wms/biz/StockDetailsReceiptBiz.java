package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.StockDetailsReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.StockDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.StockDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 库存详情表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
public interface StockDetailsReceiptBiz extends IService<StockDetailsReceipt> {

        /**
         * 新增库存详情表信息
         *
         * @param addStockDetailsReceiptDto 新增库存详情表信息
         * @return 新增库存详情表信息
         */
        StockDetailsReceipt add(StockDetailsReceiptAddDto addStockDetailsReceiptDto);


    /**
     * 批量新增库存详情表信息
     *
     * @param addStockDetailsReceiptDtoList 批量新增库存详情表信息
     * @return 批量新增库存详情表信息
     */
    Boolean batchAdd(List<StockDetailsReceiptAddDto> addStockDetailsReceiptDtoList);


    /**
     * 更新库存详情表信息
     *
     * @param modifyStockDetailsReceiptDto 更新库存详情表信息
     * @return 更新库存详情表信息
     */
    Boolean update(StockDetailsReceiptModifyDto modifyStockDetailsReceiptDto);


    /**
     * 删除库存详情表信息
     *
     * @param id 库存详情表Id
     * @return 删除库存详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据库存详情表ID查询库存详情表信息
     *
     * @param id 库存详情表ID
     * @return 根据库存详情表ID查询库存详情表信息
     */
    StockDetailsReceipt queryById(String id);


    /**
     * 根据条件查询库存详情表 信息
     *
     * @param queryStockDetailsReceiptDto 查询库存详情表dto
     * @return 库存详情表 信息
     */
    StockDetailsReceipt queryByModel(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto);


    /**
     * 查询库存详情表列表（不分页）
     *
     * @param queryStockDetailsReceiptDto 查询库存详情表dto
     * @return 库存详情表列表
     */
    List<StockDetailsReceipt> queryList(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto);


    /**
     * 分页查询库存详情表列表
     *
     * @param queryStockDetailsReceiptDto 查询库存详情表dto
     * @return 库存详情表列表
     */
    PageInfo<StockDetailsReceiptViewDto> queryStockDetailsReceiptPage(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto);

}
