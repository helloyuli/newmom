package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.WarehsRulesAddDto;
import com.cnatii.mom.common.hanger.dto.modify.WarehsRulesModifyDto;
import com.cnatii.mom.common.hanger.dto.query.WarehsRulesQueryDto;
import com.cnatii.mom.common.hanger.dto.view.WarehsRulesViewDto;
import com.cnatii.mom.hanger.entity.WarehsRules;
import com.cnatii.mom.hanger.vo.output.RulesGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 入库规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
public interface WarehsRulesService {

    List<RulesGetVo> queryList(WarehsRulesQueryDto queryWarehsRulesDto);

    Boolean update(WarehsRulesModifyDto modifyDto);

    PageInfo<WarehsRulesViewDto> queryWarehsRulesPage(WarehsRulesQueryDto queryWarehsRulesDto);
}
