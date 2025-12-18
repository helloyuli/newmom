package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelTemplateLendDetailViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理出借记录表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "模板管理出借记录表VO")
public class ModelTemplateLendGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式模板主键")
    private String templateId;

    @Schema(description = "出借日期")
    private LocalDateTime lendDate;

    @Schema(description = "出借人")
    private String lendPerson;

    @Schema(description = "出借/归还人名称")
    private String lendPersonName;

    @Schema(description = "出借类型(0-出借,1-归还)")
    private Integer lendType;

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

    @Schema(description = "领用详情列表")
    private List<ModelTemplateLendDetailGetVo> lendDetailList;

    @Schema(description = "数量汇总")
    private Long lendNumberCount;
}
