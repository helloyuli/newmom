package com.cnatii.mom.crop.vo.output;

import com.alibaba.fastjson.JSONObject;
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
 * 菲票打印vo
 * </p>
 *
 * @author hcy
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪指令单包次打印记录VO")
public class InstructFormPrintNewGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "打印包次主键")
    private String id;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;

    @Schema(description = "菲票父id")
    private String parentId;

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

    @Schema(description = "物料颜色")
    private String itemColour;

    @Schema(description = "打印物料颜色")
    private String printItemColour;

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

    @Schema(description = "套装标识单个")
    private String suit;


    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "包次")
    private String packageNumber;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "总件数件数")
    private Integer totalNum;

    @Schema(description = "总件数件数")
    private Integer measuresTotalNum;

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

    @Schema(description = "0小包,1大包")
    private Integer printType;

    @Schema(description = "大包码")
    private String maxCode;

    @Schema(description = "小包码")
    private String minCode;

    @Schema(description = "卷包code")
    private String jbCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "菲票备注")
    private String printMemo;

    @Schema(description = "外发厂(供应商)主键")
    private String customerId;

    @Schema(description = "外发厂(供应商)名称")
    private String customerName;

    @Schema(description = "小包数量")
    private Integer minPgNumber;

    @Schema(description = "层数")
    private Integer clothSpreaderStorey;

    @Schema(description = "菲票关联明细详情数据")
    private List<JSONObject> printDetailsList;


    @Schema(description = "流水id拼接")
    private String flowingIdJoint;

    @Schema(description = "打印款号")
    private String printArticleNo;

    @Schema(description = "包次标记(包次排序的时候判断)")
    private Boolean packageNumberMark;
}
