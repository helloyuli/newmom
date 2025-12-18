package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.InReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.InReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.InReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS入库单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
public interface InReceiptBiz extends IService<InReceipt> {

    /**
     * 新增WMS入库单主表信息
     *
     * @param addInReceiptDto 新增WMS入库单主表信息
     * @return 新增WMS入库单主表信息
     */
    Boolean add(InReceiptAddDto addInReceiptDto);


    /**
     * 批量新增WMS入库单主表信息
     *
     * @param addInReceiptDtoList 批量新增WMS入库单主表信息
     * @return 批量新增WMS入库单主表信息
     */
    Boolean batchAdd(List<InReceiptAddDto> addInReceiptDtoList);


    /**
     * 更新WMS入库单主表信息
     *
     * @param modifyInReceiptDto 更新WMS入库单主表信息
     * @return 更新WMS入库单主表信息
     */
    Boolean update(InReceiptModifyDto modifyInReceiptDto);


    /**
     * 删除WMS入库单主表信息
     *
     * @param id WMS入库单主表Id
     * @return 删除WMS入库单主表信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS入库单主表ID查询WMS入库单主表信息
     *
     * @param id WMS入库单主表ID
     * @return 根据WMS入库单主表ID查询WMS入库单主表信息
     */
    InReceipt queryById(String id);


    /**
     * 根据条件查询WMS入库单主表 信息
     *
     * @param queryInReceiptDto 查询WMS入库单主表dto
     * @return WMS入库单主表 信息
     */
    InReceipt queryByModel(InReceiptQueryDto queryInReceiptDto);


    /**
     * 查询WMS入库单主表列表（不分页）
     *
     * @param queryInReceiptDto 查询WMS入库单主表dto
     * @return WMS入库单主表列表
     */
    List<InReceipt> queryList(InReceiptQueryDto queryInReceiptDto);


    /**
     * 分页查询WMS入库单主表列表
     *
     * @param queryInReceiptDto 查询WMS入库单主表dto
     * @return WMS入库单主表列表
     */
    PageInfo<InReceiptViewDto> queryInReceiptPage(InReceiptQueryDto queryInReceiptDto);

}
