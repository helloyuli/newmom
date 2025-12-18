package com.cnatii.mom.product.vo.output;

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
 * @ClassName InstructFormCropInfoVo
 * @Description
 * @Author fyname
 * @Date 2023-10-08 14:16
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单裁剪信息保存获取VO")
public class InstructFormCropInfoVo {

    @Schema(description = "设置顺序主键")
    @NotBlank(message = "设置顺序主键为空")
    private String instructSettingSortId;

    @Schema(description = "货号")
    @NotBlank(message = "货号为空")
    private String articleNo;

    @Schema(description = "货号对应的数据列表")
    @NotNull(message = "数据列表为空")
    List<ArticleNoDataSource> articleNoDataSources;

}
