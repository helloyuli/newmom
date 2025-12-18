package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProcurementArticleAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementArticleModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementArticleQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementArticleViewDto;
import com.cnatii.mom.product.biz.ProcurementArticleBiz;
import com.cnatii.mom.product.dao.ProcurementArticleDao;
import com.cnatii.mom.product.entity.ProcurementArticle;
import com.cnatii.mom.product.mapper.ProcurementArticleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 待采购订单货号表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-05-14
 */
@Service
public class ProcurementArticleBizImpl extends ServiceImpl<ProcurementArticleDao, ProcurementArticle> implements ProcurementArticleBiz {

    private final ProcurementArticleDao dao;

    @Autowired(required = false)
    public ProcurementArticleBizImpl(ProcurementArticleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增待采购订单货号表信息
     *
     * @param addProcurementArticleDto 新增待采购订单货号表信息
     * @return 新增待采购订单货号表信息
     */
    @Override
    public Boolean add(ProcurementArticleAddDto addProcurementArticleDto) {
        ProcurementArticle info = ProcurementArticleMapper.INSTANCE.addDto2Entity(addProcurementArticleDto);
        if (addProcurementArticleDto.getIsAutoFillSpecial() != null && addProcurementArticleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addProcurementArticleDto.getIsAutoFill() != null && addProcurementArticleDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProcurementOrderId(StringUtils.defaultString(info.getProcurementOrderId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增待采购订单货号表信息
     *
     * @param addProcurementArticleDtoList 批量新增待采购订单货号表信息
     * @return 批量新增待采购订单货号表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProcurementArticleAddDto> addProcurementArticleDtoList) {
        List<ProcurementArticle> infoList = ProcurementArticleMapper.INSTANCE.addDtoList2Entity(addProcurementArticleDtoList);
        if (addProcurementArticleDtoList.get(0).getIsAutoFill() != null && addProcurementArticleDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addProcurementArticleDtoList.get(0).getIsAutoFillSpecial() != null && addProcurementArticleDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ProcurementArticle info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProcurementOrderId(StringUtils.defaultString(info.getProcurementOrderId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新待采购订单货号表信息
     *
     * @param modifyProcurementArticleDto 更新待采购订单货号表信息
     * @return 更新待采购订单货号表信息
     */
    @Override
    public Boolean update(ProcurementArticleModifyDto modifyProcurementArticleDto) {
        ProcurementArticle info = ProcurementArticleMapper.INSTANCE.modifyDto2Entity(modifyProcurementArticleDto);
        if (modifyProcurementArticleDto.getIsAutoFillSpecial() != null && modifyProcurementArticleDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyProcurementArticleDto.getIsAutoFill() != null && modifyProcurementArticleDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProcurementArticle> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcurementArticle::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除待采购订单货号表信息
     *
     * @param id 待采购订单货号表Id
     * @return 删除待采购订单货号表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcurementArticle> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcurementArticle::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询待采购订单货号表 信息
     *
     * @param queryProcurementArticleDto 查询待采购订单货号表dto
     * @return 待采购订单货号表 信息
     */
    @Override
    public ProcurementArticle queryByModel(ProcurementArticleQueryDto queryProcurementArticleDto) {
        QueryWrapper<ProcurementArticle> queryWrapper = buildQueryWrapper(queryProcurementArticleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据待采购订单货号表ID查询待采购订单货号表信息
     *
     * @param id 待采购订单货号表ID
     * @return 根据待采购订单货号表ID查询待采购订单货号表信息
     */
    @Override
    public ProcurementArticle queryById(String id) {
        QueryWrapper<ProcurementArticle> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcurementArticle::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询待采购订单货号表列表（不分页）
     *
     * @param queryProcurementArticleDto 查询待采购订单货号表dto
     * @return 待采购订单货号表列表
     */
    @Override
    public List<ProcurementArticle> queryList(ProcurementArticleQueryDto queryProcurementArticleDto) {

        // 1、查询待采购订单货号表列表信息
        return dao.selectList(buildQueryWrapper(queryProcurementArticleDto));
    }


    /**
     * 分页查询待采购订单货号表列表
     *
     * @param queryProcurementArticleDto 查询待采购订单货号表dto
     * @return 待采购订单货号表列表
     */
    @Override
    public PageInfo<ProcurementArticleViewDto> queryProcurementArticlePage(ProcurementArticleQueryDto queryProcurementArticleDto) {
        if (queryProcurementArticleDto.getIndex() != null && queryProcurementArticleDto.getSize() != null) {
            PageHelper.startPage(queryProcurementArticleDto.getIndex(), queryProcurementArticleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询待采购订单货号表列表信息
        List<ProcurementArticle> infoList = dao.selectList(buildQueryWrapper(queryProcurementArticleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcurementArticle> srcPageInfo = new PageInfo<>(infoList);

        return ProcurementArticleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询待采购订单货号表条件信息
     *
     * @param queryProcurementArticleDto 查询待采购订单货号表dto
     * @return 查询待采购订单货号表条件
     */
    private QueryWrapper<ProcurementArticle> buildQueryWrapper(ProcurementArticleQueryDto queryProcurementArticleDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProcurementArticleDto);
    }
}
