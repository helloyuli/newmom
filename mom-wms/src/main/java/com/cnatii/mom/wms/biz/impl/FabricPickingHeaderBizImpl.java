package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.FabricPickingHeaderAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingHeaderModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.wms.biz.FabricPickingHeaderBiz;
import com.cnatii.mom.wms.dao.FabricPickingHeaderDao;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.cnatii.mom.wms.entity.FabricPickingHeader;
import com.cnatii.mom.wms.mapper.FabricPickingHeaderMapper;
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
 * 面料领料单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@Service
public class FabricPickingHeaderBizImpl extends ServiceImpl<FabricPickingHeaderDao, FabricPickingHeader> implements FabricPickingHeaderBiz {

    private final FabricPickingHeaderDao dao;

    @Autowired(required = false)
    public FabricPickingHeaderBizImpl(FabricPickingHeaderDao dao) {
        this.dao = dao;
    }


    /**
     * 新增面料领料单主表信息
     *
     * @param addFabricPickingHeaderDto 新增面料领料单主表信息
     * @return 新增面料领料单主表信息
     */
    @Override
    public Boolean add(FabricPickingHeaderAddDto addFabricPickingHeaderDto) {
        FabricPickingHeader info = FabricPickingHeaderMapper.INSTANCE.addDto2Entity(addFabricPickingHeaderDto);
        if (addFabricPickingHeaderDto.getIsAutoFillSpecial() != null && addFabricPickingHeaderDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addFabricPickingHeaderDto.getIsAutoFill() != null && addFabricPickingHeaderDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setInventoryUnit(StringUtils.defaultString(info.getInventoryUnit()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));

        return dao.insert(info) > 0;
    }

    @Override
    public FabricPickingHeader addByDto(FabricPickingHeaderAddDto addFabricPickingHeaderDto) {
        FabricPickingHeader info = FabricPickingHeaderMapper.INSTANCE.addDto2Entity(addFabricPickingHeaderDto);
        if (addFabricPickingHeaderDto.getIsAutoFillSpecial() != null && addFabricPickingHeaderDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addFabricPickingHeaderDto.getIsAutoFill() != null && addFabricPickingHeaderDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setInventoryUnit(StringUtils.defaultString(info.getInventoryUnit()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
        dao.insert(info);

        return info;
    }


    /**
     * 批量新增面料领料单主表信息
     *
     * @param addFabricPickingHeaderDtoList 批量新增面料领料单主表信息
     * @return 批量新增面料领料单主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<FabricPickingHeaderAddDto> addFabricPickingHeaderDtoList) {
        List<FabricPickingHeader> infoList = FabricPickingHeaderMapper.INSTANCE.addDtoList2Entity(addFabricPickingHeaderDtoList);
        if (addFabricPickingHeaderDtoList.get(0).getIsAutoFill() != null && addFabricPickingHeaderDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addFabricPickingHeaderDtoList.get(0).getIsAutoFillSpecial() != null && addFabricPickingHeaderDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (FabricPickingHeader info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setInventoryUnit(StringUtils.defaultString(info.getInventoryUnit()));
            info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新面料领料单主表信息
     *
     * @param modifyFabricPickingHeaderDto 更新面料领料单主表信息
     * @return 更新面料领料单主表信息
     */
    @Override
    public Boolean update(FabricPickingHeaderModifyDto modifyFabricPickingHeaderDto) {
        FabricPickingHeader info = FabricPickingHeaderMapper.INSTANCE.modifyDto2Entity(modifyFabricPickingHeaderDto);
        if (modifyFabricPickingHeaderDto.getIsAutoFillSpecial() != null && modifyFabricPickingHeaderDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyFabricPickingHeaderDto.getIsAutoFill() != null && modifyFabricPickingHeaderDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<FabricPickingHeader> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(FabricPickingHeader::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除面料领料单主表信息
     *
     * @param id 面料领料单主表Id
     * @return 删除面料领料单主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<FabricPickingHeader> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPickingHeader::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询面料领料单主表 信息
     *
     * @param queryFabricPickingHeaderDto 查询面料领料单主表dto
     * @return 面料领料单主表 信息
     */
    @Override
    public FabricPickingHeader queryByModel(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto) {
        QueryWrapper<FabricPickingHeader> queryWrapper = buildQueryWrapper(queryFabricPickingHeaderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据面料领料单主表ID查询面料领料单主表信息
     *
     * @param id 面料领料单主表ID
     * @return 根据面料领料单主表ID查询面料领料单主表信息
     */
    @Override
    public FabricPickingHeader queryById(String id) {
        QueryWrapper<FabricPickingHeader> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPickingHeader::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询面料领料单主表列表（不分页）
     *
     * @param queryFabricPickingHeaderDto 查询面料领料单主表dto
     * @return 面料领料单主表列表
     */
    @Override
    public List<FabricPickingHeader> queryList(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto) {

        // 1、查询面料领料单主表列表信息
        return dao.selectList(buildQueryWrapper(queryFabricPickingHeaderDto));
    }


    /**
     * 分页查询面料领料单主表列表
     *
     * @param queryFabricPickingHeaderDto 查询面料领料单主表dto
     * @return 面料领料单主表列表
     */
    @Override
    public PageInfo<FabricPickingHeaderViewDto> queryFabricPickingHeaderPage(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto) {
        if (queryFabricPickingHeaderDto.getIndex() != null && queryFabricPickingHeaderDto.getSize() != null) {
            PageHelper.startPage(queryFabricPickingHeaderDto.getIndex(), queryFabricPickingHeaderDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询面料领料单主表列表信息
        List<FabricPickingHeader> infoList = dao.selectList(buildQueryWrapper(queryFabricPickingHeaderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<FabricPickingHeader> srcPageInfo = new PageInfo<>(infoList);

        return FabricPickingHeaderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<FabricPickingHeader> buildQueryWrapper(FabricPickingHeaderQueryDto queryDto) {

        QueryWrapper<FabricPickingHeader> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);
        //查询指定字段
        if (CollUtil.isNotEmpty(queryDto.getSelectColumns())){
            queryWrapper.select(queryDto.getSelectColumns());
        }
        if (CollUtil.isNotEmpty(queryDto.getGroupByColumns())){
            queryWrapper.groupBy(queryDto.getGroupByColumns());
        }

        return queryWrapper;
    }

}
