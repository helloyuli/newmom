package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.WarehsRulesAddDto;
import com.cnatii.mom.common.hanger.dto.modify.WarehsRulesModifyDto;
import com.cnatii.mom.common.hanger.dto.query.WarehsRulesQueryDto;
import com.cnatii.mom.common.hanger.dto.view.WarehsRulesViewDto;
import com.cnatii.mom.hanger.biz.WarehsRulesBiz;
import com.cnatii.mom.hanger.entity.WarehsRules;
import com.cnatii.mom.hanger.service.WarehsRulesService;
import com.cnatii.mom.hanger.vo.output.RulesGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 入库规则 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Service
public class WarehsRulesServiceImpl implements WarehsRulesService {
    private final WarehsRulesBiz biz;

    public WarehsRulesServiceImpl(WarehsRulesBiz biz) {
        this.biz = biz;
    }

    //编辑框规则复选框请求
    @Override
    public List<RulesGetVo> queryList(WarehsRulesQueryDto queryWarehsRulesDto) {
        List<WarehsRules> warehsRules = biz.queryList(queryWarehsRulesDto);
        if (CollUtil.isEmpty(warehsRules)) {
            return null;
        }else {
            return this.rulesGetVos(warehsRules.get(0));
        }
    }
    //入库规则编辑
    @Override
    public Boolean update(WarehsRulesModifyDto modifyDto) {
        if (Objects.isNull(modifyDto.getRulesCode())) {
            throw new InaException("入库规则编码为空");
        }
        if (Objects.isNull(modifyDto.getRulesName())) {
            throw new InaException("入库规则名称为空");
        }
        if (CollUtil.isEmpty(modifyDto.getRulesGroups())){
            throw new InaException("设置规则内容 不能为空");
        }
        //获取当前入库规则数据
        List<WarehsRules> warehsRules = biz.queryList(WarehsRulesQueryDto.builder().id(modifyDto.getId()).build());
        //获取入库规则标识集合
        List<RulesGetVo> rulesGetVos = this.rulesGetVos(warehsRules.get(0));
        String rulesGroup = modifyDto.getRulesGroups().stream().collect(Collectors.joining(","));
        String rulesGroupName = rulesGetVos.stream().filter(rulesGetVo -> rulesGroup.contains(rulesGetVo.getId()))
                .map(RulesGetVo::getName).collect(Collectors.joining("/"));
        modifyDto.setRulesGroup(rulesGroup);
        modifyDto.setRulesGroupName(rulesGroupName);
        return biz.update(modifyDto);
    }

    /**
     * 入库规则查询逻辑处理
     * @param queryWarehsRulesDto
     * @return
     */
    @Override
    public PageInfo<WarehsRulesViewDto> queryWarehsRulesPage(WarehsRulesQueryDto queryWarehsRulesDto) {
        PageInfo<WarehsRulesViewDto> warehsRulesViewDtos = biz.queryWarehsRulesPage(queryWarehsRulesDto);

        if (warehsRulesViewDtos == null) {
           return null;
        }

        for (WarehsRulesViewDto warehsRulesViewDto : warehsRulesViewDtos.getList()) {
            if (StrUtil.isNotBlank(warehsRulesViewDto.getRulesGroup())){
                List<String> rulesGroups = Arrays.stream(warehsRulesViewDto.getRulesGroup().split(",")).toList();
                warehsRulesViewDto.setRulesGroups(rulesGroups);
            }
        }
        return warehsRulesViewDtos;
    }


    private List<RulesGetVo> rulesGetVos(WarehsRules warehsRules) {
        List<RulesGetVo> rulesGetVos = new ArrayList<>();
        String[] val = new String[]{warehsRules.getRulesCountry(),warehsRules.getRulesStyle(),warehsRules.getRulesArticle(),warehsRules.getSingleFlowMeasures(),warehsRules.getRulesLineField()};
        String[] name = new String[]{warehsRules.getRulesCountryName(),warehsRules.getRulesStyleName(),warehsRules.getRulesArticleName(),warehsRules.getSingleFlowMeasuresName(),warehsRules.getRulesLineName()};
        for (int i = 0; i < name.length; i++) {
            RulesGetVo rulesGetVo = new RulesGetVo();
            rulesGetVo.setId(val[i]);
            rulesGetVo.setName(name[i]);
            rulesGetVos.add(rulesGetVo);
        }
        return rulesGetVos;
    }
}
