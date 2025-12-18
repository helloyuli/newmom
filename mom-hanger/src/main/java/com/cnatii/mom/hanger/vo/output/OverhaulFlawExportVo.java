package com.cnatii.mom.hanger.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 导出检修疵点记录表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@ExcelIgnoreUnannotated
@Builder
public class OverhaulFlawExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value =  "工序名称")
    private String processLibName;

    @ExcelProperty(value =  "工序编码")
    private String processLibCode;

    @ExcelProperty(value =  "工序号")
    private Integer sortNum;

    @ExcelProperty(value =  "疵点名称")
    private String flawName;

    @ExcelProperty(value =  "疵点编码")
    private String flawCode;

    @ExcelProperty(value =  "检修是否完成")
    private String finishStatusName;

    @ExcelProperty(value =  "工序站位")
    private String stationName;

    @ExcelProperty(value =  "创建人名称")
    private String createName;

    @ExcelProperty(value =  "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value =  "修改人名称")
    private String updateName;

    @ExcelProperty(value =  "修改时间")
    private LocalDateTime updateTime;


}
