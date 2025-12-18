package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 手工打菲
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class HumanBill extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 手工打菲主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 吊挂产线ID
     */
    private String lineId;


    /**
     * 吊挂产线名称
     */
    private String lineName;


    /**
     * 吊挂产线编号
     */
    private String lineCode;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 颜色
     */
    private String color;


    /**
     * 顺序号
     */
    private Integer nextId;


    /**
     * 总件数
     */
    private Integer number;


    /**
     * 校准状态(默认0:未同步|1:已同步)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean alignStatus;

    /**
     * 同步人
     */
    private String alignUpdater;

    /**
     * 同步时间
     */
    private LocalDateTime alignTime;

    /**
     * 单件流生成状态(默认0:未生成|1:已生成)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean makeStatus;

    /**
     * 单件流生成人
     */
    private String makeUpdater;

    /**
     * 单件流生成时间
     */
    private LocalDateTime makeTime;
}
