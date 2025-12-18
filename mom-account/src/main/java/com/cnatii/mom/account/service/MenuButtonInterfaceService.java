package com.cnatii.mom.account.service;


import com.cnatii.mom.common.account.dto.add.MenuButtonInterfaceAddDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonInterfaceQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 菜单按钮接口表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
public interface MenuButtonInterfaceService {
    /**
     *
     */
    void add(MenuButtonInterfaceAddDto addMenuButtonInterfaceDto);

    /**
     * 删除菜单按钮接口表
     *
     * @param id 主键ID
     */
    void delete(String id);

    /**
     * 通过用户ID获得用户的接口列表
     *
     * @param userId 用户id
     * @return {@link List}<{@link String}>
     */
    List<String> getUrlByUserId(String userId);


    /**
     * 导出按钮接口
     */
    void exportButtonInterface(HttpServletResponse response);

    /**
     * 导入按钮接口
     */
    void importButtonInterfaceNew(MultipartFile file);

    /**
     * 通过菜单ID和用户ID获得用户的接口列表
     *
     */
    List<String> getOpenMenuUrlByMenuIdUserId(String userId);

    PageInfo<MenuButtonInterfaceViewDto> queryMenuButtonInterfacePage(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto);
}
