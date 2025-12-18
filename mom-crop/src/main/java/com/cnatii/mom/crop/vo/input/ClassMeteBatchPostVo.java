package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 裁剪班组分配VO
 * </p>
 *
 * @author leon
 * @since 2023-10-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪班组批量分配VO")
public class ClassMeteBatchPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪班组分配id")
    @NotEmpty(message = "裁剪班组分配id不能为空")
    private List<@NotBlank String> idList;

    @Schema(description = "部门主键")
    @NotBlank(message = "部门主键不能为空")
    private String deptId;

    @Schema(description = "部门名字")
  //  @NotBlank(message = "部门名字不能为空")
    private String deptName;

}
