package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InstructBindBiz;
import com.cnatii.mom.crop.dao.InstructBindDao;
import com.cnatii.mom.crop.entity.InstructBind;
import com.cnatii.mom.crop.mapper.InstructBindMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
@Service
public class InstructBindBizImpl extends ServiceImpl<InstructBindDao, InstructBind> implements InstructBindBiz {

    private final InstructBindDao dao;

    @Autowired(required = false)
    public InstructBindBizImpl(InstructBindDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪拉布菲票B布种绑定记录信息
     *
     * @param addInstructBindDto 新增裁剪拉布菲票B布种绑定记录信息
     * @return 新增裁剪拉布菲票B布种绑定记录信息
     */
    @Override
    public Boolean add(InstructBindAddDto addInstructBindDto) {
        InstructBind info = InstructBindMapper.INSTANCE.addDto2Entity(addInstructBindDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        info.setSpreaderDetailId(StringUtils.defaultString(info.getSpreaderDetailId()));

        Boolean save = dao.insert(info) > 0;
        addInstructBindDto.setId(info.getId());
        return save;
    }


    /**
     * 批量新增裁剪拉布菲票B布种绑定记录信息
     *
     * @param addInstructBindDtoList 批量新增裁剪拉布菲票B布种绑定记录信息
     * @return 批量新增裁剪拉布菲票B布种绑定记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructBindAddDto> addInstructBindDtoList) {
        List<InstructBind> infoList = InstructBindMapper.INSTANCE.addDtoList2Entity(addInstructBindDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructBind info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setSpreaderDetailId(StringUtils.defaultString(info.getSpreaderDetailId()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪拉布菲票B布种绑定记录信息
     *
     * @param modifyInstructBindDto 更新裁剪拉布菲票B布种绑定记录信息
     * @return 更新裁剪拉布菲票B布种绑定记录信息
     */
    @Override
    public Boolean update(InstructBindModifyDto modifyInstructBindDto) {
        InstructBind info = InstructBindMapper.INSTANCE.modifyDto2Entity(modifyInstructBindDto);

        UpdateWrapper<InstructBind> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructBind::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪拉布菲票B布种绑定记录信息
     *
     * @param id 裁剪拉布菲票B布种绑定记录Id
     * @return 删除裁剪拉布菲票B布种绑定记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructBind> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructBind::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪拉布菲票B布种绑定记录 信息
     *
     * @param queryInstructBindDto 查询裁剪拉布菲票B布种绑定记录dto
     * @return 裁剪拉布菲票B布种绑定记录 信息
     */
    @Override
    public InstructBind queryByModel(InstructBindQueryDto queryInstructBindDto) {
        QueryWrapper<InstructBind> queryWrapper = buildQueryWrapper(queryInstructBindDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪拉布菲票B布种绑定记录ID查询裁剪拉布菲票B布种绑定记录信息
     *
     * @param id 裁剪拉布菲票B布种绑定记录ID
     * @return 根据裁剪拉布菲票B布种绑定记录ID查询裁剪拉布菲票B布种绑定记录信息
     */
    @Override
    public InstructBind queryById(String id) {
        QueryWrapper<InstructBind> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructBind::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪拉布菲票B布种绑定记录列表（不分页）
     *
     * @param queryInstructBindDto 查询裁剪拉布菲票B布种绑定记录dto
     * @return 裁剪拉布菲票B布种绑定记录列表
     */
    @Override
    public List<InstructBind> queryList(InstructBindQueryDto queryInstructBindDto) {

        // 1、查询裁剪拉布菲票B布种绑定记录列表信息
        return dao.selectList(buildQueryWrapper(queryInstructBindDto));
    }


    /**
     * 分页查询裁剪拉布菲票B布种绑定记录列表
     *
     * @param queryInstructBindDto 查询裁剪拉布菲票B布种绑定记录dto
     * @return 裁剪拉布菲票B布种绑定记录列表
     */
    @Override
    public PageInfo<InstructBindViewDto> queryInstructBindPage(InstructBindQueryDto queryInstructBindDto) {
        if (queryInstructBindDto.getIndex() != null && queryInstructBindDto.getSize() != null) {
            PageHelper.startPage(queryInstructBindDto.getIndex(), queryInstructBindDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪拉布菲票B布种绑定记录列表信息
        List<InstructBind> infoList = dao.selectList(buildQueryWrapper(queryInstructBindDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructBind> srcPageInfo = new PageInfo<>(infoList);

        return InstructBindMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪拉布菲票B布种绑定记录条件信息
     *
     * @param queryInstructBindDto 查询裁剪拉布菲票B布种绑定记录dto
     * @return 查询裁剪拉布菲票B布种绑定记录条件
     */
    private QueryWrapper<InstructBind> buildQueryWrapper(InstructBindQueryDto queryInstructBindDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInstructBindDto);
    }
}
