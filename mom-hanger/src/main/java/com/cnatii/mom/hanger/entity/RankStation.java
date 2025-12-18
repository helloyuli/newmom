package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 人机排位站位表
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RankStation extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 人机排位站位表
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
     * 排单时间
     * */
    private Integer leadTime;

    /**
     * 进站比例
     */
    private BigDecimal entryRatio;

    /**
     * 状态
     */
    private Integer status;


    /**
     * 站位编码
     * */
    private String stationCode;

    /**
     * 站位名称
     * */
    private String stationName;

    /**
     * 站位关联的工序顺序号
     * */
    private String connectProcessSortNumber;

    /**
     * 站位关联的工序代码
     */
    private String connectProcessCode;

    /**
     * 顺序号
     * */
    private Integer sortNum;

    /**
     * 是否为跨线站位标志(0-非跨线,1-跨线)
     * */
    private Integer spanLineFlag;
}
