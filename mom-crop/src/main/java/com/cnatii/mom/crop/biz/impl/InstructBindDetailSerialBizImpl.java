package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailSerialAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindDetailSerialModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindDetailSerialQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailSerialViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InstructBindDetailSerialBiz;
import com.cnatii.mom.crop.dao.InstructBindDetailSerialDao;
import com.cnatii.mom.crop.entity.InstructBindDetailSerial;
import com.cnatii.mom.crop.mapper.InstructBindDetailSerialMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
@Service
public class InstructBindDetailSerialBizImpl extends ServiceImpl<InstructBindDetailSerialDao, InstructBindDetailSerial> implements InstructBindDetailSerialBiz {

    private final InstructBindDetailSerialDao dao;

    @Autowired(required = false)
    public InstructBindDetailSerialBizImpl(InstructBindDetailSerialDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailSerialDto 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    public Boolean add(InstructBindDetailSerialAddDto addInstructBindDetailSerialDto) {
        InstructBindDetailSerial info = InstructBindDetailSerialMapper.INSTANCE.addDto2Entity(addInstructBindDetailSerialDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setInstructBindDetailId(StringUtils.defaultString(info.getInstructBindDetailId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailSerialDtoList 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 批量新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructBindDetailSerialAddDto> addInstructBindDetailSerialDtoList) {
        List<InstructBindDetailSerial> infoList = InstructBindDetailSerialMapper.INSTANCE.addDtoList2Entity(addInstructBindDetailSerialDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructBindDetailSerial info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setInstructBindDetailId(StringUtils.defaultString(info.getInstructBindDetailId()));

            count += dao.insert(info);
        }

        return count == infoList.size();
    }


    /**
     * 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param modifyInstructBindDetailSerialDto 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 更新裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    public Boolean update(InstructBindDetailSerialModifyDto modifyInstructBindDetailSerialDto) {
        InstructBindDetailSerial info = InstructBindDetailSerialMapper.INSTANCE.modifyDto2Entity(modifyInstructBindDetailSerialDto);

        UpdateWrapper<InstructBindDetailSerial> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructBindDetailSerial::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param id 裁剪拉布菲票B布种绑定,尺码对应顺序号Id
     * @return 删除裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructBindDetailSerial> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructBindDetailSerial::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪拉布菲票B布种绑定,尺码对应顺序号 信息
     *
     * @param queryInstructBindDetailSerialDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号 信息
     */
    @Override
    public InstructBindDetailSerial queryByModel(InstructBindDetailSerialQueryDto queryInstructBindDetailSerialDto) {
        QueryWrapper<InstructBindDetailSerial> queryWrapper = buildQueryWrapper(queryInstructBindDetailSerialDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪拉布菲票B布种绑定,尺码对应顺序号ID查询裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param id 裁剪拉布菲票B布种绑定,尺码对应顺序号ID
     * @return 根据裁剪拉布菲票B布种绑定, 尺码对应顺序号ID查询裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    public InstructBindDetailSerial queryById(String id) {
        QueryWrapper<InstructBindDetailSerial> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructBindDetailSerial::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表（不分页）
     *
     * @param queryInstructBindDetailSerialDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    @Override
    public List<InstructBindDetailSerial> queryList(InstructBindDetailSerialQueryDto queryInstructBindDetailSerialDto) {

        // 1、查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表信息
        return dao.selectList(buildQueryWrapper(queryInstructBindDetailSerialDto));
    }


    /**
     * 分页查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表
     *
     * @param queryInstructBindDetailSerialDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    @Override
    public PageInfo<InstructBindDetailSerialViewDto> queryInstructBindDetailSerialPage(InstructBindDetailSerialQueryDto queryInstructBindDetailSerialDto) {
        if (queryInstructBindDetailSerialDto.getIndex() != null && queryInstructBindDetailSerialDto.getSize() != null) {
            PageHelper.startPage(queryInstructBindDetailSerialDto.getIndex(), queryInstructBindDetailSerialDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表信息
        List<InstructBindDetailSerial> infoList = dao.selectList(buildQueryWrapper(queryInstructBindDetailSerialDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructBindDetailSerial> srcPageInfo = new PageInfo<>(infoList);

        return InstructBindDetailSerialMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪拉布菲票B布种绑定,尺码对应顺序号条件信息
     *
     * @param queryInstructBindDetailSerialDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 查询裁剪拉布菲票B布种绑定, 尺码对应顺序号条件
     */
    private QueryWrapper<InstructBindDetailSerial> buildQueryWrapper(InstructBindDetailSerialQueryDto queryInstructBindDetailSerialDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryInstructBindDetailSerialDto);
    }
}
