package com.cnatii.mom.report.biz.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.report.dto.add.MatingStatisticDetailAddDto;
import com.cnatii.mom.report.biz.MatingStatisticDetailBiz;
import com.cnatii.mom.report.dao.MatingStatisticDetailDao;
import com.cnatii.mom.report.entity.MatingStatisticDetail;
import com.cnatii.mom.report.mapper.MatingStatisticDetailMapper;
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
public class MatingStatisticDetailBizImpl extends ServiceImpl<MatingStatisticDetailDao, MatingStatisticDetail> implements MatingStatisticDetailBiz {

    private final MatingStatisticDetailDao dao;

    @Autowired(required = false)
    public MatingStatisticDetailBizImpl(MatingStatisticDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工记录表信息
     *
     * @param addMatingStatisticDetailDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    @Override
    public Boolean add(MatingStatisticDetailAddDto addMatingStatisticDetailDto) {
        MatingStatisticDetail info = MatingStatisticDetailMapper.INSTANCE.addDto2Entity(addMatingStatisticDetailDto);
        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工记录表信息
     *
     * @param addMatingStatisticDetailDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingStatisticDetailAddDto> addMatingStatisticDetailDtoList) {
        List<MatingStatisticDetail> infoList = MatingStatisticDetailMapper.INSTANCE.addDtoList2Entity(addMatingStatisticDetailDtoList);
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
        QueryWrapper<MatingStatisticDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }


    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    @Override
    public MatingStatisticDetail queryById(String id) {
        QueryWrapper<MatingStatisticDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }
}
