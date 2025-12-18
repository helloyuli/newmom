package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountMenuClientFallback;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 菜单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/menu", contextId = "AccountMenuClient", fallback = AccountMenuClientFallback.class)
public interface AccountMenuClient {
    /**
     * 根据条件查询对应的目录信息
     *
     * @param menuQueryDto 查询条件
     * @return
     */
    @PostMapping("/queryMenu")
    AccountMenuViewDto queryMenu(@RequestBody AccountMenuQueryDto menuQueryDto);

    /**
     * 根据条件查询对应的目录信息
     *
     * @param menuQueryDto 查询条件
     * @return
     */
    @PostMapping("/queryList")
    List<AccountMenuViewDto> queryList(@RequestBody AccountMenuQueryDto menuQueryDto);


    /**
     * 更新菜单
     *
     * @param menuModifyDto 菜单修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/25 14:13:05
     */
    @PutMapping("/updateMenu")
    Boolean updateMenu(@RequestBody AccountMenuModifyDto menuModifyDto);

    /**
     * 获取租户菜单总数
     */
    @GetMapping("/getMenuCount")
    Integer getMenuCount(@RequestParam(value = "tenantId") String tenantId);
    /**
     * 同步菜单
     */
    @PostMapping("/syncMenu")
    MenuSyncGetViewDto syncMenu(@RequestBody MenuSyncPostDto postDto);
}
