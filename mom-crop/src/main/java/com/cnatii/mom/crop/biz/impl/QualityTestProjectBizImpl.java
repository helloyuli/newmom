package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.QualityTestProjectAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestProjectModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.QualityTestProjectBiz;
import com.cnatii.mom.crop.dao.QualityTestProjectDao;
import com.cnatii.mom.crop.entity.QualityTestProject;
import com.cnatii.mom.crop.mapper.QualityTestProjectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 检验项目 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Service
public class QualityTestProjectBizImpl extends ServiceImpl<QualityTestProjectDao, QualityTestProject> implements QualityTestProjectBiz {

    private final QualityTestProjectDao dao;

    @Autowired(required = false)
    public QualityTestProjectBizImpl(QualityTestProjectDao dao) {
        this.dao = dao;
    }


    /**
     * 新增检验项目信息
     *
     * @param addQualityTestProjectDto 新增检验项目信息
     * @return 新增检验项目信息
     */
    @Override
    public Boolean add(QualityTestProjectAddDto addQualityTestProjectDto) {
        QualityTestProject info = QualityTestProjectMapper.INSTANCE.addDto2Entity(addQualityTestProjectDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setTypeId(StringUtils.defaultString(info.getTypeId()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增检验项目信息
     *
     * @param addQualityTestProjectDtoList 批量新增检验项目信息
     * @return 批量新增检验项目信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityTestProjectAddDto> addQualityTestProjectDtoList) {
        List<QualityTestProject> infoList = QualityTestProjectMapper.INSTANCE.addDtoList2Entity(addQualityTestProjectDtoList);

        int size = infoList.size();
        int count = 0;
        for (QualityTestProject info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setTypeId(StringUtils.defaultString(info.getTypeId()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新检验项目信息
     *
     * @param modifyQualityTestProjectDto 更新检验项目信息
     * @return 更新检验项目信息
     */
    @Override
    public Boolean update(QualityTestProjectModifyDto modifyQualityTestProjectDto) {
        QualityTestProject info = QualityTestProjectMapper.INSTANCE.modifyDto2Entity(modifyQualityTestProjectDto);

        UpdateWrapper<QualityTestProject> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(QualityTestProject::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除检验项目信息
     *
     * @param id 检验项目Id
     * @return 删除检验项目信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QualityTestProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityTestProject::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询检验项目 信息
     *
     * @param queryQualityTestProjectDto 查询检验项目dto
     * @return 检验项目 信息
     */
    @Override
    public QualityTestProject queryByModel(QualityTestProjectQueryDto queryQualityTestProjectDto) {
        QueryWrapper<QualityTestProject> queryWrapper = buildQueryWrapper(queryQualityTestProjectDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据检验项目ID查询检验项目信息
     *
     * @param id 检验项目ID
     * @return 根据检验项目ID查询检验项目信息
     */
    @Override
    public QualityTestProject queryById(String id) {
        QueryWrapper<QualityTestProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityTestProject::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询检验项目列表（不分页）
     *
     * @param queryQualityTestProjectDto 查询检验项目dto
     * @return 检验项目列表
     */
    @Override
    public List<QualityTestProject> queryList(QualityTestProjectQueryDto queryQualityTestProjectDto) {

        // 1、查询检验项目列表信息
        return dao.selectList(buildQueryWrapper(queryQualityTestProjectDto));
    }


    /**
     * 分页查询检验项目列表
     *
     * @param queryQualityTestProjectDto 查询检验项目dto
     * @return 检验项目列表
     */
    @Override
    public PageInfo<QualityTestProjectViewDto> queryQualityTestProjectPage(QualityTestProjectQueryDto queryQualityTestProjectDto) {
        if (queryQualityTestProjectDto.getIndex() != null && queryQualityTestProjectDto.getSize() != null) {
            PageHelper.startPage(queryQualityTestProjectDto.getIndex(), queryQualityTestProjectDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询检验项目列表信息
        List<QualityTestProject> infoList = dao.selectList(buildQueryWrapper(queryQualityTestProjectDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityTestProject> srcPageInfo = new PageInfo<>(infoList);

        return QualityTestProjectMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 根据类型代码查询质检信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link QualityTestProjectViewDto }>
     */
    @Override
    public List<QualityTestProjectViewDto> queryListByCode(QualityTestProjectQueryDto queryDto) {
        QueryWrapper<QualityTestProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getCodeList())) {
            queryWrapper.in("a.code", queryDto.getCodeList());
        }
        if (StrUtil.isNotBlank(queryDto.getTypeCode())) {
            queryWrapper.eq("b.code", queryDto.getTypeCode());
        }
        return dao.queryListByCode(queryWrapper);
    }


    /**
     * 组装查询检验项目条件信息
     *
     * @param queryQualityTestProjectDto 查询检验项目dto
     * @return 查询检验项目条件
     */
    private QueryWrapper<QualityTestProject> buildQueryWrapper(QualityTestProjectQueryDto queryQualityTestProjectDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQualityTestProjectDto);
    }
}
