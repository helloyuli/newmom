package com.cnatii.mom.pdm.vo.poi;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Schema(description = "开发订单印绣花任务表导出")
public class EasyModelSamplingTaskEmbroideryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式号")
    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;


    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;


    @ExcelProperty(value = "物料名称", order = 4)
    private String materialName;

    @ExcelProperty(value = "物料颜色", order = 5)
    private String itemColor;

    @ExcelProperty(value = "印绣花类型", order = 12)
    private String printEmbroideryType;


    @ExcelProperty(value = "印绣花工艺", order = 6)
    private String printEmbroiderySpecification;

    @ExcelProperty(value = "印绣花尺寸", order = 11)
    private String printEmbroiderySize;

    @ExcelProperty(value = "使用部位", order = 13)
    private String usePart;


    @ExcelProperty(value = "印绣花厂", order = 20)
    private String customerName;


    @ExcelProperty(value = "送出时间", order = 22)
    private LocalDate sendOutTime;

    @ExcelProperty(value = "预计回期", order = 23)
    private LocalDate expectRecycleTime;

    @ExcelProperty(value = "实际回期", order = 24)
    private LocalDate actualRecycleTime;

    @ExcelProperty(value = "备注", order = 25)
    private String memo;


    @ExcelProperty(value = "回收状态", order = 2)
    private String recycleName;

    @ExcelProperty(value = "订单状态", order = 3)
    private String developOrderStatusName;

    @ExcelProperty(value = "品名", order = 7)
    private String styleClassifyName;


    @ExcelProperty(value = "品牌", order = 8)
    private String brandName;

    @ExcelProperty(value = "季度", order = 9)
    private String quarterDetailName;

    @ExcelProperty(value = "阶段", order = 10)
    private String stageDetailName;

    @ExcelProperty(value = "数量", order = 18)
    private Integer totalArticleNoQuantity;

    @ExcelProperty(value = "交期", order = 19)
    private LocalDate deliveryTime;

    @ExcelProperty(value = "裁剪时间", order = 21)
    private LocalDateTime cropActualFinishTime;

    @ExcelProperty(value = "针梭织", order = 14)
    private String knitWovenName;



    @ExcelProperty(value = "系列", order = 16)
    private String seriesName;


    @ExcelProperty(value = "主题", order = 15)
    private String topicName;

    @ExcelProperty(value = "业务板块", order = 15)
    private String businessPieceName;

    /**
     * 产品线
     */
    @ExcelProperty(value = "产品线", order = 17)
    private String productLine;

}
