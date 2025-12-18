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
import com.cnatii.mom.common.wms.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.wms.biz.WarehouseAreaBiz;
import com.cnatii.mom.wms.dao.WarehouseAreaDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.cnatii.mom.wms.mapper.WarehouseAreaMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS仓储库区表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Service
public class WarehouseAreaBizImpl extends ServiceImpl<WarehouseAreaDao, WarehouseArea> implements WarehouseAreaBiz {

    private final WarehouseAreaDao dao;

    @Autowired(required = false)
    public WarehouseAreaBizImpl(WarehouseAreaDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS仓储库区表信息
     *
     * @param addWarehouseAreaDto 新增WMS仓储库区表信息
     * @return 新增WMS仓储库区表信息
     */
    @Override
    public Boolean add(WarehouseAreaAddDto addWarehouseAreaDto) {
        WarehouseArea info = WarehouseAreaMapper.INSTANCE.addDto2Entity(addWarehouseAreaDto);
        if (addWarehouseAreaDto.getIsAutoFillSpecial() != null && addWarehouseAreaDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWarehouseAreaDto.getIsAutoFill() != null && addWarehouseAreaDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
        info.setAreaName(StringUtils.defaultString(info.getAreaName()));
        info.setAreaType(StringUtils.defaultString(info.getAreaType()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS仓储库区表信息
     *
     * @param addWarehouseAreaDtoList 批量新增WMS仓储库区表信息
     * @return 批量新增WMS仓储库区表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarehouseAreaAddDto> addWarehouseAreaDtoList) {
        List<WarehouseArea> infoList = WarehouseAreaMapper.INSTANCE.addDtoList2Entity(addWarehouseAreaDtoList);
        if (addWarehouseAreaDtoList.get(0).getIsAutoFill() != null && addWarehouseAreaDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (WarehouseArea info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
            info.setAreaName(StringUtils.defaultString(info.getAreaName()));
            info.setAreaType(StringUtils.defaultString(info.getAreaType()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS仓储库区表信息
     *
     * @param modifyWarehouseAreaDto 更新WMS仓储库区表信息
     * @return 更新WMS仓储库区表信息
     */
    @Override
    public Boolean update(WarehouseAreaModifyDto modifyWarehouseAreaDto) {
        WarehouseArea info = WarehouseAreaMapper.INSTANCE.modifyDto2Entity(modifyWarehouseAreaDto);
        if (modifyWarehouseAreaDto.getIsAutoFillSpecial() != null && modifyWarehouseAreaDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWarehouseAreaDto.getIsAutoFill() != null && modifyWarehouseAreaDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WarehouseArea> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WarehouseArea::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS仓储库区表信息
     *
     * @param id WMS仓储库区表Id
     * @return 删除WMS仓储库区表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WarehouseArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseArea::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS仓储库区表 信息
     *
     * @param queryWarehouseAreaDto 查询WMS仓储库区表dto
     * @return WMS仓储库区表 信息
     */
    @Override
    public WarehouseArea queryByModel(WarehouseAreaQueryDto queryWarehouseAreaDto) {
        QueryWrapper<WarehouseArea> queryWrapper = buildQueryWrapper(queryWarehouseAreaDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS仓储库区表ID查询WMS仓储库区表信息
     *
     * @param id WMS仓储库区表ID
     * @return 根据WMS仓储库区表ID查询WMS仓储库区表信息
     */
    @Override
    public WarehouseArea queryById(String id) {
        QueryWrapper<WarehouseArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseArea::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS仓储库区表列表（不分页）
     *
     * @param queryWarehouseAreaDto 查询WMS仓储库区表dto
     * @return WMS仓储库区表列表
     */
    @Override
    public List<WarehouseArea> queryList(WarehouseAreaQueryDto queryWarehouseAreaDto) {

        // 1、查询WMS仓储库区表列表信息
        return dao.selectList(buildQueryWrapper(queryWarehouseAreaDto));
    }


    /**
     * 分页查询WMS仓储库区表列表
     *
     * @param queryWarehouseAreaDto 查询WMS仓储库区表dto
     * @return WMS仓储库区表列表
     */
    @Override
    public PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto) {
        if (queryWarehouseAreaDto.getIndex() != null && queryWarehouseAreaDto.getSize() != null) {
            PageHelper.startPage(queryWarehouseAreaDto.getIndex(), queryWarehouseAreaDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS仓储库区表列表信息
        List<WarehouseArea> infoList = dao.selectList(buildQueryWrapper(queryWarehouseAreaDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WarehouseArea> srcPageInfo = new PageInfo<>(infoList);

        return WarehouseAreaMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询最大的库区编码
     *
     * @return 查询最大的库区编码
     */
    @Override
    public String selectMaxAreaCode() {
        return dao.selectMaxAreaCode();
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<WarehouseArea> buildQueryWrapper(WarehouseAreaQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
