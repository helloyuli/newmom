package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工汇总表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新报工汇总表VO")
public class ReportGroupPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;
    @Schema(description = "顺序号")
    private Integer printNextId;
    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "产线主键")
    private String productLineId;

    @Schema(description = "挂片数量")
    private Integer hangCount;

    @Schema(description = "累计产量")
    private Integer sumCount;

    @Schema(description = "报工数量")
    private Integer reportCount;

    @Schema(description = "审核产量")
    private Integer auditCount;

    @Schema(description = "状态:0待审核,1审核通过")
    private Byte status;

    @Schema(description = "报工日期")
    private String reportDate;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "id列表")
    private List<String> idList;

    @Schema(description = "审核状态:0组长审核,1课长审核")
    private Byte auditStatus;

}
