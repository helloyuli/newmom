package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 款式基础信息-部位表
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiExportModelPart  {


    @ExcelProperty(value = "款号")
    private String modelCOde;

    /**
     * 裁片部位code
     */
    @ExcelProperty(value = "布种名称")
    private String partCode;

    /**
     * 裁片部位名称
     */
    @ExcelProperty(value = "裁片名称")
    private String partName;


    /**
     * 对应布料名称
     */
    @ExcelProperty(value = "对应布料")
    private String materialName;




    /**
     * 工艺-字典表详情-name
     */
    @ExcelProperty(value = "加工工艺")
    private String craftDictionaryDetailName;



    @ExcelProperty(value = "供应商")
    private String customerName;


}
