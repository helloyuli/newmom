package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 获取复版任务进度VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "获取复版任务进度")
public class ModelSamplingTaskRepeatSyncTaskVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 基础数据品牌-主键
     */
    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    /**
     * 季度
     */
    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;
    /**
     * 阶段
     */
    @Schema(description = "阶段")
    private String stageDictionaryDetailCode;
    /**
     * 款号
     */
    @Schema(description = "款号")
    private String modelCode;

    /**
     * 针梭织
     */
    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailCode;

    /**
     * 业务板块主键
     */
    @Schema(description = "业务板块主键")
    private String businessPieceId;

    /**
     * 款号
     */
    @Schema(description = "款号")
    private String likeModelCode;

}
