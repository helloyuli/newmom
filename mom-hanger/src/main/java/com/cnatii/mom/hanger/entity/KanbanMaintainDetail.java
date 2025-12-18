package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;


/**
 * <p>
 * 看板数据维护明细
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
public class KanbanMaintainDetail extends TenantEntity implements Serializable {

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
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * @describe 生成的维护日期
     * @author sxm
     * @date 2023/12/29 16:56
     **/
    private LocalDate maintainDate;

    /**
     * 品类ID
     */
    private String styleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 分配数
     */
    private Integer allotmentQuantity;

    /**
     * 计划数
     */
    private Integer plannedQuantity;

    /**
     * 日目标数
     */
    private Integer dailyTargetQuantity;


    /**
     * 后道入库数
     */
    private Integer afterStorageQuantity;


    /**
     * 包装完成数
     */
    private Integer packingQuantity;


    /**
     * 返修次数
     */
    private Integer repairQuantity;


    /**
     * 返修率小于
     */
    private Integer repairRateQuantity;
    /**
     * @Description: 单件用时 SAH
     * @Author: sxm
     * @Date: 2024/8/6 15:17
     */
    private BigDecimal pieceMinute;

    /**
     * 上班开始时间
     */
    private LocalTime workStartTime;

    /**
     * 上班结束时间
     */
    private LocalTime workEndTime;

    /**
     * 出勤人数
     */
    private Integer attendance;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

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
