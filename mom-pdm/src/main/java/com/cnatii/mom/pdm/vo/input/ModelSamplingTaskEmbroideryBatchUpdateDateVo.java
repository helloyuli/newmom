package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotEmpty;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 批量修改开发订单印绣花任务表日期VO
 * 支持通过空字符串清空日期字段
 * </p>
 *
 * @author hcy
 * @since 2025-11-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "批量修改开发订单印绣花任务表日期VO")
public class ModelSamplingTaskEmbroideryBatchUpdateDateVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID集合")
    @NotEmpty(message = "ID集合不能为空")
    private List<String> idList;

    @Schema(description = "送出时间，格式：yyyy-MM-dd，空字符串表示清空该字段")
    private String sendOutTime;

    @Schema(description = "预计回期，格式：yyyy-MM-dd，空字符串表示清空该字段")
    private String expectRecycleTime;

    @Schema(description = "实际回期，格式：yyyy-MM-dd，空字符串表示清空该字段")
    private String actualRecycleTime;

}