package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.TransferTimeRule;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.TransferTimeRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferTimeRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferTimeRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferTimeRuleViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 转款时间规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface TransferTimeRuleBiz extends IService<TransferTimeRule> {

    /**
     * 新增转款时间规则信息
     *
     * @param addTransferTimeRuleDto 新增转款时间规则信息
     * @return 新增转款时间规则信息
     */
    Boolean add(TransferTimeRuleAddDto addTransferTimeRuleDto);


    /**
     * 批量新增转款时间规则信息
     *
     * @param addTransferTimeRuleDtoList 批量新增转款时间规则信息
     * @return 批量新增转款时间规则信息
     */
    Boolean batchAdd(List<TransferTimeRuleAddDto> addTransferTimeRuleDtoList);


    /**
     * 更新转款时间规则信息
     *
     * @param modifyTransferTimeRuleDto 更新转款时间规则信息
     * @return 更新转款时间规则信息
     */
    Boolean update(TransferTimeRuleModifyDto modifyTransferTimeRuleDto);


    /**
     * 删除转款时间规则信息
     *
     * @param id 转款时间规则Id
     * @return 删除转款时间规则信息
     */
    Boolean delete(String id);


    /**
     * 根据转款时间规则ID查询转款时间规则信息
     *
     * @param id 转款时间规则ID
     * @return 根据转款时间规则ID查询转款时间规则信息
     */
    TransferTimeRule queryById(String id);


    /**
     * 根据条件查询转款时间规则 信息
     *
     * @param queryTransferTimeRuleDto 查询转款时间规则dto
     * @return 转款时间规则 信息
     */
    TransferTimeRule queryByModel(TransferTimeRuleQueryDto queryTransferTimeRuleDto);


    /**
     * 查询转款时间规则列表（不分页）
     *
     * @param queryTransferTimeRuleDto 查询转款时间规则dto
     * @return 转款时间规则列表
     */
    List<TransferTimeRule> queryList(TransferTimeRuleQueryDto queryTransferTimeRuleDto);


    /**
     * 分页查询转款时间规则列表
     *
     * @param queryTransferTimeRuleDto 查询转款时间规则dto
     * @return 转款时间规则列表
     */
    PageInfo<TransferTimeRuleViewDto> queryTransferTimeRulePage(TransferTimeRuleQueryDto queryTransferTimeRuleDto);

}
