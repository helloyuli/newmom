package com.cnatii.mom.account.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 部门表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
public interface DeptBiz extends IService<Dept> {

    /**
     * 新增部门表信息
     *
     * @param addAccountDeptDto 新增部门表信息
     * @return 新增部门表信息
     */
    String add(AccountDeptAddDto addAccountDeptDto);


    /**
     * 批量新增部门表信息
     *
     * @param addAccountDeptDtoList 批量新增部门表信息
     * @return 批量新增部门表信息
     */
    Boolean batchAdd(List<AccountDeptAddDto> addAccountDeptDtoList);


    /**
     * 更新部门表信息
     *
     * @param modifyAccountDeptDto 更新部门表信息
     * @return 更新部门表信息
     */
    Boolean update(AccountDeptModifyDto modifyAccountDeptDto);


    /**
     * 删除部门表信息
     *
     * @param id 部门表Id
     * @return 删除部门表信息
     */
    Boolean delete(String id);


    /**
     * 根据部门表ID查询部门表信息
     *
     * @param id 部门表ID
     * @return 根据部门表ID查询部门表信息
     */
    Dept queryById(String id);


    /**
     * 根据条件查询部门表 信息
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 部门表 信息
     */
    Dept queryByModel(AccountDeptQueryDto queryAccountDeptDto);


    /**
     * 查询部门表列表（不分页）
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 部门表列表
     */
    List<Dept> queryList(AccountDeptQueryDto queryAccountDeptDto);


    /**
     * 分页查询部门表列表
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 部门表列表
     */
    PageInfo<AccountDeptViewDto> queryAccountDeptPage(AccountDeptQueryDto queryAccountDeptDto);

}
