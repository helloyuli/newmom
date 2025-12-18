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
public class ReportRecordNewGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;


    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "工序库主键")
    private String processLibId;


    @Schema(description = "报工数量")
    private Integer reportCount;


    /**
     * 工序编码
     */
    @Schema(description = "工序编码")
    private String processLibCode;

    /**
     * 工序名
     */
    @Schema(description = "工序名称")
    private String processLibName;

    /**
     * 货号
     */
    @Schema(description = "货号")
    private String articleNo;

    /**
     * 报工日期
     */
    @Schema(description = "报工日期")
    private String reportDate;

    /**
     * 裁剪任务单ID(兼容派工id)
     */
    private String instructFormId;

    /**
     * 顺序号派工工序顺序号
     */
    @Schema(description = "顺序号派工工序顺序号")
    private Integer sortNum;


    @Schema(description = "审核数量")
    private Integer auditCount;

    /**
     * 审核状态: 0未审核,1审核成功
     */
    @Schema(description = "审核状态: 0未审核,1审核成功")
    private Byte auditStatus;

    @Schema(description = "审核状态名称")
    private String auditStatusName;

    @Schema(description = "前端所需按钮判断的状态")
    private Integer btnsStatus;


    @Schema(description = "生产小组ID")
    private String productDeptId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "生产小组name")
    private String productDeptName;
}
