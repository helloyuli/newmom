package com.cnatii.mom.report.vo.export;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 每日资产量导出对象
 *
 * @author WangY
 * @date 2024/09/14
 */
@Setter
@Getter
public class DailyAssetVolumeExportVo {

    @Excel(name = "班组")
    private String lineName;

    @Excel(name = "日期")
    private LocalDate dayDate;

    /**
     * 员工ID
     */
    private String userId;

//    @Excel(name = "员工", needMerge = true, mergeVertical = true)
    @Excel(name = "员工")
    private String userName;

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "货号")
    private String articleNo;

    @Excel(name = "工序名称")
    private String processLibName;

    @Excel(name = "工序编码")
    private String processLibCode;

    /**
     * 单价
     */
    @Excel(name = "单价")
    private BigDecimal price;

    /**
     * 单工序金额
     */
    @Excel(name = "金额")
    private BigDecimal amount;

    /**
     * 员工金额
     * */
//    @Excel(name = "金额", needMerge = true, mergeVertical = true)
//    @Excel(name = "金额")
//    private BigDecimal userAmount;


}
