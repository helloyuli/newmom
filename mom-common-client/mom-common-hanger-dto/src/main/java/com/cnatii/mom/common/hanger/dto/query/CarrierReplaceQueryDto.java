package com.cnatii.mom.common.hanger.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class CarrierReplaceQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 吊挂衣架更换表主键
     */
    private String id;

    /**
     * 吊挂衣架更换表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 旧衣架编号
     */
    private String oldCarrierCode;
    /**
    * 精准匹配
    */
    private String  eqOldCarrierCode;

    /**
     * 新衣架编号
     */
    private String newCarrierCode;
    /**
    * 精准匹配
    */
    private String  eqNewCarrierCode;
    private String singleFlowId;
    /**
    * 精准匹配
    */
    private String  eqSingleFlowId;

    /**
     * 款号
     */
    private String style;
    /**
    * 精准匹配
    */
    private String  eqStyle;

    /**
     * 货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 当前产线
     */
    private String currentLineId;
    /**
     * 精准匹配
     */
    private String  eqCurrentLineId;

    /**
     * 当前站位
     */
    private String currentStationId;
    /**
    * 精准匹配
    */
    private String  eqCurrentStationId;

    /**
     * 下一站
     */
    private String nextStationId;
    /**
    * 精准匹配
    */
    private String  eqNextStationId;

    /**
     * 进轨编号
     */
    private String inOrbitCode;
    /**
    * 精准匹配
    */
    private String  eqInOrbitCode;

    /**
     * 下一站的进轨编号
     */
    private String nextOrbitCode;
    /**
    * 精准匹配
    */
    private String  eqNextOrbitCode;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
