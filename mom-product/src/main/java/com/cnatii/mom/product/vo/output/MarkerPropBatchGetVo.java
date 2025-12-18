package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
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
@Schema(description = "唛架配比批次表VO")
@AllArgsConstructor
@NoArgsConstructor
public class MarkerPropBatchGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "唛架配比批次表主键")
    private String id;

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

    @Schema(description = "货号列表")
    private List<String> articleNoList;

    @Schema(description = "下拉数据集合")
    private transient List<CommonSelectDto> selectList;

    @Schema(description = "合并规则品牌表id")
    private String mergingRuleBrandId;

    @Schema(description = "布种")
    private String partCode;
}
