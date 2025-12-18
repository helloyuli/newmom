package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.TenantAuthorizeBiz;
import com.cnatii.mom.account.dao.TenantAuthorizeDao;
import com.cnatii.mom.account.entity.TenantAuthorize;
import com.cnatii.mom.account.mapper.TenantAuthorizeMapper;
import com.cnatii.mom.common.account.dto.add.TenantAuthorizeAddDto;
import com.cnatii.mom.common.account.dto.query.TenantAuthorizeQueryDto;
import com.cnatii.mom.common.account.dto.view.TenantAuthorizeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
@Service
public class TenantAuthorizeBizImpl extends ServiceImpl<TenantAuthorizeDao, TenantAuthorize> implements TenantAuthorizeBiz {

    private final TenantAuthorizeDao dao;

    @Autowired(required = false)
    public TenantAuthorizeBizImpl(TenantAuthorizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addTenantAuthorizeDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(TenantAuthorizeAddDto addTenantAuthorizeDto) {
        TenantAuthorize info = TenantAuthorizeMapper.INSTANCE.addDto2Entity(addTenantAuthorizeDto);
        VOUtil.fillCreate(info);
        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addTenantAuthorizeDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<TenantAuthorizeAddDto> addTenantAuthorizeDtoList) {
        List<TenantAuthorize> infoList = TenantAuthorizeMapper.INSTANCE.addDtoList2Entity(addTenantAuthorizeDtoList);
        VOUtil.fillCreateList(infoList);
        return this.saveBatch(infoList);
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TenantAuthorize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantAuthorize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryTenantAuthorizeDto 查询dto
     * @return 信息
     */
    @Override
    public TenantAuthorize queryByModel(TenantAuthorizeQueryDto queryTenantAuthorizeDto) {
        QueryWrapper<TenantAuthorize> queryWrapper = buildQueryWrapper(queryTenantAuthorizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public TenantAuthorize queryById(String id) {
        QueryWrapper<TenantAuthorize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TenantAuthorize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryTenantAuthorizeDto 查询dto
     * @return 列表
     */
    @Override
    public List<TenantAuthorize> queryList(TenantAuthorizeQueryDto queryTenantAuthorizeDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryTenantAuthorizeDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryTenantAuthorizeDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<TenantAuthorizeViewDto> queryTenantAuthorizePage(TenantAuthorizeQueryDto queryTenantAuthorizeDto) {
        if (queryTenantAuthorizeDto.getIndex() != null && queryTenantAuthorizeDto.getSize() != null) {
            PageHelper.startPage(queryTenantAuthorizeDto.getIndex(), queryTenantAuthorizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<TenantAuthorize> infoList = dao.selectList(buildQueryWrapper(queryTenantAuthorizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TenantAuthorize> srcPageInfo = new PageInfo<>(infoList);

        return TenantAuthorizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryTenantAuthorizeDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<TenantAuthorize> buildQueryWrapper(TenantAuthorizeQueryDto queryTenantAuthorizeDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryTenantAuthorizeDto);
    }
}
