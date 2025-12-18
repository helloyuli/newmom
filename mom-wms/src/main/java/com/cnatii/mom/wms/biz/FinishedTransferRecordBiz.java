package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.FinishedTransferRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.FinishedTransferRecordAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedTransferRecordModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedTransferRecordQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedTransferRecordViewDto;
import com.cnatii.mom.wms.vo.output.PackingAreaReportBHGetVo;
import com.cnatii.mom.wms.vo.output.PackingAreaReportGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 成品仓调拨记录表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
public interface FinishedTransferRecordBiz extends IService<FinishedTransferRecord> {

    /**
     * 新增成品仓调拨记录表信息
     *
     * @param addFinishedTransferRecordDto 新增成品仓调拨记录表信息
     * @return 新增成品仓调拨记录表信息
     */
    Boolean add(FinishedTransferRecordAddDto addFinishedTransferRecordDto);


    /**
     * 批量新增成品仓调拨记录表信息
     *
     * @param addFinishedTransferRecordDtoList 批量新增成品仓调拨记录表信息
     * @return 批量新增成品仓调拨记录表信息
     */
    Boolean batchAdd(List<FinishedTransferRecordAddDto> addFinishedTransferRecordDtoList);


    /**
     * 更新成品仓调拨记录表信息
     *
     * @param modifyFinishedTransferRecordDto 更新成品仓调拨记录表信息
     * @return 更新成品仓调拨记录表信息
     */
    Boolean update(FinishedTransferRecordModifyDto modifyFinishedTransferRecordDto);


    /**
     * 删除成品仓调拨记录表信息
     *
     * @param id 成品仓调拨记录表Id
     * @return 删除成品仓调拨记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据成品仓调拨记录表ID查询成品仓调拨记录表信息
     *
     * @param id 成品仓调拨记录表ID
     * @return 根据成品仓调拨记录表ID查询成品仓调拨记录表信息
     */
    FinishedTransferRecord queryById(String id);


    /**
     * 根据条件查询成品仓调拨记录表 信息
     *
     * @param queryFinishedTransferRecordDto 查询成品仓调拨记录表dto
     * @return 成品仓调拨记录表 信息
     */
    FinishedTransferRecord queryByModel(FinishedTransferRecordQueryDto queryFinishedTransferRecordDto);


    /**
     * 查询成品仓调拨记录表列表（不分页）
     *
     * @param queryFinishedTransferRecordDto 查询成品仓调拨记录表dto
     * @return 成品仓调拨记录表列表
     */
    List<FinishedTransferRecord> queryList(FinishedTransferRecordQueryDto queryFinishedTransferRecordDto);


    /**
     * 分页查询成品仓调拨记录表列表
     *
     * @param queryFinishedTransferRecordDto 查询成品仓调拨记录表dto
     * @return 成品仓调拨记录表列表
     */
    PageInfo<FinishedTransferRecordViewDto> queryFinishedTransferRecordPage(FinishedTransferRecordQueryDto queryFinishedTransferRecordDto);

    /**
     *  查询成品仓调拨记录表列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PackingAreaReportGetVo }>
     */
    List<PackingAreaReportGetVo> queryRecordList(FinishedTransferRecordQueryDto queryDto);
}
