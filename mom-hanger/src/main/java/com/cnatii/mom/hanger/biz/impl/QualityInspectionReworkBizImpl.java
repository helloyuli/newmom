package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.QualityInspectionReworkAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityInspectionReworkModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityInspectionReworkQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityInspectionReworkViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.QualityInspectionReworkBiz;
import com.cnatii.mom.hanger.dao.QualityInspectionReworkDao;
import com.cnatii.mom.hanger.entity.QualityInspectionRework;
import com.cnatii.mom.hanger.mapper.QualityInspectionReworkMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 线外质检返工表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Service
public class QualityInspectionReworkBizImpl extends ServiceImpl<QualityInspectionReworkDao, QualityInspectionRework> implements QualityInspectionReworkBiz {

    private final QualityInspectionReworkDao dao;

    @Autowired(required = false)
    public QualityInspectionReworkBizImpl(QualityInspectionReworkDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线外质检返工表信息
     *
     * @param addQualityInspectionReworkDto 新增线外质检返工表信息
     * @return 新增线外质检返工表信息
     */
    @Override
    public Boolean add(QualityInspectionReworkAddDto addQualityInspectionReworkDto) {
        QualityInspectionRework info = QualityInspectionReworkMapper.INSTANCE.addDto2Entity(addQualityInspectionReworkDto);
        if (addQualityInspectionReworkDto.getIsAutoFillSpecial() != null && addQualityInspectionReworkDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addQualityInspectionReworkDto.getIsAutoFill() != null && addQualityInspectionReworkDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setDefectName(StringUtils.defaultString(info.getDefectName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线外质检返工表信息
     *
     * @param addQualityInspectionReworkDtoList 批量新增线外质检返工表信息
     * @return 批量新增线外质检返工表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityInspectionReworkAddDto> addQualityInspectionReworkDtoList) {
        List<QualityInspectionRework> infoList = QualityInspectionReworkMapper.INSTANCE.addDtoList2Entity(addQualityInspectionReworkDtoList);
        if (addQualityInspectionReworkDtoList.get(0).getIsAutoFill() != null && addQualityInspectionReworkDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addQualityInspectionReworkDtoList.get(0).getIsAutoFillSpecial() != null && addQualityInspectionReworkDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (QualityInspectionRework info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setDefectName(StringUtils.defaultString(info.getDefectName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线外质检返工表信息
     *
     * @param modifyQualityInspectionReworkDto 更新线外质检返工表信息
     * @return 更新线外质检返工表信息
     */
    @Override
    public Boolean update(QualityInspectionReworkModifyDto modifyQualityInspectionReworkDto) {
        QualityInspectionRework info = QualityInspectionReworkMapper.INSTANCE.modifyDto2Entity(modifyQualityInspectionReworkDto);
        if (modifyQualityInspectionReworkDto.getIsAutoFillSpecial() != null && modifyQualityInspectionReworkDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyQualityInspectionReworkDto.getIsAutoFill() != null && modifyQualityInspectionReworkDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<QualityInspectionRework> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(QualityInspectionRework::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线外质检返工表信息
     *
     * @param id 线外质检返工表Id
     * @return 删除线外质检返工表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QualityInspectionRework> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityInspectionRework::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线外质检返工表 信息
     *
     * @param queryQualityInspectionReworkDto 查询线外质检返工表dto
     * @return 线外质检返工表 信息
     */
    @Override
    public QualityInspectionRework queryByModel(QualityInspectionReworkQueryDto queryQualityInspectionReworkDto) {
        QueryWrapper<QualityInspectionRework> queryWrapper = buildQueryWrapper(queryQualityInspectionReworkDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线外质检返工表ID查询线外质检返工表信息
     *
     * @param id 线外质检返工表ID
     * @return 根据线外质检返工表ID查询线外质检返工表信息
     */
    @Override
    public QualityInspectionRework queryById(String id) {
        QueryWrapper<QualityInspectionRework> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityInspectionRework::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线外质检返工表列表（不分页）
     *
     * @param queryQualityInspectionReworkDto 查询线外质检返工表dto
     * @return 线外质检返工表列表
     */
    @Override
    public List<QualityInspectionRework> queryList(QualityInspectionReworkQueryDto queryQualityInspectionReworkDto) {

        // 1、查询线外质检返工表列表信息
        return dao.selectList(buildQueryWrapper(queryQualityInspectionReworkDto));
    }


    /**
     * 分页查询线外质检返工表列表
     *
     * @param queryQualityInspectionReworkDto 查询线外质检返工表dto
     * @return 线外质检返工表列表
     */
    @Override
    public PageInfo<QualityInspectionReworkViewDto> queryQualityInspectionReworkPage(QualityInspectionReworkQueryDto queryQualityInspectionReworkDto) {
        if (queryQualityInspectionReworkDto.getIndex() != null && queryQualityInspectionReworkDto.getSize() != null) {
            PageHelper.startPage(queryQualityInspectionReworkDto.getIndex(), queryQualityInspectionReworkDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线外质检返工表列表信息
        List<QualityInspectionRework> infoList = dao.selectList(buildQueryWrapper(queryQualityInspectionReworkDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityInspectionRework> srcPageInfo = new PageInfo<>(infoList);

        return QualityInspectionReworkMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询线外质检返工表条件信息
     *
     * @param queryQualityInspectionReworkDto 查询线外质检返工表dto
     * @return 查询线外质检返工表条件
     */
    private QueryWrapper<QualityInspectionRework> buildQueryWrapper(QualityInspectionReworkQueryDto queryQualityInspectionReworkDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQualityInspectionReworkDto);
    }
}
