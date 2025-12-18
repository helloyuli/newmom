package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleWorkshopStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleWorkshopStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleWorkshopStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleWorkshopStatusViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisArticleWorkshopStatusBiz;
import com.cnatii.mom.product.dao.ModelAnalysisArticleWorkshopStatusDao;
import com.cnatii.mom.product.entity.ModelAnalysisArticleWorkshopStatus;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleWorkshopStatusMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工价创建货号工段状态表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@Service
public class ModelAnalysisArticleWorkshopStatusBizImpl extends ServiceImpl<ModelAnalysisArticleWorkshopStatusDao, ModelAnalysisArticleWorkshopStatus> implements ModelAnalysisArticleWorkshopStatusBiz {

    private final ModelAnalysisArticleWorkshopStatusDao dao;

    @Autowired(required = false)
    public ModelAnalysisArticleWorkshopStatusBizImpl(ModelAnalysisArticleWorkshopStatusDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工价创建货号工段状态表信息
     *
     * @param addModelAnalysisArticleWorkshopStatusDto 新增工价创建货号工段状态表信息
     * @return 新增工价创建货号工段状态表信息
     */
    @Override
    public Boolean add(ModelAnalysisArticleWorkshopStatusAddDto addModelAnalysisArticleWorkshopStatusDto) {
        ModelAnalysisArticleWorkshopStatus info = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.addDto2Entity(addModelAnalysisArticleWorkshopStatusDto);
        if (addModelAnalysisArticleWorkshopStatusDto.getIsAutoFillSpecial() != null && addModelAnalysisArticleWorkshopStatusDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelAnalysisArticleWorkshopStatusDto.getIsAutoFill() != null && addModelAnalysisArticleWorkshopStatusDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setSuit(StringUtils.defaultString(info.getSuit()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
        info.setWorkshopNo(StringUtils.defaultString(info.getWorkshopNo()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setConfirmPerson(StringUtils.defaultString(info.getConfirmPerson()));
        info.setConfirmPersonName(StringUtils.defaultString(info.getConfirmPersonName()));
        info.setConfirmMemo(StringUtils.defaultString(info.getConfirmMemo()));
        info.setPassAuditPath(StringUtils.defaultString(info.getPassAuditPath()));
        info.setAuditPerson(StringUtils.defaultString(info.getAuditPerson()));
        info.setAuditPersonName(StringUtils.defaultString(info.getAuditPersonName()));
        info.setAuditMemo(StringUtils.defaultString(info.getAuditMemo()));
        info.setProduceArticleNo(StringUtils.defaultString(info.getProduceArticleNo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工价创建货号工段状态表信息
     *
     * @param addModelAnalysisArticleWorkshopStatusDtoList 批量新增工价创建货号工段状态表信息
     * @return 批量新增工价创建货号工段状态表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisArticleWorkshopStatusAddDto> addModelAnalysisArticleWorkshopStatusDtoList) {
        List<ModelAnalysisArticleWorkshopStatus> infoList = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.addDtoList2Entity(addModelAnalysisArticleWorkshopStatusDtoList);
        if (addModelAnalysisArticleWorkshopStatusDtoList.get(0).getIsAutoFill() != null && addModelAnalysisArticleWorkshopStatusDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelAnalysisArticleWorkshopStatusDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisArticleWorkshopStatusDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelAnalysisArticleWorkshopStatus info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setSuit(StringUtils.defaultString(info.getSuit()));
            info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
            info.setWorkshopNo(StringUtils.defaultString(info.getWorkshopNo()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setConfirmPerson(StringUtils.defaultString(info.getConfirmPerson()));
            info.setConfirmPersonName(StringUtils.defaultString(info.getConfirmPersonName()));
            info.setConfirmMemo(StringUtils.defaultString(info.getConfirmMemo()));
            info.setPassAuditPath(StringUtils.defaultString(info.getPassAuditPath()));
            info.setAuditPerson(StringUtils.defaultString(info.getAuditPerson()));
            info.setAuditPersonName(StringUtils.defaultString(info.getAuditPersonName()));
            info.setAuditMemo(StringUtils.defaultString(info.getAuditMemo()));
            info.setProduceArticleNo(StringUtils.defaultString(info.getProduceArticleNo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工价创建货号工段状态表信息
     *
     * @param modifyModelAnalysisArticleWorkshopStatusDto 更新工价创建货号工段状态表信息
     * @return 更新工价创建货号工段状态表信息
     */
    @Override
    public Boolean update(ModelAnalysisArticleWorkshopStatusModifyDto modifyModelAnalysisArticleWorkshopStatusDto) {
        ModelAnalysisArticleWorkshopStatus info = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisArticleWorkshopStatusDto);
        if (modifyModelAnalysisArticleWorkshopStatusDto.getIsAutoFillSpecial() != null && modifyModelAnalysisArticleWorkshopStatusDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelAnalysisArticleWorkshopStatusDto.getIsAutoFill() != null && modifyModelAnalysisArticleWorkshopStatusDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisArticleWorkshopStatus> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisArticleWorkshopStatus::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工价创建货号工段状态表信息
     *
     * @param id 工价创建货号工段状态表Id
     * @return 删除工价创建货号工段状态表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisArticleWorkshopStatus> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisArticleWorkshopStatus::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工价创建货号工段状态表 信息
     *
     * @param queryModelAnalysisArticleWorkshopStatusDto 查询工价创建货号工段状态表dto
     * @return 工价创建货号工段状态表 信息
     */
    @Override
    public ModelAnalysisArticleWorkshopStatus queryByModel(ModelAnalysisArticleWorkshopStatusQueryDto queryModelAnalysisArticleWorkshopStatusDto) {
        QueryWrapper<ModelAnalysisArticleWorkshopStatus> queryWrapper = buildQueryWrapper(queryModelAnalysisArticleWorkshopStatusDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工价创建货号工段状态表ID查询工价创建货号工段状态表信息
     *
     * @param id 工价创建货号工段状态表ID
     * @return 根据工价创建货号工段状态表ID查询工价创建货号工段状态表信息
     */
    @Override
    public ModelAnalysisArticleWorkshopStatus queryById(String id) {
        QueryWrapper<ModelAnalysisArticleWorkshopStatus> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisArticleWorkshopStatus::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工价创建货号工段状态表列表（不分页）
     *
     * @param queryModelAnalysisArticleWorkshopStatusDto 查询工价创建货号工段状态表dto
     * @return 工价创建货号工段状态表列表
     */
    @Override
    public List<ModelAnalysisArticleWorkshopStatus> queryList(ModelAnalysisArticleWorkshopStatusQueryDto queryModelAnalysisArticleWorkshopStatusDto) {

        // 1、查询工价创建货号工段状态表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisArticleWorkshopStatusDto));
    }


    /**
     * 分页查询工价创建货号工段状态表列表
     *
     * @param queryModelAnalysisArticleWorkshopStatusDto 查询工价创建货号工段状态表dto
     * @return 工价创建货号工段状态表列表
     */
    @Override
    public PageInfo<ModelAnalysisArticleWorkshopStatusViewDto> queryModelAnalysisArticleWorkshopStatusPage(ModelAnalysisArticleWorkshopStatusQueryDto queryModelAnalysisArticleWorkshopStatusDto) {
        if (queryModelAnalysisArticleWorkshopStatusDto.getIndex() != null && queryModelAnalysisArticleWorkshopStatusDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisArticleWorkshopStatusDto.getIndex(), queryModelAnalysisArticleWorkshopStatusDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工价创建货号工段状态表列表信息
        List<ModelAnalysisArticleWorkshopStatus> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisArticleWorkshopStatusDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisArticleWorkshopStatus> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工价创建货号工段状态表条件信息
     *
     * @param queryModelAnalysisArticleWorkshopStatusDto 查询工价创建货号工段状态表dto
     * @return 查询工价创建货号工段状态表条件
     */
    private QueryWrapper<ModelAnalysisArticleWorkshopStatus> buildQueryWrapper(ModelAnalysisArticleWorkshopStatusQueryDto queryModelAnalysisArticleWorkshopStatusDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisArticleWorkshopStatusDto);
    }
}
