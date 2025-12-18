package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工汇总表VO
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
@Schema(description = "更新报工汇总表VO")
public class ReportGroupBatchPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "列表")
    @NotNull(message = "列表不能为空")
    private List<ReportGroupPutVo> list;

    @Schema(description = "状态:0待审核,1审核通过")
    @NotNull(message = "审核状态不能为空")
    private Byte status;


}
