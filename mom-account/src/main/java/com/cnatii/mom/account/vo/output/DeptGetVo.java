package com.cnatii.mom.account.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 部门表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "部门表VO")
public class DeptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "部门序号")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "部门名称")
    private String name;

    @Schema(description = "部门编码")
    private String deptCode;

    @Schema(description = "部门等级")
    private Byte deptLevel;

    @Schema(description = "部门层级代码")
    private String wholeCode;

    @Schema(description = "部门层级名称")
    private String wholeName;

    @Schema(description = "上级部门序号")
    private String parentId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    /**
     * 工段id
     */
    @Schema(description = "工段id", required = true)
    private String workshopId;

    /**
     * 工段名称
     */
    @Schema(description = "工段名称", required = true)
    private String workshopName;

    @Schema(description = "是否默认展示")
    private Boolean statusDefault;

    @Schema(description = "顺序号")
    private Integer sortNum;

}
