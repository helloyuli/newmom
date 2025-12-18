package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 款式基础信息-关联色域VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
public class ModelMasterPlanImportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name =  "工厂")
    private String factory;

    @Excel(name =  "新组别")
    private String lineCode;

    @Excel(name =  "楼层")
    private String floor;

    @Excel(name =  "原组别")
    private String oldDeptName;

    @Excel(name =  "组长")
    private String groupLeader;

    @Excel(name =  "人数")
    private Integer peopleNumber;

    @Excel(name =  "季度")
    private String quarter;

    @Excel(name =  "品牌")
    private String brandName;

    @Excel(name =  "款号")
    private String modelCode;

    @Excel(name =  "品名")
    private String styleClassifyName;

    @Excel(name =  "SAH")
    private BigDecimal singleSah;

    @Excel(name =  "订单数")
    private Integer totalOrderNum;

    @Excel(name =  "分配数")
    private Integer allocationNum;

    @Excel(name =  "总SAH")
    private BigDecimal totalSah;

    @Excel(name =  "完成数")
    private Integer totalCompleteOrderNum;

    @Excel(name =  "剩余数")
    private Integer remainingNum;

    @Excel(name =  "原计划目标产量")
    private Integer beforePlanTargetNum;

    @Excel(name =  "调整后计划目标量")
    private Integer afterPlanTargetNum;

    @Excel(name =  "实际日产量")
    private Integer actualYieldDay;

    @Excel(name =  "实际效率")
    private BigDecimal actualEfficiency;

    @Excel(name =  "原计划效率")
    private BigDecimal oldPlanEfficiency;

    @Excel(name =  "调整后计划效率")
    private BigDecimal adjustPlanEfficiency;

    @Excel(name =  "剩余天数")
    private Integer remainingDayNum;

    @Excel(name =  "上线日期")
    private LocalDate goOnlineDate;

    @Excel(name =  "下线日期")
    private LocalDate offlineDate;

    @Excel(name =  "实际台产")
    private BigDecimal actualTaiwanProduction;

    @Excel(name =  "计划台产")
    private BigDecimal planTaiwanProduction;

    @Excel(name =  "分批货期")
    private String deliveryDateJoin;

}
