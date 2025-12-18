package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 人机排位站位表-历史表
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RankStationHis extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 人机排位主表主键
     */
    private String rankId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 站位主键
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

    /**
     * 站位人员主键
     */
    private String stationUserId;

    /**
     * 站位人员名称
     */
    private String stationUserName;

    /**
     * 设备主键
     */
    private String stationDeviceId;

    /**
     * 设备名称
     */
    private String stationDeviceName;

    /**
     * 产线主键
     */
    private String stationLineId;

    /**
     * 产线名称
     */
    private String stationLineName;

    /**
     * 标准工时
     */
    private Integer standTime;

    /**
     * 进站比例
     */
    private BigDecimal entryRatio;

    /**
     * 站位关联的工序顺序号
     */
    private String connectProcessSortNumber;

    /**
     * 状态
     */
    private Byte status;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 日志序号
     */
    private String logNo;
}
