package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.WarehsRulesAddDto;
import com.cnatii.mom.common.hanger.dto.modify.WarehsRulesModifyDto;
import com.cnatii.mom.common.hanger.dto.query.WarehsRulesQueryDto;
import com.cnatii.mom.common.hanger.dto.view.WarehsRulesViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.WarehsRulesBiz;
import com.cnatii.mom.hanger.dao.WarehsRulesDao;
import com.cnatii.mom.hanger.entity.WarehsRules;
import com.cnatii.mom.hanger.mapper.WarehsRulesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 入库规则 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Service
public class WarehsRulesBizImpl extends ServiceImpl<WarehsRulesDao, WarehsRules> implements WarehsRulesBiz {

    private final WarehsRulesDao dao;

    @Autowired(required = false)
    public WarehsRulesBizImpl(WarehsRulesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增入库规则信息
     *
     * @param addWarehsRulesDto 新增入库规则信息
     * @return 新增入库规则信息
     */
    @Override
    public Boolean add(WarehsRulesAddDto addWarehsRulesDto) {
        WarehsRules info = WarehsRulesMapper.INSTANCE.addDto2Entity(addWarehsRulesDto);
        if (addWarehsRulesDto.getIsAutoFillSpecial() != null && addWarehsRulesDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWarehsRulesDto.getIsAutoFill() != null && addWarehsRulesDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRulesCode(StringUtils.defaultString(info.getRulesCode()));
        info.setRulesName(StringUtils.defaultString(info.getRulesName()));
        info.setRulesCountry(StringUtils.defaultString(info.getRulesCountry()));
        info.setRulesCountryName(StringUtils.defaultString(info.getRulesCountryName()));
        info.setRulesStyle(StringUtils.defaultString(info.getRulesStyle()));
        info.setRulesStyleName(StringUtils.defaultString(info.getRulesStyleName()));
        info.setRulesArticle(StringUtils.defaultString(info.getRulesArticle()));
        info.setRulesArticleName(StringUtils.defaultString(info.getRulesArticleName()));
        info.setSingleFlowMeasures(StringUtils.defaultString(info.getSingleFlowMeasures()));
        info.setSingleFlowMeasuresName(StringUtils.defaultString(info.getSingleFlowMeasuresName()));
        info.setRulesLineField(StringUtils.defaultString(info.getRulesLineField()));
        info.setRulesLineName(StringUtils.defaultString(info.getRulesLineName()));
        info.setRulesGroup(StringUtils.defaultString(info.getRulesGroup()));
        info.setRulesGroupName(StringUtils.defaultString(info.getRulesGroupName()));
        info.setRulesRemark(StringUtils.defaultString(info.getRulesRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增入库规则信息
     *
     * @param addWarehsRulesDtoList 批量新增入库规则信息
     * @return 批量新增入库规则信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarehsRulesAddDto> addWarehsRulesDtoList) {
        List<WarehsRules> infoList = WarehsRulesMapper.INSTANCE.addDtoList2Entity(addWarehsRulesDtoList);
        if (addWarehsRulesDtoList.get(0).getIsAutoFill() != null && addWarehsRulesDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (WarehsRules info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRulesCode(StringUtils.defaultString(info.getRulesCode()));
            info.setRulesName(StringUtils.defaultString(info.getRulesName()));
            info.setRulesCountry(StringUtils.defaultString(info.getRulesCountry()));
            info.setRulesCountryName(StringUtils.defaultString(info.getRulesCountryName()));
            info.setRulesStyle(StringUtils.defaultString(info.getRulesStyle()));
            info.setRulesStyleName(StringUtils.defaultString(info.getRulesStyleName()));
            info.setRulesArticle(StringUtils.defaultString(info.getRulesArticle()));
            info.setRulesArticleName(StringUtils.defaultString(info.getRulesArticleName()));
            info.setSingleFlowMeasures(StringUtils.defaultString(info.getSingleFlowMeasures()));
            info.setSingleFlowMeasuresName(StringUtils.defaultString(info.getSingleFlowMeasuresName()));
            info.setRulesLineField(StringUtils.defaultString(info.getRulesLineField()));
            info.setRulesLineName(StringUtils.defaultString(info.getRulesLineName()));
            info.setRulesGroup(StringUtils.defaultString(info.getRulesGroup()));
            info.setRulesGroupName(StringUtils.defaultString(info.getRulesGroupName()));
            info.setRulesRemark(StringUtils.defaultString(info.getRulesRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新入库规则信息
     *
     * @param modifyWarehsRulesDto 更新入库规则信息
     * @return 更新入库规则信息
     */
    @Override
    public Boolean update(WarehsRulesModifyDto modifyWarehsRulesDto) {
        WarehsRules info = WarehsRulesMapper.INSTANCE.modifyDto2Entity(modifyWarehsRulesDto);
        if (modifyWarehsRulesDto.getIsAutoFillSpecial() != null && modifyWarehsRulesDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWarehsRulesDto.getIsAutoFill() != null && modifyWarehsRulesDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WarehsRules> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WarehsRules::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除入库规则信息
     *
     * @param id 入库规则Id
     * @return 删除入库规则信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WarehsRules> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehsRules::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询入库规则 信息
     *
     * @param queryWarehsRulesDto 查询入库规则dto
     * @return 入库规则 信息
     */
    @Override
    public WarehsRules queryByModel(WarehsRulesQueryDto queryWarehsRulesDto) {
        QueryWrapper<WarehsRules> queryWrapper = buildQueryWrapper(queryWarehsRulesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据入库规则ID查询入库规则信息
     *
     * @param id 入库规则ID
     * @return 根据入库规则ID查询入库规则信息
     */
    @Override
    public WarehsRules queryById(String id) {
        QueryWrapper<WarehsRules> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehsRules::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询入库规则列表（不分页）
     *
     * @param queryWarehsRulesDto 查询入库规则dto
     * @return 入库规则列表
     */
    @Override
    public List<WarehsRules> queryList(WarehsRulesQueryDto queryWarehsRulesDto) {

        // 1、查询入库规则列表信息
        return dao.selectList(buildQueryWrapper(queryWarehsRulesDto));
    }


    /**
     * 分页查询入库规则列表
     *
     * @param queryWarehsRulesDto 查询入库规则dto
     * @return 入库规则列表
     */
    @Override
    public PageInfo<WarehsRulesViewDto> queryWarehsRulesPage(WarehsRulesQueryDto queryWarehsRulesDto) {
        if (queryWarehsRulesDto.getIndex() != null && queryWarehsRulesDto.getSize() != null) {
            PageHelper.startPage(queryWarehsRulesDto.getIndex(), queryWarehsRulesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询入库规则列表信息
        List<WarehsRules> infoList = dao.selectList(buildQueryWrapper(queryWarehsRulesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WarehsRules> srcPageInfo = new PageInfo<>(infoList);

        return WarehsRulesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询入库规则条件信息
     *
     * @param queryWarehsRulesDto 查询入库规则dto
     * @return 查询入库规则条件
     */
    private QueryWrapper<WarehsRules> buildQueryWrapper(WarehsRulesQueryDto queryWarehsRulesDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryWarehsRulesDto);
    }
}
