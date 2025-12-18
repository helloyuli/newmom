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
import com.cnatii.mom.common.wms.dto.add.RelaxClothDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.cnatii.mom.wms.biz.RelaxClothDetailBiz;
import com.cnatii.mom.wms.dao.RelaxClothDetailDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.RelaxClothDetail;
import com.cnatii.mom.wms.mapper.RelaxClothDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS松布管理明细 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Service
public class RelaxClothDetailBizImpl extends ServiceImpl<RelaxClothDetailDao, RelaxClothDetail> implements RelaxClothDetailBiz {

    private final RelaxClothDetailDao dao;

    @Autowired(required = false)
    public RelaxClothDetailBizImpl(RelaxClothDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS松布管理明细信息
     *
     * @param addRelaxClothDetailDto 新增WMS松布管理明细信息
     * @return 新增WMS松布管理明细信息
     */
    @Override
    public Boolean add(RelaxClothDetailAddDto addRelaxClothDetailDto) {
        RelaxClothDetail info = RelaxClothDetailMapper.INSTANCE.addDto2Entity(addRelaxClothDetailDto);
        if (addRelaxClothDetailDto.getIsAutoFillSpecial() != null && addRelaxClothDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRelaxClothDetailDto.getIsAutoFill() != null && addRelaxClothDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRelaxClothId(StringUtils.defaultString(info.getRelaxClothId()));
        info.setVolumeNumber(StringUtils.defaultString(info.getVolumeNumber()));
        info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS松布管理明细信息
     *
     * @param addRelaxClothDetailDtoList 批量新增WMS松布管理明细信息
     * @return 批量新增WMS松布管理明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RelaxClothDetailAddDto> addRelaxClothDetailDtoList) {
        List<RelaxClothDetail> infoList = RelaxClothDetailMapper.INSTANCE.addDtoList2Entity(addRelaxClothDetailDtoList);
        if (addRelaxClothDetailDtoList.get(0).getIsAutoFill() != null && addRelaxClothDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (RelaxClothDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRelaxClothId(StringUtils.defaultString(info.getRelaxClothId()));
            info.setVolumeNumber(StringUtils.defaultString(info.getVolumeNumber()));
            info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS松布管理明细信息
     *
     * @param modifyRelaxClothDetailDto 更新WMS松布管理明细信息
     * @return 更新WMS松布管理明细信息
     */
    @Override
    public Boolean update(RelaxClothDetailModifyDto modifyRelaxClothDetailDto) {
        RelaxClothDetail info = RelaxClothDetailMapper.INSTANCE.modifyDto2Entity(modifyRelaxClothDetailDto);
        if (modifyRelaxClothDetailDto.getIsAutoFillSpecial() != null && modifyRelaxClothDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRelaxClothDetailDto.getIsAutoFill() != null && modifyRelaxClothDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RelaxClothDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RelaxClothDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS松布管理明细信息
     *
     * @param id WMS松布管理明细Id
     * @return 删除WMS松布管理明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RelaxClothDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RelaxClothDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS松布管理明细 信息
     *
     * @param queryRelaxClothDetailDto 查询WMS松布管理明细dto
     * @return WMS松布管理明细 信息
     */
    @Override
    public RelaxClothDetail queryByModel(RelaxClothDetailQueryDto queryRelaxClothDetailDto) {
        QueryWrapper<RelaxClothDetail> queryWrapper = buildQueryWrapper(queryRelaxClothDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS松布管理明细ID查询WMS松布管理明细信息
     *
     * @param id WMS松布管理明细ID
     * @return 根据WMS松布管理明细ID查询WMS松布管理明细信息
     */
    @Override
    public RelaxClothDetail queryById(String id) {
        QueryWrapper<RelaxClothDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RelaxClothDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS松布管理明细列表（不分页）
     *
     * @param queryRelaxClothDetailDto 查询WMS松布管理明细dto
     * @return WMS松布管理明细列表
     */
    @Override
    public List<RelaxClothDetail> queryList(RelaxClothDetailQueryDto queryRelaxClothDetailDto) {

        // 1、查询WMS松布管理明细列表信息
        return dao.selectList(buildQueryWrapper(queryRelaxClothDetailDto));
    }


    /**
     * 分页查询WMS松布管理明细列表
     *
     * @param queryRelaxClothDetailDto 查询WMS松布管理明细dto
     * @return WMS松布管理明细列表
     */
    @Override
    public PageInfo<RelaxClothDetailViewDto> queryRelaxClothDetailPage(RelaxClothDetailQueryDto queryRelaxClothDetailDto) {
        if (queryRelaxClothDetailDto.getIndex() != null && queryRelaxClothDetailDto.getSize() != null) {
            PageHelper.startPage(queryRelaxClothDetailDto.getIndex(), queryRelaxClothDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS松布管理明细列表信息
        List<RelaxClothDetail> infoList = dao.selectList(buildQueryWrapper(queryRelaxClothDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RelaxClothDetail> srcPageInfo = new PageInfo<>(infoList);

        return RelaxClothDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<RelaxClothDetail> buildQueryWrapper(RelaxClothDetailQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
