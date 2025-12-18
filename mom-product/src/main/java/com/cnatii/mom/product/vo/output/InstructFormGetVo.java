package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工作指令单表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单表VO")
public class InstructFormGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工作指令单主键")
    private String id;

    @Schema(description = "启用禁用 1 启用, 0禁用")
    private Integer status;

    @Schema(description = "1-生成  3-撤销")
    private Integer btnsStatus;


    @Schema(description = "使用未使用用 1 被使用, 未使用")
    private Integer used;


    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "布种")
    private String clothSeed;

    @Schema(description = "工作指令单号")
    private String instructFormCode;

    @Schema(description = "序号")
    private String nextNumber;

    @Schema(description = "主身面料id")
    private String mainFabricId;

    @Schema(description = "主身面料名称")
    private String mainFabricName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "订单数量")
    private String orderNumber;

    @Schema(description = "颜色")
    private String colors;

    @Schema(description = "尺码")
    private String measures;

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



    @Schema(description = "状态(1-待下发,2-已下发,3-已撤回)")
    private Integer cropPlantStatus;

    @Schema(description = "状态(1-待下发,2-已下发,3-已撤回)")
    private String cropPlantStatusName;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "阶段")
    private String stageName;
}
