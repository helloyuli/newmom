package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 人机排位日志表DTO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankLogQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 人机排位日志主键
     */
    private String id;

    /**
     * 人机排位日志主键列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 日志序号
     */
    private String logNo;

    /**
     * 人机排位主键
     */
    private String rankId;

    /**
     * 变更时间
     */
    private LocalDateTime chengeTime;

    /**
     * 变更时间开始
     * */
    @QueryWrapperConfig(field = "chenge_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime changeTimeBegin;

    /**
     * 变更时间结束
     * */
    @QueryWrapperConfig(field = "chenge_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime changeTimeTo;

    /**
     * 修改人主键
     */
    private String chengePersonId;

    /**
     * 修改人名称
     */
    private String changePersonName;

    /**
     * 修改类型
     */
    private Byte changeType;

    /**
     * 变更字段
     */
    private String changeField;

    /**
     * 变更前
     */
    private String changeBefore;

    /**
     * 变更后
     */
    private String changeAfter;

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
     * 变更时间区间
     * */
    @QueryWrapperConfig(ignore = true)
    private List<String> changeTimeInterval;

    /**
     * 模糊匹配变更字段
     * */
    @QueryWrapperConfig(field = "change_field", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeChangeField;

    /**
     * 模糊匹配修改人名称
     * */
    @QueryWrapperConfig(field = "update_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeUpdateName;
}
