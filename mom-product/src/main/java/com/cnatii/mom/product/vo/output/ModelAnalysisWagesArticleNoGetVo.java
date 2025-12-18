package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工序工价提交货号记录表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工序工价提交货号记录表VO")
public class ModelAnalysisWagesArticleNoGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "工序分析主键")
    private String analysisId;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "工段代码")
    private String workshopNo;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工段类型 1-线内报工  2-线外报工")
    private Boolean workshopType;

    @Schema(description = "是否拆分(默认0:否 1:是)")
    private Boolean splitArticleNoStatus;

    @Schema(description = "推送类型(1-正常 2-正常拆分货号 3-套装正常 4-套装拆分)")
    private Integer pushType;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "生产货号")
    private String produceArticleNo;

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


}
