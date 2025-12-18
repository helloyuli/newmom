package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 填充信息VO
 * </p>
 *
 * @author claude
 * @since 2025-07-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "填充信息VO")
public class ModelStuffingInfoGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "填充信息")
    private List<ModelStuffingInfoVo> stuffingInfoList;
}