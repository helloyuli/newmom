package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.DeliveryReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS收货单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
public interface DeliveryReceiptBiz extends IService<DeliveryReceipt> {

    /**
     * 新增WMS收货单主表信息
     *
     * @param addDeliveryReceiptDto 新增WMS收货单主表信息
     * @return 新增WMS收货单主表信息
     */
    Boolean add(DeliveryReceiptAddDto addDeliveryReceiptDto);


    /**
     * 批量新增WMS收货单主表信息
     *
     * @param addDeliveryReceiptDtoList 批量新增WMS收货单主表信息
     * @return 批量新增WMS收货单主表信息
     */
    List<DeliveryReceipt> batchAdd(List<DeliveryReceiptAddDto> addDeliveryReceiptDtoList);


    /**
     * 更新WMS收货单主表信息
     *
     * @param modifyDeliveryReceiptDto 更新WMS收货单主表信息
     * @return 更新WMS收货单主表信息
     */
    Boolean update(DeliveryReceiptModifyDto modifyDeliveryReceiptDto);


    /**
     * 删除WMS收货单主表信息
     *
     * @param id WMS收货单主表Id
     * @return 删除WMS收货单主表信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS收货单主表ID查询WMS收货单主表信息
     *
     * @param id WMS收货单主表ID
     * @return 根据WMS收货单主表ID查询WMS收货单主表信息
     */
    DeliveryReceipt queryById(String id);


    /**
     * 根据条件查询WMS收货单主表 信息
     *
     * @param queryDeliveryReceiptDto 查询WMS收货单主表dto
     * @return WMS收货单主表 信息
     */
    DeliveryReceipt queryByModel(DeliveryReceiptQueryDto queryDeliveryReceiptDto);


    /**
     * 查询WMS收货单主表列表（不分页）
     *
     * @param queryDeliveryReceiptDto 查询WMS收货单主表dto
     * @return WMS收货单主表列表
     */
    List<DeliveryReceipt> queryList(DeliveryReceiptQueryDto queryDeliveryReceiptDto);

    List<DeliveryReceiptViewDto> getReceiptStatistics(DeliveryReceiptQueryDto queryDto);


    /**
     * 分页查询WMS收货单主表列表
     *
     * @param queryDeliveryReceiptDto 查询WMS收货单主表dto
     * @return WMS收货单主表列表
     */
    PageInfo<DeliveryReceiptViewDto> queryDeliveryReceiptPage(DeliveryReceiptQueryDto queryDeliveryReceiptDto);

}
