package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InstructBindDetailBiz;
import com.cnatii.mom.crop.dao.InstructBindDetailDao;
import com.cnatii.mom.crop.entity.InstructBindDetail;
import com.cnatii.mom.crop.mapper.InstructBindDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
@Service
public class InstructBindDetailBizImpl extends ServiceImpl<InstructBindDetailDao, InstructBindDetail> implements InstructBindDetailBiz {

    private final InstructBindDetailDao dao;

    @Autowired(required = false)
    public InstructBindDetailBizImpl(InstructBindDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailDto 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    public Boolean add(InstructBindDetailAddDto addInstructBindDetailDto) {
        InstructBindDetail info = InstructBindDetailMapper.INSTANCE.addDto2Entity(addInstructBindDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructBindId(StringUtils.defaultString(info.getInstructBindId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        //info.setColor(StringUtils.defaultString(info.getColor()));

        return dao.insert(info) > 0;
    }


    /**
     * 废弃代码后面删除
     * 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailDtoList 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 批量新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<Integer, List<InstructBindDetail>> batchAdd(List<InstructBindDetailAddDto> addInstructBindDetailDtoList) {
        List<InstructBindDetail> infoList = InstructBindDetailMapper.INSTANCE.addDtoList2Entity(addInstructBindDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructBindDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructBindId(StringUtils.defaultString(info.getInstructBindId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));

            count += dao.insert(info);
        }
        Map<Integer, List<InstructBindDetail>> map = new HashMap<>();
        map.put(count, infoList);
        return map;
    }

    /**
     * 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailDtoList 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 批量新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAddDto(List<InstructBindDetailAddDto> addInstructBindDetailDtoList) {

        int size = addInstructBindDetailDtoList.size();
        int count = 0;
        for (InstructBindDetailAddDto instructBindDetailAddDto : addInstructBindDetailDtoList) {
            InstructBindDetail info = InstructBindDetailMapper.INSTANCE.addDto2Entity(instructBindDetailAddDto);
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructBindId(StringUtils.defaultString(info.getInstructBindId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));

            int insert = dao.insert(info);
            if (insert <= 0) {
                continue;
            }

            instructBindDetailAddDto.setId(info.getId());
            count++;
        }
        return size == count;
    }


    /**
     * 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param modifyInstructBindDetailDto 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 更新裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    @Override
    public Boolean update(InstructBindDetailModifyDto modifyInstructBindDetailDto) {
        InstructBindDetail info = InstructBindDetailMapper.INSTANCE.modifyDto2Entity(modifyInstructBindDetailDto);

        UpdateWrapper<InstructBindDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructBindDetail::getId, info.getId());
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
        QueryWrapper<InstructBindDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructBindDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪拉布菲票B布种绑定,尺码对应顺序号 信息
     *
     * @param queryInstructBindDetailDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号 信息
     */
    @Override
    public InstructBindDetail queryByModel(InstructBindDetailQueryDto queryInstructBindDetailDto) {
        QueryWrapper<InstructBindDetail> queryWrapper = buildQueryWrapper(queryInstructBindDetailDto);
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
    public InstructBindDetail queryById(String id) {
        QueryWrapper<InstructBindDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructBindDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表（不分页）
     *
     * @param queryInstructBindDetailDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    @Override
    public List<InstructBindDetail> queryList(InstructBindDetailQueryDto queryInstructBindDetailDto) {

        // 1、查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表信息
        return dao.selectList(buildQueryWrapper(queryInstructBindDetailDto));
    }


    /**
     * 分页查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表
     *
     * @param queryInstructBindDetailDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    @Override
    public PageInfo<InstructBindDetailViewDto> queryInstructBindDetailPage(InstructBindDetailQueryDto queryInstructBindDetailDto) {
        if (queryInstructBindDetailDto.getIndex() != null && queryInstructBindDetailDto.getSize() != null) {
            PageHelper.startPage(queryInstructBindDetailDto.getIndex(), queryInstructBindDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表信息
        List<InstructBindDetail> infoList = dao.selectList(buildQueryWrapper(queryInstructBindDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructBindDetail> srcPageInfo = new PageInfo<>(infoList);

        return InstructBindDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪拉布菲票B布种绑定,尺码对应顺序号条件信息
     *
     * @param queryInstructBindDetailDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 查询裁剪拉布菲票B布种绑定, 尺码对应顺序号条件
     */
    private QueryWrapper<InstructBindDetail> buildQueryWrapper(InstructBindDetailQueryDto queryInstructBindDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInstructBindDetailDto);
    }
}
