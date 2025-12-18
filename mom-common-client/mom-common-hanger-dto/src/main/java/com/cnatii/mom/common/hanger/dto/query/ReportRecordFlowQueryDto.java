package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 线外单件流报工表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordFlowQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String color;


    /**
     * 工段主键
     */
    private String workshopId;


    /**
     * 工段编码
     */
    private String workshopCode;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工序主键
     */
    private String processId;


    /**
     * 工序编码
     */
    private String processCode;


    /**
     * 工序名称
     */
    @QueryWrapperConfig(field = "process_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processName;


    /**
     * 报工部门主键
     */
    private String reportDeptId;


    /**
     * 报工部门名称
     */
    private String reportDeptName;


    /**
     * 报工人主键
     */
    private String reportPersonId;


    /**
     * 报工人工号
     */
    private String reportPersonWorkNo;


    /**
     * 报工人名称
     */
    private String reportPersonName;


    /**
     * 报工数量
     */
    private Integer reportNum;

    /**
     * 报工日期
     */
    private LocalDate reportDate;

    /**
     * 报工日期起
     */
    @QueryWrapperConfig(field = "report_date", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDate startReportDate;

    /**
     * 报工日期止
     */
    @QueryWrapperConfig(field = "report_date", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDate endReportDate;

    /**
     * 报工时间
     */
    private LocalDateTime reportTime;


    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 修改人
     */
    private String updater;


    /**
     * 修改人名称
     */
    private String updateName;


    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;


}
