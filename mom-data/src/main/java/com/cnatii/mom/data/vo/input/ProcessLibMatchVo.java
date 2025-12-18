package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import javax.validation.Valid;

/**
 * 工序匹配对象
 *
 * @author zfkkyjy
 * @date 2024/05/29
 */
@Data
public class ProcessLibMatchVo {

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "部件")
    @NotBlank(message = "部件不能为空")
    private String component;

    @Schema(description = "针梭织代码")
    private String knittingCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

}
