package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪指令任务表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFromAllViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪指令单主键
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
     * 款号
     */
    private String modelCode;

    /**
     * 裁剪计划主键
     */
    private String productCropPlanId;

    /**
     * 裁剪指令单号
     */
    private String cropInstructFormCode;

    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;

//    /**
//     * 裁剪计划裁次表主键
//     */
//    private String cropPlanTimesId;

    /**
     * 款式货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 部件代码备注  AB合裁添加
     */
    private String partCodeMemo;

    /**
     * 布种(显示)
     */
    private String showPartCode;

    /**
     * 任务编码(应用码数)
     */
    private String taskNum;

    /**
     * 任务数量
     */
    private String jobNum;

    /**
     * 裁剪状态 0 待裁剪，1 已裁剪
     */
    private Byte cropStatus;

    /**
     * 领料状态 0 待领料，1 已领料
     */
    private Byte pickingStatus;

    /**
     * 拉布状态 0 待分配， 1 待拉布, 2 已拉布
     */
    private Byte spreaderStatus;

    /**
     * 部门id(车间)
     */
    private String workshopId;

    /**
     * 部门名称(车间)
     */
    private String workshopName;

    /**
     * 拉布机编码
     */
    private String spreaderId;

    /**
     * 拉布机名称
     */
    private String spreaderName;

    /**
     * 拉布计划开始时间
     */
    private LocalDateTime spreaderStartTime;

    /**
     * 拉布计划结束时间
     */
    private LocalDateTime spreaderEndTime;

    /**
     * 裁剪计划开始时间
     */
    private LocalDateTime cropStartTime;

    /**
     * 裁剪计划结束时间
     */
    private LocalDateTime cropEndTime;

    /**
     * 拉布实际开始时间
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
     * 品类名称
     * */
    private String styleClassifyName;

    /**
     * 季度名称
     * */
    private String quarterDictionaryDetailName;

    /**
     * 阶段名称
     * */
    private String stageDictionaryDetailName;

    /**
     * 裁次
     * */
    private Integer cropTimes;

    /**
     * 物料编码
     * */
    private String materialCode;

    /**
     * 物料名称
     * */
    private String materialName;

    /**
     * 裁剪状态 0 待裁剪，1 已裁剪
     */
    private String cropStatusName;

    /**
     * 领料状态 0 待领料，1 已领料
     */
    private String pickingStatusName;

    /**
     * 拉布状态 0 待分配， 1 待拉布, 2 已拉布
     */
    private String spreaderStatusName;

    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;

    /**
     * 应用码数
     * */
    private String useYard;

    /**
     * 前端动态显示裁剪分配按钮
     * */
    private Integer btnStatus;

    /**
     * 拉布计划时间区间
     * */
    private List<String> spreaderTime;

    /**
     * 裁剪计划时间区间
     * */
    private List<String> cropTime;

    /**
     * 款式图片集合
     */
    private List<String> imgUrlList;


    /**
     * 流水id拼接
     */
    private String flowingIdJoint;

    /**
     * 拉布备注 (1-短码 2-改版 3-超耗)
     */
    private Integer spreaderMemoStatus;
}
