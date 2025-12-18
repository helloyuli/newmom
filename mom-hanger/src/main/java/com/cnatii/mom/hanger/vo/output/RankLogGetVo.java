package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 人机排位日志表VO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "人机排位日志表VO")
public class RankLogGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "人机排位日志主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "日志序号")
    private String logNo;

    @Schema(description = "人机排位主键")
    private String rankId;

    @Schema(description = "变更时间")
    private LocalDateTime chengeTime;

    @Schema(description = "修改人主键")
    private String chengePersonId;

    @Schema(description = "修改人名称")
    private String changePersonName;

    @Schema(description = "修改类型")
    private Byte changeType;

    @Schema(description = "变更字段")
    private String changeField;

    @Schema(description = "变更前")
    private String changeBefore;

    @Schema(description = "变更后")
    private String changeAfter;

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

    @Schema(description = "修改类型中文")
    private String changeTypeName;
}
