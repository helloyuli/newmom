package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.product.vo.input.OrderAuditBatchVo;
import com.cnatii.mom.product.vo.input.OrderFobPostVo;
import com.cnatii.mom.product.vo.input.OrderSyncTaPostVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * 订单逻辑-同安
 *
 * @author WangY
 * @date 2025/06/17
 */
public interface OrderTaService {


    /**
     * 批量修改订单信息
     *
     * @param auditBatchVo 审核批vo
     */
    void batchModifyInfo(OrderAuditBatchVo auditBatchVo);


    /**
     * 导入表格
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);

    /**
     * 同安-导入销售订单 （修改交期）
     *
     * @param file 文件
     */
    void taImportOrderExcel(MultipartFile file);


    /**
     * 导出表格
     *
     * @param response 响应
     * @param queryDto 查询dto
     */
    void exportExcel(HttpServletResponse response, OrderQueryDto queryDto);

    /**
     * 同安-导出销售订单
     *
     * @param response 响应
     * @param queryDto 查询dto
     */
    void exportOrderExcel(HttpServletResponse response, OrderQueryDto queryDto);

    /**
     * 同安-获取订单接口
     *
     * @param syncPostVo 同步后vo
     */
    void syncOrder(OrderSyncTaPostVo syncPostVo);

    /**
     * 同安-更新订单接口
     *
     * @param syncPostVo 同步后vo
     */
    void syncUpdateOrder(OrderSyncTaPostVo syncPostVo);

    /**
     *  同安-获取Fob
     *
     * @param postVo vo
     */
    void taGetFob(OrderFobPostVo postVo);

    /**
     *  同安-将订单同步到sap
     *
     * @param orderQueryDto 查询dto
     * @return {@link Boolean }
     */
    @Deprecated
    Boolean taSyncOrderToSap(OrderQueryDto orderQueryDto);
}
