package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HumanBillModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.HumanBillBiz;
import com.cnatii.mom.hanger.dao.HumanBillDao;
import com.cnatii.mom.hanger.entity.HumanBill;
import com.cnatii.mom.hanger.mapper.HumanBillMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 手工打菲 服务实现类
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@Service
public class HumanBillBizImpl extends ServiceImpl<HumanBillDao, HumanBill> implements HumanBillBiz {

    private final HumanBillDao dao;

    @Autowired(required = false)
    public HumanBillBizImpl(HumanBillDao dao) {
        this.dao = dao;
    }


    /**
     * 新增手工打菲信息
     *
     * @param addHumanBillDto 新增手工打菲信息
     * @return 新增手工打菲信息
     */
    @Override
    public Boolean add(HumanBillAddDto addHumanBillDto) {
        HumanBill info = HumanBillMapper.INSTANCE.addDto2Entity(addHumanBillDto);
        if (addHumanBillDto.getIsAutoFillSpecial() != null && addHumanBillDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addHumanBillDto.getIsAutoFill() != null && addHumanBillDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setColor(StringUtils.defaultString(info.getColor()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增手工打菲信息
     *
     * @param addHumanBillDtoList 批量新增手工打菲信息
     * @return 批量新增手工打菲信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HumanBillAddDto> addHumanBillDtoList) {
        List<HumanBill> infoList = HumanBillMapper.INSTANCE.addDtoList2Entity(addHumanBillDtoList);
        if (addHumanBillDtoList.get(0).getIsAutoFill() != null && addHumanBillDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addHumanBillDtoList.get(0).getIsAutoFillSpecial() != null && addHumanBillDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (HumanBill info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setColor(StringUtils.defaultString(info.getColor()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新手工打菲信息
     *
     * @param modifyHumanBillDto 更新手工打菲信息
     * @return 更新手工打菲信息
     */
    @Override
    public Boolean update(HumanBillModifyDto modifyHumanBillDto) {
        HumanBill info = HumanBillMapper.INSTANCE.modifyDto2Entity(modifyHumanBillDto);
        if (modifyHumanBillDto.getIsAutoFillSpecial() != null && modifyHumanBillDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyHumanBillDto.getIsAutoFill() != null && modifyHumanBillDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<HumanBill> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(HumanBill::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除手工打菲信息
     *
     * @param id 手工打菲Id
     * @return 删除手工打菲信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<HumanBill> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(HumanBill::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询手工打菲 信息
     *
     * @param queryHumanBillDto 查询手工打菲dto
     * @return 手工打菲 信息
     */
    @Override
    public HumanBill queryByModel(HumanBillQueryDto queryHumanBillDto) {
        QueryWrapper<HumanBill> queryWrapper = buildQueryWrapper(queryHumanBillDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据手工打菲ID查询手工打菲信息
     *
     * @param id 手工打菲ID
     * @return 根据手工打菲ID查询手工打菲信息
     */
    @Override
    public HumanBill queryById(String id) {
        QueryWrapper<HumanBill> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(HumanBill::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询手工打菲列表（不分页）
     *
     * @param queryHumanBillDto 查询手工打菲dto
     * @return 手工打菲列表
     */
    @Override
    public List<HumanBill> queryList(HumanBillQueryDto queryHumanBillDto) {

        // 1、查询手工打菲列表信息
        return dao.selectList(buildQueryWrapper(queryHumanBillDto));
    }


    /**
     * 分页查询手工打菲列表
     *
     * @param queryHumanBillDto 查询手工打菲dto
     * @return 手工打菲列表
     */
    @Override
    public PageInfo<HumanBillViewDto> queryHumanBillPage(HumanBillQueryDto queryHumanBillDto) {
        if (queryHumanBillDto.getIndex() != null && queryHumanBillDto.getSize() != null) {
            PageHelper.startPage(queryHumanBillDto.getIndex(), queryHumanBillDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询手工打菲列表信息
        List<HumanBill> infoList = dao.selectList(buildQueryWrapper(queryHumanBillDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<HumanBill> srcPageInfo = new PageInfo<>(infoList);

        return HumanBillMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询手工打菲条件信息
     *
     * @param queryHumanBillDto 查询手工打菲dto
     * @return 查询手工打菲条件
     */
    private QueryWrapper<HumanBill> buildQueryWrapper(HumanBillQueryDto queryHumanBillDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryHumanBillDto);
    }
}
