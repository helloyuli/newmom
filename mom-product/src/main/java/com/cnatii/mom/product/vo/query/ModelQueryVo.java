package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "款式基础信息VO")
public class ModelQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款式工序库-款式选择需要排除的当前id")
    private String modelId;

    @Schema(description = "款式工序库-款式选择不查询当前id")
    private String neModelId;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "主键集合")
    private List<String> idList;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号-模糊查询")
    private String likeModelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;
    @Schema(description = "基础数据品牌-主键")
    private List<String> brandIdList;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;
    @Schema(description = "季度list")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code集合")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "不等于阶段-字典表详情-code集合")
    private List<String> notStageDictionaryDetailCodeList;

    @Schema(description = "性别-字典表详情-code")
    private String sexDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;
    private List<String> udClothingDictionaryDetailCodeList;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "基础数据系列-主键")
    private String seriesId;

    @Schema(description = "基础数据主题-主键")
    private String topicId;

    @Schema(description = "创建时间（起止）--> 要么都填", example = "2025-08-20")
    private List<String> selectCreateTime;

    @Schema(description = "上市时间（起止）--> 要么都填", example = "2025-08-20")
    private List<LocalDate> selectListTime;

    @Schema(description = "货号")
    private String articleNo;
    private String colourArticleNo;

    @Schema(description = "派工状态(1-已派工  0-未派工)")
    private Byte dispatchStatus;

    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "接口来源 (instructForm-工作指令单")
    private String interfaceSource;

    @Schema(description = "款式选择类型-->  true-只查询当前的款式  false或者不填 查询 其他款式选择")
    private Boolean selectType;

    @Schema(description = "宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "客户名称")
    private String customer;

    @Schema(description = "设计师")
    private String designer;

    @Schema(description = "款式状态(0-待确认,1-已确认)")
    private Boolean modelStatus;

    @Schema(description = "同步状态(0-否,1-是)")
    private Integer syncFlag;

    @Schema(description = "是否淘汰 0:否 1:是")
    private Boolean eliminateStatus;

    @Schema(description = "是否复版 0:否 1:是")
    private Boolean replicaStatus;

    /**
     * 是否光身： 0：否 1：是
     */
    private Boolean naked;

    @Schema(description = "裁片设置完成(1-已设置  0-待设置)")
    private Boolean separatePackStatus;

    @Schema(description = "版师")
    private String likePatternMakerName;

    @Schema(description = "工艺路线同步状态（(0=未同步,1=已同步)）")
    private Boolean processRouteSyncStatus;

    @Schema(description = "大货款号")
    private String bulkModelCode;

}
