package com.cnatii.mom.common.account.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * 用户表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountUserCountDto {
    /**
     * 用户类型(0-域账号,1-普通账号，2-外部用户)
     * UserTypeEnum
     */
    private Integer userType;
    /**
     * 总数
     * */
    private Integer userCount;
}
