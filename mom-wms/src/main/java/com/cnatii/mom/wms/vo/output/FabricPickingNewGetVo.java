package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 面料领料单VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "面料领料单VO")
public class FabricPickingNewGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "面料领料单主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "领料单号")
    private String pickingNumber;

    @Schema(description = "出库类型: 1面料领料单")
    private Integer outType;

    @Schema(description = "出库类型名称")
    private String outTypeName;



    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "1 自动，0 手动")
    private Integer orderFrom;

    @Schema(description = "订单来源方式")
    private String orderFromName;


    @Schema(description = "裁剪单号")
    private String cropCode;

        /**
     * 裁次  裁剪指令单过来的
     */
    @Schema(description = "裁次")
    private Integer cropTimes;


    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "裁剪流水id")
    private Integer flowingId;

    @Schema(description = "状态 1正在发货，0未发货，2已发货")
    private Integer status;

    @Schema(description = "状态名")
    private String statusName;

    @Schema(description = "应用码")
    private BigDecimal appNumber;

    @Schema(description = "应用码和")
    private BigDecimal appNumberSum;

    /**
     * 裁剪任务单-->裁剪任务单号
     */
    @Schema(description = "裁剪任务单-->裁剪任务单号")
    private String cropTaskCode;

    /**
     * 裁剪任务单-->尺码/顺序号(5xl:1-50)
     */
    @Schema(description = "尺码/顺序号(5xl:1-50)")
    private String sizeOrderNum;

    /**
     * 裁剪任务单-->季度
     */
    @Schema(description = "裁剪任务单-->季度")
    private String quarterDictionaryDetailName;

    /**
     * 裁剪任务单-->阶段
     */
    @Schema(description = "裁剪任务单-->阶段")
    private String stageDictionaryDetailName;


    /**
     * 裁剪任务单-->面料编码
     */
    @Schema(description = "裁剪任务单-->面料编码")
    private String materialCode;

    /**
     * 裁剪任务单-->面料名称
     */
    @Schema(description = "裁剪任务单-->面料名称")
    private String materialName;

    /**
     * 裁剪任务单-->车间
     */
    @Schema(description = "裁剪任务单-->车间")
    private String workshopName;


    /**
     * 裁剪任务单-->拉布机名称
     */
    @Schema(description = "裁剪任务单-->拉布机名称")
    private String spreaderName;


    /**
     * 裁剪任务单-->唛架配比拼接(唛架数)
     */
    @Schema(description = "裁剪任务单-->唛架配比拼接(唛架数)")
    private String sizeMarkerJoint;


    /**
     * 品名
     */
    @Schema(description = "裁剪任务单--> 品名")
    private String styleClassifyName;

    @Schema(description = "工作指令单国家")
    private String  country;

    /**
     * 色组
     */
    @Schema(description = "色组")
    private String colourDetails;

    //布种规格   ->打印需要
    private String fabricSpecs;

    //码克长 损耗 ->打印需要
    private BigDecimal markerPropLength;
    /**
     * 码长
     * */
    private BigDecimal yardLength;
    //层数 ->打印需要
    @Schema(description = "层数")
    private Integer currentStorey;
    //尺码拼接 ->打印需要
    private String measuresJoin;
    //唛架配比拼接 ->打印需要
    private String sizeMarkerJoin;
    /**
     * 唛架长度
     */
    private String markerLengthJoin;

    //裁剪件数合计  (唛架 * 层数) ->打印需要
    private Integer cropNumberSum;
    //单位 --> 打印需要
    private String inventoryUnit;

    //已发数量 ---> 打印需要
    private BigDecimal issuedNumber;

    //床次拉布状态---> 打印需要
    private String spreaderStatusName;

    //颜色信息(bom手动填写)---> 打印需要
    private String itemColour;

    /**
     * 唛架批次名称-对应的是订单批次名称
     */
    @Schema(description = "唛架批次名称-对应的是订单批次名称")
    private String batchName;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = " ESCM布种编号")
    private String escmPartCode;
}
