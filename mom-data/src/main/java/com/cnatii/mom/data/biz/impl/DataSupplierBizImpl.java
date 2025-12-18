package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataSupplierAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSupplierModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.DataSupplierBiz;
import com.cnatii.mom.data.dao.DataSupplierDao;
import com.cnatii.mom.data.entity.Supplier;
import com.cnatii.mom.data.mapper.DataSupplierMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 供应商信息维护 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Service
public class DataSupplierBizImpl extends ServiceImpl<DataSupplierDao, Supplier> implements DataSupplierBiz {

    private final DataSupplierDao dao;

    @Autowired(required = false)
    public DataSupplierBizImpl(DataSupplierDao dao) {
        this.dao = dao;
    }


    /**
     * 新增供应商信息维护信息
     *
     * @param addDataSupplierDto 新增供应商信息维护信息
     * @return 新增供应商信息维护信息
     */
    @Override
    public Boolean add(DataSupplierAddDto addDataSupplierDto) {
        Supplier info = DataSupplierMapper.INSTANCE.addDto2Entity(addDataSupplierDto);
        if (addDataSupplierDto.getIsAutoFillSpecial() != null && addDataSupplierDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDataSupplierDto.getIsAutoFill() != null && addDataSupplierDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
        info.setContactName(StringUtils.defaultString(info.getContactName()));
        info.setContactPhone(StringUtils.defaultString(info.getContactPhone()));
        info.setEmail(StringUtils.defaultString(info.getEmail()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增供应商信息维护信息
     *
     * @param addDataSupplierDtoList 批量新增供应商信息维护信息
     * @return 批量新增供应商信息维护信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataSupplierAddDto> addDataSupplierDtoList) {
        List<Supplier> infoList = DataSupplierMapper.INSTANCE.addDtoList2Entity(addDataSupplierDtoList);
        if (addDataSupplierDtoList.get(0).getIsAutoFill() != null && addDataSupplierDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (Supplier info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
            info.setContactName(StringUtils.defaultString(info.getContactName()));
            info.setContactPhone(StringUtils.defaultString(info.getContactPhone()));
            info.setEmail(StringUtils.defaultString(info.getEmail()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新供应商信息维护信息
     *
     * @param modifyDataSupplierDto 更新供应商信息维护信息
     * @return 更新供应商信息维护信息
     */
    @Override
    public Boolean update(DataSupplierModifyDto modifyDataSupplierDto) {
        Supplier info = DataSupplierMapper.INSTANCE.modifyDto2Entity(modifyDataSupplierDto);
        if (modifyDataSupplierDto.getIsAutoFillSpecial() != null && modifyDataSupplierDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDataSupplierDto.getIsAutoFill() != null && modifyDataSupplierDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Supplier> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Supplier::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除供应商信息维护信息
     *
     * @param id 供应商信息维护Id
     * @return 删除供应商信息维护信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Supplier::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询供应商信息维护 信息
     *
     * @param queryDataSupplierDto 查询供应商信息维护dto
     * @return 供应商信息维护 信息
     */
    @Override
    public Supplier queryByModel(DataSupplierQueryDto queryDataSupplierDto) {
        QueryWrapper<Supplier> queryWrapper = buildQueryWrapper(queryDataSupplierDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据供应商信息维护ID查询供应商信息维护信息
     *
     * @param id 供应商信息维护ID
     * @return 根据供应商信息维护ID查询供应商信息维护信息
     */
    @Override
    public Supplier queryById(String id) {
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Supplier::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询供应商信息维护列表（不分页）
     *
     * @param queryDataSupplierDto 查询供应商信息维护dto
     * @return 供应商信息维护列表
     */
    @Override
    public List<Supplier> queryList(DataSupplierQueryDto queryDataSupplierDto) {

        // 1、查询供应商信息维护列表信息
        return dao.selectList(buildQueryWrapper(queryDataSupplierDto));
    }


    /**
     * 分页查询供应商信息维护列表
     *
     * @param queryDataSupplierDto 查询供应商信息维护dto
     * @return 供应商信息维护列表
     */
    @Override
    public PageInfo<DataSupplierViewDto> queryDataSupplierPage(DataSupplierQueryDto queryDataSupplierDto) {
        if (queryDataSupplierDto.getIndex() != null && queryDataSupplierDto.getSize() != null) {
            PageHelper.startPage(queryDataSupplierDto.getIndex(), queryDataSupplierDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询供应商信息维护列表信息
        List<Supplier> infoList = dao.selectList(buildQueryWrapper(queryDataSupplierDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Supplier> srcPageInfo = new PageInfo<>(infoList);

        return DataSupplierMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询供应商信息维护条件信息
     *
     * @param queryDataSupplierDto 查询供应商信息维护dto
     * @return 查询供应商信息维护条件
     */
    private QueryWrapper<Supplier> buildQueryWrapper(DataSupplierQueryDto queryDataSupplierDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDataSupplierDto);
    }
}
