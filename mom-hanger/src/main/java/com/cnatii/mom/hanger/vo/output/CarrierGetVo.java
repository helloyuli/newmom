package com.cnatii.mom.hanger.vo.output;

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
@Schema(description = "吊挂衣架信息VO")
public class CarrierGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产线表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "当前产线Id")
    private String currentLineId;
    @Schema(description = "当前产线")
    private String currentLine;

    @Schema(description = "状态(0:在途|1:在轨|2:异常)")
    private Integer status;
    @Schema(description = "状态描述")
    private String statusName;

    @Schema(description = "当前站位Id")
    private String currentStationId;
    @Schema(description = "当前站位")
    private String currentStation;

    @Schema(description = "上一站Id")
    private String prevStationId;
    @Schema(description = "上一站")
    private String prevStation;

    @Schema(description = "下一站Id")
    private String nextStationId;

    @Schema(description = "下一站")
    private String nextStation;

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

    @Schema(description = "锁定状态名称(已锁|未锁)")
    private String lockStatusName;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "是否不可选(false:可选|true:不可选)")
    private Boolean isRowUnSelected;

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

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    private String hangerBrandCode;

    @Schema(description = "吊挂品牌(默认:INA)(字典name)")
    private String hangerBrandName;

    @Schema(description = "下一工序顺序")
    private Integer nextOprnSortnum;

    @Schema(description = "禁用状态(0:禁用|1:启用)")
    private String delStatus;

    @Schema(description = "启用禁用按钮(0:禁用|1:启用)")
    private Integer btnsStatus;
    @Schema(description = "排序队列值")
    private Long trainSort;

    @Schema(description = "任务主表id")
    private String hangerStorageTaskId;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "尺码")
    private String singleFlowMeasures;

    @Schema(description = "组别")
    private String singleFlowLineName;

    //@Schema(description = "日志详情")
    //private List<CarrierLogVo> logList;
}
