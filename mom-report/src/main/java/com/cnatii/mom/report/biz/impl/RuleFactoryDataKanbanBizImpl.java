package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.RuleFactoryDataKanbanAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleFactoryDataKanbanModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleFactoryDataKanbanQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleFactoryDataKanbanViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.RuleFactoryDataKanbanBiz;
import com.cnatii.mom.report.dao.RuleFactoryDataKanbanDao;
import com.cnatii.mom.report.entity.RuleFactoryDataKanban;
import com.cnatii.mom.report.mapper.RuleFactoryDataKanbanMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工厂数据看板规则 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@Service
public class RuleFactoryDataKanbanBizImpl extends ServiceImpl<RuleFactoryDataKanbanDao, RuleFactoryDataKanban> implements RuleFactoryDataKanbanBiz {

    private final RuleFactoryDataKanbanDao dao;

    @Autowired(required = false)
    public RuleFactoryDataKanbanBizImpl(RuleFactoryDataKanbanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工厂数据看板规则信息
     *
     * @param addRuleFactoryDataKanbanDto 新增工厂数据看板规则信息
     * @return 新增工厂数据看板规则信息
     */
    @Override
    public Boolean add(RuleFactoryDataKanbanAddDto addRuleFactoryDataKanbanDto) {
        RuleFactoryDataKanban info = RuleFactoryDataKanbanMapper.INSTANCE.addDto2Entity(addRuleFactoryDataKanbanDto);
        if (addRuleFactoryDataKanbanDto.getIsAutoFillSpecial() != null && addRuleFactoryDataKanbanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRuleFactoryDataKanbanDto.getIsAutoFill() != null && addRuleFactoryDataKanbanDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setTypeConfigure(StringUtils.defaultString(info.getTypeConfigure()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工厂数据看板规则信息
     *
     * @param addRuleFactoryDataKanbanDtoList 批量新增工厂数据看板规则信息
     * @return 批量新增工厂数据看板规则信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RuleFactoryDataKanbanAddDto> addRuleFactoryDataKanbanDtoList) {
        List<RuleFactoryDataKanban> infoList = RuleFactoryDataKanbanMapper.INSTANCE.addDtoList2Entity(addRuleFactoryDataKanbanDtoList);
        if (addRuleFactoryDataKanbanDtoList.get(0).getIsAutoFill() != null && addRuleFactoryDataKanbanDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addRuleFactoryDataKanbanDtoList.get(0).getIsAutoFillSpecial() != null && addRuleFactoryDataKanbanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (RuleFactoryDataKanban info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setTypeConfigure(StringUtils.defaultString(info.getTypeConfigure()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工厂数据看板规则信息
     *
     * @param modifyRuleFactoryDataKanbanDto 更新工厂数据看板规则信息
     * @return 更新工厂数据看板规则信息
     */
    @Override
    public Boolean update(RuleFactoryDataKanbanModifyDto modifyRuleFactoryDataKanbanDto) {
        RuleFactoryDataKanban info = RuleFactoryDataKanbanMapper.INSTANCE.modifyDto2Entity(modifyRuleFactoryDataKanbanDto);
        if (modifyRuleFactoryDataKanbanDto.getIsAutoFillSpecial() != null && modifyRuleFactoryDataKanbanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRuleFactoryDataKanbanDto.getIsAutoFill() != null && modifyRuleFactoryDataKanbanDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RuleFactoryDataKanban> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RuleFactoryDataKanban::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工厂数据看板规则信息
     *
     * @param id 工厂数据看板规则Id
     * @return 删除工厂数据看板规则信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RuleFactoryDataKanban> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RuleFactoryDataKanban::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工厂数据看板规则 信息
     *
     * @param queryRuleFactoryDataKanbanDto 查询工厂数据看板规则dto
     * @return 工厂数据看板规则 信息
     */
    @Override
    public RuleFactoryDataKanban queryByModel(RuleFactoryDataKanbanQueryDto queryRuleFactoryDataKanbanDto) {
        QueryWrapper<RuleFactoryDataKanban> queryWrapper = buildQueryWrapper(queryRuleFactoryDataKanbanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工厂数据看板规则ID查询工厂数据看板规则信息
     *
     * @param id 工厂数据看板规则ID
     * @return 根据工厂数据看板规则ID查询工厂数据看板规则信息
     */
    @Override
    public RuleFactoryDataKanban queryById(String id) {
        QueryWrapper<RuleFactoryDataKanban> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RuleFactoryDataKanban::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工厂数据看板规则列表（不分页）
     *
     * @param queryRuleFactoryDataKanbanDto 查询工厂数据看板规则dto
     * @return 工厂数据看板规则列表
     */
    @Override
    public List<RuleFactoryDataKanban> queryList(RuleFactoryDataKanbanQueryDto queryRuleFactoryDataKanbanDto) {

        // 1、查询工厂数据看板规则列表信息
        return dao.selectList(buildQueryWrapper(queryRuleFactoryDataKanbanDto));
    }


    /**
     * 分页查询工厂数据看板规则列表
     *
     * @param queryRuleFactoryDataKanbanDto 查询工厂数据看板规则dto
     * @return 工厂数据看板规则列表
     */
    @Override
    public PageInfo<RuleFactoryDataKanbanViewDto> queryRuleFactoryDataKanbanPage(RuleFactoryDataKanbanQueryDto queryRuleFactoryDataKanbanDto) {
        if (queryRuleFactoryDataKanbanDto.getIndex() != null && queryRuleFactoryDataKanbanDto.getSize() != null) {
            PageHelper.startPage(queryRuleFactoryDataKanbanDto.getIndex(), queryRuleFactoryDataKanbanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工厂数据看板规则列表信息
        List<RuleFactoryDataKanban> infoList = dao.selectList(buildQueryWrapper(queryRuleFactoryDataKanbanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RuleFactoryDataKanban> srcPageInfo = new PageInfo<>(infoList);

        return RuleFactoryDataKanbanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<RuleFactoryDataKanban> buildQueryWrapper(RuleFactoryDataKanbanQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
