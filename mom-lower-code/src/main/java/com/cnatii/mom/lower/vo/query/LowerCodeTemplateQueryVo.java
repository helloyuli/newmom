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
 * 导入模板表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "导入模板表VO")
public class LowerCodeTemplateQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "模板表主键")
    private String id;

    @Schema(description = "模板表主键列表")
    private List<String> idList;

    @Schema(description = "模板名称")
    private String name;

    @Schema(description = "模板下载地址")
    private String templateUrl;

    @Schema(description = "下载文件名")
    private String fileName;

    @Schema(description = "下载文件类型")
    private String fileType;

    @Schema(description = "模板备注")
    private String memo;

    @Schema(description = "创建人主键")
    private Long creator;

    @Schema(description = "修改人主键")
    private Long updater;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
