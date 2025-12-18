package com.cnatii.mom.crop.vo.query;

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
 * 检验项目VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "检验项目VO")
public class QualityTestProjectQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "检验项目主键")
    private String id;

    @Schema(description = "检验项目主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "项目代码")
    private String code;

    @Schema(description = "项目名称")
    private String name;

    @Schema(description = "质检分类主键")
    private String typeId;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "是否对外状态(1-是,0-否)")
    private Boolean foreignFlag;

    @Schema(description = "状态")
    private Boolean status;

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

    @Schema(description = "创建时间起" , example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止" , example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "质检分类代码")
    private String typeCode;
}
