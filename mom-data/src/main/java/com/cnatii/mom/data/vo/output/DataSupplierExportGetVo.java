
package com.cnatii.mom.data.vo.output;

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
 * 供应商信息维护VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Data
@ExcelIgnoreUnannotated
public class DataSupplierExportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "供应商名称")
    private String supplierName;

    @ExcelProperty(value = "供应商编号")
    private String supplierCode;

    @ExcelProperty(value = "供应商地址")
    private String supplierAddress;

    @ExcelProperty(value = "联系人姓名")
    private String contactName;

    @ExcelProperty(value = "联系电话")
    private String contactPhone;

    @ExcelProperty(value = "邮箱")
    private String email;

    @ExcelProperty(value = "备注")
    private String remark;

    @ExcelProperty(value = "创建人")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人")
    private String updateName;

    @ExcelProperty(value = "修改时间")
    private LocalDateTime updateTime;


}
