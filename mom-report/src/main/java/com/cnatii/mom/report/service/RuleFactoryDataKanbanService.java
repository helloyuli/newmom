package com.cnatii.mom.report.service;

import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.report.dto.add.RuleFactoryDataKanbanAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleFactoryDataKanbanModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleFactoryDataKanbanQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleFactoryDataKanbanViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 工厂数据看板规则 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
public interface RuleFactoryDataKanbanService {

    /**
     * 查询大数据看板规则
     * @return
     */
    JSONArray queryRuleFactoryDataKanban();

    /**
     * 保存大数据看板规则
     * @param param
     * @return
     */
    Boolean save(String param);
}
