package com.cnatii.mom.pdm.vo.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "打版任务用户匹配导入VO")
public class EasyModelSamplingTaskUserMatchingVo {

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "品名")
    private String styleClassifyName;

    @Excel(name = "品牌")
    private String brandName;

    @Excel(name = "季度")
    private String quarterDictionaryDetailCode;

    @Excel(name = "纸样师")
    private String userName;
}
