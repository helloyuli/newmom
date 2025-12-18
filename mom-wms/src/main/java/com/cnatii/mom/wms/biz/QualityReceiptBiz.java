package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.QualityReceipt;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.QualityReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.QualityReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS检验单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
public interface QualityReceiptBiz extends IService<QualityReceipt> {

    /**
     * 新增WMS检验单信息
     *
     * @param addQualityReceiptDto 新增WMS检验单信息
     * @return 新增WMS检验单信息
     */
    Boolean add(QualityReceiptAddDto addQualityReceiptDto);


    /**
     * 批量新增WMS检验单信息
     *
     * @param addQualityReceiptDtoList 批量新增WMS检验单信息
     * @return 批量新增WMS检验单信息
     */
    Boolean batchAdd(List<QualityReceiptAddDto> addQualityReceiptDtoList);


    /**
     * 更新WMS检验单信息
     *
     * @param modifyQualityReceiptDto 更新WMS检验单信息
     * @return 更新WMS检验单信息
     */
    Boolean update(QualityReceiptModifyDto modifyQualityReceiptDto);


    /**
     * 删除WMS检验单信息
     *
     * @param id WMS检验单Id
     * @return 删除WMS检验单信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS检验单ID查询WMS检验单信息
     *
     * @param id WMS检验单ID
     * @return 根据WMS检验单ID查询WMS检验单信息
     */
    QualityReceipt queryById(String id);


    /**
     * 根据条件查询WMS检验单 信息
     *
     * @param queryQualityReceiptDto 查询WMS检验单dto
     * @return WMS检验单 信息
     */
    QualityReceipt queryByModel(QualityReceiptQueryDto queryQualityReceiptDto);


    /**
     * 查询WMS检验单列表（不分页）
     *
     * @param queryQualityReceiptDto 查询WMS检验单dto
     * @return WMS检验单列表
     */
    List<QualityReceipt> queryList(QualityReceiptQueryDto queryQualityReceiptDto);


    /**
     * 分页查询WMS检验单列表
     *
     * @param queryQualityReceiptDto 查询WMS检验单dto
     * @return WMS检验单列表
     */
    PageInfo<QualityReceiptViewDto> queryQualityReceiptPage(QualityReceiptQueryDto queryQualityReceiptDto);

}
