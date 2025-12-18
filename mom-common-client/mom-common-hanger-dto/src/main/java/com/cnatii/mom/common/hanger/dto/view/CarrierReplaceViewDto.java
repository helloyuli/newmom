package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂衣架更换表流水信息DTO
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CarrierReplaceViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 吊挂衣架更换表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 旧衣架编号
     */
    private String oldCarrierCode;

    /**
     * 新衣架编号
     */
    private String newCarrierCode;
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
     * 当前产线
     */
    private String currentLine;

    /**
     * 当前站位
     */
    private String currentStationId;
    /**
     * 当前站位
     */
    private String currentStation;

    /**
     * 下一站
     */
    private String nextStationId;

    /**
     * 进轨编号
     */
    private String inOrbitCode;

    /**
     * 下一站的进轨编号
     */
    private String nextOrbitCode;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}
