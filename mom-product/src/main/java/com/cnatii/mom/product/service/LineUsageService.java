package com.cnatii.mom.product.service;

import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * <p>
 * 线用量 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
public interface LineUsageService {

    Boolean auditLineUsage(@NotNull(message = "线用量ID列表不能为空") List<String> idList, @NotNull(message = "审核状态不能为空") Integer auditStatus, String auditRemark);

    void createLineUsage(String modelId);
}
