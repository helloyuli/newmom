package com.cnatii.mom.common.hanger.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 存储杆呼叫任务主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StorageTaskModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 吊挂衣架表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 任务编号
     */
    private Integer storageTaskCode;

    /**
     * 国家
     */
    private String countryName;

    /**
     * 国家编号
     */
    private String countryCode;

    /**
     * 款式
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String singleFlowMeasures;

    /**
     * 组别
     */
    private String lineName;

    /**
     * 站位id
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 任务存储杆id集合
     */
    private String ruleStoreIds;

    /**
     * 任务烘干机id集合
     */
    private String ruleDryerIds;

    /**
     * 任务包装站id集合
     */
    private String rulePackgIds;

    /**
     * 任务包装数
     */
    private Integer packgNum;

    /**
     * 选择员工
     */
    private String checkUserId;

    /**
     * 选择员工名称
     */
    private String checkUserName;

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
     * 完成状态
     */
    private Boolean finshStatus;

}
