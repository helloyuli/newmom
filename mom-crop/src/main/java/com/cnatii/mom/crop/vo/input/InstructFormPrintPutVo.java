package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 裁剪指令单包次打印记录VO
 * </p>
 *
 * @author fyname
 * @since 2023-11-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新裁剪指令单包次打印记录VO")
public class InstructFormPrintPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "打印包次主键")
//    @NotBlank(message = "打印包次主键不能为空")
    private String id;

    @Schema(description = "打印包次主键")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;


    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "裁剪裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "包次")
    private String packageNumber;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "打印次数")
    private Integer printNumber;

    @Schema(description = "件/份")
    private String piecesCopy;

    @Schema(description = "包每次")
    private String pgNumber;

    @Schema(description = "流转方向")
    private String flowDirection;

    @Schema(description = "床次顺序号")
    private Integer sort;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "分包报工状态:0未报工,1已报工")
    private Byte status;


    @Schema(description = "0小包,1大包")
    private Integer printType;


    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;
    /**
     * 菲票父id 默认0
     */
    @Schema(description = "菲票父id 默认0")
    private String parentId;


    @Schema(description = "外发厂(供应商)主键")
    private String customerId;

    @Schema(description = "外发厂(供应商)名称")
    private String customerName;


    /**
     * 菲票国家code拼接
     */
    private String countryCodeJoint;

    /**
     * 国家id拼接
     */
    private String countryIdJoint;

    /**
     * 菲票备注
     */
    @Schema(description = "菲票备注")
    private String printMemo;


    @Schema(description = "打印物料颜色")
    private String printItemColour;

    @Schema(description = "打印款号")
    private String printArticleNo;
}
