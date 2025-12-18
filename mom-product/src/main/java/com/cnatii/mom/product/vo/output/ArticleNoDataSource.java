package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName ArticleNoDataSource
 * @Description
 * @Author fyname
 * @Date 2023-11-09 15:23
 * @Version 1.0
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Schema(description = "货号对应的顺序号尺码信息")
public class ArticleNoDataSource {


    @Schema(description = "款式id")
    String styleId;

    @Schema(description = "序号")
    Integer num;

    @Schema(description = "货号对应的数据列表")
    @NotNull(message = "数据列表为空")
    private List<InstructFormCropInfoGetReportMergerVo> dataSource;
}
