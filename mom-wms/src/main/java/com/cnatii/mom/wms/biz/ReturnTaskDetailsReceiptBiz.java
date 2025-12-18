package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.ReturnTaskDetailsReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 退货任务明细(退货单) 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
public interface ReturnTaskDetailsReceiptBiz extends IService<ReturnTaskDetailsReceipt> {

    /**
     * 新增退货任务明细(退货单)信息
     *
     * @param addReturnTaskDetailsReceiptDto 新增退货任务明细(退货单)信息
     * @return 新增退货任务明细(退货单)信息
     */
    Boolean add(ReturnTaskDetailsReceiptAddDto addReturnTaskDetailsReceiptDto);


    /**
     * 批量新增退货任务明细(退货单)信息
     *
     * @param addReturnTaskDetailsReceiptDtoList 批量新增退货任务明细(退货单)信息
     * @return 批量新增退货任务明细(退货单)信息
     */
    Boolean batchAdd(List<ReturnTaskDetailsReceiptAddDto> addReturnTaskDetailsReceiptDtoList);


    /**
     * 更新退货任务明细(退货单)信息
     *
     * @param modifyReturnTaskDetailsReceiptDto 更新退货任务明细(退货单)信息
     * @return 更新退货任务明细(退货单)信息
     */
    Boolean update(ReturnTaskDetailsReceiptModifyDto modifyReturnTaskDetailsReceiptDto);


    /**
     * 删除退货任务明细(退货单)信息
     *
     * @param id 退货任务明细(退货单)Id
     * @return 删除退货任务明细(退货单)信息
     */
    Boolean delete(String id);


    /**
     * 根据退货任务明细(退货单)ID查询退货任务明细(退货单)信息
     *
     * @param id 退货任务明细(退货单)ID
     * @return 根据退货任务明细(退货单)ID查询退货任务明细(退货单)信息
     */
    ReturnTaskDetailsReceipt queryById(String id);


    /**
     * 根据条件查询退货任务明细(退货单) 信息
     *
     * @param queryReturnTaskDetailsReceiptDto 查询退货任务明细(退货单)dto
     * @return 退货任务明细(退货单) 信息
     */
    ReturnTaskDetailsReceipt queryByModel(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto);


    /**
     * 查询退货任务明细(退货单)列表（不分页）
     *
     * @param queryReturnTaskDetailsReceiptDto 查询退货任务明细(退货单)dto
     * @return 退货任务明细(退货单)列表
     */
    List<ReturnTaskDetailsReceipt> queryList(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto);


    /**
     * 分页查询退货任务明细(退货单)列表
     *
     * @param queryReturnTaskDetailsReceiptDto 查询退货任务明细(退货单)dto
     * @return 退货任务明细(退货单)列表
     */
    PageInfo<ReturnTaskDetailsReceiptViewDto> queryReturnTaskDetailsReceiptPage(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto);

}
