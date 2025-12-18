package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataSizeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSizeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.SizeBiz;
import com.cnatii.mom.data.dao.SizeDao;
import com.cnatii.mom.data.entity.Size;
import com.cnatii.mom.data.mapper.SizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 尺码表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class SizeBizImpl extends ServiceImpl<SizeDao, Size> implements SizeBiz {

    private final SizeDao dao;

    @Autowired(required = false)
    public SizeBizImpl(SizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增尺码表信息
     *
     * @param addSizeDto 新增尺码表信息
     * @return 新增尺码表信息
     */
    @Override
    public Boolean add(DataSizeAddDto addSizeDto) {
        Size info = SizeMapper.INSTANCE.addDto2Entity(addSizeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSizeType(StringUtils.defaultString(info.getSizeType()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增尺码表信息
     *
     * @param addSizeDtoList 批量新增尺码表信息
     * @return 批量新增尺码表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataSizeAddDto> addSizeDtoList) {
        List<Size> infoList = SizeMapper.INSTANCE.addDtoList2Entity(addSizeDtoList);

        int size = infoList.size();
        int count = 0;
        for (Size info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSizeType(StringUtils.defaultString(info.getSizeType()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新尺码表信息
     *
     * @param modifySizeDto 更新尺码表信息
     * @return 更新尺码表信息
     */
    @Override
    public Boolean update(DataSizeModifyDto modifySizeDto) {
        Size info = SizeMapper.INSTANCE.modifyDto2Entity(modifySizeDto);

        UpdateWrapper<Size> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Size::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除尺码表信息
     *
     * @param id 尺码表Id
     * @return 删除尺码表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Size> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Size::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询尺码表 信息
     *
     * @param querySizeDto 查询尺码表dto
     * @return 尺码表 信息
     */
    @Override
    public Size queryByModel(DataSizeQueryDto querySizeDto) {
        QueryWrapper<Size> queryWrapper = buildQueryWrapper(querySizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据尺码表ID查询尺码表信息
     *
     * @param id 尺码表ID
     * @return 根据尺码表ID查询尺码表信息
     */
    @Override
    public Size queryById(String id) {
        QueryWrapper<Size> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Size::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询尺码表列表（不分页）
     *
     * @param querySizeDto 查询尺码表dto
     * @return 尺码表列表
     */
    @Override
    public List<Size> queryList(DataSizeQueryDto querySizeDto) {

        // 1、查询尺码表列表信息
        return dao.selectList(buildQueryWrapper(querySizeDto));
    }


    /**
     * 分页查询尺码表列表
     *
     * @param querySizeDto 查询尺码表dto
     * @return 尺码表列表
     */
    @Override
    public PageInfo<DataSizeViewDto> querySizePage(DataSizeQueryDto querySizeDto) {
        if (querySizeDto.getIndex() != null && querySizeDto.getSize() != null) {
            PageHelper.startPage(querySizeDto.getIndex(), querySizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询尺码表列表信息
        List<Size> infoList = dao.selectList(buildQueryWrapper(querySizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Size> srcPageInfo = new PageInfo<>(infoList);

        return SizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询尺码表条件信息
     *
     * @param querySizeDto 查询尺码表dto
     * @return 查询尺码表条件
     */
    private QueryWrapper<Size> buildQueryWrapper(DataSizeQueryDto querySizeDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySizeDto);
    }
}
