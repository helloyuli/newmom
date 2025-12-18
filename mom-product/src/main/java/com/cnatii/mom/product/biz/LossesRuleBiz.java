package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.LossesRule;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.LossesRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.LossesRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.LossesRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.LossesRuleViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 面料采购损耗 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
public interface LossesRuleBiz extends IService<LossesRule> {

    /**
     * 新增面料采购损耗信息
     *
     * @param addLossesRuleDto 新增面料采购损耗信息
     * @return 新增面料采购损耗信息
     */
    Boolean add(LossesRuleAddDto addLossesRuleDto);

    /**
     * 新增面料采购损耗信息
     *
     * @param addLossesRuleDto 新增面料采购损耗信息
     * @return 新增面料采购损耗信息
     */
    String addReturnId(LossesRuleAddDto addLossesRuleDto);


    /**
     * 批量新增面料采购损耗信息
     *
     * @param addLossesRuleDtoList 批量新增面料采购损耗信息
     * @return 批量新增面料采购损耗信息
     */
    Boolean batchAdd(List<LossesRuleAddDto> addLossesRuleDtoList);


    /**
     * 更新面料采购损耗信息
     *
     * @param modifyLossesRuleDto 更新面料采购损耗信息
     * @return 更新面料采购损耗信息
     */
    Boolean update(LossesRuleModifyDto modifyLossesRuleDto);


    /**
     * 删除面料采购损耗信息
     *
     * @param id 面料采购损耗Id
     * @return 删除面料采购损耗信息
     */
    Boolean delete(String id);


    /**
     * 根据面料采购损耗ID查询面料采购损耗信息
     *
     * @param id 面料采购损耗ID
     * @return 根据面料采购损耗ID查询面料采购损耗信息
     */
    LossesRule queryById(String id);


    /**
     * 根据条件查询面料采购损耗 信息
     *
     * @param queryLossesRuleDto 查询面料采购损耗dto
     * @return 面料采购损耗 信息
     */
    LossesRule queryByModel(LossesRuleQueryDto queryLossesRuleDto);


    /**
     * 查询面料采购损耗列表（不分页）
     *
     * @param queryLossesRuleDto 查询面料采购损耗dto
     * @return 面料采购损耗列表
     */
    List<LossesRule> queryList(LossesRuleQueryDto queryLossesRuleDto);


    /**
     * 分页查询面料采购损耗列表
     *
     * @param queryLossesRuleDto 查询面料采购损耗dto
     * @return 面料采购损耗列表
     */
    PageInfo<LossesRuleViewDto> queryLossesRulePage(LossesRuleQueryDto queryLossesRuleDto);

}
