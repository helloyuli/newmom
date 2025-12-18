package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表VO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式工序法分析工序表VO")
public class ModelAnalysisProcessQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款式工序分析工序主键")
    private String id;

    @Schema(description = "款式工序分析工序主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "阶段 1:工序分析 2:工序编排 3:工价创建")
    private Integer stage;

    @Schema(description = "款式工序分析表主键")
    private String analysisId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "工序等级名称")
    private String processLevelName;

//    @Schema(description = "针梭织代码")
//    private String knittingCode;
//
//    @Schema(description = "针梭织名称")
//    private String knittingName;

    @Schema(description = "针布代码")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "工段代码")
    private String workshopNo;

    @Schema(description = "机种")
    private String machineType;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "宽放")
    private BigDecimal widthSite;

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "排流水时间:分析时间*0.7")
    private Integer drainageTime;

    @Schema(description = "标准时间")
    private Integer standTime;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "机种名称")
    private String machineTypeName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "款式工序分析审核状态(1-待审核,2-审核通过,3-审核失败)")
    private Integer processStatus;

    @Schema(description = "编辑状态")
    private Boolean updateFlag;

    @Schema(description = "前端请求标识:标识数据具体取审核还是反审核(传1,返回需要审核的数据，传2，返回需要反审核的数据)")
    private Integer approvedFlag;

    @Schema(description = "同步类型(1-新增, 2-更新)")
    private Integer syncType;

    @Schema(description = "同步时间")
    private LocalDateTime syncTime;

    @Schema(description = "停用标志(0-启用,1-停用)")
    private Integer disableFlag;

    @Schema(description = "异常时间(秒)")
    private Integer abnormalTime;

    @Schema(description = "通知人列表")
    private List<String> recipentList;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "是否套装(0-否,1-是)")
    private Integer suitFlag;

    @Schema(description = "工段名称列表")
    private List<String> workshopNameList;

    @Schema(description = "版本号")
    private Integer versionNumber;
}
