package com.cnatii.mom.pdm.vo.output;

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
import java.util.List;

/**
 * <p>
 * 款条码码表VO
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
@Schema(description = "款条码码表VO")
public class ModelBarcodeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "颜色组主键")
    private String colorGroupId;

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "货号")
    private String articleNo;

    /**
     * 尺码
     */
    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "数量")
    private Integer quantity;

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


    @Schema(description = "品名")
    private String styleClassifyName;
    /**
     * 基础数据品牌-主键
     */
    @Schema(description = "品牌")
    private String brandName;

    /**
     * 季度-字典表详情-code
     */
    @Schema(description = "季度")
    private String quarterDictionaryDetailName;
    /**
     * 阶段-字典表详情-code
     */
    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    /**
     * 性别-字典表详情-mame
     */
    @Schema(description = "性别")
    private String sexDictionaryDetailName;

    /**
     * 上下装-字典表详情-name
     */
    @Schema(description = "上下装")
    private String udClothingDictionaryDetailName;


    /**
     * 针梭织-字典表详情-name
     */
    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailName;


    @Schema(description = "交期")
    private LocalDate deliveryDate;


    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;


    /**
     * 款式图片集合
     */
    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "二维码Code")
    private String qrCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "是否追单(0:否 1:是)")
    private Boolean chaseOrder;

    @Schema(description = "分配人员")
    private String assignEmployees;

    @Schema(description = "分配人员Name")
    private List<String> assignEmployeeNameList;

    @Schema(description = "分配时间")
    private LocalDateTime allocateTime;

}
