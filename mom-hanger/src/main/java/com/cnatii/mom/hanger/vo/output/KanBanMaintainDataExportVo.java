package com.cnatii.mom.hanger.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 看板数据导入
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
public class KanBanMaintainDataExportVo implements Serializable {

    @Excel(name = "日期")
    private LocalDate maintainDate;

    @Excel(name = "班组")
    private String deptName;

    @Excel(name = "应到人数")
    private Integer arrivePersonnel;

    @Excel(name = "实到人数")
    private Integer actualArrivalsPersonnel;

    @Excel(name = "计效率人员")
    private Integer efficiencyPersonnel;
}
