package com.cnatii.mom.system.vo.input;

import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 消息预警规则表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新消息预警规则表VO")
public class WarningRolePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "规则代码")
    private String roleCode;

    @Schema(description = "规则名称")
    private String roleName;

    @Schema(description = "规则内容")
    private JSONObject roleItem;

    @Schema(description = "通知岗位")
    private List<String> noticePost;

    @Schema(description = "指定用户")
    private List<String> noticeUser;

    @Schema(description = "是否通知目标班组长(0-否,1-是)")
    private Integer noticeTeamLeaderFlag;

    @Schema(description = "规则开关(0-关闭,1-开启)")
    private Integer openFlag;

    @Schema(description = "预警工时列表")
    private List<WarningRoleTimePostVo> timeList;

    @Schema(description = "预警周期")
    private Integer warningCycle;

    @Schema(description = "预警周期单位")
    private String warningCycleUnit;
}
