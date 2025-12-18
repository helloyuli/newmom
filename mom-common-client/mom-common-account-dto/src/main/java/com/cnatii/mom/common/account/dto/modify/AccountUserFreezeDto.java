package com.cnatii.mom.common.account.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountUserFreezeDto {
    /**
     * 有使用功能的用户工号
     */
    private List<String> userWorkCodeList;
    /**
     * 使用时间
     */
    private LocalDateTime useTime;
}
