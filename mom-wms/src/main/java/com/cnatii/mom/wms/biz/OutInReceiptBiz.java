package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.OutInReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutInReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS出入库汇总 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
public interface OutInReceiptBiz extends IService<OutInReceipt> {

    /**
     * 新增WMS出入库汇总信息
     *
     * @param addOutInReceiptDto 新增WMS出入库汇总信息
     * @return 新增WMS出入库汇总信息
     */
    Boolean add(OutInReceiptAddDto addOutInReceiptDto);


    /**
     * 批量新增WMS出入库汇总信息
     *
     * @param addOutInReceiptDtoList 批量新增WMS出入库汇总信息
     * @return 批量新增WMS出入库汇总信息
     */
    Boolean batchAdd(List<OutInReceiptAddDto> addOutInReceiptDtoList);


    /**
     * 更新WMS出入库汇总信息
     *
     * @param modifyOutInReceiptDto 更新WMS出入库汇总信息
     * @return 更新WMS出入库汇总信息
     */
    Boolean update(OutInReceiptModifyDto modifyOutInReceiptDto);


    /**
     * 删除WMS出入库汇总信息
     *
     * @param id WMS出入库汇总Id
     * @return 删除WMS出入库汇总信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS出入库汇总ID查询WMS出入库汇总信息
     *
     * @param id WMS出入库汇总ID
     * @return 根据WMS出入库汇总ID查询WMS出入库汇总信息
     */
    OutInReceipt queryById(String id);


    /**
     * 根据条件查询WMS出入库汇总 信息
     *
     * @param queryOutInReceiptDto 查询WMS出入库汇总dto
     * @return WMS出入库汇总 信息
     */
    OutInReceipt queryByModel(OutInReceiptQueryDto queryOutInReceiptDto);


    /**
     * 查询WMS出入库汇总列表（不分页）
     *
     * @param queryOutInReceiptDto 查询WMS出入库汇总dto
     * @return WMS出入库汇总列表
     */
    List<OutInReceipt> queryList(OutInReceiptQueryDto queryOutInReceiptDto);


    /**
     * 分页查询WMS出入库汇总列表
     *
     * @param queryOutInReceiptDto 查询WMS出入库汇总dto
     * @return WMS出入库汇总列表
     */
    PageInfo<OutInReceiptViewDto> queryOutInReceiptPage(OutInReceiptQueryDto queryOutInReceiptDto);

}
