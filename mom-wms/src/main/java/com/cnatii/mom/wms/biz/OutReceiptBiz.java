package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.OutReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.OutReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS出库单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
public interface OutReceiptBiz extends IService<OutReceipt> {

    /**
     * 新增WMS出库单信息
     *
     * @param addOutReceiptDto 新增WMS出库单信息
     * @return 新增WMS出库单信息
     */
    Boolean add(OutReceiptAddDto addOutReceiptDto);


    /**
     * 批量新增WMS出库单信息
     *
     * @param addOutReceiptDtoList 批量新增WMS出库单信息
     * @return 批量新增WMS出库单信息
     */
    List<OutReceiptViewDto> batchAdd(List<OutReceiptAddDto> addOutReceiptDtoList);


    /**
     * 更新WMS出库单信息
     *
     * @param modifyOutReceiptDto 更新WMS出库单信息
     * @return 更新WMS出库单信息
     */
    Boolean update(OutReceiptModifyDto modifyOutReceiptDto);


    /**
     * 删除WMS出库单信息
     *
     * @param id WMS出库单Id
     * @return 删除WMS出库单信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS出库单ID查询WMS出库单信息
     *
     * @param id WMS出库单ID
     * @return 根据WMS出库单ID查询WMS出库单信息
     */
    OutReceipt queryById(String id);


    /**
     * 根据条件查询WMS出库单 信息
     *
     * @param queryOutReceiptDto 查询WMS出库单dto
     * @return WMS出库单 信息
     */
    OutReceipt queryByModel(OutReceiptQueryDto queryOutReceiptDto);


    /**
     * 查询WMS出库单列表（不分页）
     *
     * @param queryOutReceiptDto 查询WMS出库单dto
     * @return WMS出库单列表
     */
    List<OutReceipt> queryList(OutReceiptQueryDto queryOutReceiptDto);


    /**
     * 分页查询WMS出库单列表
     *
     * @param queryOutReceiptDto 查询WMS出库单dto
     * @return WMS出库单列表
     */
    PageInfo<OutReceiptViewDto> queryOutReceiptPage(OutReceiptQueryDto queryOutReceiptDto);

}
