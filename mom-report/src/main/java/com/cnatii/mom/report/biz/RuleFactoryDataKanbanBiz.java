package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.RuleFactoryDataKanban;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.RuleFactoryDataKanbanAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleFactoryDataKanbanModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleFactoryDataKanbanQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleFactoryDataKanbanViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工厂数据看板规则 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
public interface RuleFactoryDataKanbanBiz extends IService<RuleFactoryDataKanban> {

    /**
     * 新增工厂数据看板规则信息
     *
     * @param addRuleFactoryDataKanbanDto 新增工厂数据看板规则信息
     * @return 新增工厂数据看板规则信息
     */
    Boolean add(RuleFactoryDataKanbanAddDto addRuleFactoryDataKanbanDto);


    /**
     * 批量新增工厂数据看板规则信息
     *
     * @param addRuleFactoryDataKanbanDtoList 批量新增工厂数据看板规则信息
     * @return 批量新增工厂数据看板规则信息
     */
    Boolean batchAdd(List<RuleFactoryDataKanbanAddDto> addRuleFactoryDataKanbanDtoList);


    /**
     * 更新工厂数据看板规则信息
     *
     * @param modifyRuleFactoryDataKanbanDto 更新工厂数据看板规则信息
     * @return 更新工厂数据看板规则信息
     */
    Boolean update(RuleFactoryDataKanbanModifyDto modifyRuleFactoryDataKanbanDto);


    /**
     * 删除工厂数据看板规则信息
     *
     * @param id 工厂数据看板规则Id
     * @return 删除工厂数据看板规则信息
     */
    Boolean delete(String id);


    /**
     * 根据工厂数据看板规则ID查询工厂数据看板规则信息
     *
     * @param id 工厂数据看板规则ID
     * @return 根据工厂数据看板规则ID查询工厂数据看板规则信息
     */
    RuleFactoryDataKanban queryById(String id);


    /**
     * 根据条件查询工厂数据看板规则 信息
     *
     * @param queryRuleFactoryDataKanbanDto 查询工厂数据看板规则dto
     * @return 工厂数据看板规则 信息
     */
    RuleFactoryDataKanban queryByModel(RuleFactoryDataKanbanQueryDto queryRuleFactoryDataKanbanDto);


    /**
     * 查询工厂数据看板规则列表（不分页）
     *
     * @param queryRuleFactoryDataKanbanDto 查询工厂数据看板规则dto
     * @return 工厂数据看板规则列表
     */
    List<RuleFactoryDataKanban> queryList(RuleFactoryDataKanbanQueryDto queryRuleFactoryDataKanbanDto);


    /**
     * 分页查询工厂数据看板规则列表
     *
     * @param queryRuleFactoryDataKanbanDto 查询工厂数据看板规则dto
     * @return 工厂数据看板规则列表
     */
    PageInfo<RuleFactoryDataKanbanViewDto> queryRuleFactoryDataKanbanPage(RuleFactoryDataKanbanQueryDto queryRuleFactoryDataKanbanDto);

}
