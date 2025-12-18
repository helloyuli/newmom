package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 线外质检尺码记录表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线外质检尺码记录表VO")
public class SizeRecordPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "派工主键")
    private String dispatchId;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "部位")
    private String partName;

    @Schema(description = "实际尺寸")
    private BigDecimal realDimension;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "部位列表")
    private List<SizeRecordPostVo> partList;

}
