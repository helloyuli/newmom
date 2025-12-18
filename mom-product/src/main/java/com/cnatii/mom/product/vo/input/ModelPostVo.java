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
import java.time.LocalDateTime;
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
public class ModelPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

//    @Schema(description = "租户号")
//    private String tenantId;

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

//    @Schema(description = "季度-字典表详情-name")
//    @NotBlank(message = "季度-字典表详情-name不能为空")
//    private String quarterDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    @NotBlank(message = "阶段-字典表详情-code不能为空")
    private String stageDictionaryDetailCode;

//    @Schema(description = "阶段-字典表详情-name")
//    @NotBlank(message = "阶段-字典表详情-name不能为空")
//    private String stageDictionaryDetailName;

    @Schema(description = "性别-字典表详情-code")
    @NotBlank(message = "性别-字典表详情-code不能为空")
    private String sexDictionaryDetailCode;

//    @Schema(description = "性别-字典表详情-name")
//    @NotBlank(message = "性别-字典表详情-name不能为空")
//    private String sexDictionaryDetailName;

    @Schema(description = "上下装-字典表详情-code")
    @NotBlank(message = "上下装-字典表详情-code不能为空")
    private String udClothingDictionaryDetailCode;

//    @Schema(description = "上下装-字典表详情-name")
//    @NotBlank(message = "上下装-字典表详情-name不能为空")
//    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code")
    @NotBlank(message = "针梭织-字典表详情-code不能为空")
    private String knitWovenDictionaryDetailCode;

//    @Schema(description = "针梭织-字典表详情-name")
//    @NotBlank(message = "针梭织-字典表详情-name不能为空")
//    private String knitWovenDictionaryDetailName;

    @Schema(description = "开发工厂-字典表详情-code")
    private String developDictionaryDetailCode;

    @Schema(description = "基础数据业务板块-主键")
    @NotBlank(message = "基础数据业务板块-主键不能为空")
    private String businessPieceId;

    @Schema(description = "基础数据系列-主键")
//    @NotBlank(message = "基础数据系列-主键不能为空")
    private String seriesId;

    @Schema(description = "基础数据主题-主键")
//    @NotBlank(message = "基础数据主题-主键不能为空")
    private String topicId;

//    @Schema(description = "主身面料id(物料档案中获取)")
//    @NotBlank(message = "基础数据主身面料不能为空")
//    private String mainFabricId;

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

//    @Schema(description = "创建人")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    private String createName;
//
//    @Schema(description = "修改人")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    private String updateName;

    @Schema(description = "宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "秒标准工价")
    private BigDecimal secondStandPrice;


    //pdm
    /**
     * 是否急单(1-是,0-否)
     */
    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    /**
     * 是否套装(1-是,0-否)
     */
    @Schema(description = "是否套装(1-是,0-否)")
    private Boolean suitFlag;
    /**
     *主身面料
     */
    @Schema(description = "主身面料")
    private String mainFabric;
    /**
     *跟单员id
     */
    @Schema(description = "跟单员id")
    private String merchandiser;
    /**
     *跟单员工名称
     */
    @Schema(description = "跟单员工名称")
    private String merchandiserName;
    /**
     *版师id
     */
    @Schema(description = "版师id")
    private String patternMaker;
    /**
     *版师名称
     */
    @Schema(description = "版师名称")
    private String patternMakerName;
    /**
     *客户名称
     */
    @Schema(description = "客户名称")
    private String customer;
    /**
     *客户款号
     */
    @Schema(description = "客户款号")
    private String customerModelCode;
    /**
     *交期
     */
    @Schema(description = "交期")
    private LocalDate deliveryDate;
    /**
     *备注
     */
    @Schema(description = "备注")
    private String memo;

    /**
     *商品意见
     */
    @Schema(description = "商品意见")
    private String commodityMemo;
    /**
     *质管意见
     */
    @Schema(description = "质管意见")
    private String qualityManagementMemo;
    /**
     *技转意见
     */
    @Schema(description = "技转意见")
    private String technologyTransferMemo;

    /**
     * 是否光身： 0：否 1：是
     */
    private Boolean naked;

    @Schema(description = "是否锁定(0:否 1:是)")
    private Boolean lockeFlag;

    @Schema(description = "车缝单价")
    private BigDecimal sewingUnitPrice;

    @Schema(description = "产品线")
    private String productLine;

}
