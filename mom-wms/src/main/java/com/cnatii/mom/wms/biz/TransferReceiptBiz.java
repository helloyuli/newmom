package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.TransferReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.TransferReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.TransferReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.TransferReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.TransferReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 物料调拨单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
public interface TransferReceiptBiz extends IService<TransferReceipt> {

    /**
     * 新增物料调拨单信息
     *
     * @param addTransferReceiptDto 新增物料调拨单信息
     * @return 新增物料调拨单信息
     */
    Boolean add(TransferReceiptAddDto addTransferReceiptDto);

    TransferReceipt addDto(TransferReceiptAddDto addTransferReceiptDto);


    /**
     * 批量新增物料调拨单信息
     *
     * @param addTransferReceiptDtoList 批量新增物料调拨单信息
     * @return 批量新增物料调拨单信息
     */
    Boolean batchAdd(List<TransferReceiptAddDto> addTransferReceiptDtoList);


    /**
     * 更新物料调拨单信息
     *
     * @param modifyTransferReceiptDto 更新物料调拨单信息
     * @return 更新物料调拨单信息
     */
    Boolean update(TransferReceiptModifyDto modifyTransferReceiptDto);


    /**
     * 删除物料调拨单信息
     *
     * @param id 物料调拨单Id
     * @return 删除物料调拨单信息
     */
    Boolean delete(String id);


    /**
     * 根据物料调拨单ID查询物料调拨单信息
     *
     * @param id 物料调拨单ID
     * @return 根据物料调拨单ID查询物料调拨单信息
     */
    TransferReceipt queryById(String id);


    /**
     * 根据条件查询物料调拨单 信息
     *
     * @param queryTransferReceiptDto 查询物料调拨单dto
     * @return 物料调拨单 信息
     */
    TransferReceipt queryByModel(TransferReceiptQueryDto queryTransferReceiptDto);


    /**
     * 查询物料调拨单列表（不分页）
     *
     * @param queryTransferReceiptDto 查询物料调拨单dto
     * @return 物料调拨单列表
     */
    List<TransferReceipt> queryList(TransferReceiptQueryDto queryTransferReceiptDto);


    /**
     * 分页查询物料调拨单列表
     *
     * @param queryTransferReceiptDto 查询物料调拨单dto
     * @return 物料调拨单列表
     */
    PageInfo<TransferReceiptViewDto> queryTransferReceiptPage(TransferReceiptQueryDto queryTransferReceiptDto);

}
