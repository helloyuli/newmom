package com.cnatii.mom.common.account.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * 用户表部门信息DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-12-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountUserDeptInfoDto {
    /**
     * 工号
     */
    private String workNo;

    /**
     * 姓名
     */
    private String name;
    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 部门编码
     */
    private String deptCode;
}
