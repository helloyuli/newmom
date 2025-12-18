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

/**
 * <p>
 * 裁片超市VO
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁片超市VO")
public class SupermarketPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "裁片车ID")
    private String carId;

    @Schema(description = "裁片车编号")
    @NotBlank(message = "裁片车ID不能为空")
    private String carCode;

    @Schema(description = "裁片车类型")
    private String carType;

    @Schema(description = "区域ID")
    @NotBlank(message = "区域ID不能为空")
    private String regId;

    @Schema(description = "区域名称")
    private String regName;

    @Schema(description = "库位ID")
    @NotBlank(message = "库位ID不能为空")
    private String locationId;

    @Schema(description = "库位名称")
    private String locationName;

    @Schema(description = "发货方向(班组ID)")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "部门编码")
    private String deptCode;

    @Schema(description = "部门层级代码")
    private String wholeCode;

    @Schema(description = "部门层级名称")
    private String wholeName;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "小包码")
    @NotBlank(message = "小包码ID不能为空")
    private String instructFormPrintId;

//    @Schema(description = "大包码")
////    @NotBlank(message = "大包码ID不能为空")
//    private String instructFormPrintMaxId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "件数")
    @NotNull(message = "件数不能为空")
    private Integer number;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "包次")
    private String packageNumber;

    @Schema(description = "件/份")
    private String piecesCopy;

    @Schema(description = "包每次")
    private String pgNumber;

    @Schema(description = "床次顺序号")
    private Integer sort;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "扫码类型 1-裁片入库  2-裁片出库")
    private Integer scanType;

}
