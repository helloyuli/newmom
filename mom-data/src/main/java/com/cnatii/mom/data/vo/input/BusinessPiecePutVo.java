package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 业务板块库VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新业务板块库VO")
public class BusinessPiecePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "业务板块表主键")
    @NotBlank(message = "业务板块表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "业务板块代码")
    private String code;

    @Schema(description = "业务板块名称")
    private String name;

    @Schema(description = "来源标志")
    private String source;

    @Schema(description = "品牌主键列表")
    private List<String> brandIdList;

    @Schema(description = "排序")
    private Integer sort;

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

}
