package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂产线管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产线管理VO")
public class LineQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂产线表主键")
    private String id;

    @Schema(description = "吊挂产线表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "科室编号(来源:数据字典)")
    private String departmentCode;

    @Schema(description = "产线负责CIID")
    private String sectionCiId;

    @Schema(description = "计划显示(0:否 1:是)")
    private Boolean displayFlag;

}
