package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
public class StorageTaskQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 吊挂衣架表主键
     */
    private String id;

    /**
     * 吊挂衣架表主键列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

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
     * 创建时间起
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

    /**
     * 创建时间区间
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> createTimeList;

    /**
     * 完成状态
     */
    private Boolean finshStatus;
}
