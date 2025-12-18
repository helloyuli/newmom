package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataMergingRuleCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.MergingRuleCountryBiz;
import com.cnatii.mom.data.dao.MergingRuleCountryDao;
import com.cnatii.mom.data.entity.MergingRuleCountry;
import com.cnatii.mom.data.mapper.MergingRuleCountryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 合并规则(品牌国家)表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Service
public class MergingRuleCountryBizImpl extends ServiceImpl<MergingRuleCountryDao, MergingRuleCountry> implements MergingRuleCountryBiz {

    private final MergingRuleCountryDao dao;

    @Autowired(required = false)
    public MergingRuleCountryBizImpl(MergingRuleCountryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增合并规则(品牌国家)表信息
     *
     * @param addMergingRuleCountryDto 新增合并规则(品牌国家)表信息
     * @return 新增合并规则(品牌国家)表信息
     */
    @Override
    public Boolean add(DataMergingRuleCountryAddDto addMergingRuleCountryDto) {
        MergingRuleCountry info = MergingRuleCountryMapper.INSTANCE.addDto2Entity(addMergingRuleCountryDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setMergingRuleBrandId(StringUtils.defaultString(info.getMergingRuleBrandId()));
        info.setCountryId(StringUtils.defaultString(info.getCountryId()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增合并规则(品牌国家)表信息
     *
     * @param addMergingRuleCountryDtoList 批量新增合并规则(品牌国家)表信息
     * @return 批量新增合并规则(品牌国家)表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataMergingRuleCountryAddDto> addMergingRuleCountryDtoList) {
        List<MergingRuleCountry> infoList = MergingRuleCountryMapper.INSTANCE.addDtoList2Entity(addMergingRuleCountryDtoList);

        int size = infoList.size();
        int count = 0;
        for (MergingRuleCountry info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMergingRuleBrandId(StringUtils.defaultString(info.getMergingRuleBrandId()));
            info.setCountryId(StringUtils.defaultString(info.getCountryId()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新合并规则(品牌国家)表信息
     *
     * @param modifyMergingRuleCountryDto 更新合并规则(品牌国家)表信息
     * @return 更新合并规则(品牌国家)表信息
     */
    @Override
    public Boolean update(DataMergingRuleCountryModifyDto modifyMergingRuleCountryDto) {
        MergingRuleCountry info = MergingRuleCountryMapper.INSTANCE.modifyDto2Entity(modifyMergingRuleCountryDto);

        UpdateWrapper<MergingRuleCountry> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MergingRuleCountry::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除合并规则(品牌国家)表信息
     *
     * @param id 合并规则(品牌国家)表Id
     * @return 删除合并规则(品牌国家)表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MergingRuleCountry> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MergingRuleCountry::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询合并规则(品牌国家)表 信息
     *
     * @param queryMergingRuleCountryDto 查询合并规则(品牌国家)表dto
     * @return 合并规则(品牌国家)表 信息
     */
    @Override
    public MergingRuleCountry queryByModel(DataMergingRuleCountryQueryDto queryMergingRuleCountryDto) {
        QueryWrapper<MergingRuleCountry> queryWrapper = buildQueryWrapper(queryMergingRuleCountryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据合并规则(品牌国家)表ID查询合并规则(品牌国家)表信息
     *
     * @param id 合并规则(品牌国家)表ID
     * @return 根据合并规则(品牌国家)表ID查询合并规则(品牌国家)表信息
     */
    @Override
    public MergingRuleCountry queryById(String id) {
        QueryWrapper<MergingRuleCountry> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MergingRuleCountry::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询合并规则(品牌国家)表列表（不分页）
     *
     * @param queryMergingRuleCountryDto 查询合并规则(品牌国家)表dto
     * @return 合并规则(品牌国家)表列表
     */
    @Override
    public List<MergingRuleCountry> queryList(DataMergingRuleCountryQueryDto queryMergingRuleCountryDto) {

        // 1、查询合并规则(品牌国家)表列表信息
        return dao.selectList(buildQueryWrapper(queryMergingRuleCountryDto));
    }


    /**
     * 分页查询合并规则(品牌国家)表列表
     *
     * @param queryMergingRuleCountryDto 查询合并规则(品牌国家)表dto
     * @return 合并规则(品牌国家)表列表
     */
    @Override
    public PageInfo<DataMergingRuleCountryViewDto> queryMergingRuleCountryPage(DataMergingRuleCountryQueryDto queryMergingRuleCountryDto) {
        if (queryMergingRuleCountryDto.getIndex() != null && queryMergingRuleCountryDto.getSize() != null) {
            PageHelper.startPage(queryMergingRuleCountryDto.getIndex(), queryMergingRuleCountryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询合并规则(品牌国家)表列表信息
        List<MergingRuleCountry> infoList = dao.selectList(buildQueryWrapper(queryMergingRuleCountryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MergingRuleCountry> srcPageInfo = new PageInfo<>(infoList);

        return MergingRuleCountryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<DataMergingRuleCountryViewDto> queryGroupByRuleBrandId(String brandId) {
        QueryWrapper<MergingRuleCountry> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(brandId)) {
            queryWrapper.lambda().eq(MergingRuleCountry::getBrandId, brandId);
        }
        queryWrapper.lambda().groupBy(MergingRuleCountry::getMergingRuleBrandId);
        queryWrapper.select("merging_rule_brand_id", "group_concat(country_name) as 'country_name'");
        List<MergingRuleCountry> list = dao.selectList(queryWrapper);
        return MergingRuleCountryMapper.INSTANCE.entityList2ViewDtoList(list);
    }


    /**
     * 组装查询合并规则(品牌国家)表条件信息
     *
     * @param queryMergingRuleCountryDto 查询合并规则(品牌国家)表dto
     * @return 查询合并规则(品牌国家)表条件
     */
    private QueryWrapper<MergingRuleCountry> buildQueryWrapper(DataMergingRuleCountryQueryDto queryMergingRuleCountryDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryMergingRuleCountryDto);
    }
}
