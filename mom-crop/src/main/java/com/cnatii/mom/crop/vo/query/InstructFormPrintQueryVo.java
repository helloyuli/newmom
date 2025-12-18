package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
@Schema(description = "裁剪指令单包次打印记录VO")
public class InstructFormPrintQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "打印包次主键")
    private String id;

    @Schema(description = "打印包次主键列表")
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

    @Schema(description = "尺码排序")
    private String measuresSort;

    @Schema(description = "尺码排序")
    private String likeMeasuresSort;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "款式部位主键列表")
    private List<String> modelPartIdList;
    @Schema(description = "裁片名称列表")
    private List<String> modelPartNameList;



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

    @Schema(description = "0小包,1大包 2-卷包")
    private Integer printType;


    /**
     * 菲票父id 默认0
     */
    @Schema(description = "菲票父id 默认0")
    private String parentId;

    /**
     * 菲票国家code拼接
     */
    private String countryCodeJoint;

    /**
     * 国家id拼接
     */
    private String countryIdJoint;

    /**
     * 扫描类型 1-裁片入库  2-裁片外发
     */
    @Schema(description = "扫描类型 1-裁片入库  2-裁片外发")
    private Integer sacnType;
    /**
     * 工艺CODE
     */
    @Schema(description = "工艺CODE")
    private String craftDictionaryDetailCode;


    @Schema(description = "裁剪指令单主键")
    private List<String> instructFormIdList;

//    @Schema(description = "流水id ---> 按照款式递增")
//    private Integer flowingId;

    /**
     * 流水id拼接(多任务id合并菲票的时候，会出现 1/2/3 之类的拼接)
     */
    private String flowingIdJoint;


    /**
     * 菲票页面进来的替代id = cropInstructFormAllocationId
     */
    @Schema(description = "裁剪任务单分配id")
    private String cloneId;

    /**
     * 裁剪任务单主表id
     */
    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务单床次主表id
     */
    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;

    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段code")
    private String stageDictionaryDetailCode;


    @Schema(description = "包含流向信息裁片(0-不包含 1-包含)")
    private Boolean flowDirectionStatus;
}
