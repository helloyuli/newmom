package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.InstructFormCropSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.product.biz.InstructFormCropSortBiz;
import com.cnatii.mom.product.dao.InstructFormCropSortDao;
import com.cnatii.mom.product.entity.InstructFormCropSort;
import com.cnatii.mom.product.mapper.InstructFormCropSortMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪顺序信息表 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructFormCropSortBizImpl extends ServiceImpl<InstructFormCropSortDao, InstructFormCropSort> implements InstructFormCropSortBiz {

    private final InstructFormCropSortDao dao;

    @Autowired(required = false)
    public InstructFormCropSortBizImpl(InstructFormCropSortDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工作指令单裁剪顺序信息表信息
     *
     * @param addInstructFormCropSortDto 新增工作指令单裁剪顺序信息表信息
     * @return 新增工作指令单裁剪顺序信息表信息
     */
    @Override
    public Boolean add(InstructFormCropSortAddDto addInstructFormCropSortDto) {
        InstructFormCropSort info = InstructFormCropSortMapper.INSTANCE.addDto2Entity(addInstructFormCropSortDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工作指令单裁剪顺序信息表信息
     *
     * @param addInstructFormCropSortDtoList 批量新增工作指令单裁剪顺序信息表信息
     * @return 批量新增工作指令单裁剪顺序信息表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormCropSortAddDto> addInstructFormCropSortDtoList) {
        List<InstructFormCropSort> infoList = InstructFormCropSortMapper.INSTANCE.addDtoList2Entity(addInstructFormCropSortDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructFormCropSort info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新工作指令单裁剪顺序信息表信息
     *
     * @param modifyInstructFormCropSortDto 更新工作指令单裁剪顺序信息表信息
     * @return 更新工作指令单裁剪顺序信息表信息
     */
    @Override
    public Boolean update(InstructFormCropSortModifyDto modifyInstructFormCropSortDto) {
        InstructFormCropSort info = InstructFormCropSortMapper.INSTANCE.modifyDto2Entity(modifyInstructFormCropSortDto);


        UpdateWrapper<InstructFormCropSort> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormCropSort::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    @Override
    public Boolean updateStatus(InstructFormCropSortModifyDto modifyInstructFormCropSortDto) {
        InstructFormCropSort info = InstructFormCropSortMapper.INSTANCE.modifyDto2Entity(modifyInstructFormCropSortDto);


        UpdateWrapper<InstructFormCropSort> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormCropSort::getInstructFormId, info.getInstructFormId());
        return dao.update(info, updateWrapper) > 0;
    }


    @Override
    public Boolean updateInstructFormCropSortById(String instructFormCropInfoId) {
        boolean flag = SqlHelper.retBool(dao.updateInstructFormCropSortById(instructFormCropInfoId));
        return flag;
    }

    @Override
    public Boolean updateBatchByIds(List<InstructFormCropSort> instructFormCropSortList) {
        boolean flag = SqlHelper.retBool(dao.updateBatchById(instructFormCropSortList));
        return flag;
    }


    /**
     * 删除工作指令单裁剪顺序信息表信息
     *
     * @param id 工作指令单裁剪顺序信息表Id
     * @return 删除工作指令单裁剪顺序信息表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormCropSort> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormCropSort::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工作指令单裁剪顺序信息表 信息
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表 信息
     */
    @Override
    public InstructFormCropSort queryByModel(InstructFormCropSortQueryDto queryInstructFormCropSortDto) {
        QueryWrapper<InstructFormCropSort> queryWrapper = buildQueryWrapper(queryInstructFormCropSortDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工作指令单裁剪顺序信息表ID查询工作指令单裁剪顺序信息表信息
     *
     * @param id 工作指令单裁剪顺序信息表ID
     * @return 根据工作指令单裁剪顺序信息表ID查询工作指令单裁剪顺序信息表信息
     */
    @Override
    public InstructFormCropSort queryById(String id) {
        QueryWrapper<InstructFormCropSort> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormCropSort::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工作指令单裁剪顺序信息表列表（不分页）
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表列表
     */
    @Override
    public List<InstructFormCropSort> queryList(InstructFormCropSortQueryDto queryInstructFormCropSortDto) {

        // 1、查询工作指令单裁剪顺序信息表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormCropSortDto));
    }

    @Override
    public List<InstructFormCropSort> queryBatchList(List<InstructFormCropSortQueryDto> instructFormCropSortQueryDtoList) {
        return dao.selectBatchIds(instructFormCropSortQueryDtoList);
    }


    /**
     * 分页查询工作指令单裁剪顺序信息表列表
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表列表
     */
    @Override
    public PageInfo<InstructFormCropSortViewDto> queryInstructFormCropSortPage(InstructFormCropSortQueryDto queryInstructFormCropSortDto) {
        if (queryInstructFormCropSortDto.getIndex() != null && queryInstructFormCropSortDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormCropSortDto.getIndex(), queryInstructFormCropSortDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工作指令单裁剪顺序信息表列表信息
        List<InstructFormCropSort> infoList = dao.selectList(buildQueryWrapper(queryInstructFormCropSortDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormCropSort> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormCropSortMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  查询裁剪计划
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return {@link PageInfo }<{@link InstructFormCropSortViewDto }>
     */
    @Override
    public PageInfo<InstructFormCropSortViewDto> queryCropSortPlanPage(InstructFormCropSortQueryDto queryInstructFormCropSortDto) {
        if (queryInstructFormCropSortDto.getIndex() != null && queryInstructFormCropSortDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormCropSortDto.getIndex(), queryInstructFormCropSortDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<InstructFormCropSortViewDto> infoList = dao.queryCropSortPlanPage(buildQuerySortWrapper(queryInstructFormCropSortDto));

        return new PageInfo<>(infoList);
    }

    /**
     *  查询裁剪计划
     *
     * @param queryDto 查询工作指令单裁剪顺序信息表dto
     * @return {@link QueryWrapper }<{@link InstructFormCropSort }>
     */
    private QueryWrapper<InstructFormCropSort> buildQuerySortWrapper(InstructFormCropSortQueryDto queryDto) {
        QueryWrapper<InstructFormCropSort> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getModelIdList())) {
            queryWrapper.in("a.model_id", queryDto.getModelIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("a.model_id", queryDto.getModelId());
        }

//        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
//            queryWrapper.like("a.model_code", queryDto.getModelCode());
//        }
        if (queryDto.getReportExamineStatus() != null) {
            queryWrapper.eq("b.report_examine_status", queryDto.getReportExamineStatus());
        }

        if (queryDto.getSerialNumber() != null) {
            queryWrapper.eq("a.serial_number", queryDto.getSerialNumber());
        }

        if (CollUtil.isNotEmpty(queryDto.getRealityDeliveryTimeList())) {
            queryWrapper.ge("b.reality_delivery_time", queryDto.getRealityDeliveryTimeList().get(0));
            queryWrapper.le("b.reality_delivery_time", queryDto.getRealityDeliveryTimeList().get(1));
        }
        //因为下面分组原因，这边排序就按照状态排序了

        if (StrUtil.isBlank(queryDto.getSortColumn())) {
            queryWrapper.orderByDesc("a.create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }


        return queryWrapper;
    }

    /**
     * 通过款式主键查询各个款式的数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link InstructFormCropSort }>
     */
    @Override
    public List<InstructFormCropSort> querySumQualityByModelId(InstructFormCropSortQueryDto queryDto) {
        QueryWrapper<InstructFormCropSort> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("model_id", "sum(quality) as quality");
        if (CollUtil.isNotEmpty(queryDto.getModelIdList())) {
            queryWrapper.in("model_id", queryDto.getModelIdList());
        }
        queryWrapper.groupBy("model_id");
        return dao.selectList(queryWrapper);
    }

    /**
     * 组装查询工作指令单裁剪顺序信息表条件信息
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 查询工作指令单裁剪顺序信息表条件
     */
    private QueryWrapper<InstructFormCropSort> buildQueryWrapper(InstructFormCropSortQueryDto queryInstructFormCropSortDto) {
        QueryWrapper<InstructFormCropSort> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryInstructFormCropSortDto);
        if (CollUtil.isNotEmpty(queryInstructFormCropSortDto.getNotInSerialNumberList())){
            queryWrapper.notIn("serial_number", queryInstructFormCropSortDto.getNotInSerialNumberList());

        }
        return queryWrapper;
    }
}
