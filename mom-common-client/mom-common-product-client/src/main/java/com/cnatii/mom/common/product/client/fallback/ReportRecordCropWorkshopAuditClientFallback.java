package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ReportRecordCropWorkshopAuditClient;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropWorkshopAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropWorkshopAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropWorkshopAuditViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 配套报工审核表
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@Component
public class ReportRecordCropWorkshopAuditClientFallback implements ReportRecordCropWorkshopAuditClient {

    @Override
    public List<ReportRecordCropWorkshopAuditViewDto> queryList(ReportRecordCropWorkshopAuditQueryDto queryDto) {
        return new ArrayList<>();
    }

    @Override
    public Boolean updateBatchById(List<ReportRecordCropWorkshopAuditModifyDto> modifyDtos) {
        throw new RuntimeException("调用失败，服务降级");
    }

    @Override
    public Boolean batchAdd(List<ReportRecordCropWorkshopAuditAddDto> auditAddDtos) {
        throw new RuntimeException("调用失败，服务降级");
    }
}
