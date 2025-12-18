package com.cnatii.mom.account.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class UserInfoQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "离职类型(辞职，自离，晋升，开除。)")
    private String leavingType;

    @Schema(description = "入职时间起", example = "2021-08-20")
    private LocalDate startEntryDate;

    @Schema(description = "入职时间止", example = "2025-08-20")
    private LocalDate endEntryDate;

}
