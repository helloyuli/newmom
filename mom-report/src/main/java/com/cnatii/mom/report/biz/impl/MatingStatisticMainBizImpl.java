package com.cnatii.mom.report.biz.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.report.dto.add.MatingStatisticAddDto;
import com.cnatii.mom.report.biz.MatingStatisticMainBiz;
import com.cnatii.mom.report.dao.MatingStatisticMainDao;
import com.cnatii.mom.report.entity.MatingStatisticMain;
import com.cnatii.mom.report.mapper.MatingStatisticMainMapper;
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
public class MatingStatisticMainBizImpl extends ServiceImpl<MatingStatisticMainDao, MatingStatisticMain> implements MatingStatisticMainBiz {

    private final MatingStatisticMainDao dao;

    @Autowired(required = false)
    public MatingStatisticMainBizImpl(MatingStatisticMainDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工记录表信息
     *
     * @param addMatingStatisticDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    @Override
    public Boolean add(MatingStatisticAddDto addMatingStatisticDto) {
        MatingStatisticMain info = MatingStatisticMainMapper.INSTANCE.addDto2Entity(addMatingStatisticDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工记录表信息
     *
     * @param addMatingStatisticDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingStatisticAddDto> addMatingStatisticDtoList) {
        List<MatingStatisticMain> infoList = MatingStatisticMainMapper.INSTANCE.addDtoList2Entity(addMatingStatisticDtoList);

        int size = infoList.size();
        int count = 0;
        for (MatingStatisticMain info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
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
        QueryWrapper<MatingStatisticMain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticMain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }


    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    @Override
    public MatingStatisticMain queryById(String id) {
        QueryWrapper<MatingStatisticMain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticMain::getId, id);
        return dao.selectOne(queryWrapper);
    }


}
