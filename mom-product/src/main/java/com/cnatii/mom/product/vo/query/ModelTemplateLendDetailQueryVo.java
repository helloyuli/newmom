package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理出借记录详情表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "模板管理出借记录详情表VO")
public class ModelTemplateLendDetailQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式模板主键")
    private String templateId;

    @Schema(description = "款式模板明细主键")
    private String templateDetailId;

    @Schema(description = "出借记录主键")
    private String lendId;

    @Schema(description = "领用类型")
    private String receiveType;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位名称")
    private String partName;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "出借/归还数量")
    private Long lendNumber;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "出借类型(0-出借,1-归还)")
    private Integer lendType;
}
