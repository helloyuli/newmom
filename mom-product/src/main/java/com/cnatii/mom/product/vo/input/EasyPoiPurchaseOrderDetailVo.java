package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 材料详情导入对象
 *
 * @author WangY
 * @date 2024/05/09
 */
@Data
public class EasyPoiPurchaseOrderDetailVo {

    @Excel(name = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Excel(name = "供应商简称")
    @NotBlank(message = "供应商简称不能为空")
    private String materialsFactory;

    @Excel(name = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Excel(name = "预下单数")
    private Long preOrderQuantity;

    @Excel(name = "批板信息")
    private String batchBoardInformation;

    @Excel(name = "条件")
    private String orderCondition;

    @Excel(name = "物料配套交货期")
    private LocalDateTime coordinateMaterialDeliveryDate;

    @Excel(name = "首回交期")
    private LocalDateTime firstDeliveryDate;

    @Excel(name = "跟进交期")
    private LocalDateTime deliveryScheduleTracking;

    @Excel(name = "要求最晚材料配套期")
    private LocalDateTime latestMaterialDate;
}
