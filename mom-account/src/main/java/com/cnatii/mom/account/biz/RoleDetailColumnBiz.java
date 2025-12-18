package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.RoleDetailColumn;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.RoleDetailColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailColumnViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 权限详情显示列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
public interface RoleDetailColumnBiz extends IService<RoleDetailColumn> {

        /**
         * 新增权限详情显示列表信息
         *
         * @param addRoleDetailColumnDto 新增权限详情显示列表信息
         * @return 新增权限详情显示列表信息
         */
        Boolean add(RoleDetailColumnAddDto addRoleDetailColumnDto);


        /**
         * 批量新增权限详情显示列表信息
         *
         * @param addRoleDetailColumnDtoList 批量新增权限详情显示列表信息
         * @return 批量新增权限详情显示列表信息
         */
        Boolean batchAdd(List<RoleDetailColumnAddDto> addRoleDetailColumnDtoList);


        /**
         * 更新权限详情显示列表信息
         *
         * @param modifyRoleDetailColumnDto 更新权限详情显示列表信息
         * @return 更新权限详情显示列表信息
         */
        Boolean update(RoleDetailColumnModifyDto modifyRoleDetailColumnDto);


        /**
         * 删除权限详情显示列表信息
         *
         * @param id 权限详情显示列表Id
         * @return 删除权限详情显示列表信息
         */
        Boolean delete(String id);


        /**
         * 根据权限详情显示列表ID查询权限详情显示列表信息
         *
         * @param id 权限详情显示列表ID
         * @return 根据权限详情显示列表ID查询权限详情显示列表信息
         */
    RoleDetailColumn queryById(String id);


        /**
         * 根据条件查询权限详情显示列表 信息
         *
         * @param queryRoleDetailColumnDto 查询权限详情显示列表dto
         * @return 权限详情显示列表 信息
         */
    RoleDetailColumn queryByModel(RoleDetailColumnQueryDto queryRoleDetailColumnDto);


        /**
         * 查询权限详情显示列表列表（不分页）
         *
         * @param queryRoleDetailColumnDto 查询权限详情显示列表dto
         * @return 权限详情显示列表列表
         */
        List<RoleDetailColumn> queryList(RoleDetailColumnQueryDto queryRoleDetailColumnDto);


        /**
         * 分页查询权限详情显示列表列表
         *
         * @param queryRoleDetailColumnDto 查询权限详情显示列表dto
         * @return 权限详情显示列表列表
         */
        PageInfo<RoleDetailColumnViewDto> queryRoleDetailColumnPage(RoleDetailColumnQueryDto queryRoleDetailColumnDto);

        }
