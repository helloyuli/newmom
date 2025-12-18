package com.cnatii.mom.product.vo.output;

import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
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
@Schema(description = "款式基础信息VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelGetNew implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "款式主键id(多加一个)")
    private String modelId;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "来源类型：ESCM、MES")
    private String sourceType;

    @Schema(description = "来源类型中文")
    private String sourceTypeName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "基础数据品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "性别-字典表详情-code")
    private String sexDictionaryDetailCode;

    @Schema(description = "性别-字典表详情-name")
    private String sexDictionaryDetailName;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-name")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "开发工厂-字典表详情-code")
    private String developDictionaryDetailCode;

    @Schema(description = "开发工厂-字典表详情-name")
    private String developDictionaryDetailName;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "基础数据业务板块-name")
    private String businessPieceName;

    @Schema(description = "基础数据系列-主键")
    private String seriesId;

    @Schema(description = "基础数据系列-name")
    private String seriesName;

    @Schema(description = "基础数据主题-主键")
    private String topicId;

    @Schema(description = "基础数据主题-name")
    private String topicName;

    @Schema(description = "面料类型-字典表详情code")
    private String fabricTypeDictionaryDetailCode;

    @Schema(description = "面料类型-字典表详情code")
    private String fabricTypeDictionaryDetailName;

    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;


    @Schema(description = "款式状态(0-待确认,1-已确认)")
    private String modelStatusName;

    @Schema(description = "裁片设置完成(1-已设置  0-待设置)")
    private Boolean separatePackStatus;
    private String separatePackStatusName;


    @Schema(description = "按钮状态类型")
    private Integer btnsStatus;

    @Schema(description = "货号列表")
    private List<String> articleNoList;

}
