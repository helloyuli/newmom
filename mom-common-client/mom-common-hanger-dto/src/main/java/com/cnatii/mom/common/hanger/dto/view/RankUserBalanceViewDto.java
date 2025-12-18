package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

/**
 * 员工线平衡回显对象
 *
 * @author WangY
 * @date 2023/11/29
 */
@Data
public class RankUserBalanceViewDto {

    /**
     * 员工名称
     * */
    private String userName;

    /**
     * 线平衡率
     * */
    private String rate;
}
