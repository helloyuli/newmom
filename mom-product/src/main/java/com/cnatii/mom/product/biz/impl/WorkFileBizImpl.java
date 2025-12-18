package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.WorkFileViewDto;
import com.cnatii.mom.product.biz.WorkFileBiz;
import com.cnatii.mom.product.dao.WorkFileDao;
import com.cnatii.mom.product.entity.WorkFile;
import com.cnatii.mom.product.mapper.WorkFileMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 生产文件库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class WorkFileBizImpl extends ServiceImpl<WorkFileDao, WorkFile> implements WorkFileBiz {

    private final WorkFileDao dao;

    @Autowired(required = false)
    public WorkFileBizImpl(WorkFileDao dao) {
        this.dao = dao;
    }


    /**
     * 新增生产文件库信息
     *
     * @param addWorkFileDto 新增生产文件库信息
     * @return 新增生产文件库信息
     */
    @Override
    public Boolean add(WorkFileAddDto addWorkFileDto) {
        WorkFile info = WorkFileMapper.INSTANCE.addDto2Entity(addWorkFileDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setLinkId(StringUtils.defaultString(info.getLinkId()));
        info.setFileNode(StringUtils.defaultString(info.getFileNode()));
        info.setFileType(StringUtils.defaultString(info.getFileType()));
        info.setUrl(StringUtils.defaultString(info.getUrl()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产文件库信息
     *
     * @param addWorkFileDtoList 批量新增生产文件库信息
     * @return 批量新增生产文件库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WorkFileAddDto> addWorkFileDtoList) {
        List<WorkFile> infoList = WorkFileMapper.INSTANCE.addDtoList2Entity(addWorkFileDtoList);

        int size = infoList.size();
        int count = 0;
        for (WorkFile info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setLinkId(StringUtils.defaultString(info.getLinkId()));
            info.setFileNode(StringUtils.defaultString(info.getFileNode()));
            info.setFileType(StringUtils.defaultString(info.getFileType()));
            info.setUrl(StringUtils.defaultString(info.getUrl()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新生产文件库信息
     *
     * @param modifyWorkFileDto 更新生产文件库信息
     * @return 更新生产文件库信息
     */
    @Override
    public Boolean update(WorkFileModifyDto modifyWorkFileDto) {
        WorkFile info = WorkFileMapper.INSTANCE.modifyDto2Entity(modifyWorkFileDto);

        UpdateWrapper<WorkFile> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WorkFile::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产文件库信息
     *
     * @param id 生产文件库Id
     * @return 删除生产文件库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WorkFile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkFile::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产文件库 信息
     *
     * @param queryWorkFileDto 查询生产文件库dto
     * @return 生产文件库 信息
     */
    @Override
    public WorkFile queryByModel(WorkFileQueryDto queryWorkFileDto) {
        QueryWrapper<WorkFile> queryWrapper = buildQueryWrapper(queryWorkFileDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产文件库ID查询生产文件库信息
     *
     * @param id 生产文件库ID
     * @return 根据生产文件库ID查询生产文件库信息
     */
    @Override
    public WorkFile queryById(String id) {
        QueryWrapper<WorkFile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkFile::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产文件库列表（不分页）
     *
     * @param queryWorkFileDto 查询生产文件库dto
     * @return 生产文件库列表
     */
    @Override
    public List<WorkFile> queryList(WorkFileQueryDto queryWorkFileDto) {

        // 1、查询生产文件库列表信息
        return dao.selectList(buildQueryWrapper(queryWorkFileDto));
    }

    /**
     * 通过款式工序分析主键查询对应的列表
     *
     * @param analysisId 分析id
     * @return {@link List}<{@link WorkFile}>
     */
    @Override
    public List<WorkFile> queryListByAnalysisId(String analysisId) {
        return null;
    }


    /**
     * 分页查询生产文件库列表
     *
     * @param queryWorkFileDto 查询生产文件库dto
     * @return 生产文件库列表
     */
    @Override
    public PageInfo<WorkFileViewDto> queryWorkFilePage(WorkFileQueryDto queryWorkFileDto) {
        if (queryWorkFileDto.getIndex() != null && queryWorkFileDto.getSize() != null) {
            PageHelper.startPage(queryWorkFileDto.getIndex(), queryWorkFileDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产文件库列表信息
        List<WorkFile> infoList = dao.selectList(buildQueryWrapper(queryWorkFileDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WorkFile> srcPageInfo = new PageInfo<>(infoList);

        return WorkFileMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询生产文件库条件信息
     *
     * @param queryWorkFileDto 查询生产文件库dto
     * @return 查询生产文件库条件
     */
    private QueryWrapper<WorkFile> buildQueryWrapper(WorkFileQueryDto queryWorkFileDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryWorkFileDto);
    }
}
