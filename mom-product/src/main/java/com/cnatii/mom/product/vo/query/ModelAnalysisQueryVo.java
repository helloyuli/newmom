package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式工序法分析表VO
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
@Schema(description = "款式工序法分析表VO")
public class ModelAnalysisQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款式工序分析主键")
    private String id;

    @Schema(description = "款式工序分析主键(前端传入)")
    private String analysisId;

    @Schema(description = "款式工序分析主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "不等于的款式主键")
    private String neModelId;

    @Schema(description = "货号，当前接口做不等于的操作")
    private String articleNo;

    @Schema(description = "阶段")
    private Integer stage;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "冻结状态(0未冻结|1已冻结)")
    private Boolean freezeStatus;

    @Schema(description = "状态列表")
    private List<Integer> statusList;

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


    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号(模糊查询)")
    private String likeModelCode;

    @Schema(description = "款式类型名称")
    private String styleClassifyName;

    @Schema(description = "款式类型主键")
    private String styleClassifyId;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "季节编码")
    private String quarterDictionaryDetailCode;

    @Schema(description = "创建时间")
    private List<LocalDateTime> rangeDatetime;

    @Schema(description = "阶段编码")
    private String stageDictionaryDetailCode;

    @Schema(description = "货号状态")
    private Integer articleStatus;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "禁用启用标志")
    private Integer disableFlag;

    @Schema(description = "审核标志")
    private Integer auditFlag;

    @Schema(description = "审核状态")
    private Integer auditStatus;

    @Schema(description = "审核提交状态(0-未提交,1-已提交)")
    private Integer auditSubmitFlag;

    @Schema(description = "工价创建标志")
    private Integer priceCreateFlag;

    @Schema(description = "工价确认标志")
    private Integer priceConfirmFlag;

    @Schema(description = "同步工价页签标识")
    private Integer syncPriceFlag;

    @Schema(description = "工价创建页签标识")
    private String priceCreateTag;

    @Schema(description = "货号-模糊")
    private String likeArticleNo;

    @Schema(description = "生产货号")
    private String produceArticleNo;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "货号状态主键")
    private String articleStatusId;

    @Schema(description = "功能类型")
    private Integer functionType;
}
