package com.cnatii.mom.product.service;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 线用量核算 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
public interface LineUsageSummaryService {

    Boolean modifyIncreasingAmount(@Size(min = 1, message = "主键ID不能为空") @NotNull(message = "主键ID不能为空") List<String> idList, @NotNull(message = "增加量不能为空") BigDecimal increasingAmount);

    Boolean audit(@Size(min = 1, message = "主键ID不能为空") @NotNull(message = "主键ID不能为空") List<String> idList, @NotNull(message = "审核状态不能为空") Integer auditStatus);
}
