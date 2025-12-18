package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.query.DeliveryStatisticQueryDto;
import com.cnatii.mom.common.report.dto.view.DeliveryStatisticViewDto;
import com.cnatii.mom.report.entity.DeliveryStatistic;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
public interface DeliveryStatisticBiz extends IService<DeliveryStatistic> {

    /**
     * 查询分页
     *
     * @param queryDeliveryStatisticDto
     * @return
     */
    List<DeliveryStatistic> queryList(DeliveryStatisticQueryDto queryDeliveryStatisticDto);

    /**
     * 分页查询报工记录表列表
     *
     * @param queryDeliveryStatisticDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    PageInfo<DeliveryStatisticViewDto> queryDeliveryStatisticPage(DeliveryStatisticQueryDto queryDeliveryStatisticDto);

}
