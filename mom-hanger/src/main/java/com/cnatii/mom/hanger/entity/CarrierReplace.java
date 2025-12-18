package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 衣架更换流水表
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class CarrierReplace extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 旧衣架编号
     */
    private String oldCarrierCode;

    /**
     * 新衣架编号
     */
    private String newCarrierCode;

    /**
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 当前产线
     */
    private String currentLineId;

    /**
     * 当前站位
     */
    private String currentStationId;

    /**
     * 进轨编号
     */
    private String inOrbitCode;

    /**
     * 下一站
     */
    private String nextStationId;

    /**
     * 下一站的进轨编号
     */
    private String nextOrbitCode;

}
