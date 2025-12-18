package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "检验项目VO")
@AllArgsConstructor
@NoArgsConstructor
public class QualityTestProjectGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "检验项目主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "项目代码")
    private String code;

    @Schema(description = "项目名称")
    private String name;

    @Schema(description = "标签代码")
    private String labelCode;

    @Schema(description = "标签名称")
    private String labelName;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
