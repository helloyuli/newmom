package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.LossesRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.LossesRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.LossesRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.LossesRuleViewDto;
import com.cnatii.mom.product.biz.LossesRuleBiz;
import com.cnatii.mom.product.dao.LossesRuleDao;
import com.cnatii.mom.product.entity.LossesRule;
import com.cnatii.mom.product.mapper.LossesRuleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 面料采购损耗 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Service
public class LossesRuleBizImpl extends ServiceImpl<LossesRuleDao, LossesRule> implements LossesRuleBiz {

    private final LossesRuleDao dao;

    @Autowired(required = false)
    public LossesRuleBizImpl(LossesRuleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增面料采购损耗信息
     *
     * @param addLossesRuleDto 新增面料采购损耗信息
     * @return 新增面料采购损耗信息
     */
    @Override
    public Boolean add(LossesRuleAddDto addLossesRuleDto) {
        LossesRule info = LossesRuleMapper.INSTANCE.addDto2Entity(addLossesRuleDto);
        if (addLossesRuleDto.getIsAutoFillSpecial() != null && addLossesRuleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addLossesRuleDto.getIsAutoFill() != null && addLossesRuleDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRuleName(StringUtils.defaultString(info.getRuleName()));
        info.setFabricType(StringUtils.defaultString(info.getFabricType()));


        return dao.insert(info) > 0;
    }

    /**
     * 新增面料采购损耗信息
     *
     * @param addLossesRuleDto 新增面料采购损耗信息
     * @return 新增面料采购损耗信息
     */
    @Override
    public String addReturnId(LossesRuleAddDto addLossesRuleDto) {
        LossesRule info = LossesRuleMapper.INSTANCE.addDto2Entity(addLossesRuleDto);
        if (addLossesRuleDto.getIsAutoFillSpecial() != null && addLossesRuleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addLossesRuleDto.getIsAutoFill() != null && addLossesRuleDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRuleName(StringUtils.defaultString(info.getRuleName()));
        info.setFabricType(StringUtils.defaultString(info.getFabricType()));
        dao.insert(info);

        return info.getId();
    }


    /**
     * 批量新增面料采购损耗信息
     *
     * @param addLossesRuleDtoList 批量新增面料采购损耗信息
     * @return 批量新增面料采购损耗信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LossesRuleAddDto> addLossesRuleDtoList) {
        List<LossesRule> infoList = LossesRuleMapper.INSTANCE.addDtoList2Entity(addLossesRuleDtoList);
        if (addLossesRuleDtoList.get(0).getIsAutoFill() != null && addLossesRuleDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (LossesRule info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRuleName(StringUtils.defaultString(info.getRuleName()));
            info.setFabricType(StringUtils.defaultString(info.getFabricType()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新面料采购损耗信息
     *
     * @param modifyLossesRuleDto 更新面料采购损耗信息
     * @return 更新面料采购损耗信息
     */
    @Override
    public Boolean update(LossesRuleModifyDto modifyLossesRuleDto) {
        LossesRule info = LossesRuleMapper.INSTANCE.modifyDto2Entity(modifyLossesRuleDto);
        if (modifyLossesRuleDto.getIsAutoFillSpecial() != null && modifyLossesRuleDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyLossesRuleDto.getIsAutoFill() != null && modifyLossesRuleDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<LossesRule> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(LossesRule::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除面料采购损耗信息
     *
     * @param id 面料采购损耗Id
     * @return 删除面料采购损耗信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<LossesRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LossesRule::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询面料采购损耗 信息
     *
     * @param queryLossesRuleDto 查询面料采购损耗dto
     * @return 面料采购损耗 信息
     */
    @Override
    public LossesRule queryByModel(LossesRuleQueryDto queryLossesRuleDto) {
        QueryWrapper<LossesRule> queryWrapper = buildQueryWrapper(queryLossesRuleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据面料采购损耗ID查询面料采购损耗信息
     *
     * @param id 面料采购损耗ID
     * @return 根据面料采购损耗ID查询面料采购损耗信息
     */
    @Override
    public LossesRule queryById(String id) {
        QueryWrapper<LossesRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LossesRule::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询面料采购损耗列表（不分页）
     *
     * @param queryLossesRuleDto 查询面料采购损耗dto
     * @return 面料采购损耗列表
     */
    @Override
    public List<LossesRule> queryList(LossesRuleQueryDto queryLossesRuleDto) {

        // 1、查询面料采购损耗列表信息
        return dao.selectList(buildQueryWrapper(queryLossesRuleDto));
    }


    /**
     * 分页查询面料采购损耗列表
     *
     * @param queryLossesRuleDto 查询面料采购损耗dto
     * @return 面料采购损耗列表
     */
    @Override
    public PageInfo<LossesRuleViewDto> queryLossesRulePage(LossesRuleQueryDto queryLossesRuleDto) {
        if (queryLossesRuleDto.getIndex() != null && queryLossesRuleDto.getSize() != null) {
            PageHelper.startPage(queryLossesRuleDto.getIndex(), queryLossesRuleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询面料采购损耗列表信息
        List<LossesRule> infoList = dao.selectList(buildQueryWrapper(queryLossesRuleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<LossesRule> srcPageInfo = new PageInfo<>(infoList);

        return LossesRuleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询面料采购损耗条件信息
     *
     * @param queryLossesRuleDto 查询面料采购损耗dto
     * @return 查询面料采购损耗条件
     */
    private QueryWrapper<LossesRule> buildQueryWrapper(LossesRuleQueryDto queryLossesRuleDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryLossesRuleDto);
    }
}
