package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.OrderEfficiencyAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderEfficiencyModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderEfficiencyQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderEfficiencyViewDto;
import com.cnatii.mom.product.entity.OrderEfficiency;
import com.cnatii.mom.product.vo.input.OrderEfficiencyPutVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 订单时效信息 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface OrderEfficiencyService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 17:23:53
     */
    Boolean add(OrderEfficiencyAddDto addDto);


    /**
     * 批量修改
     *
     * @param putVos 修改dto列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 19:04:22
     */
    Boolean batchUpdate(List<OrderEfficiencyPutVo> putVos);

    /**
     * 查询列表
     *
     * @param queryOrderEfficiencyDto 查询订单效率dto
     * @return {@link List }<{@link OrderEfficiency }>
     * @author lifuhao
     * @date 2024/05/31 19:43:14
     */
    List<OrderEfficiencyViewDto> queryList(OrderEfficiencyQueryDto queryOrderEfficiencyDto);
}
