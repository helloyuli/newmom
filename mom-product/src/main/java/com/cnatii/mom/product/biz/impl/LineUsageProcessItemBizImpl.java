package com.cnatii.mom.product.biz.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.LineUsageProcessItemAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageProcessItemModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessItemQueryDto;
import com.cnatii.mom.product.biz.LineUsageProcessItemBiz;
import com.cnatii.mom.product.dao.LineUsageProcessItemDao;
import com.cnatii.mom.product.entity.LineUsageProcessItem;
import com.cnatii.mom.product.mapper.LineUsageProcessItemMapper;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 线用量工序明细 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@Service
public class LineUsageProcessItemBizImpl extends ServiceImpl<LineUsageProcessItemDao, LineUsageProcessItem> implements LineUsageProcessItemBiz {

    @Resource
    private LineUsageProcessItemDao dao;


    /**
     * 新增线用量工序明细信息
     *
     * @param addLineUsageProcessItemDto 新增线用量工序明细信息
     * @return 新增线用量工序明细信息
     */
    @Override
    public Boolean add(LineUsageProcessItemAddDto addLineUsageProcessItemDto) {
        LineUsageProcessItem info = LineUsageProcessItemMapper.INSTANCE.addDto2Entity(addLineUsageProcessItemDto);
        if (addLineUsageProcessItemDto.getIsAutoFillSpecial() != null && addLineUsageProcessItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineUsageId(StringUtils.defaultString(info.getLineUsageId()));
        info.setLineUsageProcessId(StringUtils.defaultString(info.getLineUsageProcessId()));
        info.setFaceColour(StringUtils.defaultString(info.getFaceColour()));
        info.setFaceMaterialType(StringUtils.defaultString(info.getFaceMaterialType()));
        info.setBottomColour(StringUtils.defaultString(info.getBottomColour()));
        info.setBottomMaterialType(StringUtils.defaultString(info.getBottomMaterialType()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线用量工序明细信息
     *
     * @param addLineUsageProcessItemDtoList 批量新增线用量工序明细信息
     * @return 批量新增线用量工序明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LineUsageProcessItemAddDto> addLineUsageProcessItemDtoList) {
        List<LineUsageProcessItem> infoList = LineUsageProcessItemMapper.INSTANCE.addDtoList2Entity(addLineUsageProcessItemDtoList);
        if (addLineUsageProcessItemDtoList.get(0).getIsAutoFillSpecial() != null && addLineUsageProcessItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (LineUsageProcessItem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineUsageId(StringUtils.defaultString(info.getLineUsageId()));
            info.setLineUsageProcessId(StringUtils.defaultString(info.getLineUsageProcessId()));
            info.setFaceColour(StringUtils.defaultString(info.getFaceColour()));
            info.setFaceMaterialType(StringUtils.defaultString(info.getFaceMaterialType()));
            info.setBottomColour(StringUtils.defaultString(info.getBottomColour()));
            info.setBottomMaterialType(StringUtils.defaultString(info.getBottomMaterialType()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线用量工序明细信息
     *
     * @param modifyLineUsageProcessItemDto 更新线用量工序明细信息
     * @return 更新线用量工序明细信息
     */
    @Override
    public Boolean update(LineUsageProcessItemModifyDto modifyLineUsageProcessItemDto) {
        LineUsageProcessItem info = LineUsageProcessItemMapper.INSTANCE.modifyDto2Entity(modifyLineUsageProcessItemDto);
        if (modifyLineUsageProcessItemDto.getIsAutoFillSpecial() != null && modifyLineUsageProcessItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<LineUsageProcessItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(LineUsageProcessItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线用量工序明细信息
     *
     * @param id 线用量工序明细Id
     * @return 删除线用量工序明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<LineUsageProcessItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsageProcessItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线用量工序明细 信息
     *
     * @param queryLineUsageProcessItemDto 查询线用量工序明细dto
     * @return 线用量工序明细 信息
     */
    @Override
    public LineUsageProcessItem queryByModel(LineUsageProcessItemQueryDto queryLineUsageProcessItemDto) {
        QueryWrapper<LineUsageProcessItem> queryWrapper = buildQueryWrapper(queryLineUsageProcessItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线用量工序明细ID查询线用量工序明细信息
     *
     * @param id 线用量工序明细ID
     * @return 根据线用量工序明细ID查询线用量工序明细信息
     */
    @Override
    public LineUsageProcessItem queryById(String id) {
        QueryWrapper<LineUsageProcessItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsageProcessItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线用量工序明细列表（不分页）
     *
     * @param queryLineUsageProcessItemDto 查询线用量工序明细dto
     * @return 线用量工序明细列表
     */
    @Override
    public List<LineUsageProcessItem> queryList(LineUsageProcessItemQueryDto queryLineUsageProcessItemDto) {
        return dao.selectList(buildQueryWrapper(queryLineUsageProcessItemDto));
    }

    /**
     * 组装查询线用量工序明细条件信息
     *
     * @param queryLineUsageProcessItemDto 查询线用量工序明细dto
     * @return 查询线用量工序明细条件
     */
    private QueryWrapper<LineUsageProcessItem> buildQueryWrapper(LineUsageProcessItemQueryDto queryLineUsageProcessItemDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLineUsageProcessItemDto);
    }
}
