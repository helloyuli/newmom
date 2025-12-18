package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 发货信息 导出
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class ShippingOrderExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "发货单编号")
    private String shippingOrderNumber;

    @ExcelProperty(value = "数量")
    private BigDecimal materialQuantity;

    @ExcelProperty(value = "订单状态")
    private String shippingOrderStatusName;

    @ExcelProperty(value = "供应商名称")
    private String customer;

    @ExcelProperty(value = "备注")
    private String remark;

    @ExcelProperty(value = "创建人名称")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人名称")
    private String updateName;

    @ExcelProperty(value = "修改时间")
    private LocalDateTime updateTime;


}
