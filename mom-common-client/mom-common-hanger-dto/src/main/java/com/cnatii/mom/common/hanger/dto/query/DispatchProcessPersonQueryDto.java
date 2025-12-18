package com.cnatii.mom.common.hanger.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 派工工序员工表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DispatchProcessPersonQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 派工主键
     */
    private String dispatchId;


    /**
     * 派工工序主键
     */
    private String dispatchProcessId;


    /**
     * 派工工序主键列表
     */
    private List<String> dispatchProcessIdList;

    /**
     * 启用标识(0-关闭,1-启用)
     */
    private Integer openFlag;

    /**
     * 员工主键
     */
    private String userId;


    /**
     * 员工名称
     */
    private String userName;


    /**
     * 员工工号
     */
    private String userWorkNo;


    /**
     * 分配比例
     */
    private BigDecimal allocationRatio;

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
     * 用户列表
     */
    private List<String> userIdList;


    /**
     * 不等于的工序代码
     */
    private String neProcessCode;


    /**
     * 关键工序标志
     */
    private Integer importantProcessFlag;
}
