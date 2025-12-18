package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;


import java.io.Serializable;
import java.time.LocalDate;


@Data
public class EasyPoiBiweeklyPlanDateNumberVo implements Serializable {

    @Excel(name = "日期")
    private LocalDate biweeklyDate;

    @Excel(name = "目标产量")
    private Integer targetNumber;

}
