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
public class ReportRecordTaHangerGetVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "派工主键id")
    private String id;

    @Schema(description = "派工主键id")
    private String dispatchId;

    @Schema(description = "报工数量")
    private Integer totalCount;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;


    @Schema(description = "二级数据")
    private List<ReportRecordNewGetVo> reportRecordNewList;

}
