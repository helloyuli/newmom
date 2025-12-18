package com.cnatii.mom.common.hanger.dto.add;

import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
public class StorageTaskAddDto implements Serializable {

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
     * 产线
     */
    private String lineName;

    /**
     * 产线id
     */
    private String lineId;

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
     * 是否烘干
     */
    private Boolean isDried;


    /**
     * 任务存储杆id集合
     */
    private List<String> ruleStoreIdList;

    /**
     * 任务烘干机id集合
     */
    private List<String> ruleDryerIdList;

    /**
     * 任务包装站id集合
     */
    private List<String> rulePackgIdList;

    /**
     * 任务包装数
     */
    private Integer packgNum;

    /**
     * 选择员工
     */
    private String checkUserId;

    /**
     * 员工id集合
     */
    private List<String> checkUserIdList;

    /**
     * 选择员工名称
     */
    private String checkUserName;

    /**
     * 完成状态
     */
    private Boolean finshStatus;

    /**
     * 页面数据id集合
     */
    private List<String> birdStorageIds;


}
