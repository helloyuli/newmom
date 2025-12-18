package com.cnatii.mom.product.service;

import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.product.dto.add.ProcurementOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.product.dto.view.ProcurementOrderViewDto;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.entity.ProcurementOrder;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 采购销售订单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
public interface ProcurementOrderService {


    /**
     * 创建采购订单
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    Boolean createProcurementOrder(ProcurementOrderQueryDto queryDto);

    /**
     * 批量添加采购订单
     *
     * @param orderList    订单id列表
     * @param orderDetails 订单详细信息
     * @return {@link Boolean}
     */
    Boolean batchAddProcurementOrder(List<Order> orderList, List<OrderDetails> orderDetails);

    /**
     * 添加采购订单
     *
     * @param orderId 订单id
     * @return {@link ProcurementOrder}
     */
    ProcurementOrder addProcurementOrder(String orderId);

    /**
     * 采购销售订单查询 (分页)
     *
     * @param queryProcurementOrderDto 查询采购订单dto
     * @return {@link PageInfo}<{@link ProcurementOrderViewDto}>
     */
    PageInfo<ProcurementOrderViewDto> queryProcurementOrderPage(ProcurementOrderQueryDto queryProcurementOrderDto);


    /**
     * 查询待采订单页面
     *
     * @param queryProcurementOrderDto 查询采购订单dto
     * @return {@link PageInfo}<{@link JSONObject}>
     */
    PageInfo<JSONObject> queryOrderPage(ProcurementOrderQueryDto queryProcurementOrderDto);

    /**
     * 采购订单作废
     *
     * @param queryProcurementOrderDto 查询采购订单数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/01 16:55:44
     */
    Boolean procurementOrderDelete(ProcurementOrderQueryDto queryProcurementOrderDto);

    /**
     * 订单重新配置
     *
     * @param queryProcurementOrderDto 查询采购订单数据
     * @return boolean
     * @author lifuhao
     * @date 2024/08/01 17:06:04
     */
    Boolean orderReconfiguration(ProcurementOrderQueryDto queryProcurementOrderDto);
}
