package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂衣架信息VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新吊挂衣架信息VO")
public class CarrierPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂衣架表主键")
    @NotBlank(message = "吊挂衣架表主键不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "当前产线")
    private String currentLineId;

    @Schema(description = "状态(0:在途|1:在轨|2:异常)")
    private Integer status;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "上一站")
    private String prevStationId;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号")
    private Integer sort;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "单件流code")
    private String singleFlowCode;

    @Schema(description = "锁定状态(1:已锁定指已经绑定单件流|默认0:未锁定)")
    private Boolean lockStatus;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    private String hangerBrandCode;

    @Schema(description = "吊挂品牌(默认:INA)(字典name)")
    private String hangerBrandName;
    
    @Schema(description = "下一工序顺序")
    private Integer nextOprnSortnum;


}
