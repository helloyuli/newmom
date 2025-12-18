package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 待排产订单池订单明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "待排产订单池订单明细表VO")
public class WaitOrderPoolItemGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "待排产订单池主表id")
    private String id;



    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;
    private transient Object modelCode_cellConfig;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;
    private transient Object styleClassifyName_cellConfig;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;
    private transient Object brandName_cellConfig;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;
    private transient Object quarterDictionaryDetailName_cellConfig;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    private transient Object stageDictionaryDetailName_cellConfig;


    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "SAH")
    private BigDecimal sah;
    private transient Object sah_cellConfig;

    @Schema(description = "订单总数")
    private Integer totalOrderNum;

    private transient Object totalOrderNum_cellConfig;


    @Schema(description = "销售订单id")
    private String orderId;

    @Schema(description = "待排产订单池主表合并id")
    private String waitOrderPoolId;

    @Schema(description = "待排产订单池主表绑定id")
    private String waitOrderPoolBindId;

    @Schema(description = "合同交期")
    private LocalDate contractDeliveryTime;

    @Schema(description = "订单交期")
    private LocalDate orderDeliveryTime;

    @Schema(description = "面料交期")
    private LocalDate fabricDeliveryTime;

    @Schema(description = "辅料交期")
    private LocalDate materialDeliveryTime;

    @Schema(description = "订单数量")
    private Integer orderNum;

    @Schema(description = "预下单已排(开始)数量")
    private Integer startOrderNum;

    @Schema(description = "预排产数量")
    private Integer budgetOrderNum;


    /**
     * 勾选状态 0-否  1-是
     */
    @Schema(description = "勾选状态")
    private Boolean selectStatus;

    /**
     * 拆合交期禁用
     */
    private transient Object selectStatus_cellConfig;


    /**
     * 隐藏使用 0-否  1-是
     */
    @Schema(description = "隐藏使用")
    private Boolean hideUsedStatus;


    /**
     * 按钮合并
     */
    private transient Object btn_cellConfig;
    /**
     * 前端规定字段-表格复选框单元格列合并
     */
    private transient Object rowSelection_cellConfig;


    /**
     * 前端按钮显示状态
     */
    private Integer btnsStatus;


    /**
     * 阶段汇总(大货/预下单/补单)
     */
    private String stageDictionaryDetailNameJoint;

    private transient Object stageDictionaryDetailNameJoint_cellConfig;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;
}
