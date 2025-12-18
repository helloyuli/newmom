package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.SysClientBiz;
import com.cnatii.mom.account.dao.SysClientDao;
import com.cnatii.mom.account.entity.SysClient;
import com.cnatii.mom.account.mapper.SysClientMapper;
import com.cnatii.mom.common.account.dto.add.AccountSysClientAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountSysClientModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountSysClientQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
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
 * 系统授权表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Service
public class SysClientBizImpl extends ServiceImpl<SysClientDao, SysClient> implements SysClientBiz {

    private final SysClientDao dao;

    @Autowired(required = false)
    public SysClientBizImpl(SysClientDao dao) {
        this.dao = dao;
    }


    /**
     * 新增系统授权表信息
     *
     * @param addSysClientDto 新增系统授权表信息
     * @return 新增系统授权表信息
     */
    @Override
    public Boolean add(AccountSysClientAddDto addSysClientDto) {
        SysClient info = SysClientMapper.INSTANCE.addDto2Entity(addSysClientDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setClientId(StringUtils.defaultString(info.getClientId()));
        info.setClientKey(StringUtils.defaultString(info.getClientKey()));
        info.setClientSecret(StringUtils.defaultString(info.getClientSecret()));
        info.setGrantType(StringUtils.defaultString(info.getGrantType()));
        info.setDeviceType(StringUtils.defaultString(info.getDeviceType()));
        info.setStatus(StringUtils.defaultString(info.getStatus()));
        
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增系统授权表信息
     *
     * @param addSysClientDtoList 批量新增系统授权表信息
     * @return 批量新增系统授权表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountSysClientAddDto> addSysClientDtoList) {
        List<SysClient> infoList = SysClientMapper.INSTANCE.addDtoList2Entity(addSysClientDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (SysClient info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setClientId(StringUtils.defaultString(info.getClientId()));
            info.setClientKey(StringUtils.defaultString(info.getClientKey()));
            info.setClientSecret(StringUtils.defaultString(info.getClientSecret()));
            info.setGrantType(StringUtils.defaultString(info.getGrantType()));
            info.setDeviceType(StringUtils.defaultString(info.getDeviceType()));
            info.setStatus(StringUtils.defaultString(info.getStatus()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新系统授权表信息
     *
     * @param modifySysClientDto 更新系统授权表信息
     * @return 更新系统授权表信息
     */
    @Override
    public Boolean update(AccountSysClientModifyDto modifySysClientDto) {
        SysClient info = SysClientMapper.INSTANCE.modifyDto2Entity(modifySysClientDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<SysClient> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SysClient::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除系统授权表信息
     *
     * @param id 系统授权表Id
     * @return 删除系统授权表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SysClient> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysClient::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询系统授权表 信息
     *
     * @param querySysClientDto 查询系统授权表dto
     * @return 系统授权表 信息
     */
    @Override
    public SysClient queryByModel(AccountSysClientQueryDto querySysClientDto) {
        QueryWrapper<SysClient> queryWrapper = buildQueryWrapper(querySysClientDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据系统授权表ID查询系统授权表信息
     *
     * @param id 系统授权表ID
     * @return 根据系统授权表ID查询系统授权表信息
     */
    @Override
    public SysClient queryById(String id) {
        QueryWrapper<SysClient> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysClient::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询系统授权表列表（不分页）
     *
     * @param querySysClientDto 查询系统授权表dto
     * @return 系统授权表列表
     */
    @Override
    public List<SysClient> queryList(AccountSysClientQueryDto querySysClientDto) {

        // 1、查询系统授权表列表信息
        return dao.selectList(buildQueryWrapper(querySysClientDto));
    }


    /**
     * 分页查询系统授权表列表
     *
     * @param querySysClientDto 查询系统授权表dto
     * @return 系统授权表列表
     */
    @Override
    public PageInfo<AccountSysClientViewDto> querySysClientPage(AccountSysClientQueryDto querySysClientDto) {
        if (querySysClientDto.getIndex() != null && querySysClientDto.getSize() != null) {
            PageHelper.startPage(querySysClientDto.getIndex(), querySysClientDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询系统授权表列表信息
        List<SysClient> infoList = dao.selectList(buildQueryWrapper(querySysClientDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SysClient> srcPageInfo = new PageInfo<>(infoList);

        return SysClientMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询系统授权表条件信息
     *
     * @param querySysClientDto 查询系统授权表dto
     * @return 查询系统授权表条件
     */
    private QueryWrapper<SysClient> buildQueryWrapper(AccountSysClientQueryDto querySysClientDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySysClientDto);
    }
}
