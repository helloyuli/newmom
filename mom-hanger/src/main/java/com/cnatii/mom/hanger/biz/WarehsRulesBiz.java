package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.WarehsRules;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.WarehsRulesAddDto;
import com.cnatii.mom.common.hanger.dto.modify.WarehsRulesModifyDto;
import com.cnatii.mom.common.hanger.dto.query.WarehsRulesQueryDto;
import com.cnatii.mom.common.hanger.dto.view.WarehsRulesViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 入库规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
public interface WarehsRulesBiz extends IService<WarehsRules> {

    /**
     * 新增入库规则信息
     *
     * @param addWarehsRulesDto 新增入库规则信息
     * @return 新增入库规则信息
     */
    Boolean add(WarehsRulesAddDto addWarehsRulesDto);


    /**
     * 批量新增入库规则信息
     *
     * @param addWarehsRulesDtoList 批量新增入库规则信息
     * @return 批量新增入库规则信息
     */
    Boolean batchAdd(List<WarehsRulesAddDto> addWarehsRulesDtoList);


    /**
     * 更新入库规则信息
     *
     * @param modifyWarehsRulesDto 更新入库规则信息
     * @return 更新入库规则信息
     */
    Boolean update(WarehsRulesModifyDto modifyWarehsRulesDto);


    /**
     * 删除入库规则信息
     *
     * @param id 入库规则Id
     * @return 删除入库规则信息
     */
    Boolean delete(String id);


    /**
     * 根据入库规则ID查询入库规则信息
     *
     * @param id 入库规则ID
     * @return 根据入库规则ID查询入库规则信息
     */
    WarehsRules queryById(String id);


    /**
     * 根据条件查询入库规则 信息
     *
     * @param queryWarehsRulesDto 查询入库规则dto
     * @return 入库规则 信息
     */
    WarehsRules queryByModel(WarehsRulesQueryDto queryWarehsRulesDto);


    /**
     * 查询入库规则列表（不分页）
     *
     * @param queryWarehsRulesDto 查询入库规则dto
     * @return 入库规则列表
     */
    List<WarehsRules> queryList(WarehsRulesQueryDto queryWarehsRulesDto);


    /**
     * 分页查询入库规则列表
     *
     * @param queryWarehsRulesDto 查询入库规则dto
     * @return 入库规则列表
     */
    PageInfo<WarehsRulesViewDto> queryWarehsRulesPage(WarehsRulesQueryDto queryWarehsRulesDto);

}
