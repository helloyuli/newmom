package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.PostBiz;
import com.cnatii.mom.account.dao.PostDao;
import com.cnatii.mom.account.entity.Post;
import com.cnatii.mom.account.mapper.PostMapper;
import com.cnatii.mom.common.account.dto.add.AccountPostAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountPostModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountPostQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountPostViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 岗位 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Service
public class PostBizImpl extends ServiceImpl<PostDao, Post> implements PostBiz {

    private final PostDao dao;

    @Autowired(required = false)
    public PostBizImpl(PostDao dao) {
        this.dao = dao;
    }


    /**
     * 新增岗位信息
     *
     * @param addAccountPostDto 新增岗位信息
     * @return 新增岗位信息
     */
    @Override
    public Boolean add(AccountPostAddDto addAccountPostDto) {
        Post info = PostMapper.INSTANCE.addDto2Entity(addAccountPostDto);

        info.setName(StringUtils.defaultString(info.getName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增岗位信息
     *
     * @param addAccountPostDtoList 批量新增岗位信息
     * @return 批量新增岗位信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountPostAddDto> addAccountPostDtoList) {
        List<Post> infoList = PostMapper.INSTANCE.addDtoList2Entity(addAccountPostDtoList);

        int size = infoList.size();
        int count = 0;
        for (Post info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新岗位信息
     *
     * @param modifyAccountPostDto 更新岗位信息
     * @return 更新岗位信息
     */
    @Override
    public Boolean update(AccountPostModifyDto modifyAccountPostDto) {
        Post info = PostMapper.INSTANCE.modifyDto2Entity(modifyAccountPostDto);

        UpdateWrapper<Post> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Post::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除岗位信息
     *
     * @param id 岗位Id
     * @return 删除岗位信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Post> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Post::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询岗位 信息
     *
     * @param queryAccountPostDto 查询岗位dto
     * @return 岗位 信息
     */
    @Override
    public Post queryByModel(AccountPostQueryDto queryAccountPostDto) {
        QueryWrapper<Post> queryWrapper = buildQueryWrapper(queryAccountPostDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据岗位ID查询岗位信息
     *
     * @param id 岗位ID
     * @return 根据岗位ID查询岗位信息
     */
    @Override
    public Post queryById(String id) {
        QueryWrapper<Post> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Post::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询岗位列表（不分页）
     *
     * @param queryAccountPostDto 查询岗位dto
     * @return 岗位列表
     */
    @Override
    public List<Post> queryList(AccountPostQueryDto queryAccountPostDto) {

        // 1、查询岗位列表信息
        return dao.selectList(buildQueryWrapper(queryAccountPostDto));
    }


    /**
     * 分页查询岗位列表
     *
     * @param queryAccountPostDto 查询岗位dto
     * @return 岗位列表
     */
    @Override
    public PageInfo<AccountPostViewDto> queryAccountPostPage(AccountPostQueryDto queryAccountPostDto) {
        if (queryAccountPostDto.getIndex() != null && queryAccountPostDto.getSize() != null) {
            PageHelper.startPage(queryAccountPostDto.getIndex(), queryAccountPostDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询岗位列表信息
        List<Post> infoList = dao.selectList(buildQueryWrapper(queryAccountPostDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Post> srcPageInfo = new PageInfo<>(infoList);

        return PostMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询岗位条件信息
     *
     * @param queryAccountPostDto 查询岗位dto
     * @return 查询岗位条件
     */
    private QueryWrapper<Post> buildQueryWrapper(AccountPostQueryDto queryAccountPostDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryAccountPostDto);
    }
}
