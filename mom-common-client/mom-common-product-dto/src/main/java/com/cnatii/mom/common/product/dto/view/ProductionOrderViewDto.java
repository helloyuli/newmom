package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产订单表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 生产订单号
     */
    private String productionNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 预订单数量
     */
    private Integer preOrderQuantity;

    /**
     * 初订单数量
     */
    private Integer firstOrderQuantity;

    /**
     * 最终订单数量
     */
    private Integer finalOrderQuantity;

    /**
     * 正式订单数量
     */
    private Integer confirmOrderQuantity;

    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 生产状态
     */
    private Integer productionStatus;


    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 翻单状态(0-否,1-是)
     * */
    private Integer replicationStatus;

    /**
     * 翻单状态名称
     */
    private String replicationStatusName;

    /**
     * 季度代码
     * */
    private String quarterCode;

    /**
     * 季度名称
     * */
    private String quarterName;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 品名
     * */
    private String styleClassifyName;

    /**
     * 阶段名称
     * */
    private String stageName;

    /**
     * 针梭织
     * */
    private String knitWovenName;

    /**
     * 业务板块
     * */
    private String businessPieceName;

    /**
     * 系列名称
     * */
    private String seriesName;

    /**
     * 故事包
     */
    private String storyPack;

    /**
     * 生产状态名称
     * */
    private String productionStatusName;

    /**
     * 短出数
     * */
    private Integer shortageQuantity;

    /**
     * 款式色域集合
     */
    private List<ModelColourGroupViewDto> modelColourGroupList;


    /**
     * btnsStatus： 0： 展示手工完成按钮， 1：不展示
     */
    private Integer btnsStatus;


    /**
     * 最后订单批次
     */
    private String lastOrderBatch;


    /**
     * 最后订单批次名称
     */
    private String lastOrderBatchName;

    /**
     * 套装标识单个
     */
    private String suit;


}
