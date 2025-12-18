package com.cnatii.mom.system.vo.output;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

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
@Schema(description = "消息预警规则表VO")
public class WarningRoleGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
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

    @Schema(description = "指定用户对象列表")
    private transient List<Map<String, Object>> noticeUserVoList;

    @Schema(description = "是否通知目标班组长(0-否,1-是)")
    private Integer noticeTeamLeaderFlag;

    @Schema(description = "规则开关(0-关闭,1-开启)")
    private Integer openFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "预警周期")
    private Integer warningCycle;

    @Schema(description = "预警周期单位")
    private String warningCycleUnit;

    @Schema(description = "时间区间列表")
    private List<WarningRoleTimeGetVo> timeList;

    @Schema(description = "所有区间时长")
    private Long sumAreaHour;

    @Schema(description = "最后警告时间")
    private LocalDateTime lastWarningTime;

    @Schema(description = "规则选项列表")
    private List<Map<String, String>> roleItemList;
}
