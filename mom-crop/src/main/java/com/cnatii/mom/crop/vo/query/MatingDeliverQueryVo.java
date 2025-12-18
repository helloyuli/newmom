package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 配套交接表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "配套交接表VO")
public class MatingDeliverQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "交接单号")
    private String matingDeliverCode;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段name")
    private String stageDictionaryDetailName;

    @Schema(description = "工段车间主键")
    private String workshopId;

    @Schema(description = "工段车间code")
    private String workshopCode;

    @Schema(description = "工段车间name")
    private String workshopName;

    @Schema(description = "班组部门主键")
    private String deptId;

    @Schema(description = "班组部门code")
    private String deptCode;

    @Schema(description = "班组部门name")
    private String deptName;

    @Schema(description = "货号主键")
    private String colourGroupId;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "接收人用户id")
    private String receiveUserId;

    @Schema(description = "接收人name")
    private String receiveUserName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "审核状态(0:待审核|1:审核中|2:已审核)")
    private Integer auditStatus;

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

    @Schema(description = "国家主键")
    private String countryId;

}
