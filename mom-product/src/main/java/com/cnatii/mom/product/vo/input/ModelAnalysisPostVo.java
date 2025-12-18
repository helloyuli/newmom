package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 款式工序法分析表VO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式工序法分析表VO")
public class ModelAnalysisPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "工序主键列表")
    private List<String> processIdList;

    @Schema(description = "拷贝参数")
    private String param;

    @Schema(description = "请求来源 0-车缝工价创建 1-配套工价创建")
    private Integer source;

    @Schema(description = "工序列表（仅需要传工序名称，工序代码，顺序号）")
    private List<ModelAnalysisProcessAddDto> processList;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "冻结状态(0未冻结|1已冻结)")
    private Boolean freezeStatus;

    @Schema(description = "默认工序编码列表")
    private List<String> defaultProcessCodeList;


}
