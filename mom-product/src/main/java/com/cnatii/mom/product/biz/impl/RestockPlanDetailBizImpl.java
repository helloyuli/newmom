package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.RestockPlanDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.RestockPlanDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.RestockPlanDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.RestockPlanDetailViewDto;
import com.cnatii.mom.product.biz.RestockPlanDetailBiz;
import com.cnatii.mom.product.dao.RestockPlanDetailDao;
import com.cnatii.mom.product.entity.RestockPlanDetail;
import com.cnatii.mom.product.mapper.RestockPlanDetailMapper;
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
 * 补裁计划明细表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@Service
public class RestockPlanDetailBizImpl extends ServiceImpl<RestockPlanDetailDao, RestockPlanDetail> implements RestockPlanDetailBiz {

    private final RestockPlanDetailDao dao;

    @Autowired(required = false)
    public RestockPlanDetailBizImpl(RestockPlanDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增补裁计划明细表信息
     *
     * @param addRestockPlanDetailDto 新增补裁计划明细表信息
     * @return 新增补裁计划明细表信息
     */
    @Override
    public Boolean add(RestockPlanDetailAddDto addRestockPlanDetailDto) {
        RestockPlanDetail info = RestockPlanDetailMapper.INSTANCE.addDto2Entity(addRestockPlanDetailDto);
        if (addRestockPlanDetailDto.getIsAutoFillSpecial() != null && addRestockPlanDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setResponsiblePersonName(StringUtils.defaultString(info.getResponsiblePersonName()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增补裁计划明细表信息
     *
     * @param addRestockPlanDetailDtoList 批量新增补裁计划明细表信息
     * @return 批量新增补裁计划明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RestockPlanDetailAddDto> addRestockPlanDetailDtoList) {
        List<RestockPlanDetail> infoList = RestockPlanDetailMapper.INSTANCE.addDtoList2Entity(addRestockPlanDetailDtoList);
        if (addRestockPlanDetailDtoList.get(0).getIsAutoFillSpecial() != null && addRestockPlanDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (RestockPlanDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setResponsiblePersonName(StringUtils.defaultString(info.getResponsiblePersonName()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新补裁计划明细表信息
     *
     * @param modifyRestockPlanDetailDto 更新补裁计划明细表信息
     * @return 更新补裁计划明细表信息
     */
    @Override
    public Boolean update(RestockPlanDetailModifyDto modifyRestockPlanDetailDto) {
        RestockPlanDetail info = RestockPlanDetailMapper.INSTANCE.modifyDto2Entity(modifyRestockPlanDetailDto);
        if (modifyRestockPlanDetailDto.getIsAutoFillSpecial() != null && modifyRestockPlanDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RestockPlanDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RestockPlanDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除补裁计划明细表信息
     *
     * @param id 补裁计划明细表Id
     * @return 删除补裁计划明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RestockPlanDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RestockPlanDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询补裁计划明细表 信息
     *
     * @param queryRestockPlanDetailDto 查询补裁计划明细表dto
     * @return 补裁计划明细表 信息
     */
    @Override
    public RestockPlanDetail queryByModel(RestockPlanDetailQueryDto queryRestockPlanDetailDto) {
        QueryWrapper<RestockPlanDetail> queryWrapper = buildQueryWrapper(queryRestockPlanDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据补裁计划明细表ID查询补裁计划明细表信息
     *
     * @param id 补裁计划明细表ID
     * @return 根据补裁计划明细表ID查询补裁计划明细表信息
     */
    @Override
    public RestockPlanDetail queryById(String id) {
        QueryWrapper<RestockPlanDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RestockPlanDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询补裁计划明细表列表（不分页）
     *
     * @param queryRestockPlanDetailDto 查询补裁计划明细表dto
     * @return 补裁计划明细表列表
     */
    @Override
    public List<RestockPlanDetail> queryList(RestockPlanDetailQueryDto queryRestockPlanDetailDto) {

        // 1、查询补裁计划明细表列表信息
        return dao.selectList(buildQueryWrapper(queryRestockPlanDetailDto));
    }


    /**
     * 分页查询补裁计划明细表列表
     *
     * @param queryRestockPlanDetailDto 查询补裁计划明细表dto
     * @return 补裁计划明细表列表
     */
    @Override
    public PageInfo<RestockPlanDetailViewDto> queryRestockPlanDetailPage(RestockPlanDetailQueryDto queryRestockPlanDetailDto) {
        if (queryRestockPlanDetailDto.getIndex() != null && queryRestockPlanDetailDto.getSize() != null) {
            PageHelper.startPage(queryRestockPlanDetailDto.getIndex(), queryRestockPlanDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询补裁计划明细表列表信息
        List<RestockPlanDetail> infoList = dao.selectList(buildQueryWrapper(queryRestockPlanDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RestockPlanDetail> srcPageInfo = new PageInfo<>(infoList);

        return RestockPlanDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询补裁计划明细表条件信息
     *
     * @param queryRestockPlanDetailDto 查询补裁计划明细表dto
     * @return 查询补裁计划明细表条件
     */
    private QueryWrapper<RestockPlanDetail> buildQueryWrapper(RestockPlanDetailQueryDto queryRestockPlanDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryRestockPlanDetailDto);
    }
}
