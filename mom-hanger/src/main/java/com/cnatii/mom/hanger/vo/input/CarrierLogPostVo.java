package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂衣架流水表信息VO
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂衣架流水表信息VO")
public class CarrierLogPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "hanger_carrier主键")
    @NotBlank(message = "hanger_carrier主键不能为空")
    private String carrierId;

    @Schema(description = "衣架编号")
    @NotBlank(message = "衣架编号不能为空")
    private String carrierCode;

    @Schema(description = "当前产线")
    @NotBlank(message = "当前产线不能为空")
    private String currentLineId;

    @Schema(description = "状态(0:在途|1:在轨|2:异常)")
    @NotNull(message = "状态(0:在途|1:在轨|2:异常)不能为空")
    private Integer status;

    @Schema(description = "当前站位")
    @NotBlank(message = "当前站位不能为空")
    private String currentStationId;

    @Schema(description = "上一站")
    @NotBlank(message = "上一站不能为空")
    private String prevStationId;

    @Schema(description = "下一站")
    @NotBlank(message = "下一站不能为空")
    private String nextStationId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String style;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer sort;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    @NotBlank(message = "吊挂品牌(默认:INA)(字典code)不能为空")
    private String hangerBrandCode;

    @Schema(description = "吊挂品牌(默认:INA)(字典name)")
    @NotBlank(message = "吊挂品牌(默认:INA)(字典name)不能为空")
    private String hangerBrandName;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "单件流code")
    private String singleFlowCode;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;

    @Schema(description = "工序顺序号")
    private String sortNum;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "员工工号")
    private String workNo;
}
