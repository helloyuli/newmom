package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 租户表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增租户表VO")
public class TenantPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "公司名称", required = true)
    @NotBlank(message = "公司名称不能为空")
    private String tenantName;

    @Schema(description = "账号",  required = true)
    @NotBlank(message = "账号不能为空")
    private String username;

    @Schema(description = "密码", required = true)
    @NotBlank(message = "密码不能为空")
    private String password;

    @Schema(description = "联系人", required = true)
    @NotBlank(message = "联系人不能为空")
    private String contacts;

    @Schema(description = "联系人手机号",  required = true)
    @NotBlank(message = "联系人手机号不能为空")
    private String contactsMobile;

    @Schema(description = "省份代码",  required = true)
    @NotBlank(message = "省份代码不能为空")
    private String provinceCode;

    @Schema(description = "城市代码", required = true)
    @NotBlank(message = "城市代码不能为空")
    private String cityCode;

    @Schema(description = "地区代码",required = true)
    @NotBlank(message = "地区代码不能为空")
    private String areaCode;

    @Schema(description = "详细地址",  required = true)
    @NotBlank(message = "详细地址不能为空")
    private String address;

    @Schema(description = "签约开始时间", required = true)
    @NotNull(message = "签约开始时间不能为空")
    private LocalDateTime signStartDate;

    @Schema(description = "签约结束时间",required = true)
    @NotNull(message = "签约结束时间不能为空")
    private LocalDateTime signEndDate;

    @Schema(description = "租户状态(0-启用,1-禁用)",required = true)
    @NotNull(message = "租户状态(0-启用,1-禁用)不能为空")
    private Byte status;

    @Schema(description = "创建人", required = true)
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "修改人", required = true)
    @NotBlank(message = "修改人不能为空")
    private String updater;

}
