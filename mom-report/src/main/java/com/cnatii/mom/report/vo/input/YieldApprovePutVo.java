package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂产量上报表VO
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
public class YieldApprovePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产量上报主键")
    @NotBlank(message = "吊挂产量上报主键不能为空")
    private String id;

    @Schema(description = "报工产量")
    private Integer presentNum;
    @Schema(description = "备注")
    private String remark;
}
