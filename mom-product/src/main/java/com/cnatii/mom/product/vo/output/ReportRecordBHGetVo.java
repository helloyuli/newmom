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
public class ReportRecordBHGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 顺序号
     */
    @Schema(description = "顺序号")
    @ExcelProperty(value = "顺序号")
    private Integer printNextId;

    @Schema(description = "报工数量")
    @ExcelProperty(value = "报工数量", order = 10)
    private Integer totalCount;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "二级汇总的数据")
    private List<ReportRecordGetVo> reportRecordGetVoList;

}
