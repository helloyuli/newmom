package com.cnatii.mom.system.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 消息预警规则表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "消息预警规则表VO")
public class WarningRoleQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "规则代码")
    private String roleCode;

    @Schema(description = "规则名称")
    private String roleName;

    @Schema(description = "规则内容")
    private String roleItem;

    @Schema(description = "通知岗位")
    private String noticePost;

    @Schema(description = "指定用户")
    private String noticeUser;

    @Schema(description = "是否通知目标班组长(0-否,1-是)")
    private Integer noticeTeamLeaderFlag;

    @Schema(description = "规则开关(0-关闭,1-开启)")
    private Integer openFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
