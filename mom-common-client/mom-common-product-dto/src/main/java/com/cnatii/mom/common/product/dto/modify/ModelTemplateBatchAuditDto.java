package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 模板批量审核DTO
 * </p>
 *
 * @author Claude
 * @since 2024-11-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateBatchAuditDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 待审核的模板ID列表
     */
    private String templateId;

    /**
     * 待审核的模板ID列表
     */
    private List<String> templateIds;

    /**
     * 审核意见
     */
    private String auditMemo;

    /**
     * 审核状态(用于审核流程系统)
     * true-通过，false-驳回
     */
    private Boolean processAuditStatus;
}