package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.product.dto.add.OrderAddDto;
import com.cnatii.mom.common.product.dto.add.OrderSyncAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAndOrderViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.vo.input.OrderAuditBatchVo;
import com.cnatii.mom.product.vo.input.OrderGetEscmIdPostVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 销售订单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface OrderService {


    /**
     * 插入订单
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    String insertOrder(OrderAddDto addDto);


    /**
     * 更新订单
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateOrder(OrderModifyDto modifyDto);

    /**
     * 修改销售订单信息
     *
     * @param modifyDto 批量修改订单信息dto
     * @return {@link Boolean}
     */
    Boolean updateOrderById(OrderModifyDto modifyDto);

    /**
     * 删除销售订单
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteOrder(String id);


    /**
     * 列表查询订单
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link OrderViewDto}>
     */
    List<OrderViewDto> queryList(OrderQueryDto queryDto);


    /**
     * 分页查询订单
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link OrderViewDto}>
     */
    PageInfo<OrderViewDto> queryPage(OrderQueryDto queryDto);

    /**
     * 列表查询订单
     *
     * @param queryDto 查询订单vo
     * @return {@link List}<{@link TotalVO}>
     */
    List<TotalVO> queryPageTotal(OrderQueryDto queryDto);

    /**
     * 分页查询采购订单
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link OrderViewDto}>
     */
    PageInfo<OrderViewDto> queryPurchaseOrderPage(OrderQueryDto queryDto);

    /**
     * 根据主键查询订单详情
     *
     * @param id id
     * @return {@link OrderViewDto}
     */
    OrderViewDto queryById(String id);

    /**
     * 同步订单信息
     *
     * @param orderSyncAddDto 订单同步添加dto
     * @return {@link Boolean}
     */
    Boolean syncOrderInfo(OrderSyncAddDto orderSyncAddDto);

    /**
     * 同步订单信息
     *
     * @param orderSyncAddDto 订单同步添加dto
     * @return {@link Boolean}
     */
    Boolean syncOrderInfoByAisc(OrderSyncAddDto orderSyncAddDto);

    /**
     * 同步订单信息
     *
     * @param postVo 订单同步添加dto
     * @return {@link Boolean}
     */
    String syncOrderInfoByZZMes(ThirdZZMesQueryOrderParam postVo);

    /**
     * 批量导入excel
     *
     * @param file 文件
     * @return {@link Boolean}
     */
    void importExcel(MultipartFile file);

    /**
     * 按照条件导出订单
     *
     * @param queryOrderDto
     * @param response
     */
    void exportOrder(OrderQueryDto queryOrderDto, HttpServletResponse response);

    /**
     * 根据订单id 查询订单 款式信息
     *
     * @param id
     * @return
     */
    ModelAndOrderViewDto queryOrderAndModelById(String id);


    /**
     * 调拨页面 下拉款号
     *
     * @param queryOrderDto 查询订单dto
     * @return {@link PageInfo }<{@link OrderViewDto }>
     * @author lifuhao
     * @date 2024/07/10 19:06:28
     */
    PageInfo<OrderViewDto> transferModelCode(OrderQueryDto queryOrderDto);

    /**
     * 将订单同步到sap
     *
     * @param orderQueryDto 订单查询dto
     * @return {@link Boolean }
     */
    Boolean syncOrderToSap(OrderQueryDto orderQueryDto);

    /**
     * 订单批量审核
     *
     * @param auditBatchVo 订单批量审核vo
     */
    void orderAuditBatch(OrderAuditBatchVo auditBatchVo);


    /**
     * 更新源单ID
     *
     * @param postVo 邮政信箱
     */
    void getEscmId(OrderGetEscmIdPostVo postVo);

    /**
     * 初始化查询
     *
     * @param queryDto 查询dto
     */
    boolean initQuery(OrderQueryDto queryDto);

    /**
     * 按生产订单查询订单列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderViewDto }>
     */
    List<OrderViewDto> queryListByProductionOrder(OrderQueryDto queryDto);
}
