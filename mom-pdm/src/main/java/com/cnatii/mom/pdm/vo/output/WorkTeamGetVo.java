package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 班组管理表VO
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
@Schema(description = "班组管理表VO")
public class WorkTeamGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "code")
    private String code;

    @Schema(description = "name")
    private String name;

    /**
     * 迎合前端
     */
    private String workTeamName;



    @Schema(description = "班组编号")
    private String teamNo;

    @Schema(description = "班组名称")
    private String teamName;

    @Schema(description = "人均日产量")
    private BigDecimal dailyProduction;

    @Schema(description = "人数")
    private Integer personNum;

    @Schema(description = "成员名单")
    private String personNameJoint;

    /**
     * 迎合前端
     */
    @Schema(description = "组长")
    private String leaderPersonName;
    @Schema(description = "组长")
    private String leaderName;
    @Schema(description = "组长id")
    private String leaderId;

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

    @Schema(description = "班组类型")
    private String teamType;

    @Schema(description = "班组类型name")
    private String teamTypeName;

    @Schema(description = "成员列表")
    List<WorkTeamPersonGetVo> workTeamPersonList;



    /**
     * 人员主键
     */
    private String personId;


    /**
     * 人员名称
     */
    private String personName;
}
