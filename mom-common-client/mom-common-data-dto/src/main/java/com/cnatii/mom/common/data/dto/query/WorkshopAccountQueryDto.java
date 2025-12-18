package com.cnatii.mom.common.data.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工段用户关联表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WorkshopAccountQueryDto extends CommonQueryDto implements Serializable {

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
     * 工段用户关联主键
     */
    private String id;

    /**
     * 工段用户关联主键列表
     */
    private List<String> idList;
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 工段code
     */
    private String dataWorkshopCode;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopCode;

    /**
     * 工段主键
     */
    private String dataWorkshopId;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopId;

    /**
     * 工段名称
     */
    private String dataWorkshopName;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopName;

    /**
     * 用户主键
     */
    private String accountUserId;
    /**
     * 精准匹配
     */
    private String eqAccountUserId;

    /**
     * 用户名称
     */
    private String accountUserName;
    /**
     * 精准匹配
     */
    private String eqAccountUserName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
