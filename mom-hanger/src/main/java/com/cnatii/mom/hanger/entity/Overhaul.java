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

/**
 * <p>
 * 吊挂检修表
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class Overhaul extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂检修主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 单件流编码
     */
    private String singleFlowCode;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 检修类型(1:组检|2:返修:3:终检)
     */
    private Integer overhaulType;

    /**
     * 检修状态(0:瑕疵|默认1:合格)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean overhaulStatus;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 检修站位ID
     */
    private String stationId;

    /**
     * 检修站位编码
     */
    private String stationCode;

    /**
     * 检修站位名称
     */
    private String stationName;

    /**
     * 检修是否完成(0:否|1:是|2:废弃)
     */
    private Integer finishStatus;

    /**
     * 检修疵点项数量
     */
    private Integer flawNum;

    /**
     * 检修疵点工序数量
     */
    private Integer processNum;

    /**
     * 检修次数(单件流检修次数)
     */
    private Integer overhaulNum;

    /**
     * 产线类型: 1线内, 2线外
     */
    private Integer lineType;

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
}
