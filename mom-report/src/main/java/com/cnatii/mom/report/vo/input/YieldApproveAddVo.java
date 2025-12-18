package com.cnatii.mom.report.vo.input;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产量上报表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldApproveAddVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 货号-必需-必需
     */
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    /**
     * 工序库主键-必需
     */
    @NotBlank(message = "工序不能为空")
    private String processLibId;

    /**
     * 工序编码-必需
     */
    @NotBlank(message = "工序不能为空")
    private String processLibCode;

    /**
     * 工序名-必需
     */
    @NotBlank(message = "工序不能为空")
    private String processLibName;

    /**
     * 产线ID-必需
     */
    @NotBlank(message = "产线不能为空")
    private String lineId;

    /**
     * 员工ID-必需
     */
    @NotBlank(message = "员工不能为空")
    private String userId;

    /**
     * 报工产量-必需
     */
    private Integer presentNum;

    /**
     * 报工日期(年月日)-必需
     */
    private LocalDate presentDate;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空")
    private String remark;
}
