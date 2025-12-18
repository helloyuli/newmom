package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelIgnore;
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
 * 样衣流向日志VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣流向日志VO")
public class SampleClothingFlowLogGetVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @ExcelIgnore
    private String id;

    @Schema(description = "租户号")
    @ExcelIgnore
    private String tenantId;

    @Schema(description = "样衣流转编码")
    @ExcelProperty(value = "出入库编号", order = 1)
    private String logCode;

    @Schema(description = "库位主键")
    @ExcelIgnore
    private String localId;

    @Schema(description = "库位代码")
    @ExcelIgnore
    private String localCode;

    @Schema(description = "库位名称")
    @ExcelProperty(value = "库位", order = 6)
    private String localName;

    @Schema(description = "样衣编号")
    @ExcelProperty(value = "样衣编号", order = 2)
    private String sampleNo;

    @Schema(description = "款式主键")
    @ExcelIgnore
    private String modelId;

    @ExcelProperty(value = "款号", order = 10)
    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "备注")
    @ExcelIgnore
    private String memo;

    @Schema(description = "样衣流转状态 1-入库 2-出库 3-借出 4-归还")
    @ExcelIgnore
    private Integer status;

    @ExcelProperty(value = "入库状态", order = 7)
    private String statusName;

    @Schema(description = "创建人")
    @ExcelIgnore
    private String creator;

    @Schema(description = "创建人名称")
    @ExcelProperty(value = "入库人", order = 8)
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty(value = "入库时间", order = 9)
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    @ExcelIgnore
    private String updater;

    @Schema(description = "修改人名称")
    @ExcelIgnore
    private String updateName;

    @Schema(description = "修改时间")
    @ExcelIgnore
    private LocalDateTime updateTime;

    @Schema(description = "颜色名称")
    @ExcelProperty(value = "颜色", order = 14)
    private String colorName;

    /**
     * 货号
     */
    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    @ExcelProperty(value = "尺码", order = 15)
    private String measure;

    @ExcelProperty(value = "品名", order = 11)
    @Schema(description = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "品牌", order = 12)
    @Schema(description = "品牌")
    private String brandName;

    @ExcelProperty(value = "季度", order = 13)
    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "阶段", order = 3)
    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "仓库名称", order = 4)
    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "仓库code")
    @ExcelIgnore
    private String warehouseCode;

    @Schema(description = "库区")
    @ExcelIgnore
    private String areaCode;

    @ExcelProperty(value = "库区", order = 5)
    @Schema(description = "库区名称")
    private String areaName;

    @Schema(description = "所属部门")
    @ExcelIgnore
    private String deptName;

    @Schema(description = "主题")
//    @ExcelProperty(value = "主题", order = 15)
    private String topicName;

}
