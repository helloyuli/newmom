package com.cnatii.mom.crop.vo.output;

import com.alibaba.fastjson.JSONObject;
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
public class MatingDeliverGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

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
    @Schema(description = "审核状态name")
    private String auditStatusName;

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

    @Schema(description = "配套尺码数量汇总")
    private String measuresMatingNum;

    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "尺码交接数量")
    private List<JSONObject> measuresDeliverNumList;

    @Schema(description = "审核流程节点")
    private String auditProcessNode;

    @Schema(description = "按钮类型")
    private Integer btnsStatus;
}
