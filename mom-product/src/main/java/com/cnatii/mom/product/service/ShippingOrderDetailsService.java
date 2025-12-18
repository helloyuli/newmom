package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.product.entity.ShippingOrderDetails;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 发货单详情 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
public interface ShippingOrderDetailsService {

    /**
     * 订单交付
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/04 14:08:24
     */
    Boolean orderDelivery(ShippingOrderDetailsModifyDto modifyDto);


    /**
     * 查询运输订单详细信息页面
     *
     * @param queryShippingOrderDetailsDto 查询运输订单详细信息dto
     * @return {@link PageInfo }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/06/07 11:22:33
     */
    PageInfo<ShippingOrderDetailsViewDto> queryShippingOrderDetailsPage(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto);

    /**
     * 更新二维码打印次数
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/11/13 09:51:41
     */
    Boolean updatePrintingFrequency(ShippingOrderDetailsModifyDto modifyDto);

    /**
     * 到货日期提前一条通知仓储负责人和采购负责人 （定时筛选执行）
     *
     * @author lifuhao
     * @date 2024/11/27 10:29:24
     */
    void arrivalDateScheduledTasks();

    /**
     * 批量更新供应商二维码
     *
     * @param shippingOrderDetailsModifyDtos 装运订单详细信息修改数据传输
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/09 17:01:27
     */
    RestResult<String> batchUpdatesupplierQrCode(List<ShippingOrderDetailsModifyDto> shippingOrderDetailsModifyDtos);

    /**
     * 查询列表
     *
     * @param shippingOrderDetailsQueryDto 发货单详细信息查询dto
     * @return {@link List }<{@link ShippingOrderDetails }>
     * @author lifuhao
     * @date 2025/01/14 15:25:07
     */
    List<ShippingOrderDetailsViewDto> queryList(ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto);
}
