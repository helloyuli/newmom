package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ReportRecordCropWorkshopAuditClientFallback;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropWorkshopAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropWorkshopAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropWorkshopAuditViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 配套报工审核表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_report_record_crop_workshop_audit", contextId = "ReportRecordCropWorkshopAuditClient", fallback = ReportRecordCropWorkshopAuditClientFallback.class)
public interface ReportRecordCropWorkshopAuditClient {

    @PostMapping("/queryList")
    List<ReportRecordCropWorkshopAuditViewDto> queryList(@RequestBody ReportRecordCropWorkshopAuditQueryDto queryDto);


    /**
     * 批量修改
     *
     * @param modifyDtos 修改dto
     * @return {@link List }<{@link ReportRecordCropWorkshopAuditViewDto }>
     * @author lifuhao
     * @date 2025/07/04 17:30:17
     */
    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<ReportRecordCropWorkshopAuditModifyDto> modifyDtos);


    /**
     * 批量新增
     *
     * @param auditAddDtos 批量新增dto
     * @return {@link List }<{@link ReportRecordCropWorkshopAuditViewDto }>
     * @author lifuhao
     * @date 2025/07/04 17:30:17
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<ReportRecordCropWorkshopAuditAddDto> auditAddDtos);
}
