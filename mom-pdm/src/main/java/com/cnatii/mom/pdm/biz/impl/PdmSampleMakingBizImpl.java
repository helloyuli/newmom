package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.PdmSampleMakingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.PdmSampleMakingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.PdmSampleMakingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.PdmSampleMakingViewDto;
import com.cnatii.mom.pdm.biz.PdmSampleMakingBiz;
import com.cnatii.mom.pdm.dao.PdmSampleMakingDao;
import com.cnatii.mom.pdm.entity.PdmSampleMaking;
import com.cnatii.mom.pdm.mapper.PdmSampleMakingMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣打样管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@Service
public class PdmSampleMakingBizImpl extends ServiceImpl<PdmSampleMakingDao, PdmSampleMaking> implements PdmSampleMakingBiz {

    private final PdmSampleMakingDao dao;

    @Autowired(required = false)
    public PdmSampleMakingBizImpl(PdmSampleMakingDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣打样管理信息
     *
     * @param addPdmSampleMakingDto 新增样衣打样管理信息
     * @return 新增样衣打样管理信息
     */
    @Override
    public Boolean add(PdmSampleMakingAddDto addPdmSampleMakingDto) {
        PdmSampleMaking info = PdmSampleMakingMapper.INSTANCE.addDto2Entity(addPdmSampleMakingDto);
        if (addPdmSampleMakingDto.getIsAutoFillSpecial() != null && addPdmSampleMakingDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPdmSampleMakingDto.getIsAutoFill() != null && addPdmSampleMakingDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSampleName(StringUtils.defaultString(info.getSampleName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣打样管理信息
     *
     * @param addPdmSampleMakingDtoList 批量新增样衣打样管理信息
     * @return 批量新增样衣打样管理信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PdmSampleMakingAddDto> addPdmSampleMakingDtoList) {
        List<PdmSampleMaking> infoList = PdmSampleMakingMapper.INSTANCE.addDtoList2Entity(addPdmSampleMakingDtoList);
        if (addPdmSampleMakingDtoList.get(0).getIsAutoFill() != null && addPdmSampleMakingDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPdmSampleMakingDtoList.get(0).getIsAutoFillSpecial() != null && addPdmSampleMakingDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PdmSampleMaking info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSampleName(StringUtils.defaultString(info.getSampleName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣打样管理信息
     *
     * @param modifyPdmSampleMakingDto 更新样衣打样管理信息
     * @return 更新样衣打样管理信息
     */
    @Override
    public Boolean update(PdmSampleMakingModifyDto modifyPdmSampleMakingDto) {
        PdmSampleMaking info = PdmSampleMakingMapper.INSTANCE.modifyDto2Entity(modifyPdmSampleMakingDto);
        if (modifyPdmSampleMakingDto.getIsAutoFillSpecial() != null && modifyPdmSampleMakingDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPdmSampleMakingDto.getIsAutoFill() != null && modifyPdmSampleMakingDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PdmSampleMaking> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PdmSampleMaking::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣打样管理信息
     *
     * @param id 样衣打样管理Id
     * @return 删除样衣打样管理信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PdmSampleMaking> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PdmSampleMaking::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣打样管理 信息
     *
     * @param queryPdmSampleMakingDto 查询样衣打样管理dto
     * @return 样衣打样管理 信息
     */
    @Override
    public PdmSampleMaking queryByModel(PdmSampleMakingQueryDto queryPdmSampleMakingDto) {
        QueryWrapper<PdmSampleMaking> queryWrapper = buildQueryWrapper(queryPdmSampleMakingDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣打样管理ID查询样衣打样管理信息
     *
     * @param id 样衣打样管理ID
     * @return 根据样衣打样管理ID查询样衣打样管理信息
     */
    @Override
    public PdmSampleMaking queryById(String id) {
        QueryWrapper<PdmSampleMaking> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PdmSampleMaking::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣打样管理列表（不分页）
     *
     * @param queryPdmSampleMakingDto 查询样衣打样管理dto
     * @return 样衣打样管理列表
     */
    @Override
    public List<PdmSampleMaking> queryList(PdmSampleMakingQueryDto queryPdmSampleMakingDto) {

        // 1、查询样衣打样管理列表信息
        return dao.selectList(buildQueryWrapper(queryPdmSampleMakingDto));
    }


    /**
     * 分页查询样衣打样管理列表
     *
     * @param queryPdmSampleMakingDto 查询样衣打样管理dto
     * @return 样衣打样管理列表
     */
    @Override
    public PageInfo<PdmSampleMakingViewDto> queryPdmSampleMakingPage(PdmSampleMakingQueryDto queryPdmSampleMakingDto) {
        if (queryPdmSampleMakingDto.getIndex() != null && queryPdmSampleMakingDto.getSize() != null) {
            PageHelper.startPage(queryPdmSampleMakingDto.getIndex(), queryPdmSampleMakingDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣打样管理列表信息
        List<PdmSampleMaking> infoList = dao.selectList(buildQueryWrapper(queryPdmSampleMakingDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PdmSampleMaking> srcPageInfo = new PageInfo<>(infoList);

        return PdmSampleMakingMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣打样管理条件信息
     *
     * @param queryPdmSampleMakingDto 查询样衣打样管理dto
     * @return 查询样衣打样管理条件
     */
    private QueryWrapper<PdmSampleMaking> buildQueryWrapper(PdmSampleMakingQueryDto queryPdmSampleMakingDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPdmSampleMakingDto);
    }
}
