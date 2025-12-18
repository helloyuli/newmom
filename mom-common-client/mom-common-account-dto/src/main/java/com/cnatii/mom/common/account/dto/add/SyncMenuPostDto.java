package com.cnatii.mom.common.account.dto.add;

import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.cnatii.mom.common.account.dto.view.MenuColumnViewDto;
import lombok.Data;

import java.util.List;

/**
 * 同步菜单请求对象
 *
 * @author WangY
 * @date 2024/07/31
 */
@Data
public class SyncMenuPostDto {

    /**
     * 菜单添加列表
     */
    private List<AccountMenuViewDto> menuAddList;

    /**
     * 菜单更新列表
     */
    private List<AccountMenuViewDto> menuUpdateList;


    private List<String> menuDeleteList;

    /**
     * 菜单按钮添加列表
     */
    private List<MenuButtonViewDto> menuButtonAddList;

    /**
     * 菜单按钮更新列表
     */
    private List<MenuButtonViewDto> menuButtonUpdateList;

    /**
     * 菜单按钮删除列表
     */
    private List<String> menuButtonDeleteList;

    /**
     * 菜单列添加列表
     */
    private List<MenuColumnViewDto> menuColumnAddList;

    /**
     * 菜单列更新列表
     */
    private List<MenuColumnViewDto> menuColumnUpdateList;


    /**
     * 菜单列删除列表
     */
    private List<String> menuColumnDeleteList;
}
