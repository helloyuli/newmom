package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工段用户关联表VO
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工段用户关联表VO")
public class WorkshopAccountGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "工段用户关联主键")
    private String id;

    @Schema(description = "工段code")
    private String dataWorkshopCode;

    @Schema(description = "工段主键")
    private String dataWorkshopId;

    @Schema(description = "工段名称")
    private String dataWorkshopName;

    @Schema(description = "用户主键")
    private String accountUserId;

    @Schema(description = "用户名称")
    private String accountUserName;


}
