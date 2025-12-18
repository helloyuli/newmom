package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.dao.BrandDao;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.mapper.BrandMapper;
import com.cnatii.mom.data.vo.result.BrandResultDto;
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
 * 品牌表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class BrandBizImpl extends ServiceImpl<BrandDao, Brand> implements BrandBiz {

    private final BrandDao dao;

    @Autowired(required = false)
    public BrandBizImpl(BrandDao dao) {
        this.dao = dao;
    }


    /**
     * 新增品牌表信息
     *
     * @param addBrandDto 新增品牌表信息
     * @return 新增品牌表信息
     */
    @Override
    public Boolean add(DataBrandAddDto addBrandDto) {
        Brand info = BrandMapper.INSTANCE.addDto2Entity(addBrandDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setBrandCode(StringUtils.defaultString(info.getBrandCode()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增品牌表信息
     *
     * @param addBrandDtoList 批量新增品牌表信息
     * @return 批量新增品牌表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataBrandAddDto> addBrandDtoList) {
        List<Brand> infoList = BrandMapper.INSTANCE.addDtoList2Entity(addBrandDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (Brand info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBrandCode(StringUtils.defaultString(info.getBrandCode()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新品牌表信息
     *
     * @param modifyBrandDto 更新品牌表信息
     * @return 更新品牌表信息
     */
    @Override
    public Boolean update(DataBrandModifyDto modifyBrandDto) {
        Brand info = BrandMapper.INSTANCE.modifyDto2Entity(modifyBrandDto);


        UpdateWrapper<Brand> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Brand::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除品牌表信息
     *
     * @param id 品牌表Id
     * @return 删除品牌表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Brand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Brand::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询品牌表 信息
     *
     * @param queryBrandDto 查询品牌表dto
     * @return 品牌表 信息
     */
    @Override
    public Brand queryByModel(DataBrandQueryDto queryBrandDto) {
        QueryWrapper<Brand> queryWrapper = buildQueryWrapper(queryBrandDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据品牌表ID查询品牌表信息
     *
     * @param id 品牌表ID
     * @return 根据品牌表ID查询品牌表信息
     */
    @Override
    public Brand queryById(String id) {
        QueryWrapper<Brand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Brand::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询品牌表列表（不分页）
     *
     * @param queryBrandDto 查询品牌表dto
     * @return 品牌表列表
     */
    @Override
    public List<Brand> queryList(DataBrandQueryDto queryBrandDto) {

        // 1、查询品牌表列表信息
        return dao.selectList(buildQueryWrapper(queryBrandDto));
    }

    /**
     * 通过业务板块主键查询品牌列表    实现方法
     *
     * @param businessPieceId 业务件id
     * @return {@link List}<{@link Brand}>
     */
    @Override
    public List<BrandResultDto> queryListByBusinessPieceIdList(List<String> businessPieceId) {
        return dao.queryListByBusinessPieceIdList(businessPieceId);
    }


    /**
     * 分页查询品牌表列表
     *
     * @param queryBrandDto 查询品牌表dto
     * @return 品牌表列表
     */
    @Override
    public PageInfo<DataBrandViewDto> queryBrandPage(DataBrandQueryDto queryBrandDto) {
        if (queryBrandDto.getIndex() != null && queryBrandDto.getSize() != null) {
            PageHelper.startPage(queryBrandDto.getIndex(), queryBrandDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询品牌表列表信息
        List<Brand> infoList = dao.selectList(buildQueryWrapper(queryBrandDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Brand> srcPageInfo = new PageInfo<>(infoList);

        return BrandMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询品牌表条件信息
     *
     * @param queryBrandDto 查询品牌表dto
     * @return 查询品牌表条件
     */
    private QueryWrapper<Brand> buildQueryWrapper(DataBrandQueryDto queryBrandDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryBrandDto);
    }
}
