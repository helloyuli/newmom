package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.LossAddDto;
import com.cnatii.mom.common.product.dto.modify.LossModifyDto;
import com.cnatii.mom.common.product.dto.query.LossQueryDto;
import com.cnatii.mom.common.product.dto.view.LossViewDto;
import com.cnatii.mom.product.biz.LossBiz;
import com.cnatii.mom.product.dao.LossDao;
import com.cnatii.mom.product.entity.Loss;
import com.cnatii.mom.product.mapper.LossMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Service
public class LossBizImpl extends ServiceImpl<LossDao, Loss> implements LossBiz {

    private final LossDao dao;

    @Autowired(required = false)
    public LossBizImpl(LossDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addLossDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(LossAddDto addLossDto) {
        Loss info = LossMapper.INSTANCE.addDto2Entity(addLossDto);
        if (addLossDto.getIsAutoFillSpecial() != null && addLossDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addLossDto.getIsAutoFill() != null && addLossDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLossesRuleId(StringUtils.defaultString(info.getLossesRuleId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addLossDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LossAddDto> addLossDtoList) {
        List<Loss> infoList = LossMapper.INSTANCE.addDtoList2Entity(addLossDtoList);
        if (addLossDtoList.get(0).getIsAutoFill() != null && addLossDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (Loss info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLossesRuleId(StringUtils.defaultString(info.getLossesRuleId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyLossDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(LossModifyDto modifyLossDto) {
        Loss info = LossMapper.INSTANCE.modifyDto2Entity(modifyLossDto);
        if (modifyLossDto.getIsAutoFillSpecial() != null && modifyLossDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyLossDto.getIsAutoFill() != null && modifyLossDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Loss> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Loss::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    /**
     * 批量更新信息
     *
     * @param lossPutVoList 更新信息
     * @return
     */
    @Override
    public Boolean batchUpdate(List<LossModifyDto> lossPutVoList) {
        List<Loss> losses = LossMapper.INSTANCE.modifyDtoList2Entity(lossPutVoList);
        for (Loss loss : losses) {
            if (loss.getId()==null){
                //走新增
                dao.insert(loss);
            }
            UpdateWrapper<Loss> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(Loss::getId, loss.getId());
            dao.update(loss, updateWrapper);
        }
        return Boolean.TRUE;

    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Loss> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Loss::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryLossDto 查询dto
     * @return 信息
     */
    @Override
    public Loss queryByModel(LossQueryDto queryLossDto) {
        QueryWrapper<Loss> queryWrapper = buildQueryWrapper(queryLossDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public Loss queryById(String id) {
        QueryWrapper<Loss> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Loss::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryLossDto 查询dto
     * @return 列表
     */
    @Override
    public List<Loss> queryList(LossQueryDto queryLossDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryLossDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryLossDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<LossViewDto> queryLossPage(LossQueryDto queryLossDto) {
        if (queryLossDto.getIndex() != null && queryLossDto.getSize() != null) {
            PageHelper.startPage(queryLossDto.getIndex(), queryLossDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<Loss> infoList = dao.selectList(buildQueryWrapper(queryLossDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Loss> srcPageInfo = new PageInfo<>(infoList);

        return LossMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 批量删除信息
     *
     * @param deleteloss@return
     */
    @Override
    public Boolean batchDelete(List<Loss> deleteloss) {
        for (Loss loss : deleteloss) {
            UpdateWrapper<Loss> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(Loss::getId, loss.getId()).set(Loss::getDelFlag, 1);
            dao.update(loss, updateWrapper);
        }
        return Boolean.TRUE;
    }


    /**
     * 组装查询条件信息
     *
     * @param queryLossDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<Loss> buildQueryWrapper(LossQueryDto queryLossDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryLossDto);
    }
}
