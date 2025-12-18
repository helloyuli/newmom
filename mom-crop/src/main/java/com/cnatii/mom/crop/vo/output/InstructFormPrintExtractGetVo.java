package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片抽包记录VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片抽包记录VO")
public class InstructFormPrintExtractGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "尺码排序")
    private String measuresSort;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "菲票包码ID")
    private String instructFormPrintId;

    @Schema(description = "0 小包, 1大包,2 卷包")
    private Integer printType;


    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "包次")
    private String pgNumber;

    @Schema(description = "抽取件数")
    private Integer extractNumber;

    @Schema(description = "抽包编号")
    private String extractCode;

    @Schema(description = "备注")
    private String memo;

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

    @Schema(description = "小包数量")
    private Integer minPgNumber;


    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "扫码编号列表")
    private List<Integer> printCodeList;
}
