package com.cnatii.mom.common.data.dto.query;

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
 * 工段表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataWorkshopQueryDto extends CommonQueryDto implements Serializable {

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
     * 工段表主键
     */
    private String id;

    /**
     * 工段表主键列表
     */
    private List<String> idList;

    /**
     * 不等于的工段主键
     */
    private String neId;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 工段代码
     */
    private String code;
    /**
     *工段代码 列表
     */
    private List<String> codeList;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 工段名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 工段名称列表
     * */
    private List<String> nameList;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 来源
     */
    private String source;
    /**
     * 精准匹配
     */
    private String eqSource;

    /**
     * 备注
     */
    private String memo;
    /**
     * 精准匹配
     */
    private String eqMemo;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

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
     * 工段名称-简称(缩写)
     */
    private String nameAbbreviation;

    /**
     * 菲票打印显示字段(1-是  0-否)
     */
    private Boolean philippineTicketShowStatus;
    /**
     * 加工方案设置(1-是  0-否)
     */
    private Boolean currencyStatus;

    /**
     * 工段所属阶段(0-产前准备阶段   1-生产阶段)
     */
    private Integer workshopPhase;


}
