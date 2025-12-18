package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.InReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.InReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.cnatii.mom.wms.biz.InReceiptBiz;
import com.cnatii.mom.wms.dao.InReceiptDao;
import com.cnatii.mom.wms.entity.FabricPickingHeader;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.mapper.InReceiptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS入库单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Service
public class InReceiptBizImpl extends ServiceImpl<InReceiptDao, InReceipt> implements InReceiptBiz {

    private final InReceiptDao dao;

    @Autowired(required = false)
    public InReceiptBizImpl(InReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS入库单主表信息
     *
     * @param addInReceiptDto 新增WMS入库单主表信息
     * @return 新增WMS入库单主表信息
     */
    @Override
    public Boolean add(InReceiptAddDto addInReceiptDto) {
        InReceipt info = InReceiptMapper.INSTANCE.addDto2Entity(addInReceiptDto);
        if (addInReceiptDto.getIsAutoFillSpecial() != null && addInReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInReceiptDto.getIsAutoFill() != null && addInReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDeliveryId(StringUtils.defaultString(info.getDeliveryId()));
        info.setInReceiptCode(StringUtils.defaultString(info.getInReceiptCode()));
        info.setInReceiptType(StringUtils.defaultString(info.getInReceiptType()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setInUserName(StringUtils.defaultString(info.getInUserName()));
        info.setInUserId(StringUtils.defaultString(info.getInUserId()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS入库单主表信息
     *
     * @param addInReceiptDtoList 批量新增WMS入库单主表信息
     * @return 批量新增WMS入库单主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InReceiptAddDto> addInReceiptDtoList) {
        List<InReceipt> infoList = InReceiptMapper.INSTANCE.addDtoList2Entity(addInReceiptDtoList);
        if (addInReceiptDtoList.get(0).getIsAutoFill() != null && addInReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (InReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDeliveryId(StringUtils.defaultString(info.getDeliveryId()));
            info.setInReceiptCode(StringUtils.defaultString(info.getInReceiptCode()));
            info.setInReceiptType(StringUtils.defaultString(info.getInReceiptType()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setInUserName(StringUtils.defaultString(info.getInUserName()));
            info.setInUserId(StringUtils.defaultString(info.getInUserId()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS入库单主表信息
     *
     * @param modifyInReceiptDto 更新WMS入库单主表信息
     * @return 更新WMS入库单主表信息
     */
    @Override
    public Boolean update(InReceiptModifyDto modifyInReceiptDto) {
        InReceipt info = InReceiptMapper.INSTANCE.modifyDto2Entity(modifyInReceiptDto);
        if (modifyInReceiptDto.getIsAutoFillSpecial() != null && modifyInReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInReceiptDto.getIsAutoFill() != null && modifyInReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS入库单主表信息
     *
     * @param id WMS入库单主表Id
     * @return 删除WMS入库单主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS入库单主表 信息
     *
     * @param queryInReceiptDto 查询WMS入库单主表dto
     * @return WMS入库单主表 信息
     */
    @Override
    public InReceipt queryByModel(InReceiptQueryDto queryInReceiptDto) {
        QueryWrapper<InReceipt> queryWrapper = buildQueryWrapper(queryInReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS入库单主表ID查询WMS入库单主表信息
     *
     * @param id WMS入库单主表ID
     * @return 根据WMS入库单主表ID查询WMS入库单主表信息
     */
    @Override
    public InReceipt queryById(String id) {
        QueryWrapper<InReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS入库单主表列表（不分页）
     *
     * @param queryInReceiptDto 查询WMS入库单主表dto
     * @return WMS入库单主表列表
     */
    @Override
    public List<InReceipt> queryList(InReceiptQueryDto queryInReceiptDto) {

        // 1、查询WMS入库单主表列表信息
        return dao.selectList(buildQueryWrapper(queryInReceiptDto));
    }


    /**
     * 分页查询WMS入库单主表列表
     *
     * @param queryInReceiptDto 查询WMS入库单主表dto
     * @return WMS入库单主表列表
     */
    @Override
    public PageInfo<InReceiptViewDto> queryInReceiptPage(InReceiptQueryDto queryInReceiptDto) {
        if (queryInReceiptDto.getIndex() != null && queryInReceiptDto.getSize() != null) {
            PageHelper.startPage(queryInReceiptDto.getIndex(), queryInReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS入库单主表列表信息
        List<InReceipt> infoList = dao.selectList(buildQueryWrapper(queryInReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InReceipt> srcPageInfo = new PageInfo<>(infoList);

        return InReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<InReceipt> buildQueryWrapper(InReceiptQueryDto queryDto) {


        if (queryDto.getSortStatus() == null){
            queryDto.setSortStatus( true);
        }
        QueryWrapper<InReceipt> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto,queryDto.getSortStatus());

        //查询指定字段
        if (CollUtil.isNotEmpty(queryDto.getSelectColumns())){
            queryWrapper.select(queryDto.getSelectColumns());
        }
        //分组
        if (CollUtil.isNotEmpty(queryDto.getGroupByColumns())){
            queryWrapper.groupBy(queryDto.getGroupByColumns());
        }
        return queryWrapper;

    }

}
