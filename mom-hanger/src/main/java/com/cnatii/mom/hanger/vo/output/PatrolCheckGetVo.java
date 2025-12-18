package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class PatrolCheckGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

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

    @Schema(description = "单号")
    private String billNo;

    @Schema(description = "车间")
    private String workShopId;

    @Schema(description = "车间")
    private String workShopName;

    @Schema(description = "部门")
    private String deptId;

    @Schema(description = "部门")
    private String deptName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;
    /**
     * 套装标识单个
     */
    private String suit;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "状态")
    private Integer status;
    @Schema(description = "状态")
    private String statusName;


    /**
     * 审核状态
     */
    private Integer auditStatus;
    /**
     * 审核状态
     * AnalysisArticleAudiStatus
     * */
    private String auditStatusName;
    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;

    /**
     * 审批完成时间
     * */
    private LocalDateTime auditTime;

    @Schema(description = "检验数")
    private Integer checkNumber;

    @Schema(description = "不良数")
    private Integer badNumber;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "耗时（分钟数）")
    private Integer timeConsuming;

    @Schema(description = "工艺核对")
    private String processVerification;

    @Schema(description = "疵点")
    private List<PatrolCheckBadGetVo> badList;
}
