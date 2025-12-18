package com.cnatii.mom.third.service;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-22
 */
public interface ZZMesService {
    /**
     * *
     * 获取订单信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdZZMesPlanOrderDto> getOrderInfo(ThirdZZMesQueryOrderParam queryDto);

    /**
     * *
     * 获取BOM信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdZZMesDevBomDto> getBom(ThirdZZMesQueryOrderParam queryDto);

}
