package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.entity.OrderDetails;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 销售订单详情表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper
public interface OrderDetailsDao extends BaseMapper<OrderDetails> {

    List<OrderDetailsViewDto> selectOrderDetailNum(@Param("styleId") String styleId);

    List<OrderDetailsViewDto> selectMeasureNum(@Param("styleId") String styleId);


    List<OrderDetailsViewDto> selectOrderIdMeasureNum(@Param("styleId") String styleId);

    /**
     * 通过款号查询各个款的订单数量
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    List<OrderDetailsViewDto> querySumCountByModelCode(@Param(Constants.WRAPPER) Wrapper<OrderDetails> queryWrapper);


    /**
     * 通过款式主键和货号来查询订单数量
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    List<OrderDetailsViewDto> querySumCountByModelIdAndArticleNo(@Param(Constants.WRAPPER) Wrapper<OrderDetails> queryWrapper);
}
