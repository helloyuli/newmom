package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪指令单包次打印记录DTO
 * </p>
 *
 * @author fyname
 * @since 2023-11-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormPrintViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

//    /**
//     * 大包id
//     */
//    private String bigId;


    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 打印包次主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 剩余件数
     */
    private Integer residueNumber;


    /**
     * 国家
     */
    private String country;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 裁剪裁次主键
     */
    private String cropPlanTimesId;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码排序
     */
    private String measuresSort;

    /**
     * 颜色
     */
    private String color;
    /**
     * 物料颜色
     */
    private String itemColour;


    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 打印次数
     */
    private Integer printNumber;

    /**
     * 件/份
     */
    private String piecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;

    /**
     * 流转方向
     */
    private String flowDirection;

    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;

    /**
     * 分包报工状态:0未报工,1已报工
     */
    private Byte status;

    /**
     * 分包报工时间
     */
    private LocalDateTime fbReportTime;


    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

    /**
     * 0 小包, 1大包 2-卷包
     */
    private Integer printType;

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
     * 面料code
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 菲票父id 默认0
     */
    private String parentId;

    /**
     * 菲票国家code拼接
     */
    private String countryCodeJoint;

    /**
     * 国家id拼接
     */
    private String countryIdJoint;

    /**
     * 流水id拼接(多任务id合并菲票的时候，会出现 1/2/3 之类的拼接)
     */
    private String flowingIdJoint;

    /**
     * 菲票备注
     */
    private String printMemo;

    /**
     * 是否为培训样(0-否,1-是)
     * */
    private Integer trainFlag;

    /**
     * 操作员工
     */
    private String operatePersonIdJoin;

    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;

    /**
     *  通用code
     */
    private String commonCode;

    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;

    /**
     * 裁剪任务单号
     */
    private String cropMarkerPropTaskCode;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;

    /**
     * 外发厂(供应商)主键
     */
    private String customerId;
    /**
     * 外发厂(供应商)名称
     */
    private String customerName;


    /**
     * 小包数量
     */
    private Integer minPgNumber;

    /**
     * 层数
     */
    private Integer clothSpreaderStorey;


    /**
     * 印绣花验片完成情况(0-未检验 1-已验片)
     */
    private Boolean  inspectCompleteStatus;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;

    /**
     * 菲票key
     */
    private String key;


    /**
     * 补裁顺序号
     */
    private String restockNextId;

    /**
     * 打印物料颜色
     */
    private String printItemColour;

    /**
     * 打印款号
     */
    private String printArticleNo;

}
