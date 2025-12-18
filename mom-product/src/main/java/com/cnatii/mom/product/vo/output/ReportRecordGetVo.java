package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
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
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "报工记录表VO")
@ExcelIgnoreUnannotated
public class ReportRecordGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @ExcelProperty(value = "款式名称", order = 3)
    private String styleClassifyName;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    @ExcelProperty(value = "颜色", order = 4)
    private String colourDetails;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "员工工号")
    @ExcelProperty(value = "员工工号", order = 9)
    private String workNo;

    @Schema(description = "员工姓名")
    @ExcelProperty(value = "员工姓名", order = 8)
    private String userName;

    @Schema(description = "尺码")
    @ExcelProperty(value = "尺码")
    private String measures;

    @Schema(description = "尺码排序")
    private String measuresSort;


    @Schema(description = "报工数量")
    @ExcelProperty(value = "报工数量", order = 10)
    private Integer reportCount;

    @Schema(description = "分包报工状态:0未报工,1已报工")
    private Byte status;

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

    /**
     * 工序名称
     */
    @Schema(description = "工序名称")
    @ExcelProperty(value = "工序名称", order = 7)
    private String processName;

    /**
     * 工序编码
     */
    @Schema(description = "工序编码")
    @ExcelProperty(value = "工序编码", order = 6)
    private String processLibCode;

    /**
     * 工序名
     */
    @Schema(description = "工序名称")
    private String processLibName;

    /**
     * 工段id
     */
    @Schema(description = "工段id")
    private String workshopId;

    /**
     * 工段name
     */
    @Schema(description = "工段name")
    @ExcelProperty(value = "工段名称", order = 5)
    private String workshopName;

    /**
     * 部门id
     */
    @Schema(description = "部门id")
    private String deptId;

    /**
     * 裁剪单号
     */
    @Schema(description = "裁剪单号")
    private String cropCode;

    /**
     * 货号
     */
    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;

    /**
     * 报工日期
     */
    @Schema(description = "报工日期")
    @ExcelProperty(value = "报工日期", order = 11)
    private String reportDate;

    /**
     * 审核状态: 0未审核,1审核成功
     */
    @Schema(description = "审核状态: 0未审核,1审核成功")
    private Byte auditStatus;

    @Schema(description = "审核状态名称")
    private String auditStatusName;

    /**
     * 床次
     */
    @Schema(description = "床次")
    @ExcelProperty(value = "床次")
    private Integer bedNumber;

    /**
     * 款式部位编码
     */
    @Schema(description = "款式部位编码")
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    @Schema(description = "款式部位名称")
    @ExcelProperty(value = "裁片名称")
    private String modelPartName;

    /**
     * 包次id
     */
    @Schema(description = "包次id")
    private String printId;

    /**
     * 裁次
     */
    @Schema(description = "裁次")
    private Integer printCropTimes;

    /**
     * 布种
     */
    @Schema(description = "布种")
    @ExcelProperty(value = "布种")
    private String printPartCode;

    /**
     * 顺序号
     */
    @Schema(description = "顺序号")
    @ExcelProperty(value = "顺序号")
    private Integer printNextId;

    /**
     * 包次
     */
    @Schema(description = "包次")
    private String printPackageNumber;

    /**
     * 件数
     */
    @Schema(description = "件数")
    private Integer printNumber;

    /**
     * 件/份
     */
    @Schema(description = "件/份")
    private String printPiecesCopy;

    /**
     * 包每次
     */
    @Schema(description = "包每次")
    private String printPgNumber;

    /**
     * 流转方向
     */
    @Schema(description = "流转方向")
    private String printFlowDirection;

    /**
     * 床次顺序号
     */
    @Schema(description = "床次顺序号")
    private Integer printSort;

    /**
     * 编码
     */
    @Schema(description = "编码")
    private String printCode;

    @Schema(description = "bom物料颜色")
    private String itemColour;

    @Schema(description = "顺序号字符串")
    private String printNextIdStr;

    @Schema(description = "审核数量")
    private Integer auditCount;

    @Schema(description = "产线主键")
    private String productLineId;
    /**
     * 生产部门id
     */
    private String productDeptId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "车缝线外报工员工查询第三级节点")
    private List<ReportRecordGetVo> thirdData;

    @Schema(description = "报工类型")
    private Integer reportType;

    @Schema(description = "裁剪任务单主键")
    private String instructFormMarkerPropId;

    /**
     * 国家名称
     * */
    @Schema(description = "国家名称")
    private String countryName;


    @Schema(description = "裁剪任务单号")
    private String cropMarkerPropTaskCode;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;


    /**
     * 部门id
     */
    @Schema(description = "部门name")
    private String deptName;

    /**
     * 前端所需按钮判断的状态（0-可操作，1-已审核不可操作）
     * */
    @Schema(description = "前端所需按钮判断的状态（0-可操作，1-已审核不可操作）")
    private Integer btnsStatus;


}
