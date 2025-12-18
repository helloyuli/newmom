package com.cnatii.mom.common.wms.dto.view;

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
 * 面料领料单DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricPickingViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 面料领料单主键
     */
    private String id;

    /**
     * 面料领料单主键集合
     */
    private List<String> idList;
    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 领料单号
     */
    private String pickingNumber;

    /**
     * 出库类型: 1面料领料单
     */
    private Integer outType;


    /**
     * "出库类型名称
     */
    private String outTypeName;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * bom物料颜色
     */
    private String color;

    /**
     * 色组
     */
    private String colourDetails;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 1 自动，0 手动
     */
    private Integer orderFrom;

    /**
     * name
     */
    private String orderFromName;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 裁次  裁剪指令单过来的
     */
    private Integer cropTimes;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 裁剪流水id
     */
    private Integer flowingId;

    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private Integer status;

    /**
     * name
     */
    private String statusName;

    /**
     * 应用码
     */
    private BigDecimal appNumber;

    /**
     * 应用码和
     */
    private BigDecimal appNumberSum;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 尺码/顺序号(5xl:1-50)
     */
    private String sizeOrderNum;


    /**
     * 裁剪任务单-->裁剪任务单号
     */
    private String cropTaskCode;



    /**
     * 裁剪任务单-->季度
     */
    private String quarterDictionaryDetailName;

    /**
     * 裁剪任务单-->阶段
     */
    private String stageDictionaryDetailName;


    /**
     * 裁剪任务单-->面料编码
     */
    private String materialCode;

    /**
     * 裁剪任务单-->面料名称
     */
    private String materialName;

    /**
     * 裁剪任务单-->车间
     */
    private String workshopName;


    /**
     * 裁剪任务单-->拉布机名称
     */
    private String spreaderName;


    /**
     * 裁剪任务单-->唛架配比拼接(唛架数)
     */
    private String sizeMarkerJoint;

    /**
     * 工作指令单国家
     */
    private String  country;

    /**
     * 布种规格   ->打印需要
     */
    private String fabricSpecs;

    /**
     * 码克长 损耗 ->打印需要
     */
    private BigDecimal markerPropLength;

    /**
     * 码长 ->打印需要
     * */
    private BigDecimal yardLength;

    /**
     * 层数 ->打印需要
     */
    private Integer currentStorey;

    /**
     * 唛架配比拼接 ->打印需要
     */
    private String measuresJoin;

    /**
     * 唛架配比拼接 ->打印需要
     */
    private String sizeMarkerJoin;
    /**
     * 唛架长度
     */
    private String markerLengthJoin;


    /**
     * 裁剪件数合计  (唛架 * 层数) ->打印需要
     */
    private Integer cropNumberSum;

    /**
     * 单位 --> 打印需要
     */
    private String inventoryUnit;

    /**
     * 已发数量 ---> 打印需要
     */
    private BigDecimal issuedNumber;

    /**
     * 床次拉布状态---> 打印需要
     */
    private String spreaderStatusName;

    /**
     * 颜色信息(bom手动填写)---> 打印需要
     */
    private String itemColour;

    /**
     * 唛架批次名称-对应的是订单批次名称
     */
    private String batchName;

    /**
     * 领料单汇总主表主键
     */
    private String fabricPickingHeaderId;

    /**
     * 面料功能性
     */
    private String fabricFunctionality;

    /**
     * 面料后整理
     */
    private String fabricFinish;

    /**
     * 门幅
     */
    private String width;

    /**
     * ESCM布种编号
     */
    private String escmPartCode;

    /**
     * 套装标识
     */
    private String suit;
}
