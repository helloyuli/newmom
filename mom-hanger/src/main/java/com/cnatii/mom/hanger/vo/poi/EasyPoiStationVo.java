package com.cnatii.mom.hanger.vo.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;


/**
 * 导出站台信息
 *
 * @author zyj
 * @date 2025/11/24
 */
@Data
public class EasyPoiStationVo {

    @ExcelProperty(value = "产线编号")
    private String lineCode;

    @ExcelProperty(value = "产线名称")
    private String lineName;

    @ExcelProperty(value = "站位编号")
    private String stationCode;

    @ExcelProperty(value = "站位名称")
    private String stationName;

    @ExcelProperty(value = "站位类型")
    private String stationTypeName;

    @ExcelProperty(value = "站位状态")
    private String stationStatusName;

    @ExcelProperty(value = "逻辑满战数")
    private Integer maxVolume;

    @ExcelProperty(value = "衣架在轨数")
    private Integer onTrackVolume;

    @ExcelProperty(value = "衣架在途数")
    private Integer onTransitVolume;

    @ExcelProperty(value = "总衣架数")
    private Integer currentVolume;

    @ExcelProperty(value = "当前员工")
    private String currentUserName;

    @ExcelProperty(value = "对应工位")
    private String worktionName;

    @ExcelProperty(value = "备注")
    private String remarks;

    @ExcelProperty(value = "创建人名称")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人名称")
    private String updateName;

    @ExcelProperty(value = "修改时间")
    private LocalDateTime updateTime;

    @ExcelProperty(value = "pc修改人名称")
    private String pcUpdateName;

    @ExcelProperty(value = "pc修改时间")
    private LocalDateTime pcUpdateTime;

}
