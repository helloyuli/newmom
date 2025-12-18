package com.cnatii.mom.common.account.dto.gmom;

import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 菜单同步数据包DTO（跨服务模型）
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MenuSyncDataViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜单信息
     */
    private AccountMenuViewDto menu;

    /**
     * 菜单按钮列表
     */
    private List<MenuButtonViewDto> menuButtons;

    /**
     * 菜单按钮接口列表
     */
    private List<MenuButtonInterfaceViewDto> menuButtonInterfaces;

    /**
     * 系统功能菜单映射列表
     */
    private List<AccountFunctionMenuMapViewDto> systemFunctionMenuMaps;

    /**
     * 系统功能列表（根据菜单按钮接口的interfacePath关联）
     */
    private List<AccountFunctionViewDto> systemFunctions;
}

