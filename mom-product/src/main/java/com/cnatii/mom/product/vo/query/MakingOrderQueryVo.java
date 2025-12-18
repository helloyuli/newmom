package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产制单表VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产制单表VO")
public class MakingOrderQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "主键ID列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "制单号")
    private String makingNumber;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "款式编码")
    private String likeModelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "订单数量")
    private Integer orderQuantity;

    @Schema(description = "工序版本")
    private String processVersion;

    @Schema(description = "货号集合")
    private String articleNo;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "生产货号")
    private String productionArticleNo;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "同步状态 0-未同步 1-已同步")
    private Integer syncStatus;

    @Schema(description = "同步时间")
    private LocalDateTime syncTime;

    @Schema(description = "同步时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startSyncTime;

    @Schema(description = "同步时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endSyncTime;

}
