package com.cnatii.mom.data.remote;


import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.cnatii.mom.data.biz.OrderLevelBiz;
import com.cnatii.mom.data.entity.OrderLevel;
import com.cnatii.mom.data.mapper.OrderLevelMapper;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/orderLevel")
public class OrderLeveRemote {
    @Resource
    private OrderLevelBiz biz;

    /**
     * 根据条件查询订单系数列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link DataOrderLevelViewDto }>
     */
    @PostMapping("/queryList")
    public List<DataOrderLevelViewDto> queryList(@RequestBody DataOrderLevelQueryDto queryDto) {
        List<OrderLevel> orderLevelList = biz.queryList(queryDto);
        return OrderLevelMapper.INSTANCE.entityList2ViewDtoList(orderLevelList);
    }
}
