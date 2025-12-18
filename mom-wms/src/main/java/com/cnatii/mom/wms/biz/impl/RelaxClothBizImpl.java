package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.wms.RelaxClothStatus;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.RelaxClothAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothViewDto;
import com.cnatii.mom.wms.biz.RelaxClothBiz;
import com.cnatii.mom.wms.dao.RelaxClothDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.RelaxCloth;
import com.cnatii.mom.wms.mapper.RelaxClothMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS松布管理 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Service
public class RelaxClothBizImpl extends ServiceImpl<RelaxClothDao, RelaxCloth> implements RelaxClothBiz {

    private final RelaxClothDao dao;

    @Autowired(required = false)
    public RelaxClothBizImpl(RelaxClothDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS松布管理信息
     *
     * @param addRelaxClothDto 新增WMS松布管理信息
     * @return 新增WMS松布管理信息
     */
    @Override
    public Boolean add(RelaxClothAddDto addRelaxClothDto) {
        RelaxCloth info = RelaxClothMapper.INSTANCE.addDto2Entity(addRelaxClothDto);
        if (addRelaxClothDto.getIsAutoFillSpecial() != null && addRelaxClothDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRelaxClothDto.getIsAutoFill() != null && addRelaxClothDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRelaxClothCode(StringUtils.defaultString(info.getRelaxClothCode()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS松布管理信息
     *
     * @param addRelaxClothDtoList 批量新增WMS松布管理信息
     * @return 批量新增WMS松布管理信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RelaxClothAddDto> addRelaxClothDtoList) {
        List<RelaxCloth> infoList = RelaxClothMapper.INSTANCE.addDtoList2Entity(addRelaxClothDtoList);
        if (addRelaxClothDtoList.get(0).getIsAutoFill() != null && addRelaxClothDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (RelaxCloth info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRelaxClothCode(StringUtils.defaultString(info.getRelaxClothCode()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS松布管理信息
     *
     * @param modifyRelaxClothDto 更新WMS松布管理信息
     * @return 更新WMS松布管理信息
     */
    @Override
    public Boolean update(RelaxClothModifyDto modifyRelaxClothDto) {
        RelaxCloth info = RelaxClothMapper.INSTANCE.modifyDto2Entity(modifyRelaxClothDto);
        if (modifyRelaxClothDto.getIsAutoFillSpecial() != null && modifyRelaxClothDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRelaxClothDto.getIsAutoFill() != null && modifyRelaxClothDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RelaxCloth> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RelaxCloth::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS松布管理信息
     *
     * @param id WMS松布管理Id
     * @return 删除WMS松布管理信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RelaxCloth> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RelaxCloth::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS松布管理 信息
     *
     * @param queryRelaxClothDto 查询WMS松布管理dto
     * @return WMS松布管理 信息
     */
    @Override
    public RelaxCloth queryByModel(RelaxClothQueryDto queryRelaxClothDto) {
        QueryWrapper<RelaxCloth> queryWrapper = buildQueryWrapper(queryRelaxClothDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS松布管理ID查询WMS松布管理信息
     *
     * @param id WMS松布管理ID
     * @return 根据WMS松布管理ID查询WMS松布管理信息
     */
    @Override
    public RelaxCloth queryById(String id) {
        QueryWrapper<RelaxCloth> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RelaxCloth::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS松布管理列表（不分页）
     *
     * @param queryRelaxClothDto 查询WMS松布管理dto
     * @return WMS松布管理列表
     */
    @Override
    public List<RelaxCloth> queryList(RelaxClothQueryDto queryRelaxClothDto) {

        // 1、查询WMS松布管理列表信息
        return dao.selectList(buildQueryWrapper(queryRelaxClothDto));
    }


    /**
     * 分页查询WMS松布管理列表
     *
     * @param queryRelaxClothDto 查询WMS松布管理dto
     * @return WMS松布管理列表
     */
    @Override
    public PageInfo<RelaxClothViewDto> queryRelaxClothPage(RelaxClothQueryDto queryRelaxClothDto) {
        if (queryRelaxClothDto.getIndex() != null && queryRelaxClothDto.getSize() != null) {
            PageHelper.startPage(queryRelaxClothDto.getIndex(), queryRelaxClothDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS松布管理列表信息
        List<RelaxCloth> infoList = dao.selectList(buildQueryWrapper(queryRelaxClothDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RelaxCloth> srcPageInfo = new PageInfo<>(infoList);

        return RelaxClothMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }



    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<RelaxCloth> buildQueryWrapper(RelaxClothQueryDto queryDto) {

        QueryWrapper<RelaxCloth> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);

        if (queryDto.getRelaxClothResultStatus() != null) {
            if (RelaxClothStatus.NOT_PACK_CLOTH_STATUS.getCode().equals(queryDto.getRelaxClothResultStatus())){
                queryWrapper.eq("relax_cloth_result_status", queryDto.getRelaxClothResultStatus());
                queryWrapper.or().eq("relax_cloth_result_status", RelaxClothStatus.NOT_COMPLETE_PACK_CLOTH_STATUS.getCode());
            }else {
                queryWrapper.eq("relax_cloth_result_status", queryDto.getRelaxClothResultStatus());
            }

        }

        return queryWrapper;
    }


}
