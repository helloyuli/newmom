package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.FinishedTransferRecordAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedTransferRecordModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedTransferRecordQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedTransferRecordViewDto;
import com.cnatii.mom.wms.biz.FinishedTransferRecordBiz;
import com.cnatii.mom.wms.dao.FinishedTransferRecordDao;
import com.cnatii.mom.wms.entity.FinishedTransferRecord;
import com.cnatii.mom.wms.mapper.FinishedTransferRecordMapper;
import com.cnatii.mom.wms.vo.output.PackingAreaReportGetVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 成品仓调拨记录表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Service
public class FinishedTransferRecordBizImpl extends ServiceImpl<FinishedTransferRecordDao, FinishedTransferRecord> implements FinishedTransferRecordBiz {

    private final FinishedTransferRecordDao dao;

    @Autowired(required = false)
    public FinishedTransferRecordBizImpl(FinishedTransferRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增成品仓调拨记录表信息
     *
     * @param addFinishedTransferRecordDto 新增成品仓调拨记录表信息
     * @return 新增成品仓调拨记录表信息
     */
    @Override
    public Boolean add(FinishedTransferRecordAddDto addFinishedTransferRecordDto) {
        FinishedTransferRecord info = FinishedTransferRecordMapper.INSTANCE.addDto2Entity(addFinishedTransferRecordDto);
        if (addFinishedTransferRecordDto.getIsAutoFillSpecial() != null && addFinishedTransferRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPackingAreaId(StringUtils.defaultString(info.getPackingAreaId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPoNum(StringUtils.defaultString(info.getPoNum()));
        info.setRowNo(StringUtils.defaultString(info.getRowNo()));
        info.setOriginalAreaId(StringUtils.defaultString(info.getOriginalAreaId()));
        info.setOriginalAreaName(StringUtils.defaultString(info.getOriginalAreaName()));
        info.setTransferAreaId(StringUtils.defaultString(info.getTransferAreaId()));
        info.setTransferAreaName(StringUtils.defaultString(info.getTransferAreaName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增成品仓调拨记录表信息
     *
     * @param addFinishedTransferRecordDtoList 批量新增成品仓调拨记录表信息
     * @return 批量新增成品仓调拨记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<FinishedTransferRecordAddDto> addFinishedTransferRecordDtoList) {
        List<FinishedTransferRecord> infoList = FinishedTransferRecordMapper.INSTANCE.addDtoList2Entity(addFinishedTransferRecordDtoList);
        if (addFinishedTransferRecordDtoList.get(0).getIsAutoFillSpecial() != null && addFinishedTransferRecordDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (FinishedTransferRecord info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPackingAreaId(StringUtils.defaultString(info.getPackingAreaId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPoNum(StringUtils.defaultString(info.getPoNum()));
            info.setRowNo(StringUtils.defaultString(info.getRowNo()));
            info.setOriginalAreaId(StringUtils.defaultString(info.getOriginalAreaId()));
            info.setOriginalAreaName(StringUtils.defaultString(info.getOriginalAreaName()));
            info.setTransferAreaId(StringUtils.defaultString(info.getTransferAreaId()));
            info.setTransferAreaName(StringUtils.defaultString(info.getTransferAreaName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新成品仓调拨记录表信息
     *
     * @param modifyFinishedTransferRecordDto 更新成品仓调拨记录表信息
     * @return 更新成品仓调拨记录表信息
     */
    @Override
    public Boolean update(FinishedTransferRecordModifyDto modifyFinishedTransferRecordDto) {
        FinishedTransferRecord info = FinishedTransferRecordMapper.INSTANCE.modifyDto2Entity(modifyFinishedTransferRecordDto);
        if (modifyFinishedTransferRecordDto.getIsAutoFillSpecial() != null && modifyFinishedTransferRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<FinishedTransferRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(FinishedTransferRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除成品仓调拨记录表信息
     *
     * @param id 成品仓调拨记录表Id
     * @return 删除成品仓调拨记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<FinishedTransferRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FinishedTransferRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询成品仓调拨记录表 信息
     *
     * @param queryFinishedTransferRecordDto 查询成品仓调拨记录表dto
     * @return 成品仓调拨记录表 信息
     */
    @Override
    public FinishedTransferRecord queryByModel(FinishedTransferRecordQueryDto queryFinishedTransferRecordDto) {
        QueryWrapper<FinishedTransferRecord> queryWrapper = buildQueryWrapper(queryFinishedTransferRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据成品仓调拨记录表ID查询成品仓调拨记录表信息
     *
     * @param id 成品仓调拨记录表ID
     * @return 根据成品仓调拨记录表ID查询成品仓调拨记录表信息
     */
    @Override
    public FinishedTransferRecord queryById(String id) {
        QueryWrapper<FinishedTransferRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FinishedTransferRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询成品仓调拨记录表列表（不分页）
     *
     * @param queryFinishedTransferRecordDto 查询成品仓调拨记录表dto
     * @return 成品仓调拨记录表列表
     */
    @Override
    public List<FinishedTransferRecord> queryList(FinishedTransferRecordQueryDto queryFinishedTransferRecordDto) {

        // 1、查询成品仓调拨记录表列表信息
        return dao.selectList(buildQueryWrapper(queryFinishedTransferRecordDto));
    }


    /**
     * 分页查询成品仓调拨记录表列表
     *
     * @param queryFinishedTransferRecordDto 查询成品仓调拨记录表dto
     * @return 成品仓调拨记录表列表
     */
    @Override
    public PageInfo<FinishedTransferRecordViewDto> queryFinishedTransferRecordPage(FinishedTransferRecordQueryDto queryFinishedTransferRecordDto) {
        if (queryFinishedTransferRecordDto.getIndex() != null && queryFinishedTransferRecordDto.getSize() != null) {
            PageHelper.startPage(queryFinishedTransferRecordDto.getIndex(), queryFinishedTransferRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询成品仓调拨记录表列表信息
        List<FinishedTransferRecord> infoList = dao.selectList(buildQueryWrapper(queryFinishedTransferRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<FinishedTransferRecord> srcPageInfo = new PageInfo<>(infoList);

        return FinishedTransferRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  查询记录列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PackingAreaReportGetVo }>
     */
    @Override
    public List<PackingAreaReportGetVo> queryRecordList(FinishedTransferRecordQueryDto queryDto) {
        QueryWrapper<FinishedTransferRecord> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getTransferDateList()) && queryDto.getTransferDateList().size() > 1) {
            queryWrapper.ge("transfer_date", queryDto.getTransferDateList().get(0));
            queryWrapper.le("transfer_date", queryDto.getTransferDateList().get(1));
        }
        if (StrUtil.isNotBlank(queryDto.getLikeArticleNo())) {
            queryWrapper.like("article_no", queryDto.getLikeArticleNo());
        }
        if (StrUtil.isBlank(queryDto.getLikeArticleNo()) && CollUtil.isEmpty(queryDto.getTransferDateList())) {
            queryWrapper.eq("transfer_date", LocalDate.now());
        }

        return dao.queryRecordList(queryWrapper);
    }


    /**
     * 组装查询成品仓调拨记录表条件信息
     *
     * @param queryFinishedTransferRecordDto 查询成品仓调拨记录表dto
     * @return 查询成品仓调拨记录表条件
     */
    private QueryWrapper<FinishedTransferRecord> buildQueryWrapper(FinishedTransferRecordQueryDto queryFinishedTransferRecordDto) {
        QueryWrapper<FinishedTransferRecord> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryFinishedTransferRecordDto);
        if (CollUtil.isNotEmpty(queryFinishedTransferRecordDto.getTransferDateList()) && queryFinishedTransferRecordDto.getTransferDateList().size() > 1) {
            queryWrapper.ge("transfer_date", queryFinishedTransferRecordDto.getTransferDateList().get(0));
            queryWrapper.le("transfer_date", queryFinishedTransferRecordDto.getTransferDateList().get(1));
        }
        return queryWrapper;
    }
}
