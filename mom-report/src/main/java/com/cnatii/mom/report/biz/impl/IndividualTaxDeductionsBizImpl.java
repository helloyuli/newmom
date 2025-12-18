package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.IndividualTaxDeductionsAddDto;
import com.cnatii.mom.common.report.dto.modify.IndividualTaxDeductionsModifyDto;
import com.cnatii.mom.common.report.dto.query.IndividualTaxDeductionsQueryDto;
import com.cnatii.mom.common.report.dto.view.IndividualTaxDeductionsViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.IndividualTaxDeductionsBiz;
import com.cnatii.mom.report.dao.IndividualTaxDeductionsDao;
import com.cnatii.mom.report.entity.IndividualTaxDeductions;
import com.cnatii.mom.report.mapper.IndividualTaxDeductionsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 个税附加专项扣除表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class IndividualTaxDeductionsBizImpl extends ServiceImpl<IndividualTaxDeductionsDao, IndividualTaxDeductions> implements IndividualTaxDeductionsBiz {

    private final IndividualTaxDeductionsDao dao;

    @Autowired(required = false)
    public IndividualTaxDeductionsBizImpl(IndividualTaxDeductionsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增个税附加专项扣除表信息
     *
     * @param addIndividualTaxDeductionsDto 新增个税附加专项扣除表信息
     * @return 新增个税附加专项扣除表信息
     */
    @Override
    public Boolean add(IndividualTaxDeductionsAddDto addIndividualTaxDeductionsDto) {
        IndividualTaxDeductions info = IndividualTaxDeductionsMapper.INSTANCE.addDto2Entity(addIndividualTaxDeductionsDto);
        if (addIndividualTaxDeductionsDto.getIsAutoFillSpecial() != null && addIndividualTaxDeductionsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addIndividualTaxDeductionsDto.getIsAutoFill() != null && addIndividualTaxDeductionsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setName(StringUtils.defaultString(info.getName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增个税附加专项扣除表信息
     *
     * @param addIndividualTaxDeductionsDtoList 批量新增个税附加专项扣除表信息
     * @return 批量新增个税附加专项扣除表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<IndividualTaxDeductionsAddDto> addIndividualTaxDeductionsDtoList) {
        List<IndividualTaxDeductions> infoList = IndividualTaxDeductionsMapper.INSTANCE.addDtoList2Entity(addIndividualTaxDeductionsDtoList);
        if (addIndividualTaxDeductionsDtoList.get(0).getIsAutoFill() != null && addIndividualTaxDeductionsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addIndividualTaxDeductionsDtoList.get(0).getIsAutoFillSpecial() != null && addIndividualTaxDeductionsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (IndividualTaxDeductions info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setName(StringUtils.defaultString(info.getName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新个税附加专项扣除表信息
     *
     * @param modifyIndividualTaxDeductionsDto 更新个税附加专项扣除表信息
     * @return 更新个税附加专项扣除表信息
     */
    @Override
    public Boolean update(IndividualTaxDeductionsModifyDto modifyIndividualTaxDeductionsDto) {
        IndividualTaxDeductions info = IndividualTaxDeductionsMapper.INSTANCE.modifyDto2Entity(modifyIndividualTaxDeductionsDto);
        if (modifyIndividualTaxDeductionsDto.getIsAutoFillSpecial() != null && modifyIndividualTaxDeductionsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyIndividualTaxDeductionsDto.getIsAutoFill() != null && modifyIndividualTaxDeductionsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<IndividualTaxDeductions> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(IndividualTaxDeductions::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除个税附加专项扣除表信息
     *
     * @param id 个税附加专项扣除表Id
     * @return 删除个税附加专项扣除表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<IndividualTaxDeductions> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(IndividualTaxDeductions::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询个税附加专项扣除表 信息
     *
     * @param queryIndividualTaxDeductionsDto 查询个税附加专项扣除表dto
     * @return 个税附加专项扣除表 信息
     */
    @Override
    public IndividualTaxDeductions queryByModel(IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto) {
        QueryWrapper<IndividualTaxDeductions> queryWrapper = buildQueryWrapper(queryIndividualTaxDeductionsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据个税附加专项扣除表ID查询个税附加专项扣除表信息
     *
     * @param id 个税附加专项扣除表ID
     * @return 根据个税附加专项扣除表ID查询个税附加专项扣除表信息
     */
    @Override
    public IndividualTaxDeductions queryById(String id) {
        QueryWrapper<IndividualTaxDeductions> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(IndividualTaxDeductions::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询个税附加专项扣除表列表（不分页）
     *
     * @param queryIndividualTaxDeductionsDto 查询个税附加专项扣除表dto
     * @return 个税附加专项扣除表列表
     */
    @Override
    public List<IndividualTaxDeductions> queryList(IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto) {

        // 1、查询个税附加专项扣除表列表信息
        return dao.selectList(buildQueryWrapper(queryIndividualTaxDeductionsDto));
    }


    /**
     * 分页查询个税附加专项扣除表列表
     *
     * @param queryIndividualTaxDeductionsDto 查询个税附加专项扣除表dto
     * @return 个税附加专项扣除表列表
     */
    @Override
    public PageInfo<IndividualTaxDeductionsViewDto> queryIndividualTaxDeductionsPage(IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto) {
        if (queryIndividualTaxDeductionsDto.getIndex() != null && queryIndividualTaxDeductionsDto.getSize() != null) {
            PageHelper.startPage(queryIndividualTaxDeductionsDto.getIndex(), queryIndividualTaxDeductionsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询个税附加专项扣除表列表信息
        List<IndividualTaxDeductions> infoList = dao.selectList(buildQueryWrapper(queryIndividualTaxDeductionsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<IndividualTaxDeductions> srcPageInfo = new PageInfo<>(infoList);

        return IndividualTaxDeductionsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<IndividualTaxDeductions> buildQueryWrapper(IndividualTaxDeductionsQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
