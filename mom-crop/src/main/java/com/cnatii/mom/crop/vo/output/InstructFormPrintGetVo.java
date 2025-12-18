package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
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
public class InstructFormPrintGetVo implements Serializable {

    private static final long serialVersionUID = 1L;


//    @Schema(description = "大包id")
//    private String bigId;

    @Schema(description = "打印包次主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;


    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "裁剪裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "流水id")
    private Integer flowingId;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "尺码排序")
    private String measuresSort;

    @Schema(description = "颜色")
    private String color;

    /**
     * 物料颜色
     */
    @Schema(description = "物料颜色")
    private String itemColour;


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

    @Schema(description = "剩余件数")
    private Integer residueNumber;

    @Schema(description = "国家")
    private String country;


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


    @Schema(description = "大包码")
    private String maxCode;

    @Schema(description = "小包码")
    private String minCode;

    @Schema(description = "卷包code")
    private String jbCode;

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


    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "菲票备注")
    private String printMemo;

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
     * 流水id拼接(多任务id合并菲票的时候，会出现 1/2/3 之类的拼接)
     */
    private String flowingIdJoint;
    /**
     * 车缝班组主键(产线主键)
     */
    @Schema(description = "车缝班组主键")
    private String hangerLineId;

    /**
     * 车缝班组code
     */
    @Schema(description = "车缝班组code")
    private String hangerLineCode;

    /**
     * 车缝班组name
     */
    @Schema(description = "车缝班组name")
    private String hangerLineName;


    /**
     * 部门班组ID
     */
    private String deptId;

    /**
     * 部门班组Name
     */
    private String deptName;

    @Schema(description = "是否为培训样(0-否,1-是)")
    private Integer trainFlag;

    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段name")
    private String stageDictionaryDetailName;

    @Schema(description = "通用code")
    private String commonCode;

    @Schema(description = "小包数量")
    private Integer minPgNumber;

    @Schema(description = "外发厂(供应商)名称")
    private String customerName;

    @Schema(description = "补裁顺序号")
    private String restockNextId;
}
