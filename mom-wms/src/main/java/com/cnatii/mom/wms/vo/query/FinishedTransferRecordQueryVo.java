package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 成品仓调拨记录表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "成品仓调拨记录表VO")
public class FinishedTransferRecordQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "装箱区主键")
    private String packingAreaId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "货号-模糊")
    private String likeArticleNo;

    @Schema(description = "采购订单号")
    private String poNum;

    @Schema(description = "行号")
    private String rowNo;

    @Schema(description = "箱号")
    private Integer caseNo;

    @Schema(description = "原库区主键")
    private String originalAreaId;

    @Schema(description = "原库区名称")
    private String originalAreaName;

    @Schema(description = "调拨库区主键")
    private String transferAreaId;

    @Schema(description = "调拨库区名称")
    private String transferAreaName;

    @Schema(description = "调拨日期")
    private LocalDate transferDate;

    @Schema(description = "调拨日期列表")
    private List<String> transferDateList;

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

}
