package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.RoleDetailButton;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailButtonViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 权限详情按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
public interface RoleDetailButtonBiz extends IService<RoleDetailButton> {

        /**
         * 新增权限详情按钮表信息
         *
         * @param addRoleDetailButtonDto 新增权限详情按钮表信息
         * @return 新增权限详情按钮表信息
         */
        Boolean add(RoleDetailButtonAddDto addRoleDetailButtonDto);


        /**
         * 批量新增权限详情按钮表信息
         *
         * @param addRoleDetailButtonDtoList 批量新增权限详情按钮表信息
         * @return 批量新增权限详情按钮表信息
         */
        Boolean batchAdd(List<RoleDetailButtonAddDto> addRoleDetailButtonDtoList);


        /**
         * 更新权限详情按钮表信息
         *
         * @param modifyRoleDetailButtonDto 更新权限详情按钮表信息
         * @return 更新权限详情按钮表信息
         */
        Boolean update(RoleDetailButtonModifyDto modifyRoleDetailButtonDto);


        /**
         * 删除权限详情按钮表信息
         *
         * @param id 权限详情按钮表Id
         * @return 删除权限详情按钮表信息
         */
        Boolean delete(String id);


        /**
         * 根据权限详情按钮表ID查询权限详情按钮表信息
         *
         * @param id 权限详情按钮表ID
         * @return 根据权限详情按钮表ID查询权限详情按钮表信息
         */
    RoleDetailButton queryById(String id);


        /**
         * 根据条件查询权限详情按钮表 信息
         *
         * @param queryRoleDetailButtonDto 查询权限详情按钮表dto
         * @return 权限详情按钮表 信息
         */
    RoleDetailButton queryByModel(RoleDetailButtonQueryDto queryRoleDetailButtonDto);


        /**
         * 查询权限详情按钮表列表（不分页）
         *
         * @param queryRoleDetailButtonDto 查询权限详情按钮表dto
         * @return 权限详情按钮表列表
         */
        List<RoleDetailButton> queryList(RoleDetailButtonQueryDto queryRoleDetailButtonDto);


        /**
         * 分页查询权限详情按钮表列表
         *
         * @param queryRoleDetailButtonDto 查询权限详情按钮表dto
         * @return 权限详情按钮表列表
         */
        PageInfo<RoleDetailButtonViewDto> queryRoleDetailButtonPage(RoleDetailButtonQueryDto queryRoleDetailButtonDto);

        }
