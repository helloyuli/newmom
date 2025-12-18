package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产线班组详情表VO
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产线班组详情表VO")
public class LineDeptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产线班组主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "吊挂产线主键")
    private String hangerLineId;

    @Schema(description = "部门班组ID")
    private String deptId;

    @Schema(description = "部门班组Name")
    private String deptName;

    @Schema(description = "组长id")
    private String leaderId;

    @Schema(description = "组长name")
    private String leaderName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    /**
     * 组别代码
     * */
    private String deptCode;
}
