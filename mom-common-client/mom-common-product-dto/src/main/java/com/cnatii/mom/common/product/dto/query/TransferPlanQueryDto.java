package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


/**
 * <p>
 * 转款计划表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TransferPlanQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 待排产订单池主表id
     */
    private String id;

    /**
     * 待排产订单池主表id列表
     */
    private List<String> idList;

    /**
     * 主计划id
     */
    private String masterPlanId;

    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolId;

    /**
     * 班组产线主键
     */
    private String lineId;

    /**
     * 班组产线name
     */
    private String lineName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code(新款)
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 下线旧款主键
     */
    private String oldModelId;
    /**
     * 下线旧款code
     */
    private String oldModelCode;

    /**
     * 订单总数
     */
    private Integer orderNum;

    /**
     * 分配数量
     */
    private Integer allocationNum;

    /**
     * 新款上线/老款下线(时间节点)
     */
    private LocalDate handoverTime;

    /**
     * 培训时间
     */
    private LocalDate trainTime;

    /**
     * 销售订单id
     */
    private String orderId;

    /**
     * 待排产订单池主表绑定id
     */
    private String waitOrderPoolBindId;

    /**
     * 合同交期
     */
    private LocalDate contractDeliveryTime;

    /**
     * 面料交期
     */
    private LocalDate fabricProcureDeliveryTime;

    /**
     * 辅料交期
     */
    private LocalDate materialProcureDeliveryTime;

    /**
     * 裁片配套日期
     */
    private LocalDate cropMatingTime;

    /**
     * 裁剪配齐日期
     */
    private LocalDate cropCompleteTime;

    /**
     * 产前样/报补裁日期
     */
    private LocalDate produceBeforeSupplementTime;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 上线状态 0-待上线 1-已上线
     */
    @QueryWrapperConfig(field = "start_line_status", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Boolean startLineStatus;
}
