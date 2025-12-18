package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 部门表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新部门表VO")
public class DeptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "部门序号", required = true)
    @NotBlank(message = "部门序号不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "部门名称")
    private String name;

    @Schema(description = "部门编码")
    private String deptCode;

    @Schema(description = "部门等级")
    private Byte deptLevel;
    /**
     * 部门类型 DeptTypeEnum
     */
    private Integer deptType;

    @Schema(description = "部门层级代码")
    private String wholeCode;

    @Schema(description = "上级部门序号")
    private String parentId;
    /**
     * 工段id
     */
    @Schema(description = "工段id")
    private String workshopId;

    /**
     * 工段名称
     */
    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "顺序号")
    private Integer sortNum;

}
