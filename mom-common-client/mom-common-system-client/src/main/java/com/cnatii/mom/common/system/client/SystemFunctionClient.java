package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.sync.SystemFunctionSyncDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/systemFunction", contextId = "SystemFunctionClient")
public interface SystemFunctionClient {
    /**
     * 查询系统功能
     */
    @PostMapping("/queryList")
    List<SystemFunctionViewDto> queryList(@RequestBody SystemFunctionQueryDto queryDto);

    /**
     * 根据条件查询系统功能
     *
     * @param queryDto 查询条件
     * @return 系统功能信息
     */
    @PostMapping("/queryByModel")
    SystemFunctionViewDto queryByModel(@RequestBody SystemFunctionQueryDto queryDto);

    /**
     * 同步系统功能和系统功能菜单映射
     *
     * @param syncDto 同步数据
     */
    @PostMapping("/sync")
    void syncSystemFunctions(@RequestBody SystemFunctionSyncDto syncDto);
}
