package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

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
@Schema(description = "仓库线外报工记录表VO")
public class ReportRecordCkxwGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "顺序号")
    private Integer printNextId;

    @Schema(description = "工作指令单裁剪顺序信息表ID")
    private String instructFormCropSortId;

    @Schema(description = "报工数量")
    private Integer totalCount;

    @Schema(description = "报工人")
    private String reportPerson;

    @Schema(description = "报工日期")
    private String reportDate;

    @Schema(description = "是否已经报工")
    private Boolean isReport;


}
