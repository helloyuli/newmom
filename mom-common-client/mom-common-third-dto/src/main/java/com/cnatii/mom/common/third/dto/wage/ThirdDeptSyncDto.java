package com.cnatii.mom.common.third.dto.wage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 部门同步
 * </p>
 *
 * @author zhuangweijie
 * @since 2023-09-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdDeptSyncDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 部门编码
     */
    private String deptCode;

    /**
     * 部门名称
     */
    private String name;

    /**
     * 部门等级
     */
    private Byte deptLevel;

    /**
     * 部门层级代码
     */
    private String wholeCode;

    /**
     * 上级部门序号
     */
    private String parentCode;
    /**
     * 上级部门名称
     */
    private String parentName;
    /**
     * 账号状态(0-正常,1-禁用)
     */
    private String status;

}
