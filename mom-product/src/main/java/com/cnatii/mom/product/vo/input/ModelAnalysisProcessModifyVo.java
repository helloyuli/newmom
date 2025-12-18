package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * @Description: 加工方案-裁片工序定义-对应工序工段信息同步至款式工序分析阶段。（对应工序工段变更）
 * @Author: sxm
 * @Date: 2024/3/26 15:02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "加工方案-裁片工序定义")
public class ModelAnalysisProcessModifyVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工段主键")
    @NotBlank(message = "工段主键不能为空")
    private String dataWorkshopId;

    @Schema(description = "工序分析主键列表")
    @NotNull(message = "工序分析主键列表不能为空")
    private List<String> analysisProcessIdList;
}
