package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
public class WorkshopAccountQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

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
