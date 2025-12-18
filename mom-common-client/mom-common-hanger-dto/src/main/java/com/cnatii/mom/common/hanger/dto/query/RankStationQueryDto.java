package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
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
public class RankStationQueryDto extends CommonQueryDto implements Serializable {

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
     * 人机排位站位表
     */
    private String id;

    /**
     * 人机排位站位表列表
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
     * 人机排位主表主键
     */
    private String rankId;
    /**
    * 精准匹配
    */
    private String  eqRankId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 款式代码
     */
    private String modelCode;
    /**
    * 精准匹配
    */
    private String  eqModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 站位主键
     */
    private String stationId;
    /**
     * 站位主键列表
     */
    private List<String> stationIdList;
    /**
    * 精准匹配
    */
    private String  eqStationId;

    /**
     * 站位人员主键
     */
    private String stationUserId;
    /**
    * 精准匹配
    */
    private String  eqStationUserId;

    /**
     * 站位人员名称
     */
    private String stationUserName;
    /**
    * 精准匹配
    */
    private String  eqStationUserName;

    /**
     * 设备主键
     */
    private String stationDeviceId;
    /**
    * 精准匹配
    */
    private String  eqStationDeviceId;

    /**
     * 设备名称
     */
    private String stationDeviceName;
    /**
    * 精准匹配
    */
    private String  eqStationDeviceName;

    /**
     * 产线主键
     */
    private String stationLineId;
    /**
    * 精准匹配
    */
    private String  eqStationLineId;

    /**
     * 产线名称
     */
    private String stationLineName;
    /**
    * 精准匹配
    */
    private String  eqStationLineName;

    /**
     * 标准工时
     */
    private Integer standTime;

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
     * 排序用
     * */
    @QueryWrapperConfig(ignore = true)
    private String spanLineFlag;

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
     * 顺序号
     * */
    private Integer sortNum;

    /**
     * 修复数据
     * */
    private Boolean fixData;


    /**
     * 人机排位主键列表
     * */
    private List<String> rankIdList;
}
