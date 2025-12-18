package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 吊挂产量上
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新吊挂产量上报表VO")
public class YieldApproveModifyStateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 产线ID
     */
    @NotBlank(message = "请提供产线信息")
    private String lineId;

    @Schema(description = "报工日期(年月日)")
    private LocalDate presentDate;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号列表")
    private List<Integer> printNextIdList;
}
