package com.cnatii.mom.common.hanger.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 人机排位站位表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankStationModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 人机排位站位表
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 人机排位站位主键
     * */
    private String rankStationId;

    /**
     * 工序主键
     * */
    private String processId;

    /**
     * 工序代码
     * */
    private String processCode;

    /**
     * 拷贝的人机排位站位主键
     * */
    private List<String> copyRankStationIdList;
}
