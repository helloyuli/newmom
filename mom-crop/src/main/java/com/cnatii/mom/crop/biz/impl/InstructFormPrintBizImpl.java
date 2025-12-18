package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.enums.crop.ReportStatusEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.InstructFormPrintBiz;
import com.cnatii.mom.crop.dao.InstructFormPrintDao;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.mapper.InstructFormPrintMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 裁剪指令单包次打印记录 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-19
 */
@Service
public class InstructFormPrintBizImpl extends ServiceImpl<InstructFormPrintDao, InstructFormPrint> implements InstructFormPrintBiz {

    private final InstructFormPrintDao dao;
    @Resource
    private ProductModelClient productModelClient;

    @Autowired(required = false)
    public InstructFormPrintBizImpl(InstructFormPrintDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪指令单包次打印记录信息
     *
     * @param addInstructFormPrintDto 新增裁剪指令单包次打印记录信息
     * @return 新增裁剪指令单包次打印记录信息
     */
    @Override
    public Boolean add(InstructFormPrintAddDto addInstructFormPrintDto) {
        InstructFormPrint info = InstructFormPrintMapper.INSTANCE.addDto2Entity(addInstructFormPrintDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
        info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
        info.setFlowDirection(StringUtils.defaultString(info.getFlowDirection()));
        info.setCode(StringUtils.defaultString(info.getCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪指令单包次打印记录信息
     *
     * @param addInstructFormPrintDtoList 批量新增裁剪指令单包次打印记录信息
     * @return 批量新增裁剪指令单包次打印记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<Integer, List<InstructFormPrint>> batchAdd(List<InstructFormPrintAddDto> addInstructFormPrintDtoList) {
        List<InstructFormPrint> infoList = InstructFormPrintMapper.INSTANCE.addDtoList2Entity(addInstructFormPrintDtoList);
        for (InstructFormPrint info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
            info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
            info.setFlowDirection(StringUtils.defaultString(info.getFlowDirection()));
            info.setCode(StringUtils.defaultString(info.getCode()));
        }
        VOUtil.fillCreateList(infoList);
        saveBatch(infoList);
        Map<Integer, List<InstructFormPrint>> map = new HashMap<>();
        map.put(infoList.size(), infoList);
        return map;
    }

    /**
     * 批量新增
     *
     * @param addInstructFormPrintDtoList
     * @return
     */
    @Override
    public Boolean batchPrintAdd(List<InstructFormPrintAddDto> addInstructFormPrintDtoList) {
        List<InstructFormPrint> infoList = InstructFormPrintMapper.INSTANCE.addDtoList2Entity(addInstructFormPrintDtoList);
        for (InstructFormPrint info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
            info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
            info.setFlowDirection(StringUtils.defaultString(info.getFlowDirection()));
            info.setCode(StringUtils.defaultString(info.getCode()));
        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁剪指令单包次打印记录信息
     *
     * @param modifyInstructFormPrintDto 更新裁剪指令单包次打印记录信息
     * @return 更新裁剪指令单包次打印记录信息
     */
    @Override
    public Boolean update(InstructFormPrintModifyDto modifyInstructFormPrintDto) {
        InstructFormPrint info = InstructFormPrintMapper.INSTANCE.modifyDto2Entity(modifyInstructFormPrintDto);

        UpdateWrapper<InstructFormPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormPrint::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    @Override
    public Boolean updateBatchByIds(List<InstructFormPrint> instructFormPrintList) {
        return SqlHelper.retBool(dao.updateBatchById(instructFormPrintList));
    }


    /**
     * 删除裁剪指令单包次打印记录信息
     *
     * @param id 裁剪指令单包次打印记录Id
     * @return 删除裁剪指令单包次打印记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormPrint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormPrint::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪指令单包次打印记录 信息
     *
     * @param queryInstructFormPrintDto 查询裁剪指令单包次打印记录dto
     * @return 裁剪指令单包次打印记录 信息
     */
    @Override
    public InstructFormPrint queryByModel(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        QueryWrapper<InstructFormPrint> queryWrapper = buildQueryWrapper(queryInstructFormPrintDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪指令单包次打印记录ID查询裁剪指令单包次打印记录信息
     *
     * @param id 裁剪指令单包次打印记录ID
     * @return 根据裁剪指令单包次打印记录ID查询裁剪指令单包次打印记录信息
     */
    @Override
    public InstructFormPrint queryById(String id) {
        QueryWrapper<InstructFormPrint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormPrint::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪指令单包次打印记录列表（不分页）
     *
     * @param queryInstructFormPrintDto 查询裁剪指令单包次打印记录dto
     * @return 裁剪指令单包次打印记录列表
     */
    @Override
    public List<InstructFormPrint> queryList(InstructFormPrintQueryDto queryInstructFormPrintDto) {

        // 1、查询裁剪指令单包次打印记录列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormPrintDto));
    }


    /**
     * 分页查询裁剪指令单包次打印记录列表
     *
     * @param queryInstructFormPrintDto 查询裁剪指令单包次打印记录dto
     * @return 裁剪指令单包次打印记录列表
     */
    @Override
    public PageInfo<InstructFormPrintViewDto> queryInstructFormPrintPage(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        if (queryInstructFormPrintDto.getIndex() != null && queryInstructFormPrintDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormPrintDto.getIndex(), queryInstructFormPrintDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪指令单包次打印记录列表信息
        List<InstructFormPrint> infoList = dao.selectList(buildQueryWrapper(queryInstructFormPrintDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormPrint> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormPrintMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean updateStatus(List<String> idList) {
        UpdateWrapper<InstructFormPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().in(InstructFormPrint::getId, idList).set(InstructFormPrint::getStatus, ReportStatusEnum.REPORTED.getCode());
        return dao.update(null, updateWrapper) > 0;
    }

    /**
     * 组装查询明细条件信息
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    private QueryWrapper<InstructFormPrint> buildQueryWrapper(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        if (StringUtils.isNotBlank(queryInstructFormPrintDto.getModelCode())) {
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder()
                    .likeModelCode(queryInstructFormPrintDto.getModelCode())
                    .build());
            if (CollUtil.isEmpty(modelViewDtos)) {
                throw new ServiceException("查询的款号不存在");
            }
            queryInstructFormPrintDto.setModelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList());
        }
        //排序
        if (queryInstructFormPrintDto.getSortStatus() == null) {
            queryInstructFormPrintDto.setSortStatus(Boolean.TRUE);
        }

        QueryWrapper<InstructFormPrint> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryInstructFormPrintDto, queryInstructFormPrintDto.getSortStatus());

        if (CollUtil.isNotEmpty(queryInstructFormPrintDto.getSelectColumns())) {
            queryWrapper.select(queryInstructFormPrintDto.getSelectColumns());
        }
        if (StrUtil.isNotBlank(queryInstructFormPrintDto.getFlowingIdJoint())) {
            queryWrapper.like("flowing_id_joint", queryInstructFormPrintDto.getFlowingIdJoint());
        }

        if (queryInstructFormPrintDto.getIsNotNextId() != null && queryInstructFormPrintDto.getIsNotNextId()) {
            queryWrapper.isNotNull("next_id");
        }

        //查询流向是否为空
        if (queryInstructFormPrintDto.getFlowDirectionStatus() != null) {
            if (queryInstructFormPrintDto.getFlowDirectionStatus()) {
                //等于true需要查询非空字符串的数据
                queryWrapper.ne("flow_direction", "");
            } else {
                queryWrapper.eq("flow_direction", "");
            }
        }

        if (CollUtil.isNotEmpty(queryInstructFormPrintDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryInstructFormPrintDto.getGroupByColumns());
        }


        return queryWrapper;
    }

}