package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskReceiptViewDto;
import com.cnatii.mom.wms.biz.ReturnTaskReceiptBiz;
import com.cnatii.mom.wms.dao.ReturnTaskReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.ReturnTaskReceipt;
import com.cnatii.mom.wms.mapper.ReturnTaskReceiptMapper;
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
 * 退货任务 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Service
public class ReturnTaskReceiptBizImpl extends ServiceImpl<ReturnTaskReceiptDao, ReturnTaskReceipt> implements ReturnTaskReceiptBiz {

    private final ReturnTaskReceiptDao dao;

    @Autowired(required = false)
    public ReturnTaskReceiptBizImpl(ReturnTaskReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增退货任务信息
     *
     * @param addReturnTaskReceiptDto 新增退货任务信息
     * @return 新增退货任务信息
     */
    @Override
    public Boolean add(ReturnTaskReceiptAddDto addReturnTaskReceiptDto) {
        ReturnTaskReceipt info = ReturnTaskReceiptMapper.INSTANCE.addDto2Entity(addReturnTaskReceiptDto);
        if (addReturnTaskReceiptDto.getIsAutoFillSpecial() != null && addReturnTaskReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addReturnTaskReceiptDto.getIsAutoFill() != null && addReturnTaskReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setReturnTaskNumber(StringUtils.defaultString(info.getReturnTaskNumber()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setReturnReason(StringUtils.defaultString(info.getReturnReason()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增退货任务信息
     *
     * @param addReturnTaskReceiptDtoList 批量新增退货任务信息
     * @return 批量新增退货任务信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReturnTaskReceiptAddDto> addReturnTaskReceiptDtoList) {
        List<ReturnTaskReceipt> infoList = ReturnTaskReceiptMapper.INSTANCE.addDtoList2Entity(addReturnTaskReceiptDtoList);
        if (addReturnTaskReceiptDtoList.get(0).getIsAutoFill() != null && addReturnTaskReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addReturnTaskReceiptDtoList.get(0).getIsAutoFillSpecial() != null && addReturnTaskReceiptDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ReturnTaskReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setReturnTaskNumber(StringUtils.defaultString(info.getReturnTaskNumber()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setReturnReason(StringUtils.defaultString(info.getReturnReason()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新退货任务信息
     *
     * @param modifyReturnTaskReceiptDto 更新退货任务信息
     * @return 更新退货任务信息
     */
    @Override
    public Boolean update(ReturnTaskReceiptModifyDto modifyReturnTaskReceiptDto) {
        ReturnTaskReceipt info = ReturnTaskReceiptMapper.INSTANCE.modifyDto2Entity(modifyReturnTaskReceiptDto);
        if (modifyReturnTaskReceiptDto.getIsAutoFillSpecial() != null && modifyReturnTaskReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyReturnTaskReceiptDto.getIsAutoFill() != null && modifyReturnTaskReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ReturnTaskReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReturnTaskReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除退货任务信息
     *
     * @param id 退货任务Id
     * @return 删除退货任务信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReturnTaskReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReturnTaskReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询退货任务 信息
     *
     * @param queryReturnTaskReceiptDto 查询退货任务dto
     * @return 退货任务 信息
     */
    @Override
    public ReturnTaskReceipt queryByModel(ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto) {
        QueryWrapper<ReturnTaskReceipt> queryWrapper = buildQueryWrapper(queryReturnTaskReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据退货任务ID查询退货任务信息
     *
     * @param id 退货任务ID
     * @return 根据退货任务ID查询退货任务信息
     */
    @Override
    public ReturnTaskReceipt queryById(String id) {
        QueryWrapper<ReturnTaskReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReturnTaskReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询退货任务列表（不分页）
     *
     * @param queryReturnTaskReceiptDto 查询退货任务dto
     * @return 退货任务列表
     */
    @Override
    public List<ReturnTaskReceipt> queryList(ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto) {

        // 1、查询退货任务列表信息
        return dao.selectList(buildQueryWrapper(queryReturnTaskReceiptDto));
    }


    /**
     * 分页查询退货任务列表
     *
     * @param queryReturnTaskReceiptDto 查询退货任务dto
     * @return 退货任务列表
     */
    @Override
    public PageInfo<ReturnTaskReceiptViewDto> queryReturnTaskReceiptPage(ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto) {
        if (queryReturnTaskReceiptDto.getIndex() != null && queryReturnTaskReceiptDto.getSize() != null) {
            PageHelper.startPage(queryReturnTaskReceiptDto.getIndex(), queryReturnTaskReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询退货任务列表信息
        List<ReturnTaskReceipt> infoList = dao.selectList(buildQueryWrapper(queryReturnTaskReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReturnTaskReceipt> srcPageInfo = new PageInfo<>(infoList);

        return ReturnTaskReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<ReturnTaskReceipt> buildQueryWrapper(ReturnTaskReceiptQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
