package com.cnatii.mom.report.biz.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.report.dto.add.MatingStatisticItemAddDto;
import com.cnatii.mom.report.biz.MatingStatisticItemBiz;
import com.cnatii.mom.report.dao.MatingStatisticItemDao;
import com.cnatii.mom.report.entity.MatingStatisticItem;
import com.cnatii.mom.report.mapper.MatingStatisticItemMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Service
public class MatingStatisticItemBizImpl extends ServiceImpl<MatingStatisticItemDao, MatingStatisticItem> implements MatingStatisticItemBiz {

    private final MatingStatisticItemDao dao;

    @Autowired(required = false)
    public MatingStatisticItemBizImpl(MatingStatisticItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工记录表信息
     *
     * @param addMatingStatisticItemDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    @Override
    public Boolean add(MatingStatisticItemAddDto addMatingStatisticItemDto) {
        MatingStatisticItem info = MatingStatisticItemMapper.INSTANCE.addDto2Entity(addMatingStatisticItemDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工记录表信息
     *
     * @param addMatingStatisticItemDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingStatisticItemAddDto> addMatingStatisticItemDtoList) {
        List<MatingStatisticItem> infoList = MatingStatisticItemMapper.INSTANCE.addDtoList2Entity(addMatingStatisticItemDtoList);

        int size = infoList.size();
        int count = 0;
        for (MatingStatisticItem info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        }
        return this.saveBatch(infoList);
    }


    /**
     * 删除报工记录表信息
     *
     * @param id 报工记录表Id
     * @return 删除报工记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MatingStatisticItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }


    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    @Override
    public MatingStatisticItem queryById(String id) {
        QueryWrapper<MatingStatisticItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticItem::getId, id);
        return dao.selectOne(queryWrapper);
    }

}
