package com.cnatii.mom.report.service;

import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.report.dto.query.DeliveryStatisticQueryDto;
import com.cnatii.mom.common.report.dto.view.DeliveryStatisticViewDto;
import com.cnatii.mom.report.vo.query.DeliveryStatisticDetailQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
public interface DeliveryStatisticService {
    /**
     * 分页查询报工记录表列表
     *
     * @param queryDeliveryStatisticDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    PageInfo<DeliveryStatisticViewDto> queryDeliveryStatisticPage(DeliveryStatisticQueryDto queryDeliveryStatisticDto);

    /**
     * *
     *
     * @return
     */
    void exportReport(DeliveryStatisticQueryDto queryVo, HttpServletResponse response);
    /**
     * *
     * 裁剪表格列表
     *
     * @param queryVo
     * @return
     */
    DynamicTableTitleVo queryDetailTableTitleByCJ(DeliveryStatisticDetailQueryVo queryVo);
    DynamicTableTitleVo queryDetailTableTitle(DeliveryStatisticDetailQueryVo queryVo);

    /**
     * *
     *
     * @return
     */
    void exportByCJ(DeliveryStatisticDetailQueryVo queryVo, HttpServletResponse response);

    List<Object> queryDetailByWorkshopCode(DeliveryStatisticDetailQueryVo queryVo);


}
