package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 线外质检返工表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线外质检返工表VO")
public class QualityInspectionReworkGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "派工主键")
    private String dispatchId;

    @Schema(description = "部位")
    private String partName;

    @Schema(description = "疵点")
    private String defectName;

    @Schema(description = "返工数量")
    private Integer reworkQuantity;

    @Schema(description = "备注")
    private String memo;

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

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "疵点编码")
    private String defectCode;

    /**
     * 部位代码列表
     * */
    @Schema(description = "部位代码列表")
    private List<String> partCodeList;

    /**
     * 疵点编码列表
     * */
    @Schema(description = "疵点编码列表")
    private List<String> defectCodeList;
}
