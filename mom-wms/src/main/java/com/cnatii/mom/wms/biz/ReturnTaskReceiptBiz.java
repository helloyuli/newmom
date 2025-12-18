package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.ReturnTaskReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 退货任务 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
public interface ReturnTaskReceiptBiz extends IService<ReturnTaskReceipt> {

    /**
     * 新增退货任务信息
     *
     * @param addReturnTaskReceiptDto 新增退货任务信息
     * @return 新增退货任务信息
     */
    Boolean add(ReturnTaskReceiptAddDto addReturnTaskReceiptDto);


    /**
     * 批量新增退货任务信息
     *
     * @param addReturnTaskReceiptDtoList 批量新增退货任务信息
     * @return 批量新增退货任务信息
     */
    Boolean batchAdd(List<ReturnTaskReceiptAddDto> addReturnTaskReceiptDtoList);


    /**
     * 更新退货任务信息
     *
     * @param modifyReturnTaskReceiptDto 更新退货任务信息
     * @return 更新退货任务信息
     */
    Boolean update(ReturnTaskReceiptModifyDto modifyReturnTaskReceiptDto);


    /**
     * 删除退货任务信息
     *
     * @param id 退货任务Id
     * @return 删除退货任务信息
     */
    Boolean delete(String id);


    /**
     * 根据退货任务ID查询退货任务信息
     *
     * @param id 退货任务ID
     * @return 根据退货任务ID查询退货任务信息
     */
    ReturnTaskReceipt queryById(String id);


    /**
     * 根据条件查询退货任务 信息
     *
     * @param queryReturnTaskReceiptDto 查询退货任务dto
     * @return 退货任务 信息
     */
    ReturnTaskReceipt queryByModel(ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto);


    /**
     * 查询退货任务列表（不分页）
     *
     * @param queryReturnTaskReceiptDto 查询退货任务dto
     * @return 退货任务列表
     */
    List<ReturnTaskReceipt> queryList(ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto);


    /**
     * 分页查询退货任务列表
     *
     * @param queryReturnTaskReceiptDto 查询退货任务dto
     * @return 退货任务列表
     */
    PageInfo<ReturnTaskReceiptViewDto> queryReturnTaskReceiptPage(ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto);

}
