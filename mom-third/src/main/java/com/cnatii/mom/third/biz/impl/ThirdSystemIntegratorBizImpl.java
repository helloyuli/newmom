package com.cnatii.mom.third.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.third.biz.ThirdSystemIntegratorBiz;
import com.cnatii.mom.third.dao.ThirdSystemIntegratorDao;
import com.cnatii.mom.third.dto.add.ThirdSystemIntegratorAddDto;
import com.cnatii.mom.third.dto.modify.ThirdSystemIntegratorModifyDto;
import com.cnatii.mom.third.dto.query.ThirdSystemIntegratorQueryDto;
import com.cnatii.mom.third.dto.view.ThirdAppinfoViewDto;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.mapper.ThirdSystemIntegratorMapper;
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
 * 三方接口应用信息 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-21
 */
@DS("master")//指定所操作的数据源
@Service
public class ThirdSystemIntegratorBizImpl extends ServiceImpl<ThirdSystemIntegratorDao, ThirdSystemIntegrator> implements ThirdSystemIntegratorBiz {

    private final ThirdSystemIntegratorDao dao;

    @Autowired(required = false)
    public ThirdSystemIntegratorBizImpl(ThirdSystemIntegratorDao dao) {
        this.dao = dao;
    }


    /**
     * 新增三方接口应用信息信息
     *
     * @param addThirdAppinfoDto 新增三方接口应用信息信息
     * @return 新增三方接口应用信息信息
     */
    @Override
    public Boolean add(ThirdSystemIntegratorAddDto addThirdAppinfoDto) {
        ThirdSystemIntegrator info = ThirdSystemIntegratorMapper.INSTANCE.addDto2Entity(addThirdAppinfoDto);

        info.setAppName(StringUtils.defaultString(info.getAppName()));
        info.setAppHost(StringUtils.defaultString(info.getAppHost()));
        info.setAppDesc(StringUtils.defaultString(info.getAppDesc()));
        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }

//    @Override
//    public ThirdSystemIntegrator queryByAppId(ThirdAppId appId, String tenantId) {
//        QueryWrapper<ThirdSystemIntegrator> queryWrapper = new QueryWrapper<>();
//        queryWrapper.lambda().eq(ThirdSystemIntegrator::getAppId, appId.getCode());
//        if (StringUtils.isNotBlank(tenantId)) {
//            queryWrapper.lambda().eq(ThirdSystemIntegrator::getTenantId, tenantId);
//        }
//        return dao.selectOne(queryWrapper);
//    }


    /**
     * 批量新增三方接口应用信息信息
     *
     * @param addThirdAppinfoDtoList 批量新增三方接口应用信息信息
     * @return 批量新增三方接口应用信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ThirdSystemIntegratorAddDto> addThirdAppinfoDtoList) {
        List<ThirdSystemIntegrator> infoList = ThirdSystemIntegratorMapper.INSTANCE.addDtoList2Entity(addThirdAppinfoDtoList);
        LocalDateTime now = LocalDateTime.now();

        for (ThirdSystemIntegrator info : infoList) {

            info.setAppName(StringUtils.defaultString(info.getAppName()));
            info.setAppHost(StringUtils.defaultString(info.getAppHost()));
            info.setAppDesc(StringUtils.defaultString(info.getAppDesc()));
            info.setCreateTime(now);
            info.setUpdateTime(now);
        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新三方接口应用信息信息
     *
     * @param modifyThirdAppinfoDto 更新三方接口应用信息信息
     * @return 更新三方接口应用信息信息
     */
    @Override
    public Boolean update(ThirdSystemIntegratorModifyDto modifyThirdAppinfoDto) {
        ThirdSystemIntegrator info = ThirdSystemIntegratorMapper.INSTANCE.modifyDto2Entity(modifyThirdAppinfoDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<ThirdSystemIntegrator> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ThirdSystemIntegrator::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除三方接口应用信息信息
     *
     * @param id 三方接口应用信息Id
     * @return 删除三方接口应用信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ThirdSystemIntegrator> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ThirdSystemIntegrator::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询三方接口应用信息 信息
     *
     * @param queryThirdAppinfoDto 查询三方接口应用信息dto
     * @return 三方接口应用信息 信息
     */
    @Override
    public ThirdSystemIntegrator queryByModel(ThirdSystemIntegratorQueryDto queryThirdAppinfoDto) {
        QueryWrapper<ThirdSystemIntegrator> queryWrapper = buildQueryWrapper(queryThirdAppinfoDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据三方接口应用信息ID查询三方接口应用信息信息
     *
     * @param id 三方接口应用信息ID
     * @return 根据三方接口应用信息ID查询三方接口应用信息信息
     */
    @Override
    public ThirdSystemIntegrator queryById(String id) {
        QueryWrapper<ThirdSystemIntegrator> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ThirdSystemIntegrator::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询三方接口应用信息列表（不分页）
     *
     * @param queryThirdAppinfoDto 查询三方接口应用信息dto
     * @return 三方接口应用信息列表
     */
    @Override
    public List<ThirdSystemIntegrator> queryList(ThirdSystemIntegratorQueryDto queryThirdAppinfoDto) {

        // 1、查询三方接口应用信息列表信息
        return dao.selectList(buildQueryWrapper(queryThirdAppinfoDto));
    }


    /**
     * 分页查询三方接口应用信息列表
     *
     * @param queryThirdAppinfoDto 查询三方接口应用信息dto
     * @return 三方接口应用信息列表
     */
    @Override
    public PageInfo<ThirdAppinfoViewDto> queryThirdAppinfoPage(ThirdSystemIntegratorQueryDto queryThirdAppinfoDto) {
        if (queryThirdAppinfoDto.getIndex() != null && queryThirdAppinfoDto.getSize() != null) {
            PageHelper.startPage(queryThirdAppinfoDto.getIndex(), queryThirdAppinfoDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询三方接口应用信息列表信息
        List<ThirdSystemIntegrator> infoList = dao.selectList(buildQueryWrapper(queryThirdAppinfoDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ThirdSystemIntegrator> srcPageInfo = new PageInfo<>(infoList);

        return ThirdSystemIntegratorMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public ThirdSystemIntegrator queryByAppId(ThirdAppId appId, String tenantId) {
        QueryWrapper<ThirdSystemIntegrator> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ThirdSystemIntegrator::getAppId, appId.getCode());
        if (StringUtils.isNotBlank(tenantId)) {
            queryWrapper.lambda().eq(ThirdSystemIntegrator::getTenantId, tenantId);
        }
        return dao.selectOne(queryWrapper);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<ThirdSystemIntegrator> buildQueryWrapper(ThirdSystemIntegratorQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }


}
