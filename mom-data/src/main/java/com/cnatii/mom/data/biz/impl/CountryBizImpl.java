package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.CountryBiz;
import com.cnatii.mom.data.dao.CountryDao;
import com.cnatii.mom.data.entity.Country;
import com.cnatii.mom.data.mapper.CountryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 国家 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class CountryBizImpl extends ServiceImpl<CountryDao, Country> implements CountryBiz {

    private final CountryDao dao;

    @Autowired(required = false)
    public CountryBizImpl(CountryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增国家信息
     *
     * @param addCountryDto 新增国家信息
     * @return 新增国家信息
     */
    @Override
    public Boolean add(DataCountryAddDto addCountryDto) {
        Country info = CountryMapper.INSTANCE.addDto2Entity(addCountryDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增国家信息
     *
     * @param addCountryDtoList 批量新增国家信息
     * @return 批量新增国家信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataCountryAddDto> addCountryDtoList) {
        List<Country> infoList = CountryMapper.INSTANCE.addDtoList2Entity(addCountryDtoList);

        int size = infoList.size();
        int count = 0;
        for (Country info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新国家信息
     *
     * @param modifyCountryDto 更新国家信息
     * @return 更新国家信息
     */
    @Override
    public Boolean update(DataCountryModifyDto modifyCountryDto) {
        Country info = CountryMapper.INSTANCE.modifyDto2Entity(modifyCountryDto);


        UpdateWrapper<Country> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Country::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除国家信息
     *
     * @param id 国家Id
     * @return 删除国家信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Country> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Country::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询国家 信息
     *
     * @param queryCountryDto 查询国家dto
     * @return 国家 信息
     */
    @Override
    public Country queryByModel(DataCountryQueryDto queryCountryDto) {
        QueryWrapper<Country> queryWrapper = buildQueryWrapper(queryCountryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据国家ID查询国家信息
     *
     * @param id 国家ID
     * @return 根据国家ID查询国家信息
     */
    @Override
    public Country queryById(String id) {
        QueryWrapper<Country> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Country::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询国家列表（不分页）
     *
     * @param queryCountryDto 查询国家dto
     * @return 国家列表
     */
    @Override
    public List<Country> queryList(DataCountryQueryDto queryCountryDto) {

        // 1、查询国家列表信息
        return dao.selectList(buildQueryWrapper(queryCountryDto));
    }


    /**
     * 分页查询国家列表
     *
     * @param queryCountryDto 查询国家dto
     * @return 国家列表
     */
    @Override
    public PageInfo<DataCountryViewDto> queryCountryPage(DataCountryQueryDto queryCountryDto) {
        if (queryCountryDto.getIndex() != null && queryCountryDto.getSize() != null) {
            PageHelper.startPage(queryCountryDto.getIndex(), queryCountryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询国家列表信息
        List<Country> infoList = dao.selectList(buildQueryWrapper(queryCountryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Country> srcPageInfo = new PageInfo<>(infoList);

        return CountryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询国家条件信息
     *
     * @param queryCountryDto 查询国家dto
     * @return 查询国家条件
     */
    private QueryWrapper<Country> buildQueryWrapper(DataCountryQueryDto queryCountryDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryCountryDto);
    }
}
