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
import java.util.List;

/**
 * <p>
 * 样衣借出表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣借出表VO")
public class SampleClothingLoanGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "库位主键")
    private String localId;

    @Schema(description = "库位代码")
    private String localCode;

    @Schema(description = "库位名称")
    private String localName;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "归还时间")
    private LocalDate returnTime;

    @Schema(description = "借出人id")
    private String loanPersonId;

    @Schema(description = "借出人姓名")
    private String loanPersonName;

    @Schema(description = "借出状态 0-借入 1-归还 2-借出")
    private Integer loanStatus;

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



    /**
     * 款号
     */
    @Schema(description = "款号")
    private String modelCode;

    /**
     * 品类主键
     */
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

    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;


    @Schema(description = "颜色名称")
    private String colorName;

    /**
     * 尺码
     */
    @Schema(description = "尺码")
    private String measure;

    /**
     * 仓库编码
     */
    @Schema(description = "仓库编码")
    private String warehouseCode;

    /**
     * 仓库名称
     */
    @Schema(description = "仓库名称")
    private String warehouseName;

    /**
     * 库区编码
     */
    @Schema(description = "库区编号")
    private String areaCode;

    /**
     * 库区名称
     */
    @Schema(description = "areaName")
    private String areaName;

    @Schema(description = "所属部门+用户(所在位置)")
    private String position;
    @Schema(description = "操作时间")
    private LocalDateTime operateTime;
    @Schema(description = "借出数汇总")
    private Integer loanNumber;

    @Schema(description = "我的样衣数")
    private Integer mySampleNumber;

}
