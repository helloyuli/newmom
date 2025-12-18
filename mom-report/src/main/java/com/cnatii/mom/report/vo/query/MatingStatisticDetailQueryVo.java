package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.PageQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "报工记录表VO")
public class MatingStatisticDetailQueryVo extends PageQueryVo implements Serializable {

    @Schema(description = "id")
    private String id;
    @Schema(description = "workshopId")
    private String workshopId;
    @Schema(description = "state,0未完成，1完成")
    private int state;
}
