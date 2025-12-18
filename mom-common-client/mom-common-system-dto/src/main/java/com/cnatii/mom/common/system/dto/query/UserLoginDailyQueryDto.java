package com.cnatii.mom.common.system.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serializable;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UserLoginDailyQueryDto extends CommonQueryDto implements Serializable {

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
     * 使用年月
     */
    private String usedDate;


    /**
     * 工号
     */
    private String workNo;


    /**
     * 用户名
     */
    private String userName;


    /**
     * 用户类型
     */
    private Integer userType;

    /**
     * 部门ID
     */
    private String deptId;


    /**
     * 部门编码
     */
    private String deptCode;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 使用天数
     */
    private Integer usageDays;

}
