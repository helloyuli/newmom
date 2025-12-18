package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.OutsidePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.OutsidePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.OutsidePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.OutsidePriceMaintainViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.OutsidePriceMaintainBiz;
import com.cnatii.mom.report.dao.OutsidePriceMaintainDao;
import com.cnatii.mom.report.entity.OutsidePriceMaintain;
import com.cnatii.mom.report.mapper.OutsidePriceMaintainMapper;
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
 * 线外工序单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class OutsidePriceMaintainBizImpl extends ServiceImpl<OutsidePriceMaintainDao, OutsidePriceMaintain> implements OutsidePriceMaintainBiz {

    private final OutsidePriceMaintainDao dao;

    @Autowired(required = false)
    public OutsidePriceMaintainBizImpl(OutsidePriceMaintainDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线外工序单价维护表信息
     *
     * @param addOutsidePriceMaintainDto 新增线外工序单价维护表信息
     * @return 新增线外工序单价维护表信息
     */
    @Override
    public Boolean add(OutsidePriceMaintainAddDto addOutsidePriceMaintainDto) {
        OutsidePriceMaintain info = OutsidePriceMaintainMapper.INSTANCE.addDto2Entity(addOutsidePriceMaintainDto);
        if (addOutsidePriceMaintainDto.getIsAutoFillSpecial() != null && addOutsidePriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOutsidePriceMaintainDto.getIsAutoFill() != null && addOutsidePriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setWorkshopMemo(StringUtils.defaultString(info.getWorkshopMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线外工序单价维护表信息
     *
     * @param addOutsidePriceMaintainDtoList 批量新增线外工序单价维护表信息
     * @return 批量新增线外工序单价维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OutsidePriceMaintainAddDto> addOutsidePriceMaintainDtoList) {
        List<OutsidePriceMaintain> infoList = OutsidePriceMaintainMapper.INSTANCE.addDtoList2Entity(addOutsidePriceMaintainDtoList);
        if (addOutsidePriceMaintainDtoList.get(0).getIsAutoFill() != null && addOutsidePriceMaintainDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addOutsidePriceMaintainDtoList.get(0).getIsAutoFillSpecial() != null && addOutsidePriceMaintainDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (OutsidePriceMaintain info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setWorkshopMemo(StringUtils.defaultString(info.getWorkshopMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线外工序单价维护表信息
     *
     * @param modifyOutsidePriceMaintainDto 更新线外工序单价维护表信息
     * @return 更新线外工序单价维护表信息
     */
    @Override
    public Boolean update(OutsidePriceMaintainModifyDto modifyOutsidePriceMaintainDto) {
        OutsidePriceMaintain info = OutsidePriceMaintainMapper.INSTANCE.modifyDto2Entity(modifyOutsidePriceMaintainDto);
        if (modifyOutsidePriceMaintainDto.getIsAutoFillSpecial() != null && modifyOutsidePriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOutsidePriceMaintainDto.getIsAutoFill() != null && modifyOutsidePriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OutsidePriceMaintain> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OutsidePriceMaintain::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线外工序单价维护表信息
     *
     * @param id 线外工序单价维护表Id
     * @return 删除线外工序单价维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OutsidePriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutsidePriceMaintain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线外工序单价维护表 信息
     *
     * @param queryOutsidePriceMaintainDto 查询线外工序单价维护表dto
     * @return 线外工序单价维护表 信息
     */
    @Override
    public OutsidePriceMaintain queryByModel(OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto) {
        QueryWrapper<OutsidePriceMaintain> queryWrapper = buildQueryWrapper(queryOutsidePriceMaintainDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线外工序单价维护表ID查询线外工序单价维护表信息
     *
     * @param id 线外工序单价维护表ID
     * @return 根据线外工序单价维护表ID查询线外工序单价维护表信息
     */
    @Override
    public OutsidePriceMaintain queryById(String id) {
        QueryWrapper<OutsidePriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutsidePriceMaintain::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线外工序单价维护表列表（不分页）
     *
     * @param queryOutsidePriceMaintainDto 查询线外工序单价维护表dto
     * @return 线外工序单价维护表列表
     */
    @Override
    public List<OutsidePriceMaintain> queryList(OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto) {

        // 1、查询线外工序单价维护表列表信息
        return dao.selectList(buildQueryWrapper(queryOutsidePriceMaintainDto));
    }


    /**
     * 分页查询线外工序单价维护表列表
     *
     * @param queryOutsidePriceMaintainDto 查询线外工序单价维护表dto
     * @return 线外工序单价维护表列表
     */
    @Override
    public PageInfo<OutsidePriceMaintainViewDto> queryOutsidePriceMaintainPage(OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto) {
        if (queryOutsidePriceMaintainDto.getIndex() != null && queryOutsidePriceMaintainDto.getSize() != null) {
            PageHelper.startPage(queryOutsidePriceMaintainDto.getIndex(), queryOutsidePriceMaintainDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线外工序单价维护表列表信息
        List<OutsidePriceMaintain> infoList = dao.selectList(buildQueryWrapper(queryOutsidePriceMaintainDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OutsidePriceMaintain> srcPageInfo = new PageInfo<>(infoList);

        return OutsidePriceMaintainMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<OutsidePriceMaintain> buildQueryWrapper(OutsidePriceMaintainQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
