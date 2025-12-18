package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.OutReceiptDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.OutReceiptDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 出库单明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
public interface OutReceiptDetailBiz extends IService<OutReceiptDetail> {

    /**
     * 新增出库单明细信息
     *
     * @param addOutReceiptDetailDto 新增出库单明细信息
     * @return 新增出库单明细信息
     */
    Boolean add(OutReceiptDetailAddDto addOutReceiptDetailDto);


    /**
     * 批量新增出库单明细信息
     *
     * @param addOutReceiptDetailDtoList 批量新增出库单明细信息
     * @return 批量新增出库单明细信息
     */
    Boolean batchAdd(List<OutReceiptDetailAddDto> addOutReceiptDetailDtoList);


    /**
     * 更新出库单明细信息
     *
     * @param modifyOutReceiptDetailDto 更新出库单明细信息
     * @return 更新出库单明细信息
     */
    Boolean update(OutReceiptDetailModifyDto modifyOutReceiptDetailDto);


    /**
     * 删除出库单明细信息
     *
     * @param id 出库单明细Id
     * @return 删除出库单明细信息
     */
    Boolean delete(String id);


    /**
     * 根据出库单明细ID查询出库单明细信息
     *
     * @param id 出库单明细ID
     * @return 根据出库单明细ID查询出库单明细信息
     */
    OutReceiptDetail queryById(String id);


    /**
     * 根据条件查询出库单明细 信息
     *
     * @param queryOutReceiptDetailDto 查询出库单明细dto
     * @return 出库单明细 信息
     */
    OutReceiptDetail queryByModel(OutReceiptDetailQueryDto queryOutReceiptDetailDto);


    /**
     * 查询出库单明细列表（不分页）
     *
     * @param queryOutReceiptDetailDto 查询出库单明细dto
     * @return 出库单明细列表
     */
    List<OutReceiptDetail> queryList(OutReceiptDetailQueryDto queryOutReceiptDetailDto);


    /**
     * 分页查询出库单明细列表
     *
     * @param queryOutReceiptDetailDto 查询出库单明细dto
     * @return 出库单明细列表
     */
    PageInfo<OutReceiptDetailViewDto> queryOutReceiptDetailPage(OutReceiptDetailQueryDto queryOutReceiptDetailDto);

}
