package com.cnatii.mom.hanger.vo.output;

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
 * 裁片上架单件流表VO
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片上架单件流表VO")
public class SingleFlowGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "单间流主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "单件流编号")
    private String singleFlowCode;

    @Schema(description = "单件流状态(默认:0:未上架|1:已上架)")
    private Boolean singleFlowStatus;

    @Schema(description = "单件流状态名称(默认:0:未上架|1:已上架)")
    private String singleFlowStatusName;

    @Schema(description = "吊挂产线ID")
    private String lineId;

    @Schema(description = "吊挂产线编号")
    private String lineCode;

    @Schema(description = "吊挂产线名称")
    private String lineName;

    @Schema(description = "上架类型(1:单件上架|2:双件上架)")
    private String putOnType;

    @Schema(description = "上架类型(1:单件上架|2:双件上架)")
    private String putOnTypeName;

    @Schema(description = "当前衣架编号")
    private String carrierCode;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "小包码ID")
    private String minPackageId;

    @Schema(description = "大包码ID")
    private String maxPackageId;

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

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "包次")
    private String packageNumber;

    @Schema(description = "件/份")
    private String piecesCopy;

    @Schema(description = "包每次")
    private String pgNumber;

    @Schema(description = "总件数")
    private Integer number;

    @Schema(description = "床次顺序号")
    private Integer sort;

    @Schema(description = "编码")
    private String code;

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
