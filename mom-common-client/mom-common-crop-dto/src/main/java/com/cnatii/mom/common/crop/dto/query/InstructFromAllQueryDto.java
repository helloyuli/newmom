package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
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
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFromAllQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 裁剪指令单主键
     */
    private String id;

    /**
     * 裁剪指令单主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
    * 精准匹配
    */
    private String  eqModelCode;

    /**
     * 款号列表
     * */
    private List<String> modelCodeList;

    /**
     * 裁剪计划主键
     */
    private String productCropPlanId;
    /**
    * 精准匹配
    */
    private String  eqProductCropPlanId;

    /**
     * 裁剪指令单号
     */
    private String cropInstructFormCode;
    /**
    * 精准匹配
    */
    private String  eqCropInstructFormCode;

    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;
    /**
    * 精准匹配
    */
    private String  eqCropTaskCode;

    /**
     * 款式货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 布种
     */
    private String partCode;
    /**
    * 精准匹配
    */
    private String  eqPartCode;

    /**
     * 任务编码(应用码数)
     */
    private String taskNum;
    /**
    * 精准匹配
    */
    private String  eqTaskNum;

    /**
     * 任务数量
     */
    private String jobNum;
    /**
    * 精准匹配
    */
    private String  eqJobNum;

    /**
     * 裁剪状态 0 待裁剪，1 已裁剪
     */
    private Byte cropStatus;

    /**
     * 领料状态 0 待领料，1 已领料
     */
    private Byte pickingStatus;

    /**
     * 拉布状态 0 待分配， 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Byte spreaderStatus;
    private List<Byte> spreaderStatusList;

    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;
    private List<Integer> ticketPrintStatusList;

    /**
     * 部门id(车间)
     */
    private String workshopId;
    /**
    * 精准匹配
    */
    private String  eqWorkshopId;

    /**
     * 部门名称(车间)
     */
    private String workshopName;
    /**
    * 精准匹配
    */
    private String  eqWorkshopName;

    /**
     * 拉布机编码
     */
    private String spreaderId;
    /**
    * 精准匹配
    */
    private String  eqSpreaderId;

    /**
     * 拉布机名称
     */
    private String spreaderName;
    /**
    * 精准匹配
    */
    private String  eqSpreaderName;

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
     * 裁次
     * */
    private Integer cropTimes;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 流水id ---> 按照款式递增
     */
    @QueryWrapperConfig(ignore = true)
    private Integer flowingId;

    /**
     * 拉布菲票打印状态
     */
    @QueryWrapperConfig(ignore = true)
    private Integer spreaderPrintStatus;
}
