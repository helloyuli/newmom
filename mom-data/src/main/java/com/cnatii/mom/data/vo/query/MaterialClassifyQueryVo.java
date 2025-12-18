package com.cnatii.mom.data.vo.query;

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
 * 面辅料分类VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "面辅料分类VO")
@AllArgsConstructor
@NoArgsConstructor
public class MaterialClassifyQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "面辅料分类主键")
    private String id;

    @Schema(description = "面辅料分类主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "分类代码")
    private String code;

    @Schema(description = "父级分类主键")
    private String parentId;

    @Schema(description = "层级主键")
    private String wholeCode;

    @Schema(description = "是否为最后一个层级")
    private Boolean lastNode;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "面辅料类型(面料-ZF01、辅料-ZF02)")
    private String materialType;

    @Schema(description = "根节点列表查询标志")
    private Integer rootSelectFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
