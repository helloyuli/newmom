package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.hanger.dto.add.LineDeptAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineDeptModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.hanger.biz.LineDeptBiz;
import com.cnatii.mom.hanger.dao.LineDeptDao;
import com.cnatii.mom.hanger.entity.LineDept;
import com.cnatii.mom.hanger.mapper.LineDeptMapper;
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
 * 吊挂产线班组详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@Service
public class LineDeptBizImpl extends ServiceImpl<LineDeptDao, LineDept> implements LineDeptBiz {

    private final LineDeptDao dao;

    @Autowired(required = false)
    public LineDeptBizImpl(LineDeptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂产线班组详情表信息
     *
     * @param addLineDeptDto 新增吊挂产线班组详情表信息
     * @return 新增吊挂产线班组详情表信息
     */
    @Override
    public Boolean add(LineDeptAddDto addLineDeptDto) {
        LineDept info = LineDeptMapper.INSTANCE.addDto2Entity(addLineDeptDto);
        if (addLineDeptDto.getIsAutoFillSpecial() != null && addLineDeptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addLineDeptDto.getIsAutoFill() != null && addLineDeptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setLeaderId(StringUtils.defaultString(info.getLeaderId()));
        info.setLeaderName(StringUtils.defaultString(info.getLeaderName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂产线班组详情表信息
     *
     * @param addLineDeptDtoList 批量新增吊挂产线班组详情表信息
     * @return 批量新增吊挂产线班组详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LineDeptAddDto> addLineDeptDtoList) {
        List<LineDept> infoList = LineDeptMapper.INSTANCE.addDtoList2Entity(addLineDeptDtoList);
        if (addLineDeptDtoList.get(0).getIsAutoFill() != null && addLineDeptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addLineDeptDtoList.get(0).getIsAutoFillSpecial() != null && addLineDeptDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (LineDept info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setLeaderId(StringUtils.defaultString(info.getLeaderId()));
            info.setLeaderName(StringUtils.defaultString(info.getLeaderName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新吊挂产线班组详情表信息
     *
     * @param modifyLineDeptDto 更新吊挂产线班组详情表信息
     * @return 更新吊挂产线班组详情表信息
     */
    @Override
    public Boolean update(LineDeptModifyDto modifyLineDeptDto) {
        LineDept info = LineDeptMapper.INSTANCE.modifyDto2Entity(modifyLineDeptDto);
        if (modifyLineDeptDto.getIsAutoFillSpecial() != null && modifyLineDeptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyLineDeptDto.getIsAutoFill() != null && modifyLineDeptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<LineDept> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(LineDept::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂产线班组详情表信息
     *
     * @param id 吊挂产线班组详情表Id
     * @return 删除吊挂产线班组详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<LineDept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineDept::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂产线班组详情表 信息
     *
     * @param queryLineDeptDto 查询吊挂产线班组详情表dto
     * @return 吊挂产线班组详情表 信息
     */
    @Override
    public LineDept queryByModel(LineDeptQueryDto queryLineDeptDto) {
        QueryWrapper<LineDept> queryWrapper = buildQueryWrapper(queryLineDeptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂产线班组详情表ID查询吊挂产线班组详情表信息
     *
     * @param id 吊挂产线班组详情表ID
     * @return 根据吊挂产线班组详情表ID查询吊挂产线班组详情表信息
     */
    @Override
    public LineDept queryById(String id) {
        QueryWrapper<LineDept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineDept::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂产线班组详情表列表（不分页）
     *
     * @param queryLineDeptDto 查询吊挂产线班组详情表dto
     * @return 吊挂产线班组详情表列表
     */
    @Override
    public List<LineDept> queryList(LineDeptQueryDto queryLineDeptDto) {

        // 1、查询吊挂产线班组详情表列表信息
        return dao.selectList(buildQueryWrapper(queryLineDeptDto));
    }


    /**
     * 分页查询吊挂产线班组详情表列表
     *
     * @param queryLineDeptDto 查询吊挂产线班组详情表dto
     * @return 吊挂产线班组详情表列表
     */
    @Override
    public PageInfo<LineDeptViewDto> queryLineDeptPage(LineDeptQueryDto queryLineDeptDto) {
        if (queryLineDeptDto.getIndex() != null && queryLineDeptDto.getSize() != null) {
            PageHelper.startPage(queryLineDeptDto.getIndex(), queryLineDeptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂产线班组详情表列表信息
        List<LineDept> infoList = dao.selectList(buildQueryWrapper(queryLineDeptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<LineDept> srcPageInfo = new PageInfo<>(infoList);

        return LineDeptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂产线班组详情表条件信息
     *
     * @param queryLineDeptDto 查询吊挂产线班组详情表dto
     * @return 查询吊挂产线班组详情表条件
     */
    private QueryWrapper<LineDept> buildQueryWrapper(LineDeptQueryDto queryLineDeptDto) {
        QueryWrapper<LineDept> queryWrapper = new QueryWrapper<>();


        extracted(queryLineDeptDto, queryWrapper);

        // 创建时间条件
        if (queryLineDeptDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryLineDeptDto.getStartCreateTime());
        }
        if (queryLineDeptDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryLineDeptDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryLineDeptDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryLineDeptDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted(LineDeptQueryDto queryLineDeptDto, QueryWrapper<LineDept> queryWrapper) {
        if (CollUtil.isNotEmpty(queryLineDeptDto.getIdList())) {
            queryWrapper.in("id", queryLineDeptDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryLineDeptDto.getTenantId());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getHangerLineId())) {
            queryWrapper.eq("hanger_line_id", queryLineDeptDto.getHangerLineId());
        }

        if (CollUtil.isNotEmpty(queryLineDeptDto.getHangerLineIdList())) {
            queryWrapper.in("hanger_line_id", queryLineDeptDto.getHangerLineIdList());
        }

        if (StrUtil.isNotBlank(queryLineDeptDto.getDeptId())) {
            queryWrapper.eq("dept_id", queryLineDeptDto.getDeptId());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getDeptName())) {
            queryWrapper.eq("dept_name", queryLineDeptDto.getDeptName());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getLeaderId())) {
            queryWrapper.eq("leader_id", queryLineDeptDto.getLeaderId());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getLeaderName())) {
            queryWrapper.eq("leader_name", queryLineDeptDto.getLeaderName());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getCreator())) {
            queryWrapper.eq("creator", queryLineDeptDto.getCreator());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getCreateName())) {
            queryWrapper.eq("create_name", queryLineDeptDto.getCreateName());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getUpdater())) {
            queryWrapper.eq("updater", queryLineDeptDto.getUpdater());
        }


        if (StrUtil.isNotBlank(queryLineDeptDto.getUpdateName())) {
            queryWrapper.eq("update_name", queryLineDeptDto.getUpdateName());
        }


        if (queryLineDeptDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryLineDeptDto.getUpdateTime());
        }


        if (queryLineDeptDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryLineDeptDto.getDelFlag());
        }
    }
}
