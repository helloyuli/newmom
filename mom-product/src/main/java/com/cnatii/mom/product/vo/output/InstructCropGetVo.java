package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪指令单主表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪指令单主表VO")
public class InstructCropGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "裁剪指令单号")
    private String instructCropCode;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段name")
    private String stageDictionaryDetailName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "裁剪指令单类型(1-销售订单 2-补裁 3-培训样)")
    private Integer instructCropType;
    @Schema(description = "裁剪指令单类型(1-销售订单 2-补裁 3-培训样)")
    private String instructCropTypeName;

    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "订单批次")
    private String orderBatch;

    @Schema(description = "订单批次中文")
    private String orderBatchName;

    @Schema(description = "指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)")
    private Integer cropStatus;

    @Schema(description = "指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)")
    private String cropStatusName;

    @Schema(description = "生产单主键")
    private String productionOrderId;


    @Schema(description = "生产单编码")
    private String productionNumber;


    @Schema(description = "唛架配套数")
    private String markerNum;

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


    @Schema(description = "下单数")
    private Integer settingOrderNum;


    /**
     * 套装标识单个
     */
    @Schema(description = "唛架配套数")
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    @Schema(description = "套装标识单个")
    private String suit;


    /**
     * 按钮状态
     * 1-编辑 删除 确认唛架
     * 2-编辑 删除 下发裁剪
     * 2-查看 取消裁剪
     */
    @Schema(description = "按钮状态\n" +
            "1-编辑 删除 确认唛架\n" +
            "2-编辑 删除 下发裁剪\n" +
            "3-查看 取消裁剪")
    private Integer btnsStatus;

    /**
     * 生管按钮状态
     */
    @Schema(description = "生管按钮状态 （0-否  1-是生管）")
    private Integer productionControlStatus;

}
