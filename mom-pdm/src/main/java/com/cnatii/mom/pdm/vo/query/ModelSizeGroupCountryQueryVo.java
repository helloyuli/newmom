package com.cnatii.mom.pdm.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 查询款式尺寸组国家VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-01-XX
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "查询款式尺寸组国家VO")
public class ModelSizeGroupCountryQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款号（模糊查询）")
    private String likeModelCode;
}
