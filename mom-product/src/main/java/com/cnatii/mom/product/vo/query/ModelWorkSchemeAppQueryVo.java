package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @Description: 移动端加工方案设置裁片查询
 * @Author: sxm
 * @Date: 2024/3/26 11:25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "移动端加工方案设置裁片查询")
public class ModelWorkSchemeAppQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号主键")
    private String modelId;

    @Schema(description = "裁片主键")
    private String modelPartId;

    @Schema(description = "裁片名称")
    private String modelPartName;

    @Schema(description = "布种编码")
    private String modelPartCode;

    @Schema(description = "工段主键")
    private String workshopId;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "套装标识单个")
    private String suit;
}
