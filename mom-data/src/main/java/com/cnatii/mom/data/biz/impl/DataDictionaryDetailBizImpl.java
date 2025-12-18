package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.dao.DataDictionaryDetailDao;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.mapper.DataDictionaryDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 数据字典详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class DataDictionaryDetailBizImpl extends ServiceImpl<DataDictionaryDetailDao, DictionaryDetail> implements DataDictionaryDetailBiz {

    private final DataDictionaryDetailDao dao;

    @Autowired(required = false)
    public DataDictionaryDetailBizImpl(DataDictionaryDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增数据字典详情表信息
     *
     * @param addDataDictionaryDetailDto 新增数据字典详情表信息
     * @return 新增数据字典详情表信息
     */
    @Override
    public Boolean add(DataDictionaryDetailAddDto addDataDictionaryDetailDto) {
        DictionaryDetail info = DataDictionaryDetailMapper.INSTANCE.addDto2Entity(addDataDictionaryDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setDictionaryCode(StringUtils.defaultString(info.getDictionaryCode()));
        info.setDictCode(StringUtils.defaultString(info.getDictCode()));
        info.setDictName(StringUtils.defaultString(info.getDictName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增数据字典详情表信息
     *
     * @param addDataDictionaryDetailDtoList 批量新增数据字典详情表信息
     * @return 批量新增数据字典详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataDictionaryDetailAddDto> addDataDictionaryDetailDtoList) {
        List<DictionaryDetail> infoList = DataDictionaryDetailMapper.INSTANCE.addDtoList2Entity(addDataDictionaryDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (DictionaryDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDictionaryCode(StringUtils.defaultString(info.getDictionaryCode()));
            info.setDictCode(StringUtils.defaultString(info.getDictCode()));
            info.setDictName(StringUtils.defaultString(info.getDictName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新数据字典详情表信息
     *
     * @param modifyDataDictionaryDetailDto 更新数据字典详情表信息
     * @return 更新数据字典详情表信息
     */
    @Override
    public Boolean update(DataDictionaryDetailModifyDto modifyDataDictionaryDetailDto) {
        DictionaryDetail info = DataDictionaryDetailMapper.INSTANCE.modifyDto2Entity(modifyDataDictionaryDetailDto);


        UpdateWrapper<DictionaryDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DictionaryDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除数据字典详情表信息
     *
     * @param id 数据字典详情表Id
     * @return 删除数据字典详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DictionaryDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DictionaryDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询数据字典详情表 信息
     *
     * @param queryDataDictionaryDetailDto 查询数据字典详情表dto
     * @return 数据字典详情表 信息
     */
    @Override
    public DictionaryDetail queryByModel(DataDictionaryDetailQueryDto queryDataDictionaryDetailDto) {
        QueryWrapper<DictionaryDetail> queryWrapper = buildQueryWrapper(queryDataDictionaryDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据数据字典详情表ID查询数据字典详情表信息
     *
     * @param id 数据字典详情表ID
     * @return 根据数据字典详情表ID查询数据字典详情表信息
     */
    @Override
    public DictionaryDetail queryById(String id) {
        QueryWrapper<DictionaryDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DictionaryDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询数据字典详情表列表（不分页）
     *
     * @param queryDataDictionaryDetailDto 查询数据字典详情表dto
     * @return 数据字典详情表列表
     */
    @Override
    public List<DictionaryDetail> queryList(DataDictionaryDetailQueryDto queryDataDictionaryDetailDto) {

        // 1、查询数据字典详情表列表信息
        return dao.selectList(buildQueryWrapper(queryDataDictionaryDetailDto));
    }


    /**
     * 分页查询数据字典详情表列表
     *
     * @param queryDataDictionaryDetailDto 查询数据字典详情表dto
     * @return 数据字典详情表列表
     */
    @Override
    public PageInfo<DataDictionaryDetailViewDto> queryDataDictionaryDetailPage(DataDictionaryDetailQueryDto queryDataDictionaryDetailDto) {
        if (queryDataDictionaryDetailDto.getIndex() != null && queryDataDictionaryDetailDto.getSize() != null) {
            PageHelper.startPage(queryDataDictionaryDetailDto.getIndex(), queryDataDictionaryDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询数据字典详情表列表信息
        List<DictionaryDetail> infoList = dao.selectList(buildQueryWrapper(queryDataDictionaryDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DictionaryDetail> srcPageInfo = new PageInfo<>(infoList);

        return DataDictionaryDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询数据字典详情表条件信息
     *
     * @param queryDataDictionaryDetailDto 查询数据字典详情表dto
     * @return 查询数据字典详情表条件
     */
    private QueryWrapper<DictionaryDetail> buildQueryWrapper(DataDictionaryDetailQueryDto queryDataDictionaryDetailDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDataDictionaryDetailDto);
    }
}
