package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "报工记录表VO")
public class ReportRecordMoreQueryVoV2 implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "包id列表")
    @NotEmpty(message = "包id列表不能为空")
    private List<@NotBlank String> bagIdList ;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String userId;


    @Schema(description = "产线id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String lineId;

    /**
     * 部门班组主键
     */
    @Schema(description = "部门id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String deptId;


    @Schema(description = "货号")
    private String articleNo;


}
