package com.cnatii.mom.data.vo.output;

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
 * 业务板块库VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "业务板块库VO")
@NoArgsConstructor
@AllArgsConstructor
public class BusinessPieceGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "业务板块表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "业务板块代码")
    private String code;

    @Schema(description = "业务板块名称")
    private String name;

    @Schema(description = "来源标志")
    private String source;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备注")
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

    @Schema(description = "是否可以操作,前端所需字段")
    private Boolean needOperation;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "品牌名称字符串")
    private String brandNameStr;

    @Schema(description = "品牌名称字符串")
    private List<String> brandIdList;

    @Schema(description = "按钮类型")
    private Integer btnsStatus;
}
