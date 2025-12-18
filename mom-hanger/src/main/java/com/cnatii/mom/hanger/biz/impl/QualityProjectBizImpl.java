package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.QualityProjectAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityProjectModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityProjectQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityProjectViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.QualityProjectBiz;
import com.cnatii.mom.hanger.dao.QualityProjectDao;
import com.cnatii.mom.hanger.entity.QualityProject;
import com.cnatii.mom.hanger.mapper.QualityProjectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂检验项目 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2024-04-28
 */
@Service
public class QualityProjectBizImpl extends ServiceImpl<QualityProjectDao, QualityProject> implements QualityProjectBiz {

    private final QualityProjectDao dao;

    @Autowired(required = false)
    public QualityProjectBizImpl(QualityProjectDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂检验项目信息
     *
     * @param addQualityProjectDto 新增吊挂检验项目信息
     * @return 新增吊挂检验项目信息
     */
    @Override
    public Boolean add(QualityProjectAddDto addQualityProjectDto) {
        QualityProject info = QualityProjectMapper.INSTANCE.addDto2Entity(addQualityProjectDto);
        if (addQualityProjectDto.getIsAutoFillSpecial() != null && addQualityProjectDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addQualityProjectDto.getIsAutoFill() != null && addQualityProjectDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂检验项目信息
     *
     * @param addQualityProjectDtoList 批量新增吊挂检验项目信息
     * @return 批量新增吊挂检验项目信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityProjectAddDto> addQualityProjectDtoList) {
        List<QualityProject> infoList = QualityProjectMapper.INSTANCE.addDtoList2Entity(addQualityProjectDtoList);
        if (addQualityProjectDtoList.get(0).getIsAutoFill() != null && addQualityProjectDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addQualityProjectDtoList.get(0).getIsAutoFillSpecial() != null && addQualityProjectDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (QualityProject info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新吊挂检验项目信息
     *
     * @param modifyQualityProjectDto 更新吊挂检验项目信息
     * @return 更新吊挂检验项目信息
     */
    @Override
    public Boolean update(QualityProjectModifyDto modifyQualityProjectDto) {
        QualityProject info = QualityProjectMapper.INSTANCE.modifyDto2Entity(modifyQualityProjectDto);
        if (modifyQualityProjectDto.getIsAutoFillSpecial() != null && modifyQualityProjectDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyQualityProjectDto.getIsAutoFill() != null && modifyQualityProjectDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<QualityProject> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(QualityProject::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂检验项目信息
     *
     * @param id 吊挂检验项目Id
     * @return 删除吊挂检验项目信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QualityProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityProject::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂检验项目 信息
     *
     * @param queryQualityProjectDto 查询吊挂检验项目dto
     * @return 吊挂检验项目 信息
     */
    @Override
    public QualityProject queryByModel(QualityProjectQueryDto queryQualityProjectDto) {
        QueryWrapper<QualityProject> queryWrapper = buildQueryWrapper(queryQualityProjectDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂检验项目ID查询吊挂检验项目信息
     *
     * @param id 吊挂检验项目ID
     * @return 根据吊挂检验项目ID查询吊挂检验项目信息
     */
    @Override
    public QualityProject queryById(String id) {
        QueryWrapper<QualityProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityProject::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂检验项目列表（不分页）
     *
     * @param queryQualityProjectDto 查询吊挂检验项目dto
     * @return 吊挂检验项目列表
     */
    @Override
    public List<QualityProject> queryList(QualityProjectQueryDto queryQualityProjectDto) {

        // 1、查询吊挂检验项目列表信息
        return dao.selectList(buildQueryWrapper(queryQualityProjectDto));
    }


    /**
     * 分页查询吊挂检验项目列表
     *
     * @param queryQualityProjectDto 查询吊挂检验项目dto
     * @return 吊挂检验项目列表
     */
    @Override
    public PageInfo<QualityProjectViewDto> queryQualityProjectPage(QualityProjectQueryDto queryQualityProjectDto) {
        if (queryQualityProjectDto.getIndex() != null && queryQualityProjectDto.getSize() != null) {
            PageHelper.startPage(queryQualityProjectDto.getIndex(), queryQualityProjectDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂检验项目列表信息
        List<QualityProject> infoList = dao.selectList(buildQueryWrapper(queryQualityProjectDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityProject> srcPageInfo = new PageInfo<>(infoList);

        return QualityProjectMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂检验项目条件信息
     *
     * @param queryQualityProjectDto 查询吊挂检验项目dto
     * @return 查询吊挂检验项目条件
     */
    private QueryWrapper<QualityProject> buildQueryWrapper(QualityProjectQueryDto queryQualityProjectDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQualityProjectDto);
    }
}
