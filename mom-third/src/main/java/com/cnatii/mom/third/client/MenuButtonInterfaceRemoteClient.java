package com.cnatii.mom.third.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.dto.add.MenuButtonInterfaceAddDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonInterfaceQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 菜单按钮接口远程客户端
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/menuButtonInterface", contextId = "MenuButtonInterfaceRemoteClient")
public interface MenuButtonInterfaceRemoteClient {

    /**
     * 查询菜单按钮接口列表
     *
     * @param queryDto 查询条件
     * @return 菜单按钮接口列表
     */
    @PostMapping("/queryList")
    List<MenuButtonInterfaceViewDto> queryList(@RequestBody MenuButtonInterfaceQueryDto queryDto);

    /**
     * 批量新增菜单按钮接口
     *
     * @param addDtoList 新增列表
     * @return 新增结果
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<MenuButtonInterfaceAddDto> addDtoList);
}

