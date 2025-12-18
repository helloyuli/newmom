package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName InstructSpreaderDetailPostIndexVo
 * @Description
 * @Author fyname
 * @Date 2023-10-23 17:55
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布详情VO")
public class InstructSpreaderDetailPostIndexVo {

    @Schema(description = "裁剪单主键")
    @NotBlank(message = "裁剪单主键不能为空")
    private String id;

    @Schema(description = "拉布详情")
    @NotNull(message = "拉布详情不能为空")
    private List<InstructSpreaderDetailPostVo> instructSpreaderDetailPostVoList;
}
