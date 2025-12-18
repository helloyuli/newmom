package com.cnatii.mom.account.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 公共按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "公共按钮表VO")
public class CommonButtonQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "订单系数主键")
    private String id;

    @Schema(description = "订单系数主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "公共按钮代码")
    private String commonButtonCode;

    @Schema(description = "公共按钮名称")
    private String commonButtonName;

    @Schema(description = "公共按钮类型(1-页面按钮,2-行内按钮)")
    private Integer commonButtonType;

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

}
