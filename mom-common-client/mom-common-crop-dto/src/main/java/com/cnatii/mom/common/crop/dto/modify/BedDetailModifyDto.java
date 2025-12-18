package com.cnatii.mom.common.crop.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 裁剪指令床次表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BedDetailModifyDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 裁剪指令床次表
     */
    private String id;

    /**
     * 裁剪任务单床次绑定主键id列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式号
     */
    private String modelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 裁剪开始时间
     */
    private LocalDateTime cropBeginTime;

    /**
     * 裁剪结束时间
     */
    private LocalDateTime cropEndTime;

    /**
     * 裁剪状态(0-待裁剪,1-已裁剪)
     */
    private Boolean cropFlag;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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
     * 部门编号
     * */
    private String workshopId;

    /**
     * 操作员工
     */
    private String operatePersonIdJoin;

}
