package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.PriorityRuleEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.SchedulingWeightAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingWeightModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingWeightQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.SchedulingWeightBiz;
import com.cnatii.mom.product.entity.SchedulingWeight;
import com.cnatii.mom.product.mapper.SchedulingWeightMapper;
import com.cnatii.mom.product.service.SchedulingWeightService;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <p>
 * 预排产权重 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class SchedulingWeightServiceImpl implements SchedulingWeightService {

    @Resource
    private SchedulingWeightBiz biz;

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:36:48
     */
    @Override
    public Boolean add(SchedulingWeightAddDto addDto) {
        return biz.add(addDto);
    }

    /**
     * 批处理更新
     *
     * @param modifyDtos 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:43:53
     */
    @Override
    public Boolean batchUpdate(List<SchedulingWeightModifyDto> modifyDtos) {

        if (CollUtil.isEmpty(modifyDtos)){
            return false;
        }
        modifyDtos.forEach(modifyDto -> {
            modifyDto.setTenantId(TenantEnum.CHANGTING.getCode());
        });

        List<Integer> rules = modifyDtos.stream().map(SchedulingWeightModifyDto::getPriorityRule).collect(Collectors.toList());
        Set<Integer> priorityRules = new HashSet<>(rules);
        if (priorityRules.size() != rules.size()){
            throw new ServiceException("权重规则不能重复");
        }

        List<SchedulingWeight> schedulingWeightsOld = biz.queryList(SchedulingWeightQueryDto.builder().build());

        List<String> weightnewIds = modifyDtos.stream().map(SchedulingWeightModifyDto::getId).collect(Collectors.toList());

        List<SchedulingWeight> schedulingWeightListDelete = schedulingWeightsOld
                .stream().filter(schedulingWeight -> !weightnewIds.contains(schedulingWeight.getId())).collect(Collectors.toList());

        if (CollUtil.isNotEmpty(schedulingWeightListDelete)){
           biz.batchdelete(schedulingWeightListDelete.stream().map(SchedulingWeight::getId).collect(Collectors.toList()));
        }

        List<SchedulingWeightModifyDto> schedulingWeightModifyDtosUpdate = modifyDtos.stream().filter(modifyDto -> StrUtil.isNotEmpty(modifyDto.getId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(schedulingWeightModifyDtosUpdate)){
            biz.updateBatchById(SchedulingWeightMapper.INSTANCE.modifyDtoList2EntityList(schedulingWeightModifyDtosUpdate));
        }

        List<SchedulingWeightModifyDto> schedulingWeightModifyDtosAdd = modifyDtos.stream().filter(modifyDto -> StrUtil.isEmpty(modifyDto.getId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(schedulingWeightModifyDtosAdd)){
            biz.batchAdd(SchedulingWeightMapper.INSTANCE.modifyDtoList2DtoList(schedulingWeightModifyDtosAdd));
        }

        return Boolean.TRUE;
    }

    /**
     * 获取优先级规则
     *
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/05/31 11:06:39
     */
    @Override
    public Object getPriorityRule() {

        ObjectNode tableConfig = JsonUtils.createJson();

        //拼接表头
        ArrayNode columns = JsonUtils.createArrayJson();

        ObjectNode columnslineObj  = JsonUtils.createJson();
        columnslineObj.put("dataIndex","priorityRule");
        columnslineObj.put("title","优先规则");
        columnslineObj.put("valueType","select");

        ObjectNode optionsObj  = JsonUtils.createJson();
        ArrayNode optionsArr = JsonUtils.createArrayJson();
        PriorityRuleEnum[] values = PriorityRuleEnum.values();
        for (PriorityRuleEnum value : values) {
            ObjectNode optionsValue = JsonUtils.createJson();
            optionsValue.put("code",value.getCode());
            optionsValue.put("name",value.getName());
            optionsArr.add(optionsValue);
        }
        optionsObj.putPOJO("options",optionsArr);
        columnslineObj.put("fieldProps",optionsObj);
        columns.add(columnslineObj);

        tableConfig.putPOJO("columns", columns);
        tableConfig.put("isHidePagination",true);
        tableConfig.put("isHideOperation",false);
        tableConfig.put("isShowIndex",true);
        tableConfig.put("rowKey","id");

        ObjectNode rootObj = JsonUtils.createJson();
        rootObj.putPOJO("tableConfig", tableConfig);

        return rootObj;
    }

    /**
     * 查询列表
     *
     * @param querySchedulingWeightDto 查询调度权重dto
     * @return {@link List }<{@link SchedulingWeight }>
     * @author lifuhao
     * @date 2024/06/03 10:45:13
     */
    @Override
    public List<SchedulingWeight> queryList(SchedulingWeightQueryDto querySchedulingWeightDto) {
        List<SchedulingWeight> schedulingWeights = biz.queryList(SchedulingWeightQueryDto.builder().build());
        return schedulingWeights.stream().sorted(Comparator.comparing(SchedulingWeight::getSort)).collect(Collectors.toList());
    }
}
