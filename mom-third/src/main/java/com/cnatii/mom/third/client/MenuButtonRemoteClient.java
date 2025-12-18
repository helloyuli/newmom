package com.cnatii.mom.third.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.dto.add.MenuButtonAddDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 菜单按钮远程客户端
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/menuButton", contextId = "MenuButtonRemoteClient")
public interface MenuButtonRemoteClient {

    /**
     * 查询菜单按钮列表
     *
     * @param queryDto 查询条件
     * @return 菜单按钮列表
     */
    @PostMapping("/queryList")
    List<MenuButtonViewDto> queryList(@RequestBody MenuButtonQueryDto queryDto);

    /**
     * 批量新增菜单按钮
     *
     * @param addDtoList 新增列表
     * @return 新增后的菜单按钮列表
     */
    @PostMapping("/batchAdd")
    List<MenuButtonViewDto> batchAdd(@RequestBody List<MenuButtonAddDto> addDtoList);
}

