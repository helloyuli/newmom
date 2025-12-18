package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.WarningRoleClientFallback;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * <p>
 * 消息预警规则表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/system_warning_role", contextId = "WarningRoleClient", fallback = WarningRoleClientFallback.class)
public interface WarningRoleClient {

    /**
     * 按规则代码查询目标数据
     *
     * @param queryDto 查询dto
     * @return {@link WarningRoleViewDto }
     */
    @PostMapping("/queryByRoleCode")
    WarningRoleViewDto queryByRoleCode(@RequestBody WarningRoleQueryDto queryDto);


    /**
     * 更新上次警告时间
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/updateLastWarningTime")
    void updateLastWarningTime(@RequestBody WarningRoleModifyDto modifyDto);
}
