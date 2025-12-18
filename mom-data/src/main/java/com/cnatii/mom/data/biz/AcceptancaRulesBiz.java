package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.AcceptancaRules;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.AcceptancaRulesAddDto;
import com.cnatii.mom.common.data.dto.modify.AcceptancaRulesModifyDto;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 仓储允收规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
public interface AcceptancaRulesBiz extends IService<AcceptancaRules> {

    /**
     * 新增仓储允收规则信息
     *
     * @param addAcceptancaRulesDto 新增仓储允收规则信息
     * @return 新增仓储允收规则信息
     */
    Boolean add(AcceptancaRulesAddDto addAcceptancaRulesDto);


    /**
     * 批量新增仓储允收规则信息
     *
     * @param addAcceptancaRulesDtoList 批量新增仓储允收规则信息
     * @return 批量新增仓储允收规则信息
     */
    Boolean batchAdd(List<AcceptancaRulesAddDto> addAcceptancaRulesDtoList);


    /**
     * 更新仓储允收规则信息
     *
     * @param modifyAcceptancaRulesDto 更新仓储允收规则信息
     * @return 更新仓储允收规则信息
     */
    Boolean update(AcceptancaRulesModifyDto modifyAcceptancaRulesDto);


    /**
     * 删除仓储允收规则信息
     *
     * @param id 仓储允收规则Id
     * @return 删除仓储允收规则信息
     */
    Boolean delete(String id);


    /**
     * 根据仓储允收规则ID查询仓储允收规则信息
     *
     * @param id 仓储允收规则ID
     * @return 根据仓储允收规则ID查询仓储允收规则信息
     */
    AcceptancaRules queryById(String id);


    /**
     * 根据条件查询仓储允收规则 信息
     *
     * @param queryAcceptancaRulesDto 查询仓储允收规则dto
     * @return 仓储允收规则 信息
     */
    AcceptancaRules queryByModel(AcceptancaRulesQueryDto queryAcceptancaRulesDto);


    /**
     * 查询仓储允收规则列表（不分页）
     *
     * @param queryAcceptancaRulesDto 查询仓储允收规则dto
     * @return 仓储允收规则列表
     */
    List<AcceptancaRules> queryList(AcceptancaRulesQueryDto queryAcceptancaRulesDto);


    /**
     * 分页查询仓储允收规则列表
     *
     * @param queryAcceptancaRulesDto 查询仓储允收规则dto
     * @return 仓储允收规则列表
     */
    PageInfo<AcceptancaRulesViewDto> queryAcceptancaRulesPage(AcceptancaRulesQueryDto queryAcceptancaRulesDto);

}
