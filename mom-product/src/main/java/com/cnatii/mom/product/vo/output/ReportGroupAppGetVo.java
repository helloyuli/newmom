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
public class ReportGroupAppGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 顺序号
     */
    @Schema(description = "工号")
    @ExcelProperty(value = "工号")
    private String workNo;

    @Schema(description = "名字")
    private String userName;

    @Schema(description = "报工数量")
    @ExcelProperty(value = "报工数量", order = 10)
    private Integer totalCount;


    @Schema(description = "二级汇总的数据")
    private List<ReportGroupGetVo> reportRecordGetVoList;

}
