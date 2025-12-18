package com.cnatii.mom.third.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapAddDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 系统功能菜单映射远程客户端
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/systemFunctionMenuMap", contextId = "SystemFunctionMenuMapRemoteClient")
public interface SystemFunctionMenuMapRemoteClient {

    /**
     * 查询系统功能菜单映射列表
     *
     * @param queryDto 查询条件
     * @return 系统功能菜单映射列表
     */
    @PostMapping("/queryList")
    List<SystemFunctionMenuMapViewDto> queryList(@RequestBody SystemFunctionMenuMapQueryDto queryDto);

    /**
     * 批量新增系统功能菜单映射
     *
     * @param addDtoList 新增列表
     * @return 新增结果
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<SystemFunctionMenuMapAddDto> addDtoList);
}

