package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂站位管理DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HangerStationQueryDto extends CommonQueryDto implements Serializable {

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
     * 吊挂站位表主键
     */
    private String id;

    /**
     * 吊挂站位表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 站位编号
     */
    private String stationCode;
    /**
    * 精准匹配
    */
    private String  eqStationCode;

    /**
     * 站位名称
     */
    private String stationName;
    /**
    * 精准匹配
    */
    private String  eqStationName;

    /**
     * 站位类型Code(字典表)
     */
    private String stationTypeCode;

    /**
    * 精准匹配
    */
    private String  eqstationTypeCode;

    /**
     * 站位类型code
     */
    private String  nonStationTypeCode;

    /**
     * 产线编号ID
     */
    private String lineId;
    /**
    * 精准匹配
    */
    private String  eqLineId;

    /**
     * 产线ID集合
     */
    private List<String> lineIdList;

    /**
     * 站位状态(默认0:正常|1:满站|-1:停用)
     */
    private String stationStatus;

    /**
     * 展示状态(0:隐藏|默认1:显示)
     */
    private Boolean displayStatus;

    /**
     * 逻辑满战数
     */
    private Integer maxVolume;

    /**
     * 在轨衣架数
     */
    private Integer onTrackVolume;

    /**
     * 在途衣架数
     */
    private Integer onTransitVolume;

    /**
     * 总衣架数
     */
    private Integer currentVolume;

    /**
     * 当前员工ID
     */
    private String currentUserId;

    /**
    * 精准匹配
    */
    private String  eqCurrentUserId;

    /**
     * 工位ID
     */
    private String worktionId;

    /**
     * 精准匹配
     */
    private String  eqWorktionId;


    /**
     * 工位CODE
     */
    private String worktionCode;

    /**
     * 精准匹配
     */
    private String  eqWorktionCode;

    /**
     * 工位名称
     */
    private String worktionName;

    /**
    * 精准匹配
    */
    private String  eqWorktionName;

    /**
     * 吊挂品牌(默认:INA)(字典code)
     */
    private String hangerBrandCode;

    /**
    * 精准匹配
    */
    private String  eqhangerBrandCode;

    /**
     * 对应鸟勾站位ID
     */
    private String birdStationId;

    /**
     * 备注
     */
    private String remarks;

    /**
    * 精准匹配
    */
    private String  eqRemarks;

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
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 顺序号
     * */
    private Integer sortNum;

    /**
     * 当前员工工号
     */
    private String currentWorkNo;

    /**
     * 存储杆款色码值
     */
    private String ruleValues;

    /**
     * 尺码
     */
    private String sizeNo;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    private Boolean currentUserIdNotNull;

    private String currentPresentNum;

    /**
     * 站位编号集合
     */
    private List<String> stationCodeList;

    /**
     * 创建时间区间集合
     */
    private List<String> createTimeList;

    /**
     * pc修改人
     */
    private String pcUpdater;
    /**
     * pc修改人名称
     */
    private String pcUpdateName;
    /**
     * pc修改时间
     */
    private LocalDateTime pcUpdateTime;

    /**
     * 查询字段
     */
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    private List<String> groupByColumns;
}
