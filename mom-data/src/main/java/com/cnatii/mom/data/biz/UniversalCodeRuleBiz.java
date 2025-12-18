package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.UniversalCodeRuleAddDto;
import com.cnatii.mom.common.data.dto.modify.UniversalCodeRuleModifyDto;
import com.cnatii.mom.common.data.dto.query.UniversalCodeRuleQueryDto;
import com.cnatii.mom.common.data.dto.view.UniversalCodeRuleViewDto;
import com.cnatii.mom.data.entity.UniversalCodeRule;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 通用代码生成规则 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
public interface UniversalCodeRuleBiz extends IService<UniversalCodeRule> {

    /**
     * 新增通用代码生成规则信息
     *
     * @param addUniversalCodeRuleDto 新增通用代码生成规则信息
     * @return 新增通用代码生成规则信息
     */
    Boolean add(UniversalCodeRuleAddDto addUniversalCodeRuleDto);


    /**
     * 批量新增通用代码生成规则信息
     *
     * @param addUniversalCodeRuleDtoList 批量新增通用代码生成规则信息
     * @return 批量新增通用代码生成规则信息
     */
    Boolean batchAdd(List<UniversalCodeRuleAddDto> addUniversalCodeRuleDtoList);


    /**
     * 更新通用代码生成规则信息
     *
     * @param modifyUniversalCodeRuleDto 更新通用代码生成规则信息
     * @return 更新通用代码生成规则信息
     */
    Boolean update(UniversalCodeRuleModifyDto modifyUniversalCodeRuleDto);


    /**
     * 删除通用代码生成规则信息
     *
     * @param id 通用代码生成规则Id
     * @return 删除通用代码生成规则信息
     */
    Boolean delete(String id);


    /**
     * 根据通用代码生成规则ID查询通用代码生成规则信息
     *
     * @param id 通用代码生成规则ID
     * @return 根据通用代码生成规则ID查询通用代码生成规则信息
     */
    UniversalCodeRule queryById(String id);


    /**
     * 根据条件查询通用代码生成规则 信息
     *
     * @param queryUniversalCodeRuleDto 查询通用代码生成规则dto
     * @return 通用代码生成规则 信息
     */
    UniversalCodeRule queryByModel(UniversalCodeRuleQueryDto queryUniversalCodeRuleDto);


    /**
     * 查询通用代码生成规则列表（不分页）
     *
     * @param queryUniversalCodeRuleDto 查询通用代码生成规则dto
     * @return 通用代码生成规则列表
     */
    List<UniversalCodeRule> queryList(UniversalCodeRuleQueryDto queryUniversalCodeRuleDto);


    /**
     * 分页查询通用代码生成规则列表
     *
     * @param queryUniversalCodeRuleDto 查询通用代码生成规则dto
     * @return 通用代码生成规则列表
     */
    PageInfo<UniversalCodeRuleViewDto> queryUniversalCodeRulePage(UniversalCodeRuleQueryDto queryUniversalCodeRuleDto);

}
