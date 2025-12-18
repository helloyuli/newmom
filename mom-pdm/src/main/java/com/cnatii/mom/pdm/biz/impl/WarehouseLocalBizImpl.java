package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.WarehouseLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseLocalViewDto;
import com.cnatii.mom.pdm.biz.WarehouseLocalBiz;
import com.cnatii.mom.pdm.dao.WarehouseLocalDao;
import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.cnatii.mom.pdm.mapper.WarehouseLocalMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 库位维护表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class WarehouseLocalBizImpl extends ServiceImpl<WarehouseLocalDao, WarehouseLocal> implements WarehouseLocalBiz {

    private final WarehouseLocalDao dao;

    @Autowired(required = false)
    public WarehouseLocalBizImpl(WarehouseLocalDao dao) {
        this.dao = dao;
    }


    /**
     * 新增库位维护表信息
     *
     * @param addWarehouseLocalDto 新增库位维护表信息
     * @return 新增库位维护表信息
     */
    @Override
    public Boolean add(WarehouseLocalAddDto addWarehouseLocalDto) {
        WarehouseLocal info = WarehouseLocalMapper.INSTANCE.addDto2Entity(addWarehouseLocalDto);
        if (addWarehouseLocalDto.getIsAutoFillSpecial() != null && addWarehouseLocalDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWarehouseLocalDto.getIsAutoFill() != null && addWarehouseLocalDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLocalCode(StringUtils.defaultString(info.getLocalCode()));
        info.setLocalName(StringUtils.defaultString(info.getLocalName()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setAreaId(StringUtils.defaultString(info.getAreaId()));
        info.setUnitCode(StringUtils.defaultString(info.getUnitCode()));
        info.setUnitName(StringUtils.defaultString(info.getUnitName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setImgUrl(StringUtils.defaultString(info.getImgUrl()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增库位维护表信息
     *
     * @param addWarehouseLocalDtoList 批量新增库位维护表信息
     * @return 批量新增库位维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarehouseLocalAddDto> addWarehouseLocalDtoList) {
        List<WarehouseLocal> infoList = WarehouseLocalMapper.INSTANCE.addDtoList2Entity(addWarehouseLocalDtoList);
        if (addWarehouseLocalDtoList.get(0).getIsAutoFill() != null && addWarehouseLocalDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWarehouseLocalDtoList.get(0).getIsAutoFillSpecial() != null && addWarehouseLocalDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WarehouseLocal info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLocalCode(StringUtils.defaultString(info.getLocalCode()));
            info.setLocalName(StringUtils.defaultString(info.getLocalName()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setAreaId(StringUtils.defaultString(info.getAreaId()));
            info.setUnitCode(StringUtils.defaultString(info.getUnitCode()));
            info.setUnitName(StringUtils.defaultString(info.getUnitName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setImgUrl(StringUtils.defaultString(info.getImgUrl()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新库位维护表信息
     *
     * @param modifyWarehouseLocalDto 更新库位维护表信息
     * @return 更新库位维护表信息
     */
    @Override
    public Boolean update(WarehouseLocalModifyDto modifyWarehouseLocalDto) {
        WarehouseLocal info = WarehouseLocalMapper.INSTANCE.modifyDto2Entity(modifyWarehouseLocalDto);
        if (modifyWarehouseLocalDto.getIsAutoFillSpecial() != null && modifyWarehouseLocalDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWarehouseLocalDto.getIsAutoFill() != null && modifyWarehouseLocalDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WarehouseLocal> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WarehouseLocal::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除库位维护表信息
     *
     * @param id 库位维护表Id
     * @return 删除库位维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WarehouseLocal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseLocal::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询库位维护表 信息
     *
     * @param queryWarehouseLocalDto 查询库位维护表dto
     * @return 库位维护表 信息
     */
    @Override
    public WarehouseLocal queryByModel(WarehouseLocalQueryDto queryWarehouseLocalDto) {
        QueryWrapper<WarehouseLocal> queryWrapper = buildQueryWrapper(queryWarehouseLocalDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据库位维护表ID查询库位维护表信息
     *
     * @param id 库位维护表ID
     * @return 根据库位维护表ID查询库位维护表信息
     */
    @Override
    public WarehouseLocal queryById(String id) {
        QueryWrapper<WarehouseLocal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseLocal::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询库位维护表列表（不分页）
     *
     * @param queryWarehouseLocalDto 查询库位维护表dto
     * @return 库位维护表列表
     */
    @Override
    public List<WarehouseLocal> queryList(WarehouseLocalQueryDto queryWarehouseLocalDto) {

        // 1、查询库位维护表列表信息
        return dao.selectList(buildQueryWrapper(queryWarehouseLocalDto));
    }

    /**
     * 获取库位维护表列表（不分页）
     *
     * @param warehouseLocalQuery 获取库位维护表列表dto
     * @return 库位维护表列表
     */
    @Override
    public List<WarehouseLocal> queryList(WarehouseLocal warehouseLocalQuery) {

        return dao.selectList(QueryWrapperUtil.buildQueryWrapper(warehouseLocalQuery));
    }


    /**
     * 分页查询库位维护表列表
     *
     * @param queryWarehouseLocalDto 查询库位维护表dto
     * @return 库位维护表列表
     */
    @Override
    public PageInfo<WarehouseLocalViewDto> queryWarehouseLocalPage(WarehouseLocalQueryDto queryWarehouseLocalDto) {
        if (queryWarehouseLocalDto.getIndex() != null && queryWarehouseLocalDto.getSize() != null) {
            PageHelper.startPage(queryWarehouseLocalDto.getIndex(), queryWarehouseLocalDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询库位维护表列表信息
        List<WarehouseLocal> infoList = dao.selectList(buildQueryWrapper(queryWarehouseLocalDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WarehouseLocal> srcPageInfo = new PageInfo<>(infoList);

        return WarehouseLocalMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public int totoalCount() {

        return dao.totoalCount();
    }


    /**
     * 组装查询库位维护表条件信息
     *
     * @param queryWarehouseLocalDto 查询库位维护表dto
     * @return 查询库位维护表条件
     */
    private QueryWrapper<WarehouseLocal> buildQueryWrapper(WarehouseLocalQueryDto queryWarehouseLocalDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryWarehouseLocalDto);
    }
}
