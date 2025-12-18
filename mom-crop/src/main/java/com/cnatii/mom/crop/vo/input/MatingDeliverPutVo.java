package com.cnatii.mom.crop.vo.input;

import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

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
@Schema(description = "更新配套交接表VO")
public class MatingDeliverPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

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

    @Schema(description = "流程审核状态(0:拒绝|1:通过)")
    private Boolean processAuditStatus;

    @Schema(description = "审核状态(0:待审核|1:审核中|2:已审核)")
    private Integer auditStatus;

    @Schema(description = "尺码交接数量")
    private List<JSONObject> measuresDeliverNumList;


    @Schema(description = "国家主键")
    private String countryId;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;


}
