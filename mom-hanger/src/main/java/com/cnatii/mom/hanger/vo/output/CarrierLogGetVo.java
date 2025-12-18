package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "吊挂衣架流水表信息VO")
public class CarrierLogGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产线表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "hanger_carrier主键")
    private String carrierId;

    @Schema(description = "衣架编号")
    private String carrierCode;

    @Schema(description = "当前产线")
    private String currentLineId;

    @Schema(description = "状态(0:在途|1:在轨|2:异常)")
    private Integer status;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "当前站位编码")
    private String currentStationCode;

    @Schema(description = "当前站位名称")
    private String currentStationName;

    @Schema(description = "上一站")
    private String prevStationId;

    @Schema(description = "上一站编码")
    private String prevStationCode;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "下站编码")
    private String nextStationCode;

    @Schema(description = "下站名称")
    private String nextStationName;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号")
    private Integer sort;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "进站时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "出站时间")
    private LocalDateTime updateTime;

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    private String hangerBrandCode;

    @Schema(description = "吊挂品牌(默认:INA)(字典name)")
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

    @Schema(description = "做工时间")
    private LocalDateTime doTime;

    @Schema(description = "下一道工序")
    private String nextProcess;

}
