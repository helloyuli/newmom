package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class QualityCheckDetailVo implements Serializable {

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

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "质检阶段")
    private Integer checkStage;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|99:已审核)")
    private Integer status;

    @Schema(description = "检验数")
    private Integer checkNumber;

    @Schema(description = "不良数")
    private Integer badNumber;

    @Schema(description = "合格率")
    private BigDecimal passRate;

    @Schema(description = "备注")
    private String remark;

    private List<QualityCheckBadGetVo> badList;
    private List<QualityCheckSizeGetVo> sizeList;

}
