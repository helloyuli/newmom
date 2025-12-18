package com.cnatii.mom.common.account.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 部门简约信息表VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountDeptSimpleViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 部门ID
     */
    private String id;
    /**
     * 部门名称
     */

    private String name;
    /**
     * 部门编码
     */
    private String deptCode;
    /**
     * 父部门ID
     */
    private String parentId;
    /**
     * 父部门名称
     */
    private Integer sortNum;

}
