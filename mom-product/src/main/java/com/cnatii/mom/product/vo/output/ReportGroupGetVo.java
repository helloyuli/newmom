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

/**
 * <p>
 * 报工汇总表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "报工汇总表VO")
@ExcelIgnoreUnannotated
public class ReportGroupGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "顺序号")
    private Integer printNextId;
    @Schema(description = "审核状态")
    private Byte auditStatus;
    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    @ExcelProperty(value = "款式编码", order = 1)
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "颜色")
    @ExcelProperty(value = "颜色", order = 3)
    private String colourDetails;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
    @ExcelProperty(value = "员工名称", order = 8)
    private String userName;

    @Schema(description = "产线主键")
    private String productLineId;

    @Schema(description = "挂片数量")
    private Integer hangCount;

    @Schema(description = "累计产量")
    private Integer sumCount;

    @Schema(description = "报工数量")
    @ExcelProperty(value = "扫玛产量", order = 9)
    private Integer reportCount;

    @Schema(description = "审核产量")
    @ExcelProperty(value = "审核产量", order = 10)
    private Integer auditCount;

    @Schema(description = "状态:0待组长审核,1待课长审核,2审核通过,3已上传")
    private Byte status;

    @Schema(description = "报工日期")
    @ExcelProperty(value = "扫玛日期", order = 11)
    private String reportDate;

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

    @Schema(description = "状态:0待组长审核,1待课长审核,2审核通过,3已上传")
    private String statusName;

    @Schema(description = "差异")
    private int difference;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "工段名称")
    @ExcelProperty(value = "工段", order = 4)
    private String workshopName;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;

    @Schema(description = "账单日期")
    private String billDate;

    /**
     * 工序编码
     */
    @Schema(description = "工序编码")
    @ExcelProperty(value = "工序编码", order = 5)
    private String processLibCode;
    /**
     * 工序名
     */
    @Schema(description = "工序名")
    @ExcelProperty(value = "工序名", order = 6)
    private String processLibName;
    /**
     * 工段id
     */
    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "审核人id")
    private String auditor;

    @Schema(description = "审核人名称")
    @ExcelProperty(value = "审核人", order = 13)
    private String auditName;

    @Schema(description = "审核时间")
    @ExcelProperty(value = "审核日期", order = 12)
    private LocalDateTime auditTime;

    @Schema(description = "审核按钮")
    private Byte btnsStatus;

    @Schema(description = "产线名称")
    @ExcelProperty(value = "生产线", order = 7)
    private String lineName;
}
