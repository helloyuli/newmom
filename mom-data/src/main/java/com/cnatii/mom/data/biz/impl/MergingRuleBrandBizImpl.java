package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataMergingRuleBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleBrandViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.MergingRuleBrandBiz;
import com.cnatii.mom.data.dao.MergingRuleBrandDao;
import com.cnatii.mom.data.entity.MergingRuleBrand;
import com.cnatii.mom.data.mapper.MergingRuleBrandMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 合并规则品牌表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Service
public class MergingRuleBrandBizImpl extends ServiceImpl<MergingRuleBrandDao, MergingRuleBrand> implements MergingRuleBrandBiz {

    private final MergingRuleBrandDao dao;

    @Autowired(required = false)
    public MergingRuleBrandBizImpl(MergingRuleBrandDao dao) {
        this.dao = dao;
    }


    /**
     * 新增合并规则品牌表信息
     *
     * @param addMergingRuleBrandDto 新增合并规则品牌表信息
     * @return 新增合并规则品牌表信息
     */
    @Override
    public String add(DataMergingRuleBrandAddDto addMergingRuleBrandDto) {
        MergingRuleBrand info = MergingRuleBrandMapper.INSTANCE.addDto2Entity(addMergingRuleBrandDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandCode(StringUtils.defaultString(info.getBrandCode()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));


        return dao.insert(info) > 0 ? info.getId() : null;
    }


    /**
     * 批量新增合并规则品牌表信息
     *
     * @param addMergingRuleBrandDtoList 批量新增合并规则品牌表信息
     * @return 批量新增合并规则品牌表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataMergingRuleBrandAddDto> addMergingRuleBrandDtoList) {
        List<MergingRuleBrand> infoList = MergingRuleBrandMapper.INSTANCE.addDtoList2Entity(addMergingRuleBrandDtoList);

        int size = infoList.size();
        int count = 0;
        for (MergingRuleBrand info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandCode(StringUtils.defaultString(info.getBrandCode()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新合并规则品牌表信息
     *
     * @param modifyMergingRuleBrandDto 更新合并规则品牌表信息
     * @return 更新合并规则品牌表信息
     */
    @Override
    public Boolean update(DataMergingRuleBrandModifyDto modifyMergingRuleBrandDto) {
        MergingRuleBrand info = MergingRuleBrandMapper.INSTANCE.modifyDto2Entity(modifyMergingRuleBrandDto);

        UpdateWrapper<MergingRuleBrand> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MergingRuleBrand::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除合并规则品牌表信息
     *
     * @param id 合并规则品牌表Id
     * @return 删除合并规则品牌表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MergingRuleBrand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MergingRuleBrand::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询合并规则品牌表 信息
     *
     * @param queryMergingRuleBrandDto 查询合并规则品牌表dto
     * @return 合并规则品牌表 信息
     */
    @Override
    public MergingRuleBrand queryByModel(DataMergingRuleBrandQueryDto queryMergingRuleBrandDto) {
        QueryWrapper<MergingRuleBrand> queryWrapper = buildQueryWrapper(queryMergingRuleBrandDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据合并规则品牌表ID查询合并规则品牌表信息
     *
     * @param id 合并规则品牌表ID
     * @return 根据合并规则品牌表ID查询合并规则品牌表信息
     */
    @Override
    public MergingRuleBrand queryById(String id) {
        QueryWrapper<MergingRuleBrand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MergingRuleBrand::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询合并规则品牌表列表（不分页）
     *
     * @param queryMergingRuleBrandDto 查询合并规则品牌表dto
     * @return 合并规则品牌表列表
     */
    @Override
    public List<MergingRuleBrand> queryList(DataMergingRuleBrandQueryDto queryMergingRuleBrandDto) {

        // 1、查询合并规则品牌表列表信息
        return dao.selectList(buildQueryWrapper(queryMergingRuleBrandDto));
    }


    /**
     * 分页查询合并规则品牌表列表
     *
     * @param queryMergingRuleBrandDto 查询合并规则品牌表dto
     * @return 合并规则品牌表列表
     */
    @Override
    public PageInfo<DataMergingRuleBrandViewDto> queryMergingRuleBrandPage(DataMergingRuleBrandQueryDto queryMergingRuleBrandDto) {
        if (queryMergingRuleBrandDto.getIndex() != null && queryMergingRuleBrandDto.getSize() != null) {
            PageHelper.startPage(queryMergingRuleBrandDto.getIndex(), queryMergingRuleBrandDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询合并规则品牌表列表信息
        List<MergingRuleBrand> infoList = dao.selectList(buildQueryWrapper(queryMergingRuleBrandDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MergingRuleBrand> srcPageInfo = new PageInfo<>(infoList);

        return MergingRuleBrandMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询合并规则品牌表条件信息
     *
     * @param queryMergingRuleBrandDto 查询合并规则品牌表dto
     * @return 查询合并规则品牌表条件
     */
    private QueryWrapper<MergingRuleBrand> buildQueryWrapper(DataMergingRuleBrandQueryDto queryMergingRuleBrandDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryMergingRuleBrandDto);
    }
}
