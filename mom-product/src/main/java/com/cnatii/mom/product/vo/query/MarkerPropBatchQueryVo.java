package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 唛架配比批次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "唛架配比批次表VO")
public class MarkerPropBatchQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "唛架配比批次表主键")
    private String id;

    @Schema(description = "唛架配比批次表主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "批次编码")
    private String batchNo;

    @Schema(description = "批次名称")
    private String batchName;

    @Schema(description = "批次备注")
    private String memo;


    @Schema(description = "合并规则品牌表id")
    private String mergingRuleBrandId;

    @Schema(description = "布种(部位)")
    private String partCode;

}
