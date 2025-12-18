package com.cnatii.mom.product.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 生产产能表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface ProductionCapacityService {

    /**
     * 生成生产产能表
     *
     * @param productionNumberList
     * @return
     */
    Map<String, BigDecimal> genProductionCapacityAndGet(List<String> productionNumberList);
}
