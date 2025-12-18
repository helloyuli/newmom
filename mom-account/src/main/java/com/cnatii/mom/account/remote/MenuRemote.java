package com.cnatii.mom.account.remote;

import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.dao.MenuDao;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.mapper.MenuMapper;
import com.cnatii.mom.account.service.MenuSyncService;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/menu")
public class MenuRemote {
    @Resource
    private MenuBiz menuBiz;
    @Resource
    private MenuDao menuDao;

    @Resource
    private MenuSyncService menuSyncService;

    /**
     * 根据条件查询对应的目录信息
     *
     * @param menuQueryDto 查询条件
     * @return
     */
    @PostMapping("/queryMenu")
    public AccountMenuViewDto queryMenu(@RequestBody AccountMenuQueryDto menuQueryDto) {
        // 根据目录ID查询对应的目录信息
        Menu menu = menuBiz.queryByModel(menuQueryDto);

        // 返回转换实体
        return MenuMapper.INSTANCE.entity2ViewDto(menu);
    }

    /**
     * 根据条件查询对应的目录信息
     *
     * @param menuQueryDto 查询条件
     * @return
     */
    @PostMapping("/queryList")
    public List<AccountMenuViewDto> queryList(@RequestBody AccountMenuQueryDto menuQueryDto) {
        // 根据目录ID查询对应的目录信息
        List<Menu> list = menuBiz.queryList(menuQueryDto);

        // 返回转换实体
        return MenuMapper.INSTANCE.entityList2ViewDtoList(list);
    }


    /**
     * 更新菜单
     *
     * @param menuModifyDto 菜单修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/25 14:13:05
     */
    @PutMapping("/updateMenu")
    public Boolean updateMenu(@RequestBody AccountMenuModifyDto menuModifyDto) {
        Menu menu = MenuMapper.INSTANCE.modifyDto2Entity(menuModifyDto);
        return menuBiz.updateById(menu);
    }

    /**
     * 获取租户菜单总数
     */
    @GetMapping("/getMenuCount")
    public Integer getMenuCount(@RequestParam(value = "tenantId") String tenantId) {
        return menuDao.getMenuCount(tenantId);
    }

    /**
     * 同步菜单
     */
    @PostMapping("/syncMenu")
    public MenuSyncGetViewDto syncMenu(@RequestBody MenuSyncPostDto postDto) {
        return menuSyncService.syncMenu(postDto);
    }
}
