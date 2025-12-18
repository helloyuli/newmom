package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.vo.output.OrderDetailsGetVo;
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
public interface OrderDetailsService {

    /**
     * 订单列表
     *
     * @param queryModelDto
     * @return
     */
    PageInfo<ModelViewDto> pageOrderStatistic(ModelQueryDto queryModelDto);

    /**
     * 查询订单详情列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    List<OrderDetailsViewDto> queryList(OrderDetailsQueryDto queryDto);

    /**
     * 通过订单主键查询颜色尺码订单详情
     *
     * @param orderId 订单id
     * @return {@link Object}
     */
    Object queryMeasureList(String orderId);


    /**
     * 通过款式主键和颜色来获得各个尺码的总计
     *
     * @param modelId   型号id
     * @param articleNo 文章编号
     * @return {@link List}<{@link OrderDetailsViewDto}>
     */
    List<OrderDetailsViewDto> queryByModelIdAndColor(String modelId, String articleNo,List<String> orderIdList);

    List<OrderDetailsViewDto> queryByModelIdAndColorList(String styleId, List<String> articleNoList, List<String> orderIdList);


    /**
     * 尺码明细数量
     *
     * @param styleId
     * @return
     */
    Object measureDetails(String styleId);

    Object measureGroupBy(String styleId);

    Boolean changeOrderNum(String requestParam);

    /**
     * 查询款式订单信息，按照国家汇总
     * @param styleId
     * @return
     */
    Object measureCountryGroupBy(String styleId);

    List<OrderDetailsGetVo> transferArticleNo(OrderDetailsQueryDto orderDetailsQueryDto);
}
