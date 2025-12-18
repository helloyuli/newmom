package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 存储杆呼叫任务主表
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class StorageTask extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂衣架表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 产线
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
     * 完成状态
     */
    private Boolean finshStatus;
}
