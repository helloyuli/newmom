package com.cnatii.mom.product.vo.output;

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

/**
 * <p>
 * VO
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class ModelAnalysisOperateAuditGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式工序分析主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "货号列表")
    private List<String> articleNoList;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "生产货号")
    private String produceArticleNo;

    @Schema(description = "审核主键-冗余")
    private String operateAuditId;

    @Schema(description = "款式工序分析阶段")
    private Integer stage;

    @Schema(description = "审核状态(0-否,1-是)")
    private Integer auditStatus;

    @Schema(description = "审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "审核人主键")
    private String auditPerson;

    @Schema(description = "审核人姓名")
    private String auditPersonName;

    @Schema(description = "是否存在生产中人机的状态")
    private Integer productRankFlag;

    @Schema(description = "是否存在生产中人机的状态")
    private Boolean disabled;

    @Schema(description = "是否为线上版本(1是|0否)")
    private Boolean isOnline;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
