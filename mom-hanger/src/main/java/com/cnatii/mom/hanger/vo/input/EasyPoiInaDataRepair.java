package com.cnatii.mom.hanger.vo.input;


import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * 用户批量导入对象
 *
 * @author leon
 * @date 2023/02/02
 */
@Data
public class EasyPoiInaDataRepair {

    //{"carrierCodeList":[], "line_code":"15", "station_code":"1515", "infeed_code":"151501", "minPackageId":"1900000000000000000"}

    @Excel(name = "carrier_code")
    @NotBlank(message = "衣架号不能为空")
    private String carrier_code;

    @Excel(name = "line_code")
    @NotBlank(message = "线号不能为空")
    private String line_code;

    @Excel(name = "station_code")
    @NotBlank(message = "站位号不能为空")
    private String station_code;

    @Excel(name = "infeed_code")
    @NotBlank(message = "站位进轨号不能为空")
    private String infeed_code;

    @Excel(name = "minPackageId")
    @NotBlank(message = "小包码id不能为空")
    private String minPackageId;

}
