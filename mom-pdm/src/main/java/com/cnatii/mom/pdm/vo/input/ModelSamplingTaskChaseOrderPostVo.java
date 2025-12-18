package com.cnatii.mom.pdm.vo.input;

import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.fasterxml.jackson.databind.JsonNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 打样任务追单VO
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
@Schema(description = "打样任务追单VO")
public class ModelSamplingTaskChaseOrderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式信息")
    private List<ModelViewDto> modelModelViewDtoList;

    @Schema(description = "打样任务主键")
    private String id;

    @Schema(description = "款式id")
    private String modelId;
    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "是否追单(0:否 1:是)")
    private Boolean chaseOrder;

    @Schema(description = "订单交期")
    private LocalDate deliveryTime;

    @Schema(description = "复版(0-否 1-是)")
    private Boolean repeatType;

    @Schema(description = "复版类型备注")
    private String repeatTypeMemo;

    @Schema(description = "细码表信息")
    private transient JsonNode param;

    /**
     * 同步状态(0-未同步 1-已同步)
     * 0- 新增过来的
     * 1-三方接口同步过来的数据
     */
    @Schema(description = "同步状态(0-未同步 1-已同步)")
    private Boolean syncStatus;

    /**
     * 任务确认状态(1-待确定   2-已确定)
     */
    private Integer taskStatus;

    /**
     * 颜色组主键
     */
    private String colorGroupId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 指定 阶段次数
     */
    private Integer frequency;

}
