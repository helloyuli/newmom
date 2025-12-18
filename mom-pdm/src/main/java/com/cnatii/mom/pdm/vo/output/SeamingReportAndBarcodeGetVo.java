package com.cnatii.mom.pdm.vo.output;

import cn.hutool.json.JSONObject;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
@Schema(description = "缝制报工和款条码数据")
public class SeamingReportAndBarcodeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "款条码主键")
    private String modelBarcodeId;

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


    @Schema(description = "交期")
    private LocalDate deliveryDate;


    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;


    /**
     * 款式图片集合
     */
    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;


    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "领取数量数量")
    private Integer pickNum;

    @Schema(description = "已经报工数量")
    private Integer reportNum;

    @Schema(description = "分配人员")
    private String assignEmployees;

    @Schema(description = "报工人员列表")
    private List<ObjectNode> reportPersonList;

    @Schema(description = "开始生成-false:展示|true:隐藏" )
    private  Boolean  startProduction;

    @Schema(description = "加班工时-false:展示|true:隐藏" )
    private  Boolean  wagesShowStatus;

    @Schema(description = "分配时间")
    private LocalDateTime allocateTime;

    /**
     * 是否套装(1-是,0-否)
     */
    @Schema(description = "是否套装(1-是,0-否)")
    private Boolean suitFlag;
}
