package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLocalViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingLocalBiz;
import com.cnatii.mom.pdm.dao.SampleClothingLocalDao;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.mapper.SampleClothingLocalMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣库位表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class SampleClothingLocalBizImpl extends ServiceImpl<SampleClothingLocalDao, SampleClothingLocal> implements SampleClothingLocalBiz {

    private final SampleClothingLocalDao dao;

    @Autowired(required = false)
    public SampleClothingLocalBizImpl(SampleClothingLocalDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣库位表信息
     *
     * @param addSampleClothingLocalDto 新增样衣库位表信息
     * @return 新增样衣库位表信息
     */
    @Override
    public Boolean add(SampleClothingLocalAddDto addSampleClothingLocalDto) {
        SampleClothingLocal info = SampleClothingLocalMapper.INSTANCE.addDto2Entity(addSampleClothingLocalDto);
        if (addSampleClothingLocalDto.getIsAutoFillSpecial() != null && addSampleClothingLocalDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSampleClothingLocalDto.getIsAutoFill() != null && addSampleClothingLocalDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLocalId(StringUtils.defaultString(info.getLocalId()));
        info.setLocalCode(StringUtils.defaultString(info.getLocalCode()));
        info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣库位表信息
     *
     * @param addSampleClothingLocalDtoList 批量新增样衣库位表信息
     * @return 批量新增样衣库位表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleClothingLocalAddDto> addSampleClothingLocalDtoList) {
        List<SampleClothingLocal> infoList = SampleClothingLocalMapper.INSTANCE.addDtoList2Entity(addSampleClothingLocalDtoList);
        if (addSampleClothingLocalDtoList.get(0).getIsAutoFill() != null && addSampleClothingLocalDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSampleClothingLocalDtoList.get(0).getIsAutoFillSpecial() != null && addSampleClothingLocalDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SampleClothingLocal info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLocalId(StringUtils.defaultString(info.getLocalId()));
            info.setLocalCode(StringUtils.defaultString(info.getLocalCode()));
            info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));

        }
        return this.saveBatch(infoList);
    }

    /**
     * 批量更新样衣信息
     *
     * @param modifyDtoList
     * @return
     */
    @Override
    public Boolean batchUpdate(List<SampleClothingLocalModifyDto> modifyDtoList) {
        List<SampleClothingLocal> infoList = SampleClothingLocalMapper.INSTANCE.modifyDtoList2Entity(modifyDtoList);
        return this.updateBatchById(infoList);
    }

    /**
     * 批量更新样衣信息
     *
     * @param doList
     * @return
     */
    @Override
    public Boolean batchUpdateByDo(List<SampleClothingLocal> doList) {
        return this.updateBatchById(doList);
    }

    /**
     * 更新样衣库位表信息
     *
     * @param modifySampleClothingLocalDto 更新样衣库位表信息
     * @return 更新样衣库位表信息
     */
    @Override
    public Boolean update(SampleClothingLocalModifyDto modifySampleClothingLocalDto) {
        SampleClothingLocal info = SampleClothingLocalMapper.INSTANCE.modifyDto2Entity(modifySampleClothingLocalDto);
        if (modifySampleClothingLocalDto.getIsAutoFillSpecial() != null && modifySampleClothingLocalDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySampleClothingLocalDto.getIsAutoFill() != null && modifySampleClothingLocalDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleClothingLocal> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleClothingLocal::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣库位表信息
     *
     * @param id 样衣库位表Id
     * @return 删除样衣库位表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SampleClothingLocal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingLocal::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣库位表 信息
     *
     * @param querySampleClothingLocalDto 查询样衣库位表dto
     * @return 样衣库位表 信息
     */
    @Override
    public SampleClothingLocal queryByModel(SampleClothingLocalQueryDto querySampleClothingLocalDto) {
        QueryWrapper<SampleClothingLocal> queryWrapper = buildQueryWrapper(querySampleClothingLocalDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣库位表ID查询样衣库位表信息
     *
     * @param id 样衣库位表ID
     * @return 根据样衣库位表ID查询样衣库位表信息
     */
    @Override
    public SampleClothingLocal queryById(String id) {
        QueryWrapper<SampleClothingLocal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingLocal::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣库位表列表（不分页）
     *
     * @param querySampleClothingLocalDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    @Override
    public List<SampleClothingLocal> queryList(SampleClothingLocalQueryDto querySampleClothingLocalDto) {
        // 1、查询样衣库位表列表信息
        return dao.selectList(buildQueryWrapper(querySampleClothingLocalDto));
    }


    /**
     * 分页查询样衣库位表列表
     *
     * @param querySampleClothingLocalDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    @Override
    public PageInfo<SampleClothingLocalViewDto> querySampleClothingLocalPage(SampleClothingLocalQueryDto querySampleClothingLocalDto) {
        if (querySampleClothingLocalDto.getIndex() != null && querySampleClothingLocalDto.getSize() != null) {
            PageHelper.startPage(querySampleClothingLocalDto.getIndex(), querySampleClothingLocalDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣库位表列表信息
        List<SampleClothingLocal> infoList = dao.selectList(buildQueryWrapper(querySampleClothingLocalDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingLocal> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingLocalMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣库位表条件信息
     *
     * @param querySampleClothingLocalDto 查询样衣库位表dto
     * @return 查询样衣库位表条件
     */
    private QueryWrapper<SampleClothingLocal> buildQueryWrapper(SampleClothingLocalQueryDto querySampleClothingLocalDto) {
        QueryWrapper<SampleClothingLocal> queryWrapper = QueryWrapperUtil.buildQueryWrapper(querySampleClothingLocalDto);

        if (querySampleClothingLocalDto.getIsPackingQuery()) {
            queryWrapper.isNotNull("packing_code");
        }

        return queryWrapper;
    }
}
