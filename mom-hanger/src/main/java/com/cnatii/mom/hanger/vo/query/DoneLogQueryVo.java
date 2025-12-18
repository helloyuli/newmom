package com.cnatii.mom.hanger.vo.query;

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
 * 吊挂完工流水表信息VO
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂完工流水表信息VO")
public class DoneLogQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂完工流水表信息主键")
    private String id;

    @Schema(description = "吊挂完工流水表信息主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "hanger_carrier主键")
    private String carrierId;

    @Schema(description = "衣架编号")
    private String carrierCode;

    @Schema(description = "当前产线id")
    private String currentLineId;

    @Schema(description = "产线类型")
    private Byte lineType;

    @Schema(description = "当前产线编码")
    private String currentLineCode;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "当前站位编码")
    private String currentStationCode;

    @Schema(description = "上一站")
    private String prevStationId;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "人机排位主表主键")
    private String rankId;

    @Schema(description = "人机排位站位表主键")
    private String rankStationId;

    @Schema(description = "部门班组主键")
    private String deptId;

    @Schema(description = "部门班组名称")
    private String deptName;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;

    @Schema(description = "标准工时")
    private Integer processStandTime;

    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "工段code")
    private String workshopCode;

    @Schema(description = "工段name")
    private String workshopName;

    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "部件主键")
    private String componentId;

    @Schema(description = "部件代码")
    private String componentCode;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "上一道工序主键")
    private String beforeProcessId;

    @Schema(description = "下一道工序主键")
    private String nextProcessId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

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

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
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

    @Schema(description = "完成数量")
    private Integer doneCount;

    @Schema(description = "完成日期")
    private String doneDate;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    private String hangerBrandCode;

    @Schema(description = "吊挂品牌(默认:INA)(字典name)")
    private String hangerBrandName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "单件流code")
    private String singleFlowCode;
}
