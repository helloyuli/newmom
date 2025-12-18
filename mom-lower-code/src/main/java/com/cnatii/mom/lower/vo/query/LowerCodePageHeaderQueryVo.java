package com.cnatii.mom.lower.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 页面列表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "页面列表VO")
public class LowerCodePageHeaderQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "表头主键")
    private String id;

    @Schema(description = "表头主键列表")
    private List<String> idList;

    @Schema(description = "页面主键")
    private String pageId;

    @Schema(description = "父表头主键")
    private String parentId;

    @Schema(description = "类型")
    private String valueType;

    @Schema(description = "表头名称")
    private String title;

    @Schema(description = "表头代码")
    private String dataIndex;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
