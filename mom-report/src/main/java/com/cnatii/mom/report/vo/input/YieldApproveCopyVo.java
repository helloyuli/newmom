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
 * 吊挂产量上报
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "复制吊挂产量上报表VO")
public class YieldApproveCopyVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "复制的主键")
    @NotBlank(message = "复制的主键不能为空")
    private String copyId;

    @Schema(description = "员工ID")
    @NotBlank(message = "员工ID不能为空")
    private String userId;
    /**
     * 报工产量
     */
    private Integer presentNum;
    private String remark;
}
