package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "报工记录表VO")
public class ReportRecordQueryVo implements Serializable {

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
    private String colourDetails;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序库主键列表")
    private List<String> processLibIdList;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "报工数量")
    private Integer reportCount;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private String startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private String endCreateTime;

    @Schema(description = "工段主键", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String workshopId;

    @Schema(description = "工段主键列表", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private List<String> workshopIdList;

    @Schema(description = "报工日期", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String reportDate;

    /**
     * 工序编码
     */
    @Schema(description = "工序编码")
    private String processLibCode;

    /**
     * 工序名
     */
    @Schema(description = "工序名")
    private String processLibName;

    /**
     * 工段name
     */
    @Schema(description = "工段name")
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
     * 审核状态: 0未审核,1审核成功
     */
    @Schema(description = "审核状态: 0未审核,1审核成功")
    private Byte auditStatus;

    /**
     * 床次
     */
    @Schema(description = "床次")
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
    private String printPartCode;

    /**
     * 顺序号
     */
    @Schema(description = "顺序号")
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

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "产线主键")
    private String productLineId;


    /**
     * 报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外
     */
    @Schema(description = "报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外")
    private Byte reportType;
    @Schema(description = "报工开始与结束日期", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private List<String> reportDateList;
    @Schema(description = "报工开始日期", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String startReportDate;

    @Schema(description = "报工结束日期", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String endReportDate;


    @Schema(description = "顺序号")
    private Integer nextId;
    private List<Integer> nextIdList;

    @Schema(description = "产线名称")
    private String lineName;


    /**
     * 工作指令单国家
     */
    @Schema(description = "工作指令单国家")
    private String country;

    @Schema(description = "挂片状态 0-未挂片  1-以挂片")
    private Integer couponStatus;

    /**
     * 工段code
     */
    @Schema(description = "工段code")
    private String workshopCode;

    @Schema(description = "查询参数(款号，款名，货号)")
    private String selectParam;

    @Schema(description = "菲票主键")
    private String instructFormPrintId;

    @Schema(description = "布种")
    private String partCode;


    @Schema(description = "派工主键id")
    private String dispatchId;
}
