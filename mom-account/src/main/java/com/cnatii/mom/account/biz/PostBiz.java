package com.cnatii.mom.account.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.account.entity.Post;
import com.cnatii.mom.common.account.dto.add.AccountPostAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountPostModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountPostQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountPostViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 岗位 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
public interface PostBiz extends IService<Post> {

    /**
     * 新增岗位信息
     *
     * @param addAccountPostDto 新增岗位信息
     * @return 新增岗位信息
     */
    Boolean add(AccountPostAddDto addAccountPostDto);


    /**
     * 批量新增岗位信息
     *
     * @param addAccountPostDtoList 批量新增岗位信息
     * @return 批量新增岗位信息
     */
    Boolean batchAdd(List<AccountPostAddDto> addAccountPostDtoList);


    /**
     * 更新岗位信息
     *
     * @param modifyAccountPostDto 更新岗位信息
     * @return 更新岗位信息
     */
    Boolean update(AccountPostModifyDto modifyAccountPostDto);


    /**
     * 删除岗位信息
     *
     * @param id 岗位Id
     * @return 删除岗位信息
     */
    Boolean delete(String id);


    /**
     * 根据岗位ID查询岗位信息
     *
     * @param id 岗位ID
     * @return 根据岗位ID查询岗位信息
     */
    Post queryById(String id);


    /**
     * 根据条件查询岗位 信息
     *
     * @param queryAccountPostDto 查询岗位dto
     * @return 岗位 信息
     */
    Post queryByModel(AccountPostQueryDto queryAccountPostDto);


    /**
     * 查询岗位列表（不分页）
     *
     * @param queryAccountPostDto 查询岗位dto
     * @return 岗位列表
     */
    List<Post> queryList(AccountPostQueryDto queryAccountPostDto);


    /**
     * 分页查询岗位列表
     *
     * @param queryAccountPostDto 查询岗位dto
     * @return 岗位列表
     */
    PageInfo<AccountPostViewDto> queryAccountPostPage(AccountPostQueryDto queryAccountPostDto);

}
