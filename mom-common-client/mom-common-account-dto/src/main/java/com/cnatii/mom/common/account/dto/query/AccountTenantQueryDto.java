package com.cnatii.mom.common.account.dto.query;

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
 * 租户表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountTenantQueryDto implements Serializable {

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
     * 租户主键
     */
    private String id;

    /**
     * 租户主键列表
     */
    private List<String> idList;

    /**
     * 租户状态(0-启用,1-禁用)
     */
    private Byte status;

    /**
     * 删除标志(0-未删除,1-已删除)
     */
    private Byte delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
