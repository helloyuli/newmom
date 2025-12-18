package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.AcceptancaRulesAddDto;
import com.cnatii.mom.common.data.dto.modify.AcceptancaRulesModifyDto;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.AcceptancaRulesBiz;
import com.cnatii.mom.data.dao.AcceptancaRulesDao;
import com.cnatii.mom.data.entity.AcceptancaRules;
import com.cnatii.mom.data.mapper.AcceptancaRulesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 仓储允收规则 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@Service
public class AcceptancaRulesBizImpl extends ServiceImpl<AcceptancaRulesDao, AcceptancaRules> implements AcceptancaRulesBiz {

    private final AcceptancaRulesDao dao;

    @Autowired(required = false)
    public AcceptancaRulesBizImpl(AcceptancaRulesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增仓储允收规则信息
     *
     * @param addAcceptancaRulesDto 新增仓储允收规则信息
     * @return 新增仓储允收规则信息
     */
    @Override
    public Boolean add(AcceptancaRulesAddDto addAcceptancaRulesDto) {
        AcceptancaRules info = AcceptancaRulesMapper.INSTANCE.addDto2Entity(addAcceptancaRulesDto);
        if (addAcceptancaRulesDto.getIsAutoFillSpecial() != null && addAcceptancaRulesDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addAcceptancaRulesDto.getIsAutoFill() != null && addAcceptancaRulesDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
        info.setUnitId(StringUtils.defaultString(info.getUnitId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增仓储允收规则信息
     *
     * @param addAcceptancaRulesDtoList 批量新增仓储允收规则信息
     * @return 批量新增仓储允收规则信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AcceptancaRulesAddDto> addAcceptancaRulesDtoList) {
        List<AcceptancaRules> infoList = AcceptancaRulesMapper.INSTANCE.addDtoList2Entity(addAcceptancaRulesDtoList);
        if (addAcceptancaRulesDtoList.get(0).getIsAutoFill() != null && addAcceptancaRulesDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addAcceptancaRulesDtoList.get(0).getIsAutoFillSpecial() != null && addAcceptancaRulesDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (AcceptancaRules info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
            info.setUnitId(StringUtils.defaultString(info.getUnitId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新仓储允收规则信息
     *
     * @param modifyAcceptancaRulesDto 更新仓储允收规则信息
     * @return 更新仓储允收规则信息
     */
    @Override
    public Boolean update(AcceptancaRulesModifyDto modifyAcceptancaRulesDto) {
        AcceptancaRules info = AcceptancaRulesMapper.INSTANCE.modifyDto2Entity(modifyAcceptancaRulesDto);
        if (modifyAcceptancaRulesDto.getIsAutoFillSpecial() != null && modifyAcceptancaRulesDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyAcceptancaRulesDto.getIsAutoFill() != null && modifyAcceptancaRulesDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AcceptancaRules> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AcceptancaRules::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除仓储允收规则信息
     *
     * @param id 仓储允收规则Id
     * @return 删除仓储允收规则信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AcceptancaRules> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AcceptancaRules::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询仓储允收规则 信息
     *
     * @param queryAcceptancaRulesDto 查询仓储允收规则dto
     * @return 仓储允收规则 信息
     */
    @Override
    public AcceptancaRules queryByModel(AcceptancaRulesQueryDto queryAcceptancaRulesDto) {
        QueryWrapper<AcceptancaRules> queryWrapper = buildQueryWrapper(queryAcceptancaRulesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据仓储允收规则ID查询仓储允收规则信息
     *
     * @param id 仓储允收规则ID
     * @return 根据仓储允收规则ID查询仓储允收规则信息
     */
    @Override
    public AcceptancaRules queryById(String id) {
        QueryWrapper<AcceptancaRules> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AcceptancaRules::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询仓储允收规则列表（不分页）
     *
     * @param queryAcceptancaRulesDto 查询仓储允收规则dto
     * @return 仓储允收规则列表
     */
    @Override
    public List<AcceptancaRules> queryList(AcceptancaRulesQueryDto queryAcceptancaRulesDto) {

        // 1、查询仓储允收规则列表信息
        return dao.selectList(buildQueryWrapper(queryAcceptancaRulesDto));
    }


    /**
     * 分页查询仓储允收规则列表
     *
     * @param queryAcceptancaRulesDto 查询仓储允收规则dto
     * @return 仓储允收规则列表
     */
    @Override
    public PageInfo<AcceptancaRulesViewDto> queryAcceptancaRulesPage(AcceptancaRulesQueryDto queryAcceptancaRulesDto) {
        if (queryAcceptancaRulesDto.getIndex() != null && queryAcceptancaRulesDto.getSize() != null) {
            PageHelper.startPage(queryAcceptancaRulesDto.getIndex(), queryAcceptancaRulesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询仓储允收规则列表信息
        List<AcceptancaRules> infoList = dao.selectList(buildQueryWrapper(queryAcceptancaRulesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AcceptancaRules> srcPageInfo = new PageInfo<>(infoList);

        return AcceptancaRulesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询仓储允收规则条件信息
     *
     * @param queryAcceptancaRulesDto 查询仓储允收规则dto
     * @return 查询仓储允收规则条件
     */
    private QueryWrapper<AcceptancaRules> buildQueryWrapper(AcceptancaRulesQueryDto queryAcceptancaRulesDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryAcceptancaRulesDto);
    }
}
