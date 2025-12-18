package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.SimpleMenu;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.SimpleMenuAddDto;
import com.cnatii.mom.common.account.dto.modify.SimpleMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.SimpleMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.SimpleMenuViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 快捷菜单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
public interface SimpleMenuBiz extends IService<SimpleMenu> {

        /**
         * 新增快捷菜单表信息
         *
         * @param addSimpleMenuDto 新增快捷菜单表信息
         * @return 新增快捷菜单表信息
         */
        Boolean add(SimpleMenuAddDto addSimpleMenuDto);


        /**
         * 批量新增快捷菜单表信息
         *
         * @param addSimpleMenuDtoList 批量新增快捷菜单表信息
         * @return 批量新增快捷菜单表信息
         */
        Boolean batchAdd(List<SimpleMenuAddDto> addSimpleMenuDtoList);


        /**
         * 更新快捷菜单表信息
         *
         * @param modifySimpleMenuDto 更新快捷菜单表信息
         * @return 更新快捷菜单表信息
         */
        Boolean update(SimpleMenuModifyDto modifySimpleMenuDto);


        /**
         * 删除快捷菜单表信息
         *
         * @param id 快捷菜单表Id
         * @return 删除快捷菜单表信息
         */
        Boolean delete(String id);


        /**
         * 根据快捷菜单表ID查询快捷菜单表信息
         *
         * @param id 快捷菜单表ID
         * @return 根据快捷菜单表ID查询快捷菜单表信息
         */
    SimpleMenu queryById(String id);


        /**
         * 根据条件查询快捷菜单表 信息
         *
         * @param querySimpleMenuDto 查询快捷菜单表dto
         * @return 快捷菜单表 信息
         */
    SimpleMenu queryByModel(SimpleMenuQueryDto querySimpleMenuDto);


        /**
         * 查询快捷菜单表列表（不分页）
         *
         * @param querySimpleMenuDto 查询快捷菜单表dto
         * @return 快捷菜单表列表
         */
        List<SimpleMenu> queryList(SimpleMenuQueryDto querySimpleMenuDto);


        /**
         * 分页查询快捷菜单表列表
         *
         * @param querySimpleMenuDto 查询快捷菜单表dto
         * @return 快捷菜单表列表
         */
        PageInfo<SimpleMenuViewDto> querySimpleMenuPage(SimpleMenuQueryDto querySimpleMenuDto);

        }
