package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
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
 * 线用量审核VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线用量审核VO")
public class LineUsageAuditVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "线用量ID列表")
    private String id;

    @Schema(description = "线用量ID列表")
    private List<String> idList;

    @Schema(description = "审核状态：1-待审核 2-已审核 3-已驳回")
    @NotNull(message = "审核状态不能为空")
    private Integer auditStatus;

    @Schema(description = "审核备注")
    private String auditRemark;

}