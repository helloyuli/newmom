package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 供应商信息维护VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新供应商信息维护VO")
public class DataSupplierPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "供应商信息id")
    @NotBlank(message = "供应商信息id不能为空")
    private String id;
    private String tenantId;

    @Schema(description = "客商id")
    private String customerId;

    @Schema(description = "联系人姓名")
    private String contactName;

    @Schema(description = "联系电话")
    private String contactPhone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "名称邮箱拼接")
    private String nameEmail;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
