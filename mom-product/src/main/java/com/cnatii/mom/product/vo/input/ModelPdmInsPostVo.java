package com.cnatii.mom.product.vo.input;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


/**
 * <p>
 * 款式基础信息VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式基础信息VO")
public class ModelPdmInsPostVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "基础数据品牌-主键")
    @NotBlank(message = "基础数据品牌-主键不能为空")
    private String brandId;

    @Schema(description = "季度-字典表详情-code")
    @NotBlank(message = "季度-字典表详情-code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    @NotBlank(message = "阶段-字典表详情-code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "性别-字典表详情-code")
    private String sexDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "开发工厂-字典表详情-code")
    private String developDictionaryDetailCode;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "基础数据系列-主键")
    private String seriesId;

    @Schema(description = "基础数据主题-主键")
    private String topicId;

    @Schema(description = "故事包")
    private String storyPack;

    @Schema(description = "跨界")
    private String crossBoundary;

    @Schema(description = "上市时间")
    private String listDate;

    @Schema(description = "设计师")
    private String designer;

    @Schema(description = "通用损耗")
    private BigDecimal commonLoss;

    @Schema(description = "面料类型-字典表详情code")
    private String fabricTypeDictionaryDetailCode;

    @Schema(description = "款式图片地址集合")
    private List<String> imgUrlList;

    @Schema(description = "款式色域信息集合")
    @NotNull(message = "色组信息不能为空")
    List<ModelColourGroupPostVo> modelColourList;

    @Schema(description = "款式尺码信息列表")
    List<ModelSizePostVo> modelSizeList;

    @Schema(description = "宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "秒标准工价")
    private BigDecimal secondStandPrice;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    @Schema(description = "是否套装(1-是,0-否)")
    private Boolean suitFlag;

    @Schema(description = "主身面料")
    private String mainFabric;

    @Schema(description = "跟单员id")
    private String merchandiser;

    @Schema(description = "跟单员工名称")
    private String merchandiserName;

    @Schema(description = "版师id")
    private String patternMaker;

    @Schema(description = "版师名称")
    private String patternMakerName;

    @Schema(description = "客户名称")
    private String customer;

    @Schema(description = "客户款号")
    private String customerModelCode;

    @Schema(description = "交期")
    private LocalDate deliveryDate;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "商品意见")
    private String commodityMemo;

    @Schema(description = "质管意见")
    private String qualityManagementMemo;

    @Schema(description = "技转意见")
    private String technologyTransferMemo;

    /**
     * 是否光身： 0：否 1：是
     */
    private Boolean naked;

    @Schema(description = "是否锁定(0:否 1:是)")
    private Boolean lockeFlag;
}
