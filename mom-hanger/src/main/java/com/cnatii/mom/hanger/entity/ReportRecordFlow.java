package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 线外单件流报工表
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReportRecordFlow extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 报工时间
     */
    private LocalDateTime reportTime;

    /**
     * 尺码
     * */
    private String measure;


}
