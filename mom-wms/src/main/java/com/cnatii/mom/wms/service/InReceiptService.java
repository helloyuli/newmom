package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.modify.InReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * WMS入库单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
public interface InReceiptService {

    /**
     * 入库单信息查询分页接口
     * @param queryInReceiptDto 入库单查询的 DTO 对象，包含查询条件
     * @return 分页查询的结果
     */
    PageInfo<InReceiptViewDto> queryInReceiptPage(InReceiptQueryDto queryInReceiptDto);

    /**
     * 入库单信息导出
     * @param queryVo2Dto 入库单查询的 DTO 对象，包含导出所需的查询条件
     * @param response HTTP 响应对象，用于输出导出的内容
     */
    void export(InReceiptQueryDto queryVo2Dto, HttpServletResponse response);


    /**
     * 入库单信息确认接口
     * @param modifyDto 入库单修改的 DTO 对象，包含确认所需的信息
     * @return 返回是否确认成功的布尔值
     */
    Boolean confirmReceipt(InReceiptModifyDto modifyDto);

    /**
     * 入库单信息取消接口
     * @param id 入库单的唯一标识符
     * @return 返回是否取消成功的布尔值
     */
    Boolean cancelReceipt(String id);

    /**
     * 确认批量入库
     *
     * @param modifyDtos 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/22 15:43:35
     */
    Boolean confirmBatchReceipt(List<InReceiptModifyDto> modifyDtos);
}
