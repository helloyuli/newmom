package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLoanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLoanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLoanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLoanViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingLoanBiz;
import com.cnatii.mom.pdm.dao.SampleClothingLoanDao;
import com.cnatii.mom.pdm.entity.SampleClothingLoan;
import com.cnatii.mom.pdm.mapper.SampleClothingLoanMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣借出表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class SampleClothingLoanBizImpl extends ServiceImpl<SampleClothingLoanDao, SampleClothingLoan> implements SampleClothingLoanBiz {

    private final SampleClothingLoanDao dao;

    @Autowired(required = false)
    public SampleClothingLoanBizImpl(SampleClothingLoanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣库位表信息
     *
     * @param addSampleClothingLoanDto 新增样衣库位表信息
     * @return 新增样衣库位表信息
     */
    @Override
    public Boolean add(SampleClothingLoanAddDto addSampleClothingLoanDto) {
        SampleClothingLoan info = SampleClothingLoanMapper.INSTANCE.addDto2Entity(addSampleClothingLoanDto);
        if (addSampleClothingLoanDto.getIsAutoFillSpecial() != null && addSampleClothingLoanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSampleClothingLoanDto.getIsAutoFill() != null && addSampleClothingLoanDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));
        info.setLoanPersonName(StringUtils.defaultString(info.getLoanPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣库位表信息
     *
     * @param addSampleClothingLoanDtoList 批量新增样衣库位表信息
     * @return 批量新增样衣库位表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleClothingLoanAddDto> addSampleClothingLoanDtoList) {
        List<SampleClothingLoan> infoList = SampleClothingLoanMapper.INSTANCE.addDtoList2Entity(addSampleClothingLoanDtoList);
        if (addSampleClothingLoanDtoList.get(0).getIsAutoFill() != null && addSampleClothingLoanDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSampleClothingLoanDtoList.get(0).getIsAutoFillSpecial() != null && addSampleClothingLoanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SampleClothingLoan info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));
            info.setLoanPersonName(StringUtils.defaultString(info.getLoanPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣库位表信息
     *
     * @param modifySampleClothingLoanDto 更新样衣库位表信息
     * @return 更新样衣库位表信息
     */
    @Override
    public Boolean update(SampleClothingLoanModifyDto modifySampleClothingLoanDto) {
        SampleClothingLoan info = SampleClothingLoanMapper.INSTANCE.modifyDto2Entity(modifySampleClothingLoanDto);
        if (modifySampleClothingLoanDto.getIsAutoFillSpecial() != null && modifySampleClothingLoanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySampleClothingLoanDto.getIsAutoFill() != null && modifySampleClothingLoanDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleClothingLoan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleClothingLoan::getId, info.getId());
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
        QueryWrapper<SampleClothingLoan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingLoan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣库位表 信息
     *
     * @param querySampleClothingLoanDto 查询样衣库位表dto
     * @return 样衣库位表 信息
     */
    @Override
    public SampleClothingLoan queryByModel(SampleClothingLoanQueryDto querySampleClothingLoanDto) {
        QueryWrapper<SampleClothingLoan> queryWrapper = buildQueryWrapper(querySampleClothingLoanDto);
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
    public SampleClothingLoan queryById(String id) {
        QueryWrapper<SampleClothingLoan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingLoan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣库位表列表（不分页）
     *
     * @param querySampleClothingLoanDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    @Override
    public List<SampleClothingLoan> queryList(SampleClothingLoanQueryDto querySampleClothingLoanDto) {

        // 1、查询样衣库位表列表信息
        return dao.selectList(buildQueryWrapper(querySampleClothingLoanDto));
    }


    /**
     * 分页查询样衣库位表列表
     *
     * @param querySampleClothingLoanDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    @Override
    public PageInfo<SampleClothingLoanViewDto> querySampleClothingLoanPage(SampleClothingLoanQueryDto querySampleClothingLoanDto) {
        if (querySampleClothingLoanDto.getIndex() != null && querySampleClothingLoanDto.getSize() != null) {
            PageHelper.startPage(querySampleClothingLoanDto.getIndex(), querySampleClothingLoanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣库位表列表信息
        List<SampleClothingLoan> infoList = dao.selectList(buildQueryWrapper(querySampleClothingLoanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingLoan> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingLoanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣库位表条件信息
     *
     * @param querySampleClothingLoanDto 查询样衣库位表dto
     * @return 查询样衣库位表条件
     */
    private QueryWrapper<SampleClothingLoan> buildQueryWrapper(SampleClothingLoanQueryDto querySampleClothingLoanDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySampleClothingLoanDto);
    }
}
