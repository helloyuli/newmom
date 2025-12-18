package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseRequestModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import com.cnatii.mom.product.biz.PurchaseRequestBiz;
import com.cnatii.mom.product.dao.PurchaseRequestDao;
import com.cnatii.mom.product.entity.PurchaseRequest;
import com.cnatii.mom.product.mapper.PurchaseRequestMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 采购申请 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
public class PurchaseRequestBizImpl extends ServiceImpl<PurchaseRequestDao, PurchaseRequest> implements PurchaseRequestBiz {

    private final PurchaseRequestDao dao;

    @Autowired(required = false)
    public PurchaseRequestBizImpl(PurchaseRequestDao dao) {
        this.dao = dao;
    }


    /**
     * 新增采购申请信息
     *
     * @param addPurchaseRequestDto 新增采购申请信息
     * @return 新增采购申请信息
     */
    @Override
    public Boolean add(PurchaseRequestAddDto addPurchaseRequestDto) {
        PurchaseRequest info = PurchaseRequestMapper.INSTANCE.addDto2Entity(addPurchaseRequestDto);
        if (addPurchaseRequestDto.getIsAutoFillSpecial() != null && addPurchaseRequestDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPurchaseRequestDto.getIsAutoFill() != null && addPurchaseRequestDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRequestNumber(StringUtils.defaultString(info.getRequestNumber()));
        info.setPurchaseNumber(StringUtils.defaultString(info.getPurchaseNumber()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMaterialsFactory(StringUtils.defaultString(info.getMaterialsFactory()));
        info.setApplicantName(StringUtils.defaultString(info.getApplicantName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增采购申请信息
     *
     * @param addPurchaseRequestDtoList 批量新增采购申请信息
     * @return 批量新增采购申请信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PurchaseRequestAddDto> addPurchaseRequestDtoList) {
        List<PurchaseRequest> infoList = PurchaseRequestMapper.INSTANCE.addDtoList2Entity(addPurchaseRequestDtoList);
        if (addPurchaseRequestDtoList.get(0).getIsAutoFill() != null && addPurchaseRequestDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (PurchaseRequest info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRequestNumber(StringUtils.defaultString(info.getRequestNumber()));
            info.setPurchaseNumber(StringUtils.defaultString(info.getPurchaseNumber()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMaterialsFactory(StringUtils.defaultString(info.getMaterialsFactory()));
            info.setApplicantName(StringUtils.defaultString(info.getApplicantName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新采购申请信息
     *
     * @param modifyPurchaseRequestDto 更新采购申请信息
     * @return 更新采购申请信息
     */
    @Override
    public Boolean update(PurchaseRequestModifyDto modifyPurchaseRequestDto) {
        PurchaseRequest info = PurchaseRequestMapper.INSTANCE.modifyDto2Entity(modifyPurchaseRequestDto);
        if (modifyPurchaseRequestDto.getIsAutoFillSpecial() != null && modifyPurchaseRequestDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPurchaseRequestDto.getIsAutoFill() != null && modifyPurchaseRequestDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PurchaseRequest> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PurchaseRequest::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除采购申请信息
     *
     * @param id 采购申请Id
     * @return 删除采购申请信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PurchaseRequest> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseRequest::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询采购申请 信息
     *
     * @param queryPurchaseRequestDto 查询采购申请dto
     * @return 采购申请 信息
     */
    @Override
    public PurchaseRequest queryByModel(PurchaseRequestQueryDto queryPurchaseRequestDto) {
        QueryWrapper<PurchaseRequest> queryWrapper = buildQueryWrapper(queryPurchaseRequestDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据采购申请ID查询采购申请信息
     *
     * @param id 采购申请ID
     * @return 根据采购申请ID查询采购申请信息
     */
    @Override
    public PurchaseRequest queryById(String id) {
        QueryWrapper<PurchaseRequest> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseRequest::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询采购申请列表（不分页）
     *
     * @param queryPurchaseRequestDto 查询采购申请dto
     * @return 采购申请列表
     */
    @Override
    public List<PurchaseRequest> queryList(PurchaseRequestQueryDto queryPurchaseRequestDto) {

        // 1、查询采购申请列表信息
        return dao.selectList(buildQueryWrapper(queryPurchaseRequestDto));
    }


    /**
     * 分页查询采购申请列表
     *
     * @param queryPurchaseRequestDto 查询采购申请dto
     * @return 采购申请列表
     */
    @Override
    public PageInfo<PurchaseRequestViewDto> queryPurchaseRequestPage(PurchaseRequestQueryDto queryPurchaseRequestDto) {
        if (queryPurchaseRequestDto.getIndex() != null && queryPurchaseRequestDto.getSize() != null) {
            PageHelper.startPage(queryPurchaseRequestDto.getIndex(), queryPurchaseRequestDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询采购申请列表信息
        List<PurchaseRequest> infoList = dao.selectList(buildQueryWrapper(queryPurchaseRequestDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PurchaseRequest> srcPageInfo = new PageInfo<>(infoList);

        return PurchaseRequestMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询采购申请条件信息
     *
     * @param queryPurchaseRequestDto 查询采购申请dto
     * @return 查询采购申请条件
     */
    private QueryWrapper<PurchaseRequest> buildQueryWrapper(PurchaseRequestQueryDto queryPurchaseRequestDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPurchaseRequestDto);
    }
}
