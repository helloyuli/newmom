package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 样衣库位表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣库位表VO")
public class SampleClothingLocalGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键")
    private String key;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "库位主键")
    private String localId;

    @Schema(description = "库位代码")
    private String localCode;

    @Schema(description = "库位名称")
    private String localName;

    @Schema(description = "样衣编号")
    @ExcelProperty(value = "样衣编号", order = 4)
    private String sampleNo;

    @Schema(description = "颜色名称")
    @ExcelProperty(value = "颜色", order = 10)
    private String colorName;

    @Schema(description = "尺码")
    @ExcelProperty(value = "尺寸", order = 11)
    private String measure;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "样衣状态:1-入库|2-出库|3-借出|4-归还|5-装箱|6-报废|7-移库")
    private Integer status;
    private String statusName;
    private String statusName_color;

    @Schema(description = "出库备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    @ExcelProperty(value = "入库人", order = 12)
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty(value = "入库时间", order = 13)
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @ExcelProperty(value = "款号", order = 5)
    @Schema(description = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名", order = 6)
    @Schema(description = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "品牌", order = 7)
    @Schema(description = "品牌")
    private String brandName;

    @ExcelProperty(value = "季度", order = 8)
    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "阶段", order = 9)
    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "性别")
    private String sexDictionaryDetailName;

    @Schema(description = "上下装")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "仓库编码")
    private String warehouseCode;

    @ExcelProperty(value = "仓库名称", order = 1)
    @Schema(description = "仓库名称")
    private String warehouseName;

    @ExcelProperty(value = "库区编号", order = 3)
    @Schema(description = "库区编号")
    private String areaCode;

    @ExcelProperty(value = "areaName", order = 2)
    @Schema(description = "areaName")
    private String areaName;

    @Schema(description = "出库人出库时间(出入库记录列表使用)")
    @ExcelProperty(value = "出库人", order = 14)
    private String outBoundName;

    @Schema(description = "出库时间(出入库记录列表使用)")
    @ExcelProperty(value = "出库时间", order = 15)
    private LocalDateTime outBoundTime;

    @Schema(description = "借出人id")
    private String loanPersonId;

    @Schema(description = "借出人姓名")
    private String loanPersonName;

    @Schema(description = "归还时间")
    private LocalDate returnTime;

    @Schema(description = "借出时间")
    private LocalDateTime loanPersonDate;

    @Schema(description = "所属部门+用户(所在位置)")
    private String position;
    @Schema(description = "操作时间")
    private LocalDateTime operateTime;

    @Schema(description = "装箱码")
    private String packingCode;

    @Schema(description = "装箱码二维码")
    private String packingCodeQr;

    @Schema(description = "按钮显隐控制")
    private String btnsStatus;


    /**
     * 产品线
     */
    @Schema(description = "产品线")
    private String productLine;


    /**
     * 货号
     */
    @Schema(description = "货号")
    private String articleNo;


}
