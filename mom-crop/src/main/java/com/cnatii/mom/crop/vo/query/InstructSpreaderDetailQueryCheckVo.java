package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 拉布记录详情VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布记录详情VO")
public class InstructSpreaderDetailQueryCheckVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "裁剪指令主键")
    @NotBlank(message = "裁剪指令主键不能为空")
    private String id;

    @Schema(description = "面料编码")
    @NotBlank(message = "面料编码不能为空")
    private String materialCode;

}
