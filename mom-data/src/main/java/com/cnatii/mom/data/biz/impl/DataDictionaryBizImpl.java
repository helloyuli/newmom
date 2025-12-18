package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataDictionaryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.DataDictionaryBiz;
import com.cnatii.mom.data.dao.DataDictionaryDao;
import com.cnatii.mom.data.entity.Dictionary;
import com.cnatii.mom.data.mapper.DataDictionaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 数据字典表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class DataDictionaryBizImpl extends ServiceImpl<DataDictionaryDao, Dictionary> implements DataDictionaryBiz {

    private final DataDictionaryDao dao;

    @Autowired(required = false)
    public DataDictionaryBizImpl(DataDictionaryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增数据字典表信息
     *
     * @param addDataDictionaryDto 新增数据字典表信息
     * @return 新增数据字典表信息
     */
    @Override
    public Boolean add(DataDictionaryAddDto addDataDictionaryDto) {
        Dictionary info = DataDictionaryMapper.INSTANCE.addDto2Entity(addDataDictionaryDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增数据字典表信息
     *
     * @param addDataDictionaryDtoList 批量新增数据字典表信息
     * @return 批量新增数据字典表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataDictionaryAddDto> addDataDictionaryDtoList) {
        List<Dictionary> infoList = DataDictionaryMapper.INSTANCE.addDtoList2Entity(addDataDictionaryDtoList);

        int size = infoList.size();
        int count = 0;
        for (Dictionary info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新数据字典表信息
     *
     * @param modifyDataDictionaryDto 更新数据字典表信息
     * @return 更新数据字典表信息
     */
    @Override
    public Boolean update(DataDictionaryModifyDto modifyDataDictionaryDto) {
        Dictionary info = DataDictionaryMapper.INSTANCE.modifyDto2Entity(modifyDataDictionaryDto);


        UpdateWrapper<Dictionary> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Dictionary::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除数据字典表信息
     *
     * @param id 数据字典表Id
     * @return 删除数据字典表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Dictionary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dictionary::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询数据字典表 信息
     *
     * @param queryDataDictionaryDto 查询数据字典表dto
     * @return 数据字典表 信息
     */
    @Override
    public Dictionary queryByModel(DataDictionaryQueryDto queryDataDictionaryDto) {
        QueryWrapper<Dictionary> queryWrapper = buildQueryWrapper(queryDataDictionaryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据数据字典表ID查询数据字典表信息
     *
     * @param id 数据字典表ID
     * @return 根据数据字典表ID查询数据字典表信息
     */
    @Override
    public Dictionary queryById(String id) {
        QueryWrapper<Dictionary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dictionary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询数据字典表列表（不分页）
     *
     * @param queryDataDictionaryDto 查询数据字典表dto
     * @return 数据字典表列表
     */
    @Override
    public List<Dictionary> queryList(DataDictionaryQueryDto queryDataDictionaryDto) {

        // 1、查询数据字典表列表信息
        return dao.selectList(buildQueryWrapper(queryDataDictionaryDto));
    }


    /**
     * 分页查询数据字典表列表
     *
     * @param queryDataDictionaryDto 查询数据字典表dto
     * @return 数据字典表列表
     */
    @Override
    public PageInfo<DataDictionaryViewDto> queryDataDictionaryPage(DataDictionaryQueryDto queryDataDictionaryDto) {
        if (queryDataDictionaryDto.getIndex() != null && queryDataDictionaryDto.getSize() != null) {
            PageHelper.startPage(queryDataDictionaryDto.getIndex(), queryDataDictionaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询数据字典表列表信息
        List<Dictionary> infoList = dao.selectList(buildQueryWrapper(queryDataDictionaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Dictionary> srcPageInfo = new PageInfo<>(infoList);

        return DataDictionaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询数据字典表条件信息
     *
     * @param queryDataDictionaryDto 查询数据字典表dto
     * @return 查询数据字典表条件
     */
    private QueryWrapper<Dictionary> buildQueryWrapper(DataDictionaryQueryDto queryDataDictionaryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDataDictionaryDto);
    }
}
