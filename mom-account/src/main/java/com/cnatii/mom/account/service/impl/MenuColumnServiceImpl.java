package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.account.biz.MenuColumnBiz;
import com.cnatii.mom.account.biz.RoleDetailBiz;
import com.cnatii.mom.account.biz.RoleDetailColumnBiz;
import com.cnatii.mom.account.entity.MenuColumn;
import com.cnatii.mom.account.entity.RoleDetail;
import com.cnatii.mom.account.entity.RoleDetailColumn;
import com.cnatii.mom.account.service.MenuColumnService;
import com.cnatii.mom.common.account.dto.add.MenuColumnAddDto;
import com.cnatii.mom.common.account.dto.add.RoleDetailColumnAddDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailColumnQueryDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


/**
 * <p>
 * 菜单显示列表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Service
public class MenuColumnServiceImpl implements MenuColumnService {

    private final MenuColumnBiz menuColumnBiz;

    private final RoleDetailBiz roleDetailBiz;

    private final RoleDetailColumnBiz roleDetailColumnBiz;

    @Autowired
    public MenuColumnServiceImpl(MenuColumnBiz menuColumnBiz, RoleDetailBiz roleDetailBiz, RoleDetailColumnBiz roleDetailColumnBiz) {
        this.menuColumnBiz = menuColumnBiz;
        this.roleDetailBiz = roleDetailBiz;
        this.roleDetailColumnBiz = roleDetailColumnBiz;
    }


    /**
     * 添加菜单显示列记录
     *
     * @param menuColumnAddDto 菜单列添加数据到
     * @return {@link Boolean}
     */
    @Override
    public Boolean add(MenuColumnAddDto menuColumnAddDto) {
        //1. 添加菜单显示列
        MenuColumn saveMenuColumn = menuColumnBiz.add(menuColumnAddDto);
        if (saveMenuColumn == null) {
            throw new CheckedException("添加显示列失败");
        }
        //如果当前菜单和权限有关联，则添加显示列的时候需要自动添加关联关系。
        List<RoleDetail> roleDetails = roleDetailBiz.queryList(AccountRoleDetailQueryDto.builder().eqMenuId(menuColumnAddDto.getMenuId()).build());
        List<RoleDetailColumnAddDto> saveColumnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(roleDetails)) {
            for (RoleDetail roleDetail : roleDetails) {
                RoleDetailColumnAddDto tmpSave = new RoleDetailColumnAddDto();
                tmpSave.setMenuColumnId(saveMenuColumn.getId());
                tmpSave.setRoleId(roleDetail.getRoleId());
                saveColumnList.add(tmpSave);
            }
        }
        if (CollUtil.isNotEmpty(saveColumnList)) {
            roleDetailColumnBiz.batchAdd(saveColumnList);
        }

        return true;
    }

    /**
     * 删除显示列
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    @Override
    public Boolean delete(String id) {

        //如果显示列存在权限关联关系，则先删除关联关系，在进行删除关联列
        List<RoleDetailColumn> roleDetailColumns = roleDetailColumnBiz.queryList(RoleDetailColumnQueryDto.builder().eqMenuColumnId(id).build());
        if (CollUtil.isNotEmpty(roleDetailColumns)) {
            roleDetailColumnBiz.remove(new LambdaQueryWrapper<RoleDetailColumn>().eq(RoleDetailColumn::getMenuColumnId, id));
        }

        return menuColumnBiz.delete(id);
    }
}
