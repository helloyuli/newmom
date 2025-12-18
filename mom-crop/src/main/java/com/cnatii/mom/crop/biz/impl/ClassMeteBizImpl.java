package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.modify.ClassMeteModifyDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.common.enums.crop.MeteStatusEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.ClassMeteBiz;
import com.cnatii.mom.crop.dao.ClassMeteDao;
import com.cnatii.mom.crop.entity.ClassMete;
import com.cnatii.mom.crop.mapper.ClassMeteMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪班组分配 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@Service
public class ClassMeteBizImpl extends ServiceImpl<ClassMeteDao, ClassMete> implements ClassMeteBiz {

    private final ClassMeteDao dao;

    @Autowired(required = false)
    public ClassMeteBizImpl(ClassMeteDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪班组分配信息
     *
     * @param addClassMeteDto 新增裁剪班组分配信息
     * @return 新增裁剪班组分配信息
     */
    @Override
    public Boolean add(ClassMeteAddDto addClassMeteDto) {
        ClassMete info = ClassMeteMapper.INSTANCE.addDto2Entity(addClassMeteDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setItemColour(StringUtils.defaultString(info.getItemColour()));
        info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
        info.setCropPlanNo(StringUtils.defaultString(info.getCropPlanNo()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪班组分配信息
     *
     * @param addClassMeteDtoList 批量新增裁剪班组分配信息
     * @return 批量新增裁剪班组分配信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ClassMeteAddDto> addClassMeteDtoList) {
        List<ClassMete> infoList = ClassMeteMapper.INSTANCE.addDtoList2Entity(addClassMeteDtoList);

        int size = infoList.size();
        int count = 0;
        for (ClassMete info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setItemColour(StringUtils.defaultString(info.getItemColour()));
            info.setCropPlanId(StringUtils.defaultString(info.getCropPlanId()));
            info.setCropPlanNo(StringUtils.defaultString(info.getCropPlanNo()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setCreateTime(LocalDateTime.now());
            info.setUpdateTime(LocalDateTime.now());
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪班组分配信息
     *
     * @param modifyClassMeteDto 更新裁剪班组分配信息
     * @return 更新裁剪班组分配信息
     */
    @Override
    public Boolean update(ClassMeteModifyDto modifyClassMeteDto) {
        ClassMete info = ClassMeteMapper.INSTANCE.modifyDto2Entity(modifyClassMeteDto);

        UpdateWrapper<ClassMete> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ClassMete::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪班组分配信息
     *
     * @param id 裁剪班组分配Id
     * @return 删除裁剪班组分配信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ClassMete> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ClassMete::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪班组分配 信息
     *
     * @param queryClassMeteDto 查询裁剪班组分配dto
     * @return 裁剪班组分配 信息
     */
    @Override
    public ClassMete queryByModel(ClassMeteQueryDto queryClassMeteDto) {
        QueryWrapper<ClassMete> queryWrapper = buildQueryWrapper(queryClassMeteDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪班组分配ID查询裁剪班组分配信息
     *
     * @param id 裁剪班组分配ID
     * @return 根据裁剪班组分配ID查询裁剪班组分配信息
     */
    @Override
    public ClassMete queryById(String id) {
        QueryWrapper<ClassMete> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ClassMete::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪班组分配列表（不分页）
     *
     * @param queryClassMeteDto 查询裁剪班组分配dto
     * @return 裁剪班组分配列表
     */
    @Override
    public List<ClassMete> queryList(ClassMeteQueryDto queryClassMeteDto) {

        // 1、查询裁剪班组分配列表信息
        return dao.selectList(buildQueryWrapper(queryClassMeteDto));
    }


    /**
     * 分页查询裁剪班组分配列表
     *
     * @param queryClassMeteDto 查询裁剪班组分配dto
     * @return 裁剪班组分配列表
     */
    @Override
    public PageInfo<ClassMeteViewDto> queryClassMetePage(ClassMeteQueryDto queryClassMeteDto) {
        if (queryClassMeteDto.getIndex() != null && queryClassMeteDto.getSize() != null) {
            PageHelper.startPage(queryClassMeteDto.getIndex(), queryClassMeteDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪班组分配列表信息
        List<ClassMete> infoList = dao.selectList(buildQueryWrapper(queryClassMeteDto));
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }

        PageInfo<ClassMete> srcPageInfo = new PageInfo<>(infoList);

        return ClassMeteMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean batchClassMete(List<String> idList, String deptId, String deptName) {
        UpdateWrapper<ClassMete> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().set(ClassMete::getDeptId, deptId).set(ClassMete::getDeptName, deptName).set(ClassMete::getStatus, MeteStatusEnum.METED.getCode()).in(ClassMete::getId, idList);
        return dao.update(null, updateWrapper) > 0;
    }

    @Override
    public Boolean delByCropPlanId(String cropPlanId) {
        UpdateWrapper<ClassMete> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().set(ClassMete::getDelFlag, 1).eq(ClassMete::getCropPlanId, cropPlanId);
        return dao.update(null, updateWrapper) > 0;
    }

    /**
     * 组装查询裁剪班组分配条件信息
     *
     * @param queryClassMeteDto 查询裁剪班组分配dto
     * @return 查询裁剪班组分配条件
     */
    private QueryWrapper<ClassMete> buildQueryWrapper(ClassMeteQueryDto queryClassMeteDto) {
        QueryWrapper<ClassMete> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryClassMeteDto);
        if (StrUtil.isNotBlank(queryClassMeteDto.getKeyword())) {
            queryWrapper.eq("article_no", queryClassMeteDto.getKeyword())
                    .or().eq("model_code", queryClassMeteDto.getKeyword());
        }
        return queryWrapper;
    }
}
