package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import com.cnatii.mom.product.vo.output.ReportRecordCkxwGetVo;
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
public class ReportRecordCropQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;

    @Schema(description = "工序名-模糊")
    private String likeProcessLibName;

    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "工段id集合")
    private List<String> workshopIdList;

    @Schema(description = "工段code")
    private String workshopCode;

    @Schema(description = "工段name")
    private String workshopName;

    @Schema(description = "报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外")
    private Byte reportType;

    @Schema(description = "吊挂产线主键")
    private String productLineId;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "部门id列表")
    private List<String> deptIdList;


    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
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
    private Integer printNextId;

    @Schema(description = "包次")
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
    private String printCode;

    @Schema(description = "包的唯一性:由mom_crop. crop_instruct_form_print表instruct_form_id,bed_number,next_id,model_part_id字段组成")
    private String bagUnique;

    @Schema(description = "包类型:1小包次,2裁片部件包")
    private Byte bagType;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "报工数量")
    private Integer reportCount;

    @Schema(description = "报工日期")
    private String reportDate;

    @Schema(description = "报工日期区间")
    private List<String> reportDateList;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "审核状态 0-未提交 2-已审核  99-上传工资系统")
    private Integer auditStatus;

    @Schema(description = "审核状态 0-未提交 2-已审核  99-上传工资系统")
    private List<Integer> auditStatusList;

    @Schema(description = "同步时间")
    private LocalDateTime syncTime;

    @Schema(description = "工序完成状态: 0未完成,1已完成")
    private Byte finished;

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

    @Schema(description = "报工开始日期", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String startReportDate;

    @Schema(description = "报工结束日期", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String endReportDate;

    @Schema(description = "仓库线外派工提交列表")
    private List<ReportRecordCkxwGetVo> reportRecordCkxwGetVoList;

    @Schema(description = "审核查询类型 1-待审核 2-已审核")
    private Integer auditQueryType;

}
