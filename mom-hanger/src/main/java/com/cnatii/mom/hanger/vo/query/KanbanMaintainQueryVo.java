package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 看板数据维护VO
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "看板数据维护VO")
public class KanbanMaintainQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;
    private String id;

    @Schema(description = "列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产线主键")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "状态(0未维护；1已维护)")
    private Boolean status;

    @Schema(description = "出勤人数")
    private Integer attendance;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "生成的维护日期")
    private LocalDate maintainDate;

    @Schema(description = "班组id")
    private String deptId;

    @Schema(description = "计算效率人员")
    private Integer efficiencyPersonnel;

    @Schema(description = "应到人数")
    private Integer arrivePersonnel;

    @Schema(description = "实到人数")
    private Integer actualArrivalsPersonnel;

}
