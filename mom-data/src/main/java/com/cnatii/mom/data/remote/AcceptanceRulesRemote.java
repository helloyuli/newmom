package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.data.biz.AcceptancaRulesBiz;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.entity.AcceptancaRules;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.mapper.AcceptancaRulesMapper;
import com.cnatii.mom.data.mapper.WorkshopMapper;
import com.cnatii.mom.data.vo.output.AcceptancaRulesGetVo;
import com.cnatii.mom.data.vo.query.AcceptancaRulesQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 仓储允收规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@RestController
@RequestMapping(value = "/remote/data_acceptanca_rules")
public class AcceptanceRulesRemote {

    @Resource
    private AcceptancaRulesBiz biz;

    /**
     * 查询仓储允收规则列表（不分页）
     *
     * @param queryAcceptancaRulesVo 查询仓储允收规则vo
     * @return 仓储允收规则列表
     */
    @PostMapping("/queryList")
    public List<AcceptancaRulesViewDto> queryList(@RequestBody AcceptancaRulesQueryDto queryAcceptancaRulesVo) {
        //2、查询处理
        List<AcceptancaRules> viewDtoList = biz.queryList(queryAcceptancaRulesVo);

        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }
        return AcceptancaRulesMapper.INSTANCE.entityList2ViewDtoList(viewDtoList);
    }

}
