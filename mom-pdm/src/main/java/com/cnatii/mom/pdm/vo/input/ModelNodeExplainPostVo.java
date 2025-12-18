package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增款式节点说明VO")
public class ModelNodeExplainPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "主键")
    private String id;

    @Schema(description = "节点主键")
    @NotBlank(message = "节点主键不能为空")
    private String nodeId;

    @Schema(description = "节点名称")
    private String nodeName;

    @Schema(description = "附件")
    @NotBlank(message = "附件不能为空")
    private String fileUrl;

    @Schema(description = "设计说明")
    @NotBlank(message = "设计说明不能为空")
    private String designMemo;

}
