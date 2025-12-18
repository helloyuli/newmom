package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.AgencyNatureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyNatureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.pdm.biz.AgencyNatureBiz;
import com.cnatii.mom.pdm.dao.AgencyNatureDao;
import com.cnatii.mom.pdm.entity.AgencyNature;
import com.cnatii.mom.pdm.mapper.AgencyNatureMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 研发机构属性库 服务实现类
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@Service
public class AgencyNatureBizImpl extends ServiceImpl<AgencyNatureDao, AgencyNature> implements AgencyNatureBiz {

    private final AgencyNatureDao dao;

    @Autowired(required = false)
    public AgencyNatureBizImpl(AgencyNatureDao dao) {
        this.dao = dao;
    }


    /**
     * 新增研发机构属性库信息
     *
     * @param addAgencyNatureDto 新增研发机构属性库信息
     * @return 新增研发机构属性库信息
     */
    @Override
    public Boolean add(AgencyNatureAddDto addAgencyNatureDto) {
        AgencyNature info = AgencyNatureMapper.INSTANCE.addDto2Entity(addAgencyNatureDto);
        if (addAgencyNatureDto.getIsAutoFillSpecial() != null && addAgencyNatureDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addAgencyNatureDto.getIsAutoFill() != null && addAgencyNatureDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setKnittingCode(StringUtils.defaultString(info.getKnittingCode()));
        info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
        info.setGenderTypeCode(StringUtils.defaultString(info.getGenderTypeCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增研发机构属性库信息
     *
     * @param addAgencyNatureDtoList 批量新增研发机构属性库信息
     * @return 批量新增研发机构属性库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AgencyNatureAddDto> addAgencyNatureDtoList) {
        List<AgencyNature> infoList = AgencyNatureMapper.INSTANCE.addDtoList2Entity(addAgencyNatureDtoList);
        if (addAgencyNatureDtoList.get(0).getIsAutoFill() != null && addAgencyNatureDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addAgencyNatureDtoList.get(0).getIsAutoFillSpecial() != null && addAgencyNatureDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (AgencyNature info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setKnittingCode(StringUtils.defaultString(info.getKnittingCode()));
            info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
            info.setGenderTypeCode(StringUtils.defaultString(info.getGenderTypeCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新研发机构属性库信息
     *
     * @param modifyAgencyNatureDto 更新研发机构属性库信息
     * @return 更新研发机构属性库信息
     */
    @Override
    public Boolean update(AgencyNatureModifyDto modifyAgencyNatureDto) {
        AgencyNature info = AgencyNatureMapper.INSTANCE.modifyDto2Entity(modifyAgencyNatureDto);
        if (modifyAgencyNatureDto.getIsAutoFillSpecial() != null && modifyAgencyNatureDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }

        if (modifyAgencyNatureDto.getIsAutoFill() != null && modifyAgencyNatureDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

//        if (StrUtil.isBlank(info.getBrandId())){
//            info.setBrandId(null);
//        }
//
//        if (StrUtil.isBlank(info.getStyleClassifyId())){
//            info.setStyleClassifyId(null);
//        }
//
//        if (StrUtil.isBlank(info.getKnittingCode())){
//            info.setKnittingCode(null);
//        }
//
//        if (StrUtil.isBlank(info.getClothingTypeCode())){
//            info.setClothingTypeCode(null);
//        }
//
//        if (StrUtil.isBlank(info.getGenderTypeCode())){
//            info.setGenderTypeCode(null);
//        }

        UpdateWrapper<AgencyNature> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AgencyNature::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除研发机构属性库信息
     *
     * @param id 研发机构属性库Id
     * @return 删除研发机构属性库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AgencyNature> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgencyNature::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询研发机构属性库 信息
     *
     * @param queryAgencyNatureDto 查询研发机构属性库dto
     * @return 研发机构属性库 信息
     */
    @Override
    public AgencyNature queryByModel(AgencyNatureQueryDto queryAgencyNatureDto) {
        QueryWrapper<AgencyNature> queryWrapper = buildQueryWrapper(queryAgencyNatureDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据研发机构属性库ID查询研发机构属性库信息
     *
     * @param id 研发机构属性库ID
     * @return 根据研发机构属性库ID查询研发机构属性库信息
     */
    @Override
    public AgencyNature queryById(String id) {
        QueryWrapper<AgencyNature> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgencyNature::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询研发机构属性库列表（不分页）
     *
     * @param queryAgencyNatureDto 查询研发机构属性库dto
     * @return 研发机构属性库列表
     */
    @Override
    public List<AgencyNature> queryList(AgencyNatureQueryDto queryAgencyNatureDto) {

        // 1、查询研发机构属性库列表信息
        return dao.selectList(buildQueryWrapper(queryAgencyNatureDto));
    }


    /**
     * 分页查询研发机构属性库列表
     *
     * @param queryAgencyNatureDto 查询研发机构属性库dto
     * @return 研发机构属性库列表
     */
    @Override
    public PageInfo<AgencyNatureViewDto> queryAgencyNaturePage(AgencyNatureQueryDto queryAgencyNatureDto) {
        if (queryAgencyNatureDto.getIndex() != null && queryAgencyNatureDto.getSize() != null) {
            PageHelper.startPage(queryAgencyNatureDto.getIndex(), queryAgencyNatureDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询研发机构属性库列表信息
        List<AgencyNature> infoList = dao.selectList(buildQueryWrapper(queryAgencyNatureDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AgencyNature> srcPageInfo = new PageInfo<>(infoList);

        return AgencyNatureMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询研发机构属性库条件信息
     *
     * @param queryAgencyNatureDto 查询研发机构属性库dto
     * @return 查询研发机构属性库条件
     */
    private QueryWrapper<AgencyNature> buildQueryWrapper(AgencyNatureQueryDto queryAgencyNatureDto) {
        QueryWrapper<AgencyNature> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryAgencyNatureDto);
        // 组合查询(姓名,工号)
        if (StrUtil.isNotBlank(queryAgencyNatureDto.getUserNameNo())) {
            queryWrapper.and(wrapper -> wrapper.like("user_name", queryAgencyNatureDto.getUserNameNo())
                    .or().like("work_no", queryAgencyNatureDto.getUserNameNo()));
        }
        return queryWrapper;
    }
}
