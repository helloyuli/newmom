package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.OperationRecords;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.modify.OperationRecordsModifyDto;
import com.cnatii.mom.common.product.dto.query.OperationRecordsQueryDto;
import com.cnatii.mom.common.product.dto.view.OperationRecordsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 采购销售订单操作记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
public interface OperationRecordsBiz extends IService<OperationRecords> {

    /**
     * 新增采购销售订单操作记录信息
     *
     * @param addOperationRecordsDto 新增采购销售订单操作记录信息
     * @return 新增采购销售订单操作记录信息
     */
    Boolean add(OperationRecordsAddDto addOperationRecordsDto);


    /**
     * 批量新增采购销售订单操作记录信息
     *
     * @param addOperationRecordsDtoList 批量新增采购销售订单操作记录信息
     * @return 批量新增采购销售订单操作记录信息
     */
    Boolean batchAdd(List<OperationRecordsAddDto> addOperationRecordsDtoList);


    /**
     * 更新采购销售订单操作记录信息
     *
     * @param modifyOperationRecordsDto 更新采购销售订单操作记录信息
     * @return 更新采购销售订单操作记录信息
     */
    Boolean update(OperationRecordsModifyDto modifyOperationRecordsDto);


    /**
     * 删除采购销售订单操作记录信息
     *
     * @param id 采购销售订单操作记录Id
     * @return 删除采购销售订单操作记录信息
     */
    Boolean delete(String id);


    /**
     * 根据采购销售订单操作记录ID查询采购销售订单操作记录信息
     *
     * @param id 采购销售订单操作记录ID
     * @return 根据采购销售订单操作记录ID查询采购销售订单操作记录信息
     */
    OperationRecords queryById(String id);


    /**
     * 根据条件查询采购销售订单操作记录 信息
     *
     * @param queryOperationRecordsDto 查询采购销售订单操作记录dto
     * @return 采购销售订单操作记录 信息
     */
    OperationRecords queryByModel(OperationRecordsQueryDto queryOperationRecordsDto);


    /**
     * 查询采购销售订单操作记录列表（不分页）
     *
     * @param queryOperationRecordsDto 查询采购销售订单操作记录dto
     * @return 采购销售订单操作记录列表
     */
    List<OperationRecords> queryList(OperationRecordsQueryDto queryOperationRecordsDto);


    /**
     * 分页查询采购销售订单操作记录列表
     *
     * @param queryOperationRecordsDto 查询采购销售订单操作记录dto
     * @return 采购销售订单操作记录列表
     */
    PageInfo<OperationRecordsViewDto> queryOperationRecordsPage(OperationRecordsQueryDto queryOperationRecordsDto);

}
