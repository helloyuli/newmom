package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.query.OrderAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAuditHisViewDto;
import com.cnatii.mom.product.entity.OrderAuditHis;
import com.cnatii.mom.product.vo.output.OrderAuditHisGetVo;
import com.cnatii.mom.product.vo.query.OrderAuditHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 销售订单详情表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderAuditHisMapper {

    OrderAuditHisMapper INSTANCE = Mappers.getMapper(OrderAuditHisMapper.class);


    OrderAuditHisQueryDto queryVo2Dto(OrderAuditHisQueryVo queryVo);

    List<OrderAuditHisGetVo> viewDtoList2Vo(List<OrderAuditHisViewDto> list);

    PageInfo<OrderAuditHisViewDto> entityPage2ViewPage(PageInfo<OrderAuditHis> srcPageInfo);
}
