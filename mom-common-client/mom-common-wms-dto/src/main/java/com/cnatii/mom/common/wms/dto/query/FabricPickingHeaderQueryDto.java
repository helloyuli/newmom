package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 面料领料单主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricPickingHeaderQueryDto extends CommonQueryDto implements Serializable {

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
     * 面料领料单主表主键
     */
    private String id;

    /**
     * 面料领料单主表主键列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 物料编号
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 颜色
     */
    private String color;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private Integer status;

    /**
     * 单位
     */
    private String inventoryUnit;


    /**
     * 应用码
     */
    private BigDecimal appNumber;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 出库类型: 1面料领料单
     */
    private Boolean outType;

    /**
     * 领料车间
     */
    private String workshop;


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
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 裁剪任务号
     */
    private String cropTaskCode;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;
}
