package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 款式节点说明VO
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
@Schema(description = "款式节点编辑保存说明")
public class ModelNodeExplainSaveVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    /**
     *商品意见
     */
    @Schema(description = "商品意见")
    private String commodityMemo;
    /**
     *质管意见
     */
    @Schema(description = "质管意见")
    private String qualityManagementMemo;
    /**
     *技转意见
     */
    @Schema(description = "技转意见")
    private String technologyTransferMemo;

    @Schema(description = "款式节点列表")
    transient List<ModelNodeExplainPostVo> postVoList;
}
