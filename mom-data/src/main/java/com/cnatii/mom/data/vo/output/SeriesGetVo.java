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
 * 系列表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "系列表VO")
@AllArgsConstructor
@NoArgsConstructor
public class SeriesGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "系列表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "系列代码")
    private String code;

    @Schema(description = "系列名称")
    private String name;

    @Schema(description = "业务板块主键列表")
    private List<String> businessPieceIdList;

    @Schema(description = "业务板块名称字符串")
    private String businessPieceNameStr;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "来源")
    private String source;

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

    @Schema(description = "前端所需字段")
    private Boolean needOperation;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "按钮类型")
    private Integer btnsStatus;
}
