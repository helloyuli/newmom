package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 看板数据维护
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class KanbanMaintain extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 产线主键
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 状态(0未维护；1已维护)
     */
    private Boolean status;

    /**
     * 出勤人数
     */
    private Integer attendance;

    /**
     * @describe 生成的维护日期
     * @author sxm
     * @date 2023/12/29 16:56
     **/
    private LocalDate maintainDate;

    /**
     * 上班开始时间
     */
    private LocalTime workStartTime;

    /**
     * 上班结束时间
     */
    private LocalTime workEndTime;

    /**
     * 计算效率人员
     */
    private Integer efficiencyPersonnel;

    /**
     * 应到人数
     */
    private Integer arrivePersonnel;

    /**
     * 实到人数
     */
    private Integer actualArrivalsPersonnel;

}
