package com.cnatii.mom.data.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 供应商信息维护VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Data
public class EasyDataSupplierPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "供应商名称")
    @NotBlank(message = "供应商名称不能为空")
    private String customerName;

    @Excel(name = "联系人")
    @NotBlank(message = "联系人不能为空")
    private String contactName;

    @Excel(name = "电话")
    @NotBlank(message = "电话不能为空")
    private String contactPhone;

    @Excel(name = "有效邮箱")
    @NotBlank(message = "有效邮箱不能为空")
    private String email;

    @Excel(name = "描述")
    private String remark;
}
