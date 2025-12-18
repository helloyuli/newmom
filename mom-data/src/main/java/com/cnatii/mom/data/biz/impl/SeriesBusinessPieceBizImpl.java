package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataSeriesBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesBusinessPieceViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.SeriesBusinessPieceBiz;
import com.cnatii.mom.data.dao.SeriesBusinessPieceDao;
import com.cnatii.mom.data.entity.SeriesBusinessPiece;
import com.cnatii.mom.data.mapper.SeriesBusinessPieceMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 系列业务板块关联表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class SeriesBusinessPieceBizImpl extends ServiceImpl<SeriesBusinessPieceDao, SeriesBusinessPiece> implements SeriesBusinessPieceBiz {

    private final SeriesBusinessPieceDao dao;

    @Autowired(required = false)
    public SeriesBusinessPieceBizImpl(SeriesBusinessPieceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增系列业务板块关联表信息
     *
     * @param addSeriesBusinessPieceDto 新增系列业务板块关联表信息
     * @return 新增系列业务板块关联表信息
     */
    @Override
    public Boolean add(DataSeriesBusinessPieceAddDto addSeriesBusinessPieceDto) {
        SeriesBusinessPiece info = SeriesBusinessPieceMapper.INSTANCE.addDto2Entity(addSeriesBusinessPieceDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setBusinessPieceId(StringUtils.defaultString(info.getBusinessPieceId()));
        info.setSeriesId(StringUtils.defaultString(info.getSeriesId()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增系列业务板块关联表信息
     *
     * @param addSeriesBusinessPieceDtoList 批量新增系列业务板块关联表信息
     * @return 批量新增系列业务板块关联表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataSeriesBusinessPieceAddDto> addSeriesBusinessPieceDtoList) {
        List<SeriesBusinessPiece> infoList = SeriesBusinessPieceMapper.INSTANCE.addDtoList2Entity(addSeriesBusinessPieceDtoList);

        int size = infoList.size();
        int count = 0;
        for (SeriesBusinessPiece info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBusinessPieceId(StringUtils.defaultString(info.getBusinessPieceId()));
            info.setSeriesId(StringUtils.defaultString(info.getSeriesId()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新系列业务板块关联表信息
     *
     * @param modifySeriesBusinessPieceDto 更新系列业务板块关联表信息
     * @return 更新系列业务板块关联表信息
     */
    @Override
    public Boolean update(DataSeriesBusinessPieceModifyDto modifySeriesBusinessPieceDto) {
        SeriesBusinessPiece info = SeriesBusinessPieceMapper.INSTANCE.modifyDto2Entity(modifySeriesBusinessPieceDto);


        UpdateWrapper<SeriesBusinessPiece> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SeriesBusinessPiece::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除系列业务板块关联表信息
     *
     * @param id 系列业务板块关联表Id
     * @return 删除系列业务板块关联表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SeriesBusinessPiece> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeriesBusinessPiece::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询系列业务板块关联表 信息
     *
     * @param querySeriesBusinessPieceDto 查询系列业务板块关联表dto
     * @return 系列业务板块关联表 信息
     */
    @Override
    public SeriesBusinessPiece queryByModel(DataSeriesBusinessPieceQueryDto querySeriesBusinessPieceDto) {
        QueryWrapper<SeriesBusinessPiece> queryWrapper = buildQueryWrapper(querySeriesBusinessPieceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据系列业务板块关联表ID查询系列业务板块关联表信息
     *
     * @param id 系列业务板块关联表ID
     * @return 根据系列业务板块关联表ID查询系列业务板块关联表信息
     */
    @Override
    public SeriesBusinessPiece queryById(String id) {
        QueryWrapper<SeriesBusinessPiece> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeriesBusinessPiece::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询系列业务板块关联表列表（不分页）
     *
     * @param querySeriesBusinessPieceDto 查询系列业务板块关联表dto
     * @return 系列业务板块关联表列表
     */
    @Override
    public List<SeriesBusinessPiece> queryList(DataSeriesBusinessPieceQueryDto querySeriesBusinessPieceDto) {

        // 1、查询系列业务板块关联表列表信息
        return dao.selectList(buildQueryWrapper(querySeriesBusinessPieceDto));
    }


    /**
     * 分页查询系列业务板块关联表列表
     *
     * @param querySeriesBusinessPieceDto 查询系列业务板块关联表dto
     * @return 系列业务板块关联表列表
     */
    @Override
    public PageInfo<DataSeriesBusinessPieceViewDto> querySeriesBusinessPiecePage(DataSeriesBusinessPieceQueryDto querySeriesBusinessPieceDto) {
        if (querySeriesBusinessPieceDto.getIndex() != null && querySeriesBusinessPieceDto.getSize() != null) {
            PageHelper.startPage(querySeriesBusinessPieceDto.getIndex(), querySeriesBusinessPieceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询系列业务板块关联表列表信息
        List<SeriesBusinessPiece> infoList = dao.selectList(buildQueryWrapper(querySeriesBusinessPieceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SeriesBusinessPiece> srcPageInfo = new PageInfo<>(infoList);

        return SeriesBusinessPieceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询系列业务板块关联表条件信息
     *
     * @param querySeriesBusinessPieceDto 查询系列业务板块关联表dto
     * @return 查询系列业务板块关联表条件
     */
    private QueryWrapper<SeriesBusinessPiece> buildQueryWrapper(DataSeriesBusinessPieceQueryDto querySeriesBusinessPieceDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySeriesBusinessPieceDto);
    }
}
