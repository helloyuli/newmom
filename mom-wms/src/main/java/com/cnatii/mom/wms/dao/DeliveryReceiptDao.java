package com.cnatii.mom.wms.dao;

import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * WMS收货单主表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Mapper
public interface DeliveryReceiptDao extends BaseMapper<DeliveryReceipt> {

    List<DeliveryReceiptViewDto> getReceiptStatistics(DeliveryReceiptQueryDto queryDto);
}
