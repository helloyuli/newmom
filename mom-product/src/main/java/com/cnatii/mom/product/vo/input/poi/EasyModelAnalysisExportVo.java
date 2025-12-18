package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序法分析表导入VO
 * </p>
 *
 * @author lfh
 * @since 2025-06-03
 */
@Data
public class EasyModelAnalysisExportVo implements Serializable {

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "预估工价")
    private BigDecimal estimateWages;

}
