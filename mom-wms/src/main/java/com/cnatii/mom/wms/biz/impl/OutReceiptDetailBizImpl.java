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
import com.cnatii.mom.common.wms.dto.add.OutReceiptDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptDetailViewDto;
import com.cnatii.mom.wms.biz.OutReceiptDetailBiz;
import com.cnatii.mom.wms.dao.OutReceiptDetailDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.OutReceiptDetail;
import com.cnatii.mom.wms.mapper.OutReceiptDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 出库单明细 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@Service
public class OutReceiptDetailBizImpl extends ServiceImpl<OutReceiptDetailDao, OutReceiptDetail> implements OutReceiptDetailBiz {

    private final OutReceiptDetailDao dao;

    @Autowired(required = false)
    public OutReceiptDetailBizImpl(OutReceiptDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增出库单明细信息
     *
     * @param addOutReceiptDetailDto 新增出库单明细信息
     * @return 新增出库单明细信息
     */
    @Override
    public Boolean add(OutReceiptDetailAddDto addOutReceiptDetailDto) {
        OutReceiptDetail info = OutReceiptDetailMapper.INSTANCE.addDto2Entity(addOutReceiptDetailDto);
        if (addOutReceiptDetailDto.getIsAutoFillSpecial() != null && addOutReceiptDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOutReceiptDetailDto.getIsAutoFill() != null && addOutReceiptDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setOutReceiptId(StringUtils.defaultString(info.getOutReceiptId()));
        info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setWidth(StringUtils.defaultString(info.getWidth()));
        info.setGram(StringUtils.defaultString(info.getGram()));
        info.setPackaging(StringUtils.defaultString(info.getPackaging()));
        info.setGrade(StringUtils.defaultString(info.getGrade()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增出库单明细信息
     *
     * @param addOutReceiptDetailDtoList 批量新增出库单明细信息
     * @return 批量新增出库单明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OutReceiptDetailAddDto> addOutReceiptDetailDtoList) {
        List<OutReceiptDetail> infoList = OutReceiptDetailMapper.INSTANCE.addDtoList2Entity(addOutReceiptDetailDtoList);
        if (addOutReceiptDetailDtoList.get(0).getIsAutoFill() != null && addOutReceiptDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (OutReceiptDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setOutReceiptId(StringUtils.defaultString(info.getOutReceiptId()));
            info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setWidth(StringUtils.defaultString(info.getWidth()));
            info.setGram(StringUtils.defaultString(info.getGram()));
            info.setPackaging(StringUtils.defaultString(info.getPackaging()));
            info.setGrade(StringUtils.defaultString(info.getGrade()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新出库单明细信息
     *
     * @param modifyOutReceiptDetailDto 更新出库单明细信息
     * @return 更新出库单明细信息
     */
    @Override
    public Boolean update(OutReceiptDetailModifyDto modifyOutReceiptDetailDto) {
        OutReceiptDetail info = OutReceiptDetailMapper.INSTANCE.modifyDto2Entity(modifyOutReceiptDetailDto);
        if (modifyOutReceiptDetailDto.getIsAutoFillSpecial() != null && modifyOutReceiptDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOutReceiptDetailDto.getIsAutoFill() != null && modifyOutReceiptDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OutReceiptDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OutReceiptDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除出库单明细信息
     *
     * @param id 出库单明细Id
     * @return 删除出库单明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OutReceiptDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutReceiptDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询出库单明细 信息
     *
     * @param queryOutReceiptDetailDto 查询出库单明细dto
     * @return 出库单明细 信息
     */
    @Override
    public OutReceiptDetail queryByModel(OutReceiptDetailQueryDto queryOutReceiptDetailDto) {
        QueryWrapper<OutReceiptDetail> queryWrapper = buildQueryWrapper(queryOutReceiptDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据出库单明细ID查询出库单明细信息
     *
     * @param id 出库单明细ID
     * @return 根据出库单明细ID查询出库单明细信息
     */
    @Override
    public OutReceiptDetail queryById(String id) {
        QueryWrapper<OutReceiptDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutReceiptDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询出库单明细列表（不分页）
     *
     * @param queryOutReceiptDetailDto 查询出库单明细dto
     * @return 出库单明细列表
     */
    @Override
    public List<OutReceiptDetail> queryList(OutReceiptDetailQueryDto queryOutReceiptDetailDto) {

        // 1、查询出库单明细列表信息
        return dao.selectList(buildQueryWrapper(queryOutReceiptDetailDto));
    }


    /**
     * 分页查询出库单明细列表
     *
     * @param queryOutReceiptDetailDto 查询出库单明细dto
     * @return 出库单明细列表
     */
    @Override
    public PageInfo<OutReceiptDetailViewDto> queryOutReceiptDetailPage(OutReceiptDetailQueryDto queryOutReceiptDetailDto) {
        if (queryOutReceiptDetailDto.getIndex() != null && queryOutReceiptDetailDto.getSize() != null) {
            PageHelper.startPage(queryOutReceiptDetailDto.getIndex(), queryOutReceiptDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询出库单明细列表信息
        List<OutReceiptDetail> infoList = dao.selectList(buildQueryWrapper(queryOutReceiptDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OutReceiptDetail> srcPageInfo = new PageInfo<>(infoList);

        return OutReceiptDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<OutReceiptDetail> buildQueryWrapper(OutReceiptDetailQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
