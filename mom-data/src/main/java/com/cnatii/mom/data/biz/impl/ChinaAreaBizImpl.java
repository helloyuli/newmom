package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataChinaAreaAddDto;
import com.cnatii.mom.common.data.dto.modify.DataChinaAreaModifyDto;
import com.cnatii.mom.common.data.dto.query.DataChinaAreaQueryDto;
import com.cnatii.mom.common.data.dto.view.DataChinaAreaViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ChinaAreaBiz;
import com.cnatii.mom.data.dao.ChinaAreaDao;
import com.cnatii.mom.data.entity.ChinaArea;
import com.cnatii.mom.data.mapper.ChinaAreaMapper;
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
 * 中国城市四级信息表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
@Service
public class ChinaAreaBizImpl extends ServiceImpl<ChinaAreaDao, ChinaArea> implements ChinaAreaBiz {

    private final ChinaAreaDao dao;

    @Autowired(required = false)
    public ChinaAreaBizImpl(ChinaAreaDao dao) {
        this.dao = dao;
    }


    /**
     * 新增中国城市四级信息表信息
     *
     * @param addChinaAreaDto 新增中国城市四级信息表信息
     * @return 新增中国城市四级信息表信息
     */
    @Override
    public Boolean add(DataChinaAreaAddDto addChinaAreaDto) {
        ChinaArea info = ChinaAreaMapper.INSTANCE.addDto2Entity(addChinaAreaDto);

        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
        info.setAreaName(StringUtils.defaultString(info.getAreaName()));
        info.setCityCode(StringUtils.defaultString(info.getCityCode()));
        info.setCityName(StringUtils.defaultString(info.getCityName()));
        info.setProvinceCode(StringUtils.defaultString(info.getProvinceCode()));
        info.setProvinceName(StringUtils.defaultString(info.getProvinceName()));
        info.setCountry(StringUtils.defaultString(info.getCountry()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增中国城市四级信息表信息
     *
     * @param addChinaAreaDtoList 批量新增中国城市四级信息表信息
     * @return 批量新增中国城市四级信息表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataChinaAreaAddDto> addChinaAreaDtoList) {
        List<ChinaArea> infoList = ChinaAreaMapper.INSTANCE.addDtoList2Entity(addChinaAreaDtoList);

        int size = infoList.size();
        int count = 0;
        for (ChinaArea info : infoList) {
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
            info.setAreaName(StringUtils.defaultString(info.getAreaName()));
            info.setCityCode(StringUtils.defaultString(info.getCityCode()));
            info.setCityName(StringUtils.defaultString(info.getCityName()));
            info.setProvinceCode(StringUtils.defaultString(info.getProvinceCode()));
            info.setProvinceName(StringUtils.defaultString(info.getProvinceName()));
            info.setCountry(StringUtils.defaultString(info.getCountry()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新中国城市四级信息表信息
     *
     * @param modifyChinaAreaDto 更新中国城市四级信息表信息
     * @return 更新中国城市四级信息表信息
     */
    @Override
    public Boolean update(DataChinaAreaModifyDto modifyChinaAreaDto) {
        ChinaArea info = ChinaAreaMapper.INSTANCE.modifyDto2Entity(modifyChinaAreaDto);
        LocalDateTime now = LocalDateTime.now();

        UpdateWrapper<ChinaArea> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ChinaArea::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除中国城市四级信息表信息
     *
     * @param id 中国城市四级信息表Id
     * @return 删除中国城市四级信息表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ChinaArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ChinaArea::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询中国城市四级信息表 信息
     *
     * @param queryChinaAreaDto 查询中国城市四级信息表dto
     * @return 中国城市四级信息表 信息
     */
    @Override
    public ChinaArea queryByModel(DataChinaAreaQueryDto queryChinaAreaDto) {
        QueryWrapper<ChinaArea> queryWrapper = buildQueryWrapper(queryChinaAreaDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据中国城市四级信息表ID查询中国城市四级信息表信息
     *
     * @param id 中国城市四级信息表ID
     * @return 根据中国城市四级信息表ID查询中国城市四级信息表信息
     */
    @Override
    public ChinaArea queryById(String id) {
        QueryWrapper<ChinaArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ChinaArea::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询中国城市四级信息表列表（不分页）
     *
     * @param queryChinaAreaDto 查询中国城市四级信息表dto
     * @return 中国城市四级信息表列表
     */
    @Override
    public List<ChinaArea> queryList(DataChinaAreaQueryDto queryChinaAreaDto) {

        // 1、查询中国城市四级信息表列表信息
        return dao.selectList(buildQueryWrapper(queryChinaAreaDto));
    }


    /**
     * 分页查询中国城市四级信息表列表
     *
     * @param queryChinaAreaDto 查询中国城市四级信息表dto
     * @return 中国城市四级信息表列表
     */
    @Override
    public PageInfo<DataChinaAreaViewDto> queryChinaAreaPage(DataChinaAreaQueryDto queryChinaAreaDto) {
        if (queryChinaAreaDto.getIndex() != null && queryChinaAreaDto.getSize() != null) {
            PageHelper.startPage(queryChinaAreaDto.getIndex(), queryChinaAreaDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询中国城市四级信息表列表信息
        List<ChinaArea> infoList = dao.selectList(buildQueryWrapper(queryChinaAreaDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ChinaArea> srcPageInfo = new PageInfo<>(infoList);

        return ChinaAreaMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询中国城市四级信息表条件信息
     *
     * @param queryChinaAreaDto 查询中国城市四级信息表dto
     * @return 查询中国城市四级信息表条件
     */
    private QueryWrapper<ChinaArea> buildQueryWrapper(DataChinaAreaQueryDto queryChinaAreaDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryChinaAreaDto);
    }
}
