package com.cnatii.mom.hanger.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 吊挂站位管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂站位管理导出VO")
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class StationExportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "站位编号")
    private String stationCode;

    @ExcelProperty(value = "站位名称")
    private String stationName;

    @Schema(description = "逻辑满战数")
    private Integer maxVolume;

    @Schema(description = "总衣架数")
    private Integer currentVolume;

    @Schema(description = "分配比例")
    private Integer proPortion;

    @Schema(description = "剩余数量")
    private Integer residue;

}
