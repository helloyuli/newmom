package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.TenantBiz;
import com.cnatii.mom.account.dao.TenantDao;
import com.cnatii.mom.account.entity.Tenant;
import com.cnatii.mom.account.mapper.TenantMapper;
import com.cnatii.mom.common.account.dto.add.AccountTenantAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountTenantModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountTenantQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 租户表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Service
public class TenantBizImpl extends ServiceImpl<TenantDao, Tenant> implements TenantBiz {

    private final TenantDao dao;

    @Autowired(required = false)
    public TenantBizImpl(TenantDao dao) {
        this.dao = dao;
    }


    /**
     * 新增租户表信息
     *
     * @param addAccountTenantDto 新增租户表信息
     * @return 新增租户表信息
     */
    @Override
    public Boolean add(AccountTenantAddDto addAccountTenantDto) {
        Tenant info = TenantMapper.INSTANCE.addDto2Entity(addAccountTenantDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setTenantName(StringUtils.defaultString(info.getTenantName()));
        info.setUsername(StringUtils.defaultString(info.getUsername()));
        info.setPassword(StringUtils.defaultString(info.getPassword()));
        info.setContacts(StringUtils.defaultString(info.getContacts()));
        info.setContactsMobile(StringUtils.defaultString(info.getContactsMobile()));
        info.setProvinceCode(StringUtils.defaultString(info.getProvinceCode()));
        info.setCityCode(StringUtils.defaultString(info.getCityCode()));
        info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
        info.setAddress(StringUtils.defaultString(info.getAddress()));


        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增租户表信息
     *
     * @param addAccountTenantDtoList 批量新增租户表信息
     * @return 批量新增租户表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountTenantAddDto> addAccountTenantDtoList) {
        List<Tenant> infoList = TenantMapper.INSTANCE.addDtoList2Entity(addAccountTenantDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (Tenant info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTenantName(StringUtils.defaultString(info.getTenantName()));
            info.setUsername(StringUtils.defaultString(info.getUsername()));
            info.setPassword(StringUtils.defaultString(info.getPassword()));
            info.setContacts(StringUtils.defaultString(info.getContacts()));
            info.setContactsMobile(StringUtils.defaultString(info.getContactsMobile()));
            info.setProvinceCode(StringUtils.defaultString(info.getProvinceCode()));
            info.setCityCode(StringUtils.defaultString(info.getCityCode()));
            info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
            info.setAddress(StringUtils.defaultString(info.getAddress()));


            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新租户表信息
     *
     * @param modifyAccountTenantDto 更新租户表信息
     * @return 更新租户表信息
     */
    @Override
    public Boolean update(AccountTenantModifyDto modifyAccountTenantDto) {
        Tenant info = TenantMapper.INSTANCE.modifyDto2Entity(modifyAccountTenantDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<Tenant> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Tenant::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除租户表信息
     *
     * @param id 租户表Id
     * @return 删除租户表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Tenant> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Tenant::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询租户表 信息
     *
     * @param queryAccountTenantDto 查询租户表dto
     * @return 租户表 信息
     */
    @Override
    public Tenant queryByModel(AccountTenantQueryDto queryAccountTenantDto) {
        QueryWrapper<Tenant> queryWrapper = buildQueryWrapper(queryAccountTenantDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据租户表ID查询租户表信息
     *
     * @param id 租户表ID
     * @return 根据租户表ID查询租户表信息
     */
    @Override
    public Tenant queryById(String id) {
        QueryWrapper<Tenant> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Tenant::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询租户表列表（不分页）
     *
     * @param queryAccountTenantDto 查询租户表dto
     * @return 租户表列表
     */
    @Override
    public List<Tenant> queryList(AccountTenantQueryDto queryAccountTenantDto) {

        // 1、查询租户表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountTenantDto));
    }


    /**
     * 分页查询租户表列表
     *
     * @param queryAccountTenantDto 查询租户表dto
     * @return 租户表列表
     */
    @Override
    public PageInfo<AccountTenantViewDto> queryAccountTenantPage(AccountTenantQueryDto queryAccountTenantDto) {
        if (queryAccountTenantDto.getIndex() != null && queryAccountTenantDto.getSize() != null) {
            PageHelper.startPage(queryAccountTenantDto.getIndex(), queryAccountTenantDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询租户表列表信息
        List<Tenant> infoList = dao.selectList(buildQueryWrapper(queryAccountTenantDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Tenant> srcPageInfo = new PageInfo<>(infoList);

        return TenantMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询租户表条件信息
     *
     * @param queryAccountTenantDto 查询租户表dto
     * @return 查询租户表条件
     */
    private QueryWrapper<Tenant> buildQueryWrapper(AccountTenantQueryDto queryAccountTenantDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryAccountTenantDto);
    }
}
