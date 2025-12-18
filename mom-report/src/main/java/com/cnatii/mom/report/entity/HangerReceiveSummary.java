package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 领裁日志
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class HangerReceiveSummary extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 领裁数量
     */
    private Integer num;

    /**
     * 扫描菲票汇总数量
     */
    private Integer summaryQuantity;
    /**
     *  领裁日志数量
     */
    private Integer receiveQuantity;
    /**
     * 是否校正
     */
    private Boolean isCorrection;
    /**
     * 校正用户ID
     */
    private String correctionUserId;
    /**
     * 校正用户
     */
    private String correctionUserName;
    /**
     * 校正时间
     */
    private LocalDateTime correctionTime;
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
