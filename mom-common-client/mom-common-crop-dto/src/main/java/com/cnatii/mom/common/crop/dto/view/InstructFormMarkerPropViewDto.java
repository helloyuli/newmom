package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪任务主表(布种)DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormMarkerPropViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 生产单主键
     */
    private String productionOrderId;

    /**
     * 生产单单号
     */
    private String productionOrderCode;

    /**
     * 裁剪指令单id
     */
    private String productInstructCropId;

    /**
     * 裁剪指令单号
     */
    private String productInstructCropCode;

    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private Integer instructCropType;

    /**
     * 唛架主表id
     */
    private String productMarkerPropId;

    /**
     * 裁剪任务单号
     */
    private String cropMarkerPropTaskCode;

    /**
     * 流水id
     */
    private Integer flowingId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 部件代码备注
     */
    private String partCodeMemo;



    /**
     * 材料编码
     */
    private String materialCode;

    /**
     * 材料名称
     */
    private String materialName;


    /**
     * bom物料颜色
     */
    private String itemColour;

    /**
     * 国家主键
     * */
    private String countryId;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 订单批次
     */
    private String orderBatch;

    /**
     * 订单批次中文
     */
    private String orderBatchName;

    /**
     * 拉布状态 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Byte spreaderStatus;

    /**
     * 裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪
     */
    private Byte cropStatus;

    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;

    /**
     * 部门编码
     */
    private String workshopId;

    /**
     * 部门名称
     */
    private String workshopName;

    /**
     * 分配状态(0-待分配|1-已分配)
     */
    private Boolean allocatedStatus;

    /**
     * 拉布机编码(拼接)
     */
    private String spreaderCodeJoin;

    /**
     * 拉布机名称(拼接)
     */
    private String spreaderNameJoin;

    /**
     * 拉布实际开始时间(方式时间区间查询)
     */
    private LocalDateTime spreaderRealityStartTime;

    /**
     * 拉布实际结束时间
     */
    private LocalDateTime spreaderRealityEndTime;

    /**
     * 裁剪实际开始时间
     */
    private LocalDateTime cropRealityStartTime;

    /**
     * 裁剪实际结束时间
     */
    private LocalDateTime cropRealityEndTime;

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
     * 实际层数
     */
    private Integer spreaderTorey;

    /**
     * 计划层数
     */
    private Integer plannedStorey;
    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private String instructCropTypeName;

    /**
     * 拉布状态
     */
    private String spreaderStatusName;

    /**
     * 裁剪状态
     */
    private String cropStatusName;

    /**
     * 菲票打印状态
     */
    private String ticketPrintStatusName;

    /**
     * 是否显示
     */
    private Integer btnsStatus;


    /**
     * 唛架床次  1/2/4/5
     */
    private String markerBedNumJoin;

    /**
     * 剩余拉布层数
     */
    private Integer residueStorey;


    /**
     * 计划用码量 = 此裁剪任务的总用布量
     */
    private BigDecimal plannedClothUsage;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门名字
     */
    private String deptName;

    /**
     * 是否分配班组(1是0否)
     */
    private Boolean isClassMete;
    /**
     * 床次拼接
     */
    private String bedCodeJoin;

    /**
     * 已拉布床次
     */
    private String alreadyCompleteBedCode;
    /**
     * 尺码唛架配比
     */
    private String measuresAndSizeMarker;

    /**
     * 布种查询字段
     */
    private String selectPartCode;

}
