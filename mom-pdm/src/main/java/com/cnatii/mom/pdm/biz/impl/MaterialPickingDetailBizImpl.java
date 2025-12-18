package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.MaterialPickingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialPickingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialPickingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialPickingDetailViewDto;
import com.cnatii.mom.pdm.biz.MaterialPickingDetailBiz;
import com.cnatii.mom.pdm.dao.MaterialPickingDetailDao;
import com.cnatii.mom.pdm.entity.MaterialPickingDetail;
import com.cnatii.mom.pdm.mapper.MaterialPickingDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 物料领料明细 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Service
public class MaterialPickingDetailBizImpl extends ServiceImpl<MaterialPickingDetailDao, MaterialPickingDetail> implements MaterialPickingDetailBiz {

    private final MaterialPickingDetailDao dao;

    @Autowired(required = false)
    public MaterialPickingDetailBizImpl(MaterialPickingDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增物料领料明细信息
     *
     * @param addMaterialPickingDetailDto 新增物料领料明细信息
     * @return 新增物料领料明细信息
     */
    @Override
    public Boolean add(MaterialPickingDetailAddDto addMaterialPickingDetailDto) {
        MaterialPickingDetail info = MaterialPickingDetailMapper.INSTANCE.addDto2Entity(addMaterialPickingDetailDto);
        if (addMaterialPickingDetailDto.getIsAutoFillSpecial() != null && addMaterialPickingDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMaterialPickingDetailDto.getIsAutoFill() != null && addMaterialPickingDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPdmMaterialId(StringUtils.defaultString(info.getPdmMaterialId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setPicker(StringUtils.defaultString(info.getPicker()));
        info.setPickerName(StringUtils.defaultString(info.getPickerName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增物料领料明细信息
     *
     * @param addMaterialPickingDetailDtoList 批量新增物料领料明细信息
     * @return 批量新增物料领料明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MaterialPickingDetailAddDto> addMaterialPickingDetailDtoList) {
        List<MaterialPickingDetail> infoList = MaterialPickingDetailMapper.INSTANCE.addDtoList2Entity(addMaterialPickingDetailDtoList);
        if (addMaterialPickingDetailDtoList.get(0).getIsAutoFill() != null && addMaterialPickingDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMaterialPickingDetailDtoList.get(0).getIsAutoFillSpecial() != null && addMaterialPickingDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MaterialPickingDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPdmMaterialId(StringUtils.defaultString(info.getPdmMaterialId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setPicker(StringUtils.defaultString(info.getPicker()));
            info.setPickerName(StringUtils.defaultString(info.getPickerName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新物料领料明细信息
     *
     * @param modifyMaterialPickingDetailDto 更新物料领料明细信息
     * @return 更新物料领料明细信息
     */
    @Override
    public Boolean update(MaterialPickingDetailModifyDto modifyMaterialPickingDetailDto) {
        MaterialPickingDetail info = MaterialPickingDetailMapper.INSTANCE.modifyDto2Entity(modifyMaterialPickingDetailDto);
        if (modifyMaterialPickingDetailDto.getIsAutoFillSpecial() != null && modifyMaterialPickingDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMaterialPickingDetailDto.getIsAutoFill() != null && modifyMaterialPickingDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MaterialPickingDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MaterialPickingDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除物料领料明细信息
     *
     * @param id 物料领料明细Id
     * @return 删除物料领料明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MaterialPickingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MaterialPickingDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询物料领料明细 信息
     *
     * @param queryMaterialPickingDetailDto 查询物料领料明细dto
     * @return 物料领料明细 信息
     */
    @Override
    public MaterialPickingDetail queryByModel(MaterialPickingDetailQueryDto queryMaterialPickingDetailDto) {
        QueryWrapper<MaterialPickingDetail> queryWrapper = buildQueryWrapper(queryMaterialPickingDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据物料领料明细ID查询物料领料明细信息
     *
     * @param id 物料领料明细ID
     * @return 根据物料领料明细ID查询物料领料明细信息
     */
    @Override
    public MaterialPickingDetail queryById(String id) {
        QueryWrapper<MaterialPickingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MaterialPickingDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询物料领料明细列表（不分页）
     *
     * @param queryMaterialPickingDetailDto 查询物料领料明细dto
     * @return 物料领料明细列表
     */
    @Override
    public List<MaterialPickingDetail> queryList(MaterialPickingDetailQueryDto queryMaterialPickingDetailDto) {

        // 1、查询物料领料明细列表信息
        return dao.selectList(buildQueryWrapper(queryMaterialPickingDetailDto));
    }


    /**
     * 分页查询物料领料明细列表
     *
     * @param queryMaterialPickingDetailDto 查询物料领料明细dto
     * @return 物料领料明细列表
     */
    @Override
    public PageInfo<MaterialPickingDetailViewDto> queryMaterialPickingDetailPage(MaterialPickingDetailQueryDto queryMaterialPickingDetailDto) {
        if (queryMaterialPickingDetailDto.getIndex() != null && queryMaterialPickingDetailDto.getSize() != null) {
            PageHelper.startPage(queryMaterialPickingDetailDto.getIndex(), queryMaterialPickingDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询物料领料明细列表信息
        List<MaterialPickingDetail> infoList = dao.selectList(buildQueryWrapper(queryMaterialPickingDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MaterialPickingDetail> srcPageInfo = new PageInfo<>(infoList);

        return MaterialPickingDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询物料领料明细条件信息
     *
     * @param queryMaterialPickingDetailDto 查询物料领料明细dto
     * @return 查询物料领料明细条件
     */
    private QueryWrapper<MaterialPickingDetail> buildQueryWrapper(MaterialPickingDetailQueryDto queryMaterialPickingDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMaterialPickingDetailDto);
    }
}
