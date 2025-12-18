
package com.cnatii.mom.product.remote;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;


/**
 * @Description:
 * @Author: sxm
 * @Date: 2024/4/26 10:40
 */
@RestController
@RequestMapping("/remote/product_order_details")
public class OrderDetailsRemote {
    @Resource
    private OrderDetailsBiz biz;

    /**
     * @Description:
     * @Author: sxm
     * @Date: 2024/4/26 10:39
     */
    @PostMapping("/queryList")
    List<OrderDetailsViewDto> queryList(@RequestBody OrderDetailsQueryDto queryDto) {
        List<OrderDetails> orderDetails = biz.queryList(queryDto);
        if ((CollUtil.isEmpty(orderDetails) || orderDetails.stream().allMatch(Objects::isNull)) && StrUtil.isNotBlank(queryDto.getArticleNo())){
            // 如果查询失败，则尝试查询带拼接货号的数据，后续一系列数据的订单可能因为这个货号拼接和货号查不出数据来，所以这里需要多查询一次
            queryDto.setArticleNoSuitJoint(queryDto.getArticleNo());
            queryDto.setArticleNo(null);
            orderDetails = biz.queryList(queryDto);
        }

        return OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetails);
    }


    /**
     * 通过款式分别查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @PostMapping("/querySumCountByModelId")
    public List<OrderDetailsViewDto> querySumCountByModelId(@RequestBody OrderDetailsQueryDto queryDto) {
        return biz.querySumCountByModelId(queryDto);
    }


    /**
     * 通过款号查询各个款的订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @PostMapping("/querySumCountByModelCode")
    public List<OrderDetailsViewDto> querySumCountByModelCode(@RequestBody OrderDetailsQueryDto queryDto){
        return biz.querySumCountByModelCode(queryDto);
    }


    /**
     * 通过款式主键和货号来查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @PostMapping("/querySumCountByModelIdAndArticleNo")
    public List<OrderDetailsViewDto> querySumCountByModelIdAndArticleNo(@RequestBody OrderDetailsQueryDto queryDto){
        return biz.querySumCountByModelIdAndArticleNo(queryDto);
    }

}
