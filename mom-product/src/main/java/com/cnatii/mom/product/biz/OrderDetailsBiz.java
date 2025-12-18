package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.OrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.entity.OrderDetails;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 销售订单详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface OrderDetailsBiz extends IService<OrderDetails> {

    /**
     * 新增销售订单详情表信息
     *
     * @param addOrderDetailsDto 新增销售订单详情表信息
     * @return 新增销售订单详情表信息
     */
    Boolean add(OrderDetailsAddDto addOrderDetailsDto);


    /**
     * 批量新增销售订单详情表信息
     *
     * @param addOrderDetailsDtoList 批量新增销售订单详情表信息
     * @return 批量新增销售订单详情表信息
     */
    List<OrderDetails> batchAdd(List<OrderDetailsAddDto> addOrderDetailsDtoList);


    /**
     * 更新销售订单详情表信息
     *
     * @param modifyOrderDetailsDto 更新销售订单详情表信息
     * @return 更新销售订单详情表信息
     */
    Boolean update(OrderDetailsModifyDto modifyOrderDetailsDto);


    /**
     * 删除销售订单详情表信息
     *
     * @param id 销售订单详情表Id
     * @return 删除销售订单详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据销售订单详情表ID查询销售订单详情表信息
     *
     * @param id 销售订单详情表ID
     * @return 根据销售订单详情表ID查询销售订单详情表信息
     */
    OrderDetails queryById(String id);


    /**
     * 根据条件查询销售订单详情表 信息
     *
     * @param queryOrderDetailsDto 查询销售订单详情表dto
     * @return 销售订单详情表 信息
     */
    OrderDetails queryByModel(OrderDetailsQueryDto queryOrderDetailsDto);


    /**
     * 查询销售订单详情表列表（不分页）
     *
     * @param queryOrderDetailsDto 查询销售订单详情表dto
     * @return 销售订单详情表列表
     */
    List<OrderDetails> queryList(OrderDetailsQueryDto queryOrderDetailsDto);


    /**
     * 查询销售订单详情表列表（不分页）
     *
     * @param orderDetailsQueryDtoList 查询销售订单详情表dto
     * @return 销售订单详情表列表
     */
    List<OrderDetails> queryBatchList(List<OrderDetailsQueryDto> orderDetailsQueryDtoList);

    /**
     * 分页查询销售订单详情表列表
     *
     * @param queryOrderDetailsDto 查询销售订单详情表dto
     * @return 销售订单详情表列表
     */
    PageInfo<OrderDetailsViewDto> queryOrderDetailsPage(OrderDetailsQueryDto queryOrderDetailsDto);


    List<OrderDetailsViewDto> selectOrderDetailNum(String styleId);

    List<OrderDetailsViewDto> selectMeasureNum(String styleId);

    List<OrderDetailsViewDto> selectOrderIdMeasureNum(String styleId);


    /**
     * 通过款式查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    List<OrderDetailsViewDto> querySumCountByModelId(OrderDetailsQueryDto queryDto);


    /**
     * 通过款号查询各个款的订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    List<OrderDetailsViewDto> querySumCountByModelCode(OrderDetailsQueryDto queryDto);


    /**
     * 通过款式主键和货号来查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    List<OrderDetailsViewDto> querySumCountByModelIdAndArticleNo(OrderDetailsQueryDto queryDto);
}
