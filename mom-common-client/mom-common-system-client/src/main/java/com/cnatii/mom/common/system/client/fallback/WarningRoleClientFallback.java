package com.cnatii.mom.common.system.client.fallback;

import com.cnatii.mom.common.system.client.WarningRoleClient;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 消息预警规则表
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Component
public class WarningRoleClientFallback implements WarningRoleClient {

    /**
     * 按规则代码查询目标数据
     *
     * @param queryDto 查询dto
     * @return {@link WarningRoleViewDto }
     */
    @Override
    public WarningRoleViewDto queryByRoleCode(WarningRoleQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 更新上次警告时间
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void updateLastWarningTime(WarningRoleModifyDto modifyDto) {
        throw new RuntimeException();
    }
}
