package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 缝制报工表VO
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
@Schema(description = "缝制报工表VO")
public class SeamingReportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "领料表id")
    private String pickMaterialId;

    @Schema(description = "报工人id")
    private String reportPersonId;

    @Schema(description = "报工人名称")
    private String reportPersonName;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "报工审核状态(0-待审核,1-审核通过,2-审核不通过)")
    private Byte reportStatus;
    @Schema(description = "报工审核状态名称")
    private String reportStatusName;

    @Schema(description = "款条码领料领取数量汇总")
    private Integer totalPickNum;

    @Schema(description = "审核数量")
    private Integer auditQuantity;

    @Schema(description = "审核人id")
    private String auditPersonId;

    @Schema(description = "审核人name")
    private String auditPersonName;

    @Schema(description = "报工备注")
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


    @Schema(description = "款条码主键")
    private String modelBarcodeId;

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

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    /**
     * 款式图片集合
     */
    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "提交总数")
    private Integer submitTotal;

    @Schema(description = "待审核总数")
    private Integer pendingReviewTotal;

    @Schema(description = "审核通过总数")
    private Integer reviewedTotal;

    @Schema(description = "款式报工详情信息")
    private List<SeamingReportGetVo> seamingReportAndBarcodeGetVoList;

    @Schema(description = "协助人name")
    private String assistUserName;

    @Schema(description = "工时")
    private BigDecimal hours;

    @Schema(description = "套装标识单个(T1，T2)")
    private String suit;

    @Schema(description = "组别名称")
    private String groupName;

    @Schema(description = "员工账号")
    private String employeeAccount;
}
