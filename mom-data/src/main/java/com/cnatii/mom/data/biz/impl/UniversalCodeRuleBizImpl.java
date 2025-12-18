package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.UniversalCodeRuleAddDto;
import com.cnatii.mom.common.data.dto.modify.UniversalCodeRuleModifyDto;
import com.cnatii.mom.common.data.dto.query.UniversalCodeRuleQueryDto;
import com.cnatii.mom.common.data.dto.view.UniversalCodeRuleViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.UniversalCodeRuleBiz;
import com.cnatii.mom.data.dao.UniversalCodeRuleDao;
import com.cnatii.mom.data.entity.UniversalCodeRule;
import com.cnatii.mom.data.mapper.UniversalCodeRuleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 通用代码生成规则 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@Service
public class UniversalCodeRuleBizImpl extends ServiceImpl<UniversalCodeRuleDao, UniversalCodeRule> implements UniversalCodeRuleBiz {

    private final UniversalCodeRuleDao dao;

    @Autowired(required = false)
    public UniversalCodeRuleBizImpl(UniversalCodeRuleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增通用代码生成规则信息
     *
     * @param addUniversalCodeRuleDto 新增通用代码生成规则信息
     * @return 新增通用代码生成规则信息
     */
    @Override
    public Boolean add(UniversalCodeRuleAddDto addUniversalCodeRuleDto) {
        UniversalCodeRule info = UniversalCodeRuleMapper.INSTANCE.addDto2Entity(addUniversalCodeRuleDto);
        if (addUniversalCodeRuleDto.getIsAutoFillSpecial() != null && addUniversalCodeRuleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addUniversalCodeRuleDto.getIsAutoFill() != null && addUniversalCodeRuleDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setPrefixSymbol(StringUtils.defaultString(info.getPrefixSymbol()));
        info.setDateFormat(StringUtils.defaultString(info.getDateFormat()));
        info.setPostfixSymbol(StringUtils.defaultString(info.getPostfixSymbol()));
        info.setCodeTemplate(StringUtils.defaultString(info.getCodeTemplate()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增通用代码生成规则信息
     *
     * @param addUniversalCodeRuleDtoList 批量新增通用代码生成规则信息
     * @return 批量新增通用代码生成规则信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<UniversalCodeRuleAddDto> addUniversalCodeRuleDtoList) {
        List<UniversalCodeRule> infoList = UniversalCodeRuleMapper.INSTANCE.addDtoList2Entity(addUniversalCodeRuleDtoList);
        if (addUniversalCodeRuleDtoList.get(0).getIsAutoFill() != null && addUniversalCodeRuleDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addUniversalCodeRuleDtoList.get(0).getIsAutoFillSpecial() != null && addUniversalCodeRuleDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (UniversalCodeRule info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setPrefixSymbol(StringUtils.defaultString(info.getPrefixSymbol()));
            info.setDateFormat(StringUtils.defaultString(info.getDateFormat()));
            info.setPostfixSymbol(StringUtils.defaultString(info.getPostfixSymbol()));
            info.setCodeTemplate(StringUtils.defaultString(info.getCodeTemplate()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新通用代码生成规则信息
     *
     * @param modifyUniversalCodeRuleDto 更新通用代码生成规则信息
     * @return 更新通用代码生成规则信息
     */
    @Override
    public Boolean update(UniversalCodeRuleModifyDto modifyUniversalCodeRuleDto) {
        UniversalCodeRule info = UniversalCodeRuleMapper.INSTANCE.modifyDto2Entity(modifyUniversalCodeRuleDto);
        if (modifyUniversalCodeRuleDto.getIsAutoFillSpecial() != null && modifyUniversalCodeRuleDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyUniversalCodeRuleDto.getIsAutoFill() != null && modifyUniversalCodeRuleDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<UniversalCodeRule> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(UniversalCodeRule::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除通用代码生成规则信息
     *
     * @param id 通用代码生成规则Id
     * @return 删除通用代码生成规则信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<UniversalCodeRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UniversalCodeRule::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询通用代码生成规则 信息
     *
     * @param queryUniversalCodeRuleDto 查询通用代码生成规则dto
     * @return 通用代码生成规则 信息
     */
    @Override
    public UniversalCodeRule queryByModel(UniversalCodeRuleQueryDto queryUniversalCodeRuleDto) {
        QueryWrapper<UniversalCodeRule> queryWrapper = buildQueryWrapper(queryUniversalCodeRuleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据通用代码生成规则ID查询通用代码生成规则信息
     *
     * @param id 通用代码生成规则ID
     * @return 根据通用代码生成规则ID查询通用代码生成规则信息
     */
    @Override
    public UniversalCodeRule queryById(String id) {
        QueryWrapper<UniversalCodeRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UniversalCodeRule::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询通用代码生成规则列表（不分页）
     *
     * @param queryUniversalCodeRuleDto 查询通用代码生成规则dto
     * @return 通用代码生成规则列表
     */
    @Override
    public List<UniversalCodeRule> queryList(UniversalCodeRuleQueryDto queryUniversalCodeRuleDto) {

        // 1、查询通用代码生成规则列表信息
        return dao.selectList(buildQueryWrapper(queryUniversalCodeRuleDto));
    }


    /**
     * 分页查询通用代码生成规则列表
     *
     * @param queryUniversalCodeRuleDto 查询通用代码生成规则dto
     * @return 通用代码生成规则列表
     */
    @Override
    public PageInfo<UniversalCodeRuleViewDto> queryUniversalCodeRulePage(UniversalCodeRuleQueryDto queryUniversalCodeRuleDto) {
        if (queryUniversalCodeRuleDto.getIndex() != null && queryUniversalCodeRuleDto.getSize() != null) {
            PageHelper.startPage(queryUniversalCodeRuleDto.getIndex(), queryUniversalCodeRuleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询通用代码生成规则列表信息
        List<UniversalCodeRule> infoList = dao.selectList(buildQueryWrapper(queryUniversalCodeRuleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<UniversalCodeRule> srcPageInfo = new PageInfo<>(infoList);

        return UniversalCodeRuleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询通用代码生成规则条件信息
     *
     * @param queryUniversalCodeRuleDto 查询通用代码生成规则dto
     * @return 查询通用代码生成规则条件
     */
    private QueryWrapper<UniversalCodeRule> buildQueryWrapper(UniversalCodeRuleQueryDto queryUniversalCodeRuleDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryUniversalCodeRuleDto);
    }
}
