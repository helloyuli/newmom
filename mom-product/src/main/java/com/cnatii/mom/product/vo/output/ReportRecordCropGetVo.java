package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 配套线外报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "配套线外报工记录表VO")
@ExcelIgnoreUnannotated
public class ReportRecordCropGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    @ExcelProperty(value = "颜色", order = 3)
    private String colourDetails;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    @ExcelProperty(value = "工序编码", order = 5)
    private String processLibCode;

    @Schema(description = "工序名")
    @ExcelProperty(value = "工序名", order = 6)
    private String processLibName;

    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "工段code")
    private String workshopCode;

    @Schema(description = "工段name")
    @ExcelProperty(value = "工段", order = 4)
    private String workshopName;

    @Schema(description = "报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外")
    private Byte reportType;

    @Schema(description = "吊挂产线主键")
    private String productLineId;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "部门name")
    private String deptName;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
    @ExcelProperty(value = "员工姓名", order = 7)
    private String userName;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "包次id")
    private String printId;
    private String instructFormId;

    @Schema(description = "裁次")
    private Integer printCropTimes;

    @Schema(description = "布种")
    private String printPartCode;

    @Schema(description = "顺序号")
    @ExcelProperty(value = "顺序号", order = 8)
    private Integer printNextId;

    @Schema(description = "包次")
    @ExcelProperty(value = "包号", order = 9)
    private String printPackageNumber;

    @Schema(description = "件数")
    private Integer printNumber;

    @Schema(description = "件/ 份")
    private String printPiecesCopy;

    @Schema(description = "包每次")
    private String printPgNumber;

    @Schema(description = "流转方向")
    private String printFlowDirection;

    @Schema(description = "床次顺序号")
    private Integer printSort;

    @Schema(description = "编码")
    @ExcelProperty(value = "编号", order = 10)
    private String printCode;

    @Schema(description = "包的唯一性:由mom_crop. crop_instruct_form_print表instruct_form_id,bed_number,next_id,model_part_id字段组成")
    private String bagUnique;

    @Schema(description = "包类型:1小包次,2裁片部件包")
    private Byte bagType;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "报工数量")
    @ExcelProperty(value = "报工数量", order = 11)
    private Integer reportCount;

    @Schema(description = "报工日期")
    @ExcelProperty(value = "报工日期", order = 12)
    private String reportDate;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "审核状态 0-未提交 2-已审核  99-上传工资系统")
    private Integer auditStatus;
    @Schema(description = "审核状态 0-未提交 2-已审核  99-上传工资系统")
    @ExcelProperty(value = "状态", order = 13)
    private String auditStatusName;

    @Schema(description = "同步时间")
    private LocalDateTime syncTime;

    @Schema(description = "工序完成状态: 0未完成,1已完成")
    private Byte finished;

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

    @Schema(description = "物料颜色")
    private String itemColour;

    @Schema(description = "产线名称")
    @ExcelProperty(value = "产线", order = 1)
    private String lineName;

    private List<ReportRecordCropGetVo> thirdList;

    /**
     * 前端所需按钮判断的状态（0-可操作，1-已审核不可操作）
     * */
    private Integer btnsStatus;

    /**
     * 审核时间
     */
    @Schema(description = "审核时间")
    @ExcelProperty(value = "审核时间", order = 14)
    private LocalDateTime auditTime;
}
