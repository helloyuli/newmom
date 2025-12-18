package com.cnatii.mom.common.system.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 用户使用汇总
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UserUsedDailyUserSummaryViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
     * 工号
     */
    private String workNo;
    /**
     * 用户类型
     */
    private String userType;

    /**
     * 数量
     */
    private int quantity;
}
