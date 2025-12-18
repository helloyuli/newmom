package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.pdm.biz.WarehouseAreaBiz;
import com.cnatii.mom.pdm.biz.WarehouseLocalBiz;
import com.cnatii.mom.pdm.dao.WarehouseAreaDao;
import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.cnatii.mom.pdm.mapper.WarehouseAreaMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 库区维护表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class WarehouseAreaBizImpl extends ServiceImpl<WarehouseAreaDao, WarehouseArea> implements WarehouseAreaBiz {

    private final WarehouseAreaDao dao;

    @Resource
    private WarehouseLocalBiz warehouseLocalBiz;

    @Autowired(required = false)
    public WarehouseAreaBizImpl(WarehouseAreaDao dao) {
        this.dao = dao;
    }


    /**
     * 新增库区维护表信息
     *
     * @param addWarehouseAreaDto 新增库区维护表信息
     * @return 新增库区维护表信息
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
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setWarehouseCode(StringUtils.defaultString(info.getWarehouseCode()));
        info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
        info.setAreaName(StringUtils.defaultString(info.getAreaName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setImgUrl(StringUtils.defaultString(info.getImgUrl()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增库区维护表信息
     *
     * @param addWarehouseAreaDtoList 批量新增库区维护表信息
     * @return 批量新增库区维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarehouseAreaAddDto> addWarehouseAreaDtoList) {
        List<WarehouseArea> infoList = WarehouseAreaMapper.INSTANCE.addDtoList2Entity(addWarehouseAreaDtoList);
        if (addWarehouseAreaDtoList.get(0).getIsAutoFill() != null && addWarehouseAreaDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWarehouseAreaDtoList.get(0).getIsAutoFillSpecial() != null && addWarehouseAreaDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WarehouseArea info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setWarehouseCode(StringUtils.defaultString(info.getWarehouseCode()));
            info.setAreaCode(StringUtils.defaultString(info.getAreaCode()));
            info.setAreaName(StringUtils.defaultString(info.getAreaName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setImgUrl(StringUtils.defaultString(info.getImgUrl()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新库区维护表信息
     *
     * @param modifyWarehouseAreaDto 更新库区维护表信息
     * @return 更新库区维护表信息
     */
    @Override
    public Boolean update(WarehouseAreaModifyDto modifyWarehouseAreaDto) {
        if (Boolean.FALSE.equals(modifyWarehouseAreaDto.getStatus())) {
            long count = warehouseLocalBiz.count(new LambdaQueryWrapper<WarehouseLocal>()
                    .eq(WarehouseLocal::getAreaId, modifyWarehouseAreaDto.getId())
                    .eq(WarehouseLocal::getStatus, Boolean.TRUE)
            );
            if (count > 0) {
                throw new ServiceException("该库区关联了启用中的库位，不允许关闭");
            }
        }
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
     * 删除库区维护表信息
     *
     * @param id 库区维护表Id
     * @return 删除库区维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WarehouseArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseArea::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询库区维护表 信息
     *
     * @param queryWarehouseAreaDto 查询库区维护表dto
     * @return 库区维护表 信息
     */
    @Override
    public WarehouseArea queryByModel(WarehouseAreaQueryDto queryWarehouseAreaDto) {
        QueryWrapper<WarehouseArea> queryWrapper = buildQueryWrapper(queryWarehouseAreaDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据库区维护表ID查询库区维护表信息
     *
     * @param id 库区维护表ID
     * @return 根据库区维护表ID查询库区维护表信息
     */
    @Override
    public WarehouseArea queryById(String id) {
        QueryWrapper<WarehouseArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarehouseArea::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询库区维护表列表（不分页）
     *
     * @param queryWarehouseAreaDto 查询库区维护表dto
     * @return 库区维护表列表
     */
    @Override
    public List<WarehouseArea> queryList(WarehouseAreaQueryDto queryWarehouseAreaDto) {

        // 1、查询库区维护表列表信息
        return dao.selectList(buildQueryWrapper(queryWarehouseAreaDto));
    }


    /**
     * 分页查询库区维护表列表
     *
     * @param queryWarehouseAreaDto 查询库区维护表dto
     * @return 库区维护表列表
     */
    @Override
    public PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto) {
        if (queryWarehouseAreaDto.getIndex() != null && queryWarehouseAreaDto.getSize() != null) {
            PageHelper.startPage(queryWarehouseAreaDto.getIndex(), queryWarehouseAreaDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询库区维护表列表信息
        List<WarehouseArea> infoList = dao.selectList(buildQueryWrapper(queryWarehouseAreaDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WarehouseArea> srcPageInfo = new PageInfo<>(infoList);

        return WarehouseAreaMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public int totoalCount() {

        return dao.totoalCount();
    }


    /**
     * 组装查询库区维护表条件信息
     *
     * @param queryWarehouseAreaDto 查询库区维护表dto
     * @return 查询库区维护表条件
     */
    private QueryWrapper<WarehouseArea> buildQueryWrapper(WarehouseAreaQueryDto queryWarehouseAreaDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryWarehouseAreaDto);
    }
}
