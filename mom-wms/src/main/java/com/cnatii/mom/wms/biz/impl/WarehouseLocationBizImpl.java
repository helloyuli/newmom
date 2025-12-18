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
import com.cnatii.mom.common.wms.dto.add.WarehouseLocationAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseLocationModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.cnatii.mom.wms.biz.WarehouseLocationBiz;
import com.cnatii.mom.wms.dao.WarehouseLocationDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.cnatii.mom.wms.mapper.WarehouseLocationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS仓储库位表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Service
public class WarehouseLocationBizImpl extends ServiceImpl<WarehouseLocationDao, WarehouseLocation> implements WarehouseLocationBiz {

    private final WarehouseLocationDao dao;

    @Autowired(required = false)
    public WarehouseLocationBizImpl(WarehouseLocationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS仓储库位表信息
     *
     * @param addWarehouseLocationDto 新增WMS仓储库位表信息
     * @return 新增WMS仓储库位表信息
     */
    @Override
    public Boolean add(WarehouseLocationAddDto addWarehouseLocationDto) {
        WarehouseLocation info = WarehouseLocationMapper.INSTANCE.addDto2Entity(addWarehouseLocationDto);
        if (addWarehouseLocationDto.getIsAutoFillSpecial() != null && addWarehouseLocationDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWarehouseLocationDto.getIsAutoFill() != null && addWarehouseLocationDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLocationCode(StringUtils.defaultString(info.getLocationCode()));
        info.setLocationName(StringUtils.defaultString(info.getLocationName()));
        info.setAreaId(StringUtils.defaultString(info.getAreaId()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setLocationUnit(StringUtils.defaultString(info.getLocationUnit()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS仓储库位表信息
     *
     * @param addWarehouseLocationDtoList 批量新增WMS仓储库位表信息
     * @return 批量新增WMS仓储库位表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarehouseLocationAddDto> addWarehouseLocationDtoList) {
        List<WarehouseLocation> infoList = WarehouseLocationMapper.INSTANCE.addDtoList2Entity(addWarehouseLocationDtoList);
        if (addWarehouseLocationDtoList.get(0).getIsAutoFill() != null && addWarehouseLocationDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (WarehouseLocation info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLocationCode(StringUtils.defaultString(info.getLocationCode()));
            info.setLocationName(StringUtils.defaultString(info.getLocationName()));
            info.setAreaId(StringUtils.defaultString(info.getAreaId()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setLocationUnit(StringUtils.defaultString(info.getLocationUnit()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS仓储库位表信息
     *
     * @param modifyWarehouseLocationDto 更新WMS仓储库位表信息
     * @return 更新WMS仓储库位表信息
     */
    @Override
    public Boolean update(WarehouseLocationModifyDto modifyWarehouseLocationDto) {
        WarehouseLocation info = WarehouseLocationMapper.INSTANCE.modifyDto2Entity(modifyWarehouseLocationDto);
        if (modifyWarehouseLocationDto.getIsAutoFillSpecial() != null && modifyWarehouseLocationDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWarehouseLocationDto.getIsAutoFill() != null && modifyWarehouseLocationDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WarehouseLocation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WarehouseLocation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS仓储库位表信息
     *
     * @param id WMS仓储库位表Id
     * @return 删除WMS仓储库位表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WarehouseLocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseLocation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS仓储库位表 信息
     *
     * @param queryWarehouseLocationDto 查询WMS仓储库位表dto
     * @return WMS仓储库位表 信息
     */
    @Override
    public WarehouseLocation queryByModel(WarehouseLocationQueryDto queryWarehouseLocationDto) {
        QueryWrapper<WarehouseLocation> queryWrapper = buildQueryWrapper(queryWarehouseLocationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS仓储库位表ID查询WMS仓储库位表信息
     *
     * @param id WMS仓储库位表ID
     * @return 根据WMS仓储库位表ID查询WMS仓储库位表信息
     */
    @Override
    public WarehouseLocation queryById(String id) {
        QueryWrapper<WarehouseLocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseLocation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS仓储库位表列表（不分页）
     *
     * @param queryWarehouseLocationDto 查询WMS仓储库位表dto
     * @return WMS仓储库位表列表
     */
    @Override
    public List<WarehouseLocation> queryList(WarehouseLocationQueryDto queryWarehouseLocationDto) {

        // 1、查询WMS仓储库位表列表信息
        return dao.selectList(buildQueryWrapper(queryWarehouseLocationDto));
    }


    /**
     * 分页查询WMS仓储库位表列表
     *
     * @param queryWarehouseLocationDto 查询WMS仓储库位表dto
     * @return WMS仓储库位表列表
     */
    @Override
    public PageInfo<WarehouseLocationViewDto> queryWarehouseLocationPage(WarehouseLocationQueryDto queryWarehouseLocationDto) {
        if (queryWarehouseLocationDto.getIndex() != null && queryWarehouseLocationDto.getSize() != null) {
            PageHelper.startPage(queryWarehouseLocationDto.getIndex(), queryWarehouseLocationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS仓储库位表列表信息
        List<WarehouseLocation> infoList = dao.selectList(buildQueryWrapper(queryWarehouseLocationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WarehouseLocation> srcPageInfo = new PageInfo<>(infoList);

        return WarehouseLocationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询最大库位编码
     *
     * @return
     */
    @Override
    public String selectMaxLoactionCode() {
        return dao.selectMaxLoactionCode();
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<WarehouseLocation> buildQueryWrapper(WarehouseLocationQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
