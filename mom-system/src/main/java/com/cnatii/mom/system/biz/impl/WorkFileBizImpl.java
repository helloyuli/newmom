package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.system.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.system.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.system.dto.view.WorkFileViewDto;
import com.cnatii.mom.system.biz.WorkFileBiz;
import com.cnatii.mom.system.dao.WorkFileDao;
import com.cnatii.mom.system.entity.WorkFile;
import com.cnatii.mom.system.mapper.WorkFileMapper;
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
 * 公共文件库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
 */
@Service
public class WorkFileBizImpl extends ServiceImpl<WorkFileDao, WorkFile> implements WorkFileBiz {

    private final WorkFileDao dao;

    @Autowired(required = false)
    public WorkFileBizImpl(WorkFileDao dao) {
        this.dao = dao;
    }


    /**
     * 新增公共文件库信息
     *
     * @param addWorkFileDto 新增公共文件库信息
     * @return 新增公共文件库信息
     */
    @Override
    public Boolean add(WorkFileAddDto addWorkFileDto) {
        WorkFile info = WorkFileMapper.INSTANCE.addDto2Entity(addWorkFileDto);
        if (addWorkFileDto.getIsAutoFillSpecial() != null && addWorkFileDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWorkFileDto.getIsAutoFill() != null && addWorkFileDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLinkId(StringUtils.defaultString(info.getLinkId()));
        info.setFileNode(StringUtils.defaultString(info.getFileNode()));
        info.setFileType(StringUtils.defaultString(info.getFileType()));
        info.setUrl(StringUtils.defaultString(info.getUrl()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增公共文件库信息
     *
     * @param addWorkFileDtoList 批量新增公共文件库信息
     * @return 批量新增公共文件库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WorkFileAddDto> addWorkFileDtoList) {
        List<WorkFile> infoList = WorkFileMapper.INSTANCE.addDtoList2Entity(addWorkFileDtoList);
        if (addWorkFileDtoList.get(0).getIsAutoFill() != null && addWorkFileDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWorkFileDtoList.get(0).getIsAutoFillSpecial() != null && addWorkFileDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WorkFile info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLinkId(StringUtils.defaultString(info.getLinkId()));
            info.setFileNode(StringUtils.defaultString(info.getFileNode()));
            info.setFileType(StringUtils.defaultString(info.getFileType()));
            info.setUrl(StringUtils.defaultString(info.getUrl()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新公共文件库信息
     *
     * @param modifyWorkFileDto 更新公共文件库信息
     * @return 更新公共文件库信息
     */
    @Override
    public Boolean update(WorkFileModifyDto modifyWorkFileDto) {
        WorkFile info = WorkFileMapper.INSTANCE.modifyDto2Entity(modifyWorkFileDto);
        if (modifyWorkFileDto.getIsAutoFillSpecial() != null && modifyWorkFileDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWorkFileDto.getIsAutoFill() != null && modifyWorkFileDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WorkFile> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WorkFile::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除公共文件库信息
     *
     * @param id 公共文件库Id
     * @return 删除公共文件库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WorkFile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkFile::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询公共文件库 信息
     *
     * @param queryWorkFileDto 查询公共文件库dto
     * @return 公共文件库 信息
     */
    @Override
    public WorkFile queryByModel(WorkFileQueryDto queryWorkFileDto) {
        QueryWrapper<WorkFile> queryWrapper = buildQueryWrapper(queryWorkFileDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据公共文件库ID查询公共文件库信息
     *
     * @param id 公共文件库ID
     * @return 根据公共文件库ID查询公共文件库信息
     */
    @Override
    public WorkFile queryById(String id) {
        QueryWrapper<WorkFile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkFile::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询公共文件库列表（不分页）
     *
     * @param queryWorkFileDto 查询公共文件库dto
     * @return 公共文件库列表
     */
    @Override
    public List<WorkFile> queryList(WorkFileQueryDto queryWorkFileDto) {

        // 1、查询公共文件库列表信息
        return dao.selectList(buildQueryWrapper(queryWorkFileDto));
    }


    /**
     * 分页查询公共文件库列表
     *
     * @param queryWorkFileDto 查询公共文件库dto
     * @return 公共文件库列表
     */
    @Override
    public PageInfo<WorkFileViewDto> queryWorkFilePage(WorkFileQueryDto queryWorkFileDto) {
        if (queryWorkFileDto.getIndex() != null && queryWorkFileDto.getSize() != null) {
            PageHelper.startPage(queryWorkFileDto.getIndex(), queryWorkFileDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询公共文件库列表信息
        List<WorkFile> infoList = dao.selectList(buildQueryWrapper(queryWorkFileDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WorkFile> srcPageInfo = new PageInfo<>(infoList);

        return WorkFileMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<WorkFile> buildQueryWrapper(WorkFileQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
