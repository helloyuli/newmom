package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序流日志表VO
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式工序流日志表VO")
public class RankProcessFlowLogQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款式工序流日志主键")
    private String id;

    @Schema(description = "款式工序流日志主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "日志序号")
    private String logNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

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

    @Schema(description = "人机排位主键")
    private String rankId;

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
