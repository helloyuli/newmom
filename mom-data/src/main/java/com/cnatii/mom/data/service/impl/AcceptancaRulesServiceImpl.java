package com.cnatii.mom.data.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.AcceptancaRulesAddDto;
import com.cnatii.mom.common.data.dto.modify.AcceptancaRulesModifyDto;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.cnatii.mom.data.biz.AcceptancaRulesBiz;
import com.cnatii.mom.data.biz.UnitBiz;
import com.cnatii.mom.data.entity.AcceptancaRules;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.mapper.AcceptancaRulesMapper;
import com.cnatii.mom.data.service.AcceptancaRulesService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 仓储允收规则 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@Service
public class AcceptancaRulesServiceImpl implements AcceptancaRulesService {

    @Resource
    private AcceptancaRulesBiz biz;

    @Resource
    private UnitBiz unitBiz;


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/05 16:59:24
     */
    @Override
    public Boolean add(AcceptancaRulesAddDto addDto) {

        // 统一校验
        publicVerification(addDto,null);

        if (!Objects.isNull(addDto.getUnitId())){
            Unit unit = unitBiz.queryById(addDto.getUnitId());
            if (!Objects.isNull(unit)){
                addDto.setUnitName(unit.getName());
            }
        }
        return biz.add(addDto);
    }

    /**
     * 公共验证
     *
     * @param addDto 添加dto
     * @author lifuhao
     * @date 2024/07/05 17:19:31
     */
    private void publicVerification(AcceptancaRulesAddDto addDto,String updateId) {
        checkParam(addDto);

        List<AcceptancaRules> acceptancaRules = biz.queryList(AcceptancaRulesQueryDto.builder().materialId(addDto.getMaterialId()).unitId(addDto.getUnitId()).neId(updateId).build());

        if (Boolean.TRUE.equals(addDto.getEnebleFlag())) {
            for (AcceptancaRules acceptancaRule : acceptancaRules) {
                checkOrderQuantityLt(addDto, acceptancaRule);
                checkOrderQuantityGt(addDto, acceptancaRule);
                checkRepeat(addDto, acceptancaRule);
            }
        }
    }

    /**
     * 检查重复
     *
     * @param addDto         添加dto
     * @param acceptancaRule 接受规则
     */
    private void checkRepeat(AcceptancaRulesAddDto addDto, AcceptancaRules acceptancaRule) {
        if ((addDto.getOrderQuantityGeEt()!=null&& addDto.getOrderQuantityLt()!=null)
        &&(acceptancaRule.getOrderQuantityGeEt()!=null|| acceptancaRule.getOrderQuantityLt()!=null)){
            if (acceptancaRule.getOrderQuantityLt().compareTo(addDto.getOrderQuantityGeEt())>0 &&
                    acceptancaRule.getOrderQuantityGeEt().compareTo(addDto.getOrderQuantityLt())<0){
                throw new ServiceException("当前同单位订单范围有重叠，请修改后再操作!!!");
            }
        }
    }

    /**
     * 检查订单数量gt
     *
     * @param addDto         添加dto
     * @param acceptancaRule 接受规则
     */
    private void checkOrderQuantityGt(AcceptancaRulesAddDto addDto, AcceptancaRules acceptancaRule) {
        if (addDto.getOrderQuantityGeEt()==null&& addDto.getOrderQuantityLt()!=null
        && acceptancaRule.getOrderQuantityGeEt()!=null){
            if (acceptancaRule.getOrderQuantityGeEt().compareTo(addDto.getOrderQuantityLt()) < 0){
                throw new ServiceException("当前同单位订单范围有重叠，请修改后再操作!!!");
            }
        }
    }

    /**
     * 检查订单数量lt
     *
     * @param addDto         添加dto
     * @param acceptancaRule 接受规则
     */
    private void checkOrderQuantityLt(AcceptancaRulesAddDto addDto, AcceptancaRules acceptancaRule) {
        if (addDto.getOrderQuantityGeEt()!=null&& addDto.getOrderQuantityLt()==null
        && acceptancaRule.getOrderQuantityLt()!=null){
            if (acceptancaRule.getOrderQuantityLt().compareTo(addDto.getOrderQuantityGeEt()) > 0){
                throw new ServiceException("当前同单位订单范围有重叠，请修改后再操作!!!");
            }
        }
    }

    /**
     * 检查参数
     *
     * @param addDto 添加dto
     */
    private void checkParam(AcceptancaRulesAddDto addDto) {
        if (Objects.isNull(addDto.getOrderQuantityGeEt()) && Objects.isNull(addDto.getOrderQuantityLt())) {
            throw new ServiceException("请至少设置一个订单数量范围！");
        }

        if (Objects.isNull(addDto.getFixedValue()) && Objects.isNull(addDto.getReceivingRange())) {
            throw new ServiceException("请至少设置一个接收规则！");
        }

        if (!Objects.isNull(addDto.getFixedValue()) && !Objects.isNull(addDto.getReceivingRange())) {
            throw new ServiceException("固定值和接收范围不能同时设置！");
        }
        if (!Objects.isNull(addDto.getOrderQuantityGeEt()) && !Objects.isNull(addDto.getOrderQuantityLt())) {

            if (addDto.getOrderQuantityGeEt().compareTo(addDto.getOrderQuantityLt()) >= 0){
                throw new ServiceException("大于数量不能大于等于小于数量 订单数量范围设置错误！");
            }

        }
    }

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/05 17:17:38
     */
    @Override
    public Boolean update(AcceptancaRulesModifyDto modifyDto) {
        publicVerification(AcceptancaRulesMapper.INSTANCE.modifyDto2Dto(modifyDto),modifyDto.getId());
        if (!Objects.isNull(modifyDto.getUnitId())){
            Unit unit = unitBiz.queryById(modifyDto.getUnitId());
            if (!Objects.isNull(unit)){
                modifyDto.setUnitName(unit.getName());
            }
        }
        UpdateWrapper<AcceptancaRules> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", modifyDto.getId());
        updateWrapper.set("order_quantity_ge_et", modifyDto.getOrderQuantityGeEt());
        updateWrapper.set("order_quantity_lt", modifyDto.getOrderQuantityLt());
        updateWrapper.set("fixed_value", modifyDto.getFixedValue());
        updateWrapper.set("receiving_range", modifyDto.getReceivingRange());
        updateWrapper.set("not_more_than", modifyDto.getNotMoreThan());
        updateWrapper.set("eneble_flag", modifyDto.getEnebleFlag());
        updateWrapper.set("unit_id", modifyDto.getUnitId());
        updateWrapper.set("unit_name", modifyDto.getUnitName());
        return biz.update(updateWrapper);
    }

    /**
     * 查询允收规则 列表分页
     *
     * @param queryAcceptancaRulesDto 查询允收规则dto
     * @return {@link PageInfo }<{@link AcceptancaRulesViewDto }>
     * @author lifuhao
     * @date 2024/07/05 17:28:38
     */
    @Override
    public PageInfo<AcceptancaRulesViewDto> queryAcceptancaRulesPage(AcceptancaRulesQueryDto queryAcceptancaRulesDto) {


        if (CollUtil.isEmpty(queryAcceptancaRulesDto.getCategoryList())){
            throw new ServiceException("物料分类id为空 参数有误 请联系管理员！");
        }
        // getCategoryList 为物料分类层级集合 最后一个元素为当前物料类别id
        List<String> categoryList = queryAcceptancaRulesDto.getCategoryList();
        String meterialId = categoryList.get(categoryList.size() - 1);


        PageInfo<AcceptancaRulesViewDto> acceptancaRulesViewDtoPageInfo = biz.queryAcceptancaRulesPage(queryAcceptancaRulesDto.setMaterialId(meterialId));
        if (acceptancaRulesViewDtoPageInfo == null){
            return null;
        }



        List<AcceptancaRulesViewDto> acceptancaRulesViewDtoList = acceptancaRulesViewDtoPageInfo.getList();

        // 查询单位键值对
        List<String> unitIdList = acceptancaRulesViewDtoList.stream().map(AcceptancaRulesViewDto::getUnitId).distinct().collect(Collectors.toList());
        List<Unit> units = unitBiz.queryList(DataUnitQueryDto.builder().idList(unitIdList).build());
        Map<String, String> unitNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(units)){
            unitNameMap = units.stream().collect(Collectors.toMap(Unit::getId, Unit::getName));
        }


        for (AcceptancaRulesViewDto acceptancaRulesViewDto : acceptancaRulesViewDtoList) {
            acceptancaRulesViewDto.setOrderQuantityCombination(acceptancaRulesViewDto.getOrderQuantityGeEt()!=null?
                    acceptancaRulesViewDto.getOrderQuantityGeEt().toString():""+ "<=x<" +
                    acceptancaRulesViewDto.getOrderQuantityLt()!=null?acceptancaRulesViewDto.getOrderQuantityLt().toString():"");

            StringBuilder sbf = new StringBuilder();
            if (acceptancaRulesViewDto.getFixedValue()!=null){
                sbf.append("固定值：").append(acceptancaRulesViewDto.getFixedValue());
            }
            if (acceptancaRulesViewDto.getReceivingRange()!=null){
                sbf.append("接收范围：").append(acceptancaRulesViewDto.getReceivingRange()+"%");
            }
            if (acceptancaRulesViewDto.getNotMoreThan()!=null){
                sbf.append("不超过：").append(acceptancaRulesViewDto.getNotMoreThan());
            }
            acceptancaRulesViewDto.setReceivingRulesCombination(sbf.toString());

            if (unitNameMap.containsKey(acceptancaRulesViewDto.getUnitId())){
                acceptancaRulesViewDto.setUnitName(unitNameMap.get(acceptancaRulesViewDto.getUnitId()));
            }

            StringBuilder orderQuantitySbf = new StringBuilder();
            if (acceptancaRulesViewDto.getOrderQuantityGeEt()!=null){
                orderQuantitySbf.append(acceptancaRulesViewDto.getOrderQuantityGeEt());
                orderQuantitySbf.append("<=X");
            }
            if (acceptancaRulesViewDto.getOrderQuantityLt()!=null){
                orderQuantitySbf.append("<");
                orderQuantitySbf.append(acceptancaRulesViewDto.getOrderQuantityLt());
            }
            acceptancaRulesViewDto.setOrderQuantity(orderQuantitySbf.toString());

        }

        return acceptancaRulesViewDtoPageInfo;
    }

    /**
     * 复制规则
     *
     * @param addDto 添加dto
     * @return boolean
     * @author lifuhao
     * @date 2024/07/05 18:30:44
     */
    @Override
    public boolean copyRules(AcceptancaRulesAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getCopyMaterialIdList())){
            throw new ServiceException("请选择需要复制的面料");
        }

        List<AcceptancaRules> acceptancaRules = biz.queryList(AcceptancaRulesQueryDto.builder().materialId(addDto.getMaterialId()).build());
        if (CollUtil.isEmpty(acceptancaRules)){
            throw new ServiceException("当前面料没有任何规则，无法复制");
        }

        List<AcceptancaRulesAddDto> addAcceptancaRulesDtoList = new ArrayList<>();
        for (String copyMaterialId : addDto.getCopyMaterialIdList()) {
            for (AcceptancaRules acceptancaRule : acceptancaRules) {
                if(acceptancaRule.getMaterialId().equals(copyMaterialId)){
                    continue;
                }
                AcceptancaRulesAddDto acceptancaRulesAddDto = new AcceptancaRulesAddDto();
                BeanUtils.copyProperties(acceptancaRule, acceptancaRulesAddDto);
                acceptancaRulesAddDto.setMaterialId(copyMaterialId);
                acceptancaRulesAddDto.setCreateName(null);
                acceptancaRulesAddDto.setCreator(null);
                acceptancaRulesAddDto.setUpdateName(null);
                acceptancaRulesAddDto.setUpdater(null);
                acceptancaRulesAddDto.setUpdateTime(null);
                addAcceptancaRulesDtoList.add(acceptancaRulesAddDto);
            }
        }
        return biz.batchAdd(addAcceptancaRulesDtoList);
    }
}
