package com.cnatii.mom.report.vo.export;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * 每日资产量导出对象
 *
 * @author WangY
 * @date 2024/09/14
 */
@Setter
@Getter
public class DailyAssetAttendExportVo {

    @Excel(name = "工号")
    private String workNo;

    @Excel(name = "姓名")
    private String userName;

    @Excel(name = "班次")
    private String lineName;

    @Excel(name = "日期")
    private LocalDate dayDate;

    @Excel(name = "打卡时间")
    private String attendTime;
}
