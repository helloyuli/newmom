package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructFormClothBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormClothBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormClothBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormClothBindViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.crop.biz.InstructFormClothBindBiz;
import com.cnatii.mom.crop.dao.InstructFormClothBindDao;
import com.cnatii.mom.crop.entity.InstructFormClothBind;
import com.cnatii.mom.crop.mapper.InstructFormClothBindMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 菲票打印卷包绑定表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@Service
public class InstructFormClothBindBizImpl extends ServiceImpl<InstructFormClothBindDao, InstructFormClothBind> implements InstructFormClothBindBiz {

    private final InstructFormClothBindDao dao;

    @Autowired(required = false)
    public InstructFormClothBindBizImpl(InstructFormClothBindDao dao) {
        this.dao = dao;
    }


    /**
     * 新增菲票打印卷包绑定表信息
     *
     * @param addInstructFormClothBindDto 新增菲票打印卷包绑定表信息
     * @return 新增菲票打印卷包绑定表信息
     */
    @Override
    public Boolean add(InstructFormClothBindAddDto addInstructFormClothBindDto) {
        InstructFormClothBind info = InstructFormClothBindMapper.INSTANCE.addDto2Entity(addInstructFormClothBindDto);
        if (addInstructFormClothBindDto.getIsAutoFillSpecial() != null && addInstructFormClothBindDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInstructFormClothBindDto.getIsAutoFill() != null && addInstructFormClothBindDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setInstructSpreaderDetailId(StringUtils.defaultString(info.getInstructSpreaderDetailId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
        info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
        info.setCode(StringUtils.defaultString(info.getCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增菲票打印卷包绑定表信息
     *
     * @param addInstructFormClothBindDtoList 批量新增菲票打印卷包绑定表信息
     * @return 批量新增菲票打印卷包绑定表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormClothBindAddDto> addInstructFormClothBindDtoList) {
        List<InstructFormClothBind> infoList = InstructFormClothBindMapper.INSTANCE.addDtoList2Entity(addInstructFormClothBindDtoList);
        if (addInstructFormClothBindDtoList.get(0).getIsAutoFill() != null && addInstructFormClothBindDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addInstructFormClothBindDtoList.get(0).getIsAutoFillSpecial() != null && addInstructFormClothBindDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (InstructFormClothBind info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setInstructSpreaderDetailId(StringUtils.defaultString(info.getInstructSpreaderDetailId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
            info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
            info.setCode(StringUtils.defaultString(info.getCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新菲票打印卷包绑定表信息
     *
     * @param modifyInstructFormClothBindDto 更新菲票打印卷包绑定表信息
     * @return 更新菲票打印卷包绑定表信息
     */
    @Override
    public Boolean update(InstructFormClothBindModifyDto modifyInstructFormClothBindDto) {
        InstructFormClothBind info = InstructFormClothBindMapper.INSTANCE.modifyDto2Entity(modifyInstructFormClothBindDto);
        if (modifyInstructFormClothBindDto.getIsAutoFillSpecial() != null && modifyInstructFormClothBindDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInstructFormClothBindDto.getIsAutoFill() != null && modifyInstructFormClothBindDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructFormClothBind> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormClothBind::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除菲票打印卷包绑定表信息
     *
     * @param id 菲票打印卷包绑定表Id
     * @return 删除菲票打印卷包绑定表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormClothBind> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormClothBind::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询菲票打印卷包绑定表 信息
     *
     * @param queryInstructFormClothBindDto 查询菲票打印卷包绑定表dto
     * @return 菲票打印卷包绑定表 信息
     */
    @Override
    public InstructFormClothBind queryByModel(InstructFormClothBindQueryDto queryInstructFormClothBindDto) {
        QueryWrapper<InstructFormClothBind> queryWrapper = buildQueryWrapper(queryInstructFormClothBindDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据菲票打印卷包绑定表ID查询菲票打印卷包绑定表信息
     *
     * @param id 菲票打印卷包绑定表ID
     * @return 根据菲票打印卷包绑定表ID查询菲票打印卷包绑定表信息
     */
    @Override
    public InstructFormClothBind queryById(String id) {
        QueryWrapper<InstructFormClothBind> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormClothBind::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询菲票打印卷包绑定表列表（不分页）
     *
     * @param queryInstructFormClothBindDto 查询菲票打印卷包绑定表dto
     * @return 菲票打印卷包绑定表列表
     */
    @Override
    public List<InstructFormClothBind> queryList(InstructFormClothBindQueryDto queryInstructFormClothBindDto) {

        // 1、查询菲票打印卷包绑定表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormClothBindDto));
    }


    /**
     * 分页查询菲票打印卷包绑定表列表
     *
     * @param queryInstructFormClothBindDto 查询菲票打印卷包绑定表dto
     * @return 菲票打印卷包绑定表列表
     */
    @Override
    public PageInfo<InstructFormClothBindViewDto> queryInstructFormClothBindPage(InstructFormClothBindQueryDto queryInstructFormClothBindDto) {
        if (queryInstructFormClothBindDto.getIndex() != null && queryInstructFormClothBindDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormClothBindDto.getIndex(), queryInstructFormClothBindDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询菲票打印卷包绑定表列表信息
        List<InstructFormClothBind> infoList = dao.selectList(buildQueryWrapper(queryInstructFormClothBindDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormClothBind> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormClothBindMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询菲票打印卷包绑定表条件信息
     *
     * @param queryInstructFormClothBindDto 查询菲票打印卷包绑定表dto
     * @return 查询菲票打印卷包绑定表条件
     */
    private QueryWrapper<InstructFormClothBind> buildQueryWrapper(InstructFormClothBindQueryDto queryInstructFormClothBindDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryInstructFormClothBindDto);
    }
}
