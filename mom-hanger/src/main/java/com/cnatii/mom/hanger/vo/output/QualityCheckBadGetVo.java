package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class QualityCheckBadGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "主表ID")
    private String checkId;

    @Schema(description = "疵点ID")
    private String defectId;

    @Schema(description = "疵点")
    private String defectName;

    @Schema(description = "疵点")
    private String defectCode;

    @Schema(description = "部位编码")
    private String partCode;

    @Schema(description = "部位")
    private String partName;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "疵点类型")
    private Integer defectType;


}
