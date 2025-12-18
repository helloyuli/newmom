package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * <p>
 * 线用量工序表导入VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Data
public class LineUsageProcessImportVo {

    /**
     * 工序名称
     */
    @Excel(name = "工序名称", width = 20)
    private String processName;

    /**
     * 车种名称
     */
    @Excel(name = "车种名称", width = 20)
    private String deviceTypeName;

    /**
     * 工段名称
     */
    @Excel(name = "工段名称", width = 20)
    private String workshopName;

    /**
     * 部件名称
     */
    @Excel(name = "部件名称", width = 20)
    private String componentName;
}
