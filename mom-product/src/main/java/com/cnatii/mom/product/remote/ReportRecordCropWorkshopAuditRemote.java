package com.cnatii.mom.product.remote;


import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropWorkshopAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropWorkshopAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropWorkshopAuditViewDto;
import com.cnatii.mom.product.biz.ReportRecordCropWorkshopAuditBiz;
import com.cnatii.mom.product.entity.ReportRecordCropWorkshopAudit;
import com.cnatii.mom.product.mapper.ReportRecordCropWorkshopAuditMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/product_report_record_crop_workshop_audit")
public class ReportRecordCropWorkshopAuditRemote {

    @Autowired
    private ReportRecordCropWorkshopAuditBiz biz;

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropWorkshopAuditViewDto }>
     * @author lifuhao
     * @date 2025/07/04 17:30:17
     */
    @PostMapping("/queryList")
    public List<ReportRecordCropWorkshopAuditViewDto> queryList(@RequestBody ReportRecordCropWorkshopAuditQueryDto queryDto) {
        return ReportRecordCropWorkshopAuditMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(queryDto));
    }


    /**
     * 批量修改
     *
     * @param modifyDtos 修改dto
     * @return {@link List }<{@link ReportRecordCropWorkshopAuditViewDto }>
     * @author lifuhao
     * @date 2025/07/04 17:30:17
     */
    @PostMapping("/updateBatchById")
    public Boolean updateBatchById(@RequestBody List<ReportRecordCropWorkshopAuditModifyDto> modifyDtos) {
        List<ReportRecordCropWorkshopAudit> reportRecordCropWorkshopAudits = ReportRecordCropWorkshopAuditMapper.INSTANCE.modifyDtoList2EntityList(modifyDtos);
        return biz.updateBatchById(reportRecordCropWorkshopAudits);
    }

    /**
     * 批量新增
     *
     * @param auditAddDtos 批量新增dto
     * @return {@link List }<{@link ReportRecordCropWorkshopAuditViewDto }>
     * @author lifuhao
     * @date 2025/07/04 17:30:17
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ReportRecordCropWorkshopAuditAddDto> auditAddDtos) {
        return biz.batchAdd(auditAddDtos);
    }

}
