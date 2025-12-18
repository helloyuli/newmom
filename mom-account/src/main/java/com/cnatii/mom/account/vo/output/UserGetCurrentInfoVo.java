package com.cnatii.mom.account.vo.output;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * 用户当前信息VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "用户表VO")
public class UserGetCurrentInfoVo {
    @Schema(description = "用户序号")
    private String id;
    @Schema(description = "租户号")
    private String tenantId;
    @Schema(description = "工号")
    private String workNo;
    @Schema(description = "姓名")
    private String name;
    @Schema(description = "手机号")
    private String phone;
}
