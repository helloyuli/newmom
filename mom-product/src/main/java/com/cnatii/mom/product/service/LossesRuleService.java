package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.LossesRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.LossesRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.LossesRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.LossesRuleViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 面料采购损耗 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
public interface LossesRuleService {

    /**
     * 采购损耗规则新增逻辑处理
     * @param addDto
     * @return
     */
    Boolean add(LossesRuleAddDto addDto);

    /**
     * 采购损耗规则修改逻辑处理
     * @param modifyDto
     * @return
     */
    Boolean update(LossesRuleModifyDto modifyDto);

    /**
     * 采购损耗规则查询逻辑处理
     * @param queryLossesRuleDto
     * @return
     */
    PageInfo<LossesRuleViewDto> queryLossesRulePage(LossesRuleQueryDto queryLossesRuleDto);


    /**
     * 采购损耗规则列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LossesRuleViewDto}>
     */
    List<LossesRuleViewDto> queryList(LossesRuleQueryDto queryDto);
}
