package com.cnatii.mom.crop.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "裁片超市VO")
public class SupermarketQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "裁片车ID")
    private String carId;

    @Schema(description = "裁片车编号")
    private String carCode;

    @Schema(description = "裁片车类型")
    private String carType;

    @Schema(description = "区域ID")
    private String regId;

    @Schema(description = "区域名称")
    private String regName;

    @Schema(description = "库位ID")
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

    @Schema(description = "模糊匹配裁片名称")
    private String likeModelPartName;

    @Schema(description = "菲票id")
    private String instructFormPrintId;

//    @Schema(description = "大包码")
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

    @Schema(description = "创建时间组", example = "[\"2023-10-19 05:07:33\"，\"2023-11-22 05:07:33\"]")
    private List<String> createTimes;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "组合查询(裁片名称、裁片编码、对应布料、款号)")
    private String composeQuery;

    @Schema(description = "顺序号(仅供查询用)")
    private Integer serialNumber;

    @Schema(description = "创建时间列表")
    private List<String> createTimeList;

    @Schema(description = "创建日期")
    private LocalDate createDate;


    @Schema(description = "国家id")
    private String countryId;
}
