package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountMenuClient;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 菜单表
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@Component
public class AccountMenuClientFallback implements AccountMenuClient {

    @Override
    public AccountMenuViewDto queryMenu(AccountMenuQueryDto menuQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 根据条件查询对应的目录信息
     *
     * @param menuQueryDto 查询条件
     * @return
     */
    @Override
    public List<AccountMenuViewDto> queryList(AccountMenuQueryDto menuQueryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean updateMenu(AccountMenuModifyDto menuModifyDto) {
        return false;
    }

    @Override
    public Integer getMenuCount(String tenantId) {
        throw new RuntimeException();
    }

    @Override
    public MenuSyncGetViewDto syncMenu(MenuSyncPostDto postDto) {
        throw new RuntimeException();
    }
}
