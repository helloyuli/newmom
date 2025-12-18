package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailClothModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.crop.biz.InstructSpreaderDetailClothBiz;
import com.cnatii.mom.crop.dao.InstructSpreaderDetailClothDao;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.entity.InstructSpreaderDetailCloth;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 拉布记录卷包明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@Service
public class InstructSpreaderDetailClothBizImpl extends ServiceImpl<InstructSpreaderDetailClothDao, InstructSpreaderDetailCloth> implements InstructSpreaderDetailClothBiz {

    private final InstructSpreaderDetailClothDao dao;

    @Autowired(required = false)
    public InstructSpreaderDetailClothBizImpl(InstructSpreaderDetailClothDao dao) {
        this.dao = dao;
    }


    /**
     * 新增拉布记录卷包明细表信息
     *
     * @param addInstructSpreaderDetailClothDto 新增拉布记录卷包明细表信息
     * @return 新增拉布记录卷包明细表信息
     */
    @Override
    public Boolean add(InstructSpreaderDetailClothAddDto addInstructSpreaderDetailClothDto) {
        InstructSpreaderDetailCloth info = InstructSpreaderDetailClothMapper.INSTANCE.addDto2Entity(addInstructSpreaderDetailClothDto);
        if (addInstructSpreaderDetailClothDto.getIsAutoFillSpecial() != null && addInstructSpreaderDetailClothDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInstructSpreaderDetailClothDto.getIsAutoFill() != null && addInstructSpreaderDetailClothDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructSpreaderDetailId(StringUtils.defaultString(info.getInstructSpreaderDetailId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        info.setCylinderNumber(StringUtils.defaultString(info.getCylinderNumber()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增拉布记录卷包明细表信息
     *
     * @param addInstructSpreaderDetailClothDtoList 批量新增拉布记录卷包明细表信息
     * @return 批量新增拉布记录卷包明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructSpreaderDetailClothAddDto> addInstructSpreaderDetailClothDtoList) {
        List<InstructSpreaderDetailCloth> infoList = InstructSpreaderDetailClothMapper.INSTANCE.addDtoList2Entity(addInstructSpreaderDetailClothDtoList);
        if (addInstructSpreaderDetailClothDtoList.get(0).getIsAutoFill() != null && addInstructSpreaderDetailClothDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addInstructSpreaderDetailClothDtoList.get(0).getIsAutoFillSpecial() != null && addInstructSpreaderDetailClothDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (InstructSpreaderDetailCloth info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructSpreaderDetailId(StringUtils.defaultString(info.getInstructSpreaderDetailId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setCylinderNumber(StringUtils.defaultString(info.getCylinderNumber()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新拉布记录卷包明细表信息
     *
     * @param modifyInstructSpreaderDetailClothDto 更新拉布记录卷包明细表信息
     * @return 更新拉布记录卷包明细表信息
     */
    @Override
    public Boolean update(InstructSpreaderDetailClothModifyDto modifyInstructSpreaderDetailClothDto) {
        InstructSpreaderDetailCloth info = InstructSpreaderDetailClothMapper.INSTANCE.modifyDto2Entity(modifyInstructSpreaderDetailClothDto);
        if (modifyInstructSpreaderDetailClothDto.getIsAutoFillSpecial() != null && modifyInstructSpreaderDetailClothDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInstructSpreaderDetailClothDto.getIsAutoFill() != null && modifyInstructSpreaderDetailClothDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructSpreaderDetailCloth> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructSpreaderDetailCloth::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除拉布记录卷包明细表信息
     *
     * @param id 拉布记录卷包明细表Id
     * @return 删除拉布记录卷包明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructSpreaderDetailCloth> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSpreaderDetailCloth::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询拉布记录卷包明细表 信息
     *
     * @param queryInstructSpreaderDetailClothDto 查询拉布记录卷包明细表dto
     * @return 拉布记录卷包明细表 信息
     */
    @Override
    public InstructSpreaderDetailCloth queryByModel(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto) {
        QueryWrapper<InstructSpreaderDetailCloth> queryWrapper = buildQueryWrapper(queryInstructSpreaderDetailClothDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据拉布记录卷包明细表ID查询拉布记录卷包明细表信息
     *
     * @param id 拉布记录卷包明细表ID
     * @return 根据拉布记录卷包明细表ID查询拉布记录卷包明细表信息
     */
    @Override
    public InstructSpreaderDetailCloth queryById(String id) {
        QueryWrapper<InstructSpreaderDetailCloth> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSpreaderDetailCloth::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询拉布记录卷包明细表列表（不分页）
     *
     * @param queryInstructSpreaderDetailClothDto 查询拉布记录卷包明细表dto
     * @return 拉布记录卷包明细表列表
     */
    @Override
    public List<InstructSpreaderDetailCloth> queryList(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto) {

        // 1、查询拉布记录卷包明细表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructSpreaderDetailClothDto));
    }


    /**
     * 分页查询拉布记录卷包明细表列表
     *
     * @param queryInstructSpreaderDetailClothDto 查询拉布记录卷包明细表dto
     * @return 拉布记录卷包明细表列表
     */
    @Override
    public PageInfo<InstructSpreaderDetailClothViewDto> queryInstructSpreaderDetailClothPage(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto) {
        if (queryInstructSpreaderDetailClothDto.getIndex() != null && queryInstructSpreaderDetailClothDto.getSize() != null) {
            PageHelper.startPage(queryInstructSpreaderDetailClothDto.getIndex(), queryInstructSpreaderDetailClothDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询拉布记录卷包明细表列表信息
        List<InstructSpreaderDetailCloth> infoList = dao.selectList(buildQueryWrapper(queryInstructSpreaderDetailClothDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructSpreaderDetailCloth> srcPageInfo = new PageInfo<>(infoList);

        return InstructSpreaderDetailClothMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询拉布记录卷包明细表条件信息
     *
     * @param queryInstructSpreaderDetailClothDto 查询拉布记录卷包明细表dto
     * @return 查询拉布记录卷包明细表条件
     */
    private QueryWrapper<InstructSpreaderDetailCloth> buildQueryWrapper(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInstructSpreaderDetailClothDto);
    }
}
