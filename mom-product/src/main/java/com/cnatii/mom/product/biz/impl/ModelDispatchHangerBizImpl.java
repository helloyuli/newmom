package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelDispatchHangerAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchHangerModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchHangerQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
import com.cnatii.mom.product.biz.ModelDispatchHangerBiz;
import com.cnatii.mom.product.dao.ModelDispatchHangerDao;
import com.cnatii.mom.product.entity.ModelDispatchHanger;
import com.cnatii.mom.product.mapper.ModelDispatchHangerMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式信息-车缝派工 服务实现类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@Service
public class ModelDispatchHangerBizImpl extends ServiceImpl<ModelDispatchHangerDao, ModelDispatchHanger> implements ModelDispatchHangerBiz {

    private final ModelDispatchHangerDao dao;

    @Autowired(required = false)
    public ModelDispatchHangerBizImpl(ModelDispatchHangerDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式信息-车缝派工信息
     *
     * @param addModelDispatchHangerDto 新增款式信息-车缝派工信息
     * @return 新增款式信息-车缝派工信息
     */
    @Override
    public Boolean add(ModelDispatchHangerAddDto addModelDispatchHangerDto) {
        ModelDispatchHanger info = ModelDispatchHangerMapper.INSTANCE.addDto2Entity(addModelDispatchHangerDto);
        if (addModelDispatchHangerDto.getIsAutoFillSpecial() != null && addModelDispatchHangerDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelDispatchHangerDto.getIsAutoFill() != null && addModelDispatchHangerDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setUserIds(StringUtils.defaultString(info.getUserIds()));
        info.setUserNames(StringUtils.defaultString(info.getUserNames()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式信息-车缝派工信息
     *
     * @param addModelDispatchHangerDtoList 批量新增款式信息-车缝派工信息
     * @return 批量新增款式信息-车缝派工信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelDispatchHangerAddDto> addModelDispatchHangerDtoList) {
        List<ModelDispatchHanger> infoList = ModelDispatchHangerMapper.INSTANCE.addDtoList2Entity(addModelDispatchHangerDtoList);
        if (addModelDispatchHangerDtoList.get(0).getIsAutoFill() != null && addModelDispatchHangerDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelDispatchHangerDtoList.get(0).getIsAutoFillSpecial() != null && addModelDispatchHangerDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelDispatchHanger info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setUserIds(StringUtils.defaultString(info.getUserIds()));
            info.setUserNames(StringUtils.defaultString(info.getUserNames()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式信息-车缝派工信息
     *
     * @param modifyModelDispatchHangerDto 更新款式信息-车缝派工信息
     * @return 更新款式信息-车缝派工信息
     */
    @Override
    public Boolean update(ModelDispatchHangerModifyDto modifyModelDispatchHangerDto) {
        ModelDispatchHanger info = ModelDispatchHangerMapper.INSTANCE.modifyDto2Entity(modifyModelDispatchHangerDto);
        if (modifyModelDispatchHangerDto.getIsAutoFillSpecial() != null && modifyModelDispatchHangerDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelDispatchHangerDto.getIsAutoFill() != null && modifyModelDispatchHangerDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelDispatchHanger> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelDispatchHanger::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式信息-车缝派工信息
     *
     * @param id 款式信息-车缝派工Id
     * @return 删除款式信息-车缝派工信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelDispatchHanger> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDispatchHanger::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式信息-车缝派工 信息
     *
     * @param queryModelDispatchHangerDto 查询款式信息-车缝派工dto
     * @return 款式信息-车缝派工 信息
     */
    @Override
    public ModelDispatchHanger queryByModel(ModelDispatchHangerQueryDto queryModelDispatchHangerDto) {
        QueryWrapper<ModelDispatchHanger> queryWrapper = buildQueryWrapper(queryModelDispatchHangerDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式信息-车缝派工ID查询款式信息-车缝派工信息
     *
     * @param id 款式信息-车缝派工ID
     * @return 根据款式信息-车缝派工ID查询款式信息-车缝派工信息
     */
    @Override
    public ModelDispatchHanger queryById(String id) {
        QueryWrapper<ModelDispatchHanger> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDispatchHanger::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式信息-车缝派工列表（不分页）
     *
     * @param queryModelDispatchHangerDto 查询款式信息-车缝派工dto
     * @return 款式信息-车缝派工列表
     */
    @Override
    public List<ModelDispatchHanger> queryList(ModelDispatchHangerQueryDto queryModelDispatchHangerDto) {

        // 1、查询款式信息-车缝派工列表信息
        return dao.selectList(buildQueryWrapper(queryModelDispatchHangerDto));
    }


    /**
     * 分页查询款式信息-车缝派工列表
     *
     * @param queryModelDispatchHangerDto 查询款式信息-车缝派工dto
     * @return 款式信息-车缝派工列表
     */
    @Override
    public PageInfo<ModelDispatchHangerViewDto> queryModelDispatchHangerPage(ModelDispatchHangerQueryDto queryModelDispatchHangerDto) {
        if (queryModelDispatchHangerDto.getIndex() != null && queryModelDispatchHangerDto.getSize() != null) {
            PageHelper.startPage(queryModelDispatchHangerDto.getIndex(), queryModelDispatchHangerDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式信息-车缝派工列表信息
        List<ModelDispatchHanger> infoList = dao.selectList(buildQueryWrapper(queryModelDispatchHangerDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelDispatchHanger> srcPageInfo = new PageInfo<>(infoList);

        return ModelDispatchHangerMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<ModelDispatchHanger> groupByArticleNo() {
        QueryWrapper<ModelDispatchHanger> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("user_ids", "");
        queryWrapper.groupBy("article_no");
        queryWrapper.select("article_no");
        return dao.selectList(queryWrapper);
    }

    @Override
    public void batchDeleteBy(String articleNo, String lineId) {
        QueryWrapper<ModelDispatchHanger> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("article_no", articleNo);
        queryWrapper.eq("line_id", lineId);
        dao.delete(queryWrapper);
    }

    /**
     * 查询已派工的记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    @Override
    public List<ModelDispatchHangerViewDto> queryArticleList(ModelDispatchHangerQueryDto queryDto) {
        QueryWrapper<ModelDispatchHanger> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", BooleanEnum.NO.getCode());

        if (StrUtil.isNotBlank(queryDto.getLineId())) {
            queryWrapper.eq("a.line_id", queryDto.getLineId());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("a.model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.ne("a.model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("a.article_no", queryDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.ne("a.article_no", queryDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNoLike())) {
            queryWrapper.like("a.article_no", queryDto.getArticleNoLike());
        }
        return dao.queryArticleList(queryWrapper);
    }


    /**
     * 组装查询款式信息-车缝派工条件信息
     *
     * @param queryModelDispatchHangerDto 查询款式信息-车缝派工dto
     * @return 查询款式信息-车缝派工条件
     */
    private QueryWrapper<ModelDispatchHanger> buildQueryWrapper(ModelDispatchHangerQueryDto queryModelDispatchHangerDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelDispatchHangerDto);
    }
}
