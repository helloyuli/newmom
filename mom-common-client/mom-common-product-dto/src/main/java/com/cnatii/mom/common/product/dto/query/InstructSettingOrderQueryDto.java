package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工作指令单裁款式国家订单DTO
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSettingOrderQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 工作指令单款式设置主键
     */
    private String instructSettingSortId;

    /**
     * 工作指令单款式设置主键
     */
    private List<String> instructSettingSortIdList;

    /**
    * 精准匹配
    */
    private String  eqInstructSettingSortId;

    /**
     * 货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 尺码
     */
    private String measures;
    /**
    * 精准匹配
    */
    private String  eqMeasures;

    /**
     * 订单数量
     */
    private Integer orderNum;

    /**
     * 加裁数量
     */
    private Integer cutNum;

    /**
     * 合计数量
     */
    private Integer sumNum;

    /**
     * 裁剪数量
     */
    private Integer cropNum;

    /**
     * 差异数量
     */
    private Integer diffNum;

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
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;

    /**
     * 生产单主键
     */
    private String productionOrderId;

    /**
     * 生产单主键
     */
    private List<String> productionOrderIdList;

    /**
    * 裁剪指令单主表id
    */
    private List<String> productInstructCropIdList;

}
