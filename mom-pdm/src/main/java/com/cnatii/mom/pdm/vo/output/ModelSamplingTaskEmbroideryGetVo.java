package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 开发订单印绣花任务表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "开发订单印绣花任务表VO")
public class ModelSamplingTaskEmbroideryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "打样任务主键")
    private String sampleingTaskId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式号")
    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;

    @Schema(description = "颜色组主键")
    private String colorGroupId;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "基础数据物料主键")
    private String materialId;

    @Schema(description = "材料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "材料名称(基础数据-物料name)")
    @ExcelProperty(value = "物料名称", order = 4)
    private String materialName;

    @Schema(description = "物料颜色")
    @ExcelProperty(value = "物料颜色", order = 5)
    private String itemColor;

    @Schema(description = "大类代码")
    private String bigCategoryCode;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "印绣花类型")
    @ExcelProperty(value = "印绣花类型", order = 12)
    private String printEmbroideryType;

    @Schema(description = "印绣花编号")
    private String printEmbroideryNo;

    @Schema(description = "印绣花工艺要求")
    @ExcelProperty(value = "印绣花工艺", order = 6)
    private String printEmbroiderySpecification;

    @Schema(description = "印绣花尺寸")
    @ExcelProperty(value = "印绣花尺寸", order = 11)
    private String printEmbroiderySize;

    @Schema(description = "适用部位")
    @ExcelProperty(value = "使用部位", order = 13)
    private String usePart;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "个数")
    private Integer number;

    @Schema(description = "供应商(印绣花厂)")
    @ExcelProperty(value = "印绣花厂", order = 20)
    private String customerName;

    @Schema(description = "温度")
    private BigDecimal temperature;

    @Schema(description = "送出时间")
    @ExcelProperty(value = "送出时间", order = 22)
    private LocalDate sendOutTime;

    @Schema(description = "预计回期")
    @ExcelProperty(value = "预计回期", order = 23)
    private LocalDate expectRecycleTime;

    @Schema(description = "实际回期")
    @ExcelProperty(value = "实际回期", order = 24)
    private LocalDate actualRecycleTime;

    @Schema(description = "备注")
    @ExcelProperty(value = "备注", order = 25)
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    @Schema(description = "回收状态")
    @ExcelProperty(value = "回收状态", order = 2)
    private String recycleName;

    @Schema(description = "订单状态")
    @ExcelProperty(value = "回收状态", order = 3)
    private String developOrderStatusName;

    @Schema(description = "品名")
    @ExcelProperty(value = "品名", order = 7)
    private String styleClassifyName;


    @Schema(description = "品牌")
    @ExcelProperty(value = "品牌", order = 8)
    private String brandName;

    @Schema(description = "季度")
    @ExcelProperty(value = "季度", order = 9)
    private String quarterDetailName;

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段", order = 10)
    private String stageDetailName;

    @Schema(description = "数量")
    @ExcelProperty(value = "数量", order = 18)
    private Integer totalArticleNoQuantity;

    @Schema(description = "交期")
    @ExcelProperty(value = "交期", order = 19)
    private LocalDate deliveryTime;

    @Schema(description = "裁剪时间")
    @ExcelProperty(value = "裁剪时间", order = 21)
    private LocalDateTime cropActualFinishTime;

    @Schema(description = "针梭织名称")
    @ExcelProperty(value = "针梭织", order = 14)
    private String knitWovenName;

    @Schema(description = "针梭织代码")
    private String knitWovenCode;

    @Schema(description = "系列主键")
    private String seriesId;

    @Schema(description = "系列")
    @ExcelProperty(value = "系列", order = 16)
    private String seriesName;

    @Schema(description = "业务板块主键")
    private String businessPieceId;

    @Schema(description = "主题")
    @ExcelProperty(value = "主题", order = 15)
    private String topicName;

    @Schema(description = "业务板块名称")
    @ExcelProperty(value = "业务板块", order = 15)
    private String businessPieceName;



    /**
     * 产品线
     */
    @Schema(description = "产品线")
    @ExcelProperty(value = "产品线", order = 17)
    private String productLine;

    /**
     * 复版(0-否 1-是)
     */
    @Schema(description = "复版(0-否 1-是)")
    private Boolean repeatType;
}
