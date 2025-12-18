package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.TransferTimeRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferTimeRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferTimeRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferTimeRuleViewDto;
import com.cnatii.mom.product.biz.TransferTimeRuleBiz;
import com.cnatii.mom.product.dao.TransferTimeRuleDao;
import com.cnatii.mom.product.entity.TransferTimeRule;
import com.cnatii.mom.product.mapper.TransferTimeRuleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 转款时间规则 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class TransferTimeRuleBizImpl extends ServiceImpl<TransferTimeRuleDao, TransferTimeRule> implements TransferTimeRuleBiz {

    private final TransferTimeRuleDao dao;

    @Autowired(required = false)
    public TransferTimeRuleBizImpl(TransferTimeRuleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增转款时间规则信息
     *
     * @param addTransferTimeRuleDto 新增转款时间规则信息
     * @return 新增转款时间规则信息
     */
    @Override
    public Boolean add(TransferTimeRuleAddDto addTransferTimeRuleDto) {
        TransferTimeRule info = TransferTimeRuleMapper.INSTANCE.addDto2Entity(addTransferTimeRuleDto);
        if (addTransferTimeRuleDto.getIsAutoFillSpecial() != null && addTransferTimeRuleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addTransferTimeRuleDto.getIsAutoFill() != null && addTransferTimeRuleDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRuleName(StringUtils.defaultString(info.getRuleName()));
        info.setSpecialCraftsmanship(StringUtils.defaultString(info.getSpecialCraftsmanship()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增转款时间规则信息
     *
     * @param addTransferTimeRuleDtoList 批量新增转款时间规则信息
     * @return 批量新增转款时间规则信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<TransferTimeRuleAddDto> addTransferTimeRuleDtoList) {
        List<TransferTimeRule> infoList = TransferTimeRuleMapper.INSTANCE.addDtoList2Entity(addTransferTimeRuleDtoList);
        if (addTransferTimeRuleDtoList.get(0).getIsAutoFill() != null && addTransferTimeRuleDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (TransferTimeRule info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRuleName(StringUtils.defaultString(info.getRuleName()));
            info.setSpecialCraftsmanship(StringUtils.defaultString(info.getSpecialCraftsmanship()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新转款时间规则信息
     *
     * @param modifyTransferTimeRuleDto 更新转款时间规则信息
     * @return 更新转款时间规则信息
     */
    @Override
    public Boolean update(TransferTimeRuleModifyDto modifyTransferTimeRuleDto) {
        TransferTimeRule info = TransferTimeRuleMapper.INSTANCE.modifyDto2Entity(modifyTransferTimeRuleDto);
        if (modifyTransferTimeRuleDto.getIsAutoFillSpecial() != null && modifyTransferTimeRuleDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyTransferTimeRuleDto.getIsAutoFill() != null && modifyTransferTimeRuleDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<TransferTimeRule> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TransferTimeRule::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除转款时间规则信息
     *
     * @param id 转款时间规则Id
     * @return 删除转款时间规则信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TransferTimeRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferTimeRule::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询转款时间规则 信息
     *
     * @param queryTransferTimeRuleDto 查询转款时间规则dto
     * @return 转款时间规则 信息
     */
    @Override
    public TransferTimeRule queryByModel(TransferTimeRuleQueryDto queryTransferTimeRuleDto) {
        QueryWrapper<TransferTimeRule> queryWrapper = buildQueryWrapper(queryTransferTimeRuleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据转款时间规则ID查询转款时间规则信息
     *
     * @param id 转款时间规则ID
     * @return 根据转款时间规则ID查询转款时间规则信息
     */
    @Override
    public TransferTimeRule queryById(String id) {
        QueryWrapper<TransferTimeRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferTimeRule::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询转款时间规则列表（不分页）
     *
     * @param queryTransferTimeRuleDto 查询转款时间规则dto
     * @return 转款时间规则列表
     */
    @Override
    public List<TransferTimeRule> queryList(TransferTimeRuleQueryDto queryTransferTimeRuleDto) {

        // 1、查询转款时间规则列表信息
        return dao.selectList(buildQueryWrapper(queryTransferTimeRuleDto));
    }


    /**
     * 分页查询转款时间规则列表
     *
     * @param queryTransferTimeRuleDto 查询转款时间规则dto
     * @return 转款时间规则列表
     */
    @Override
    public PageInfo<TransferTimeRuleViewDto> queryTransferTimeRulePage(TransferTimeRuleQueryDto queryTransferTimeRuleDto) {
        if (queryTransferTimeRuleDto.getIndex() != null && queryTransferTimeRuleDto.getSize() != null) {
            PageHelper.startPage(queryTransferTimeRuleDto.getIndex(), queryTransferTimeRuleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询转款时间规则列表信息
        List<TransferTimeRule> infoList = dao.selectList(buildQueryWrapper(queryTransferTimeRuleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TransferTimeRule> srcPageInfo = new PageInfo<>(infoList);

        return TransferTimeRuleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询转款时间规则条件信息
     *
     * @param queryTransferTimeRuleDto 查询转款时间规则dto
     * @return 查询转款时间规则条件
     */
    private QueryWrapper<TransferTimeRule> buildQueryWrapper(TransferTimeRuleQueryDto queryTransferTimeRuleDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryTransferTimeRuleDto);
    }
}
