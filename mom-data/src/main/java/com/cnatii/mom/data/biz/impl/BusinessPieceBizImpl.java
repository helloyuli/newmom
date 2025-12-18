package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.BusinessPieceBiz;
import com.cnatii.mom.data.dao.BusinessPieceDao;
import com.cnatii.mom.data.entity.BusinessPiece;
import com.cnatii.mom.data.mapper.BusinessPieceMapper;
import com.cnatii.mom.data.vo.result.BusinessPieceResultDto;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 业务板块库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class BusinessPieceBizImpl extends ServiceImpl<BusinessPieceDao, BusinessPiece> implements BusinessPieceBiz {

    private final BusinessPieceDao dao;

    @Autowired(required = false)
    public BusinessPieceBizImpl(BusinessPieceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增业务板块库信息
     *
     * @param addBusinessPieceDto 新增业务板块库信息
     * @return 新增业务板块库信息
     */
    @Override
    public String add(DataBusinessPieceAddDto addBusinessPieceDto) {
        BusinessPiece info = BusinessPieceMapper.INSTANCE.addDto2Entity(addBusinessPieceDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增业务板块库信息
     *
     * @param addBusinessPieceDtoList 批量新增业务板块库信息
     * @return 批量新增业务板块库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataBusinessPieceAddDto> addBusinessPieceDtoList) {
        List<BusinessPiece> infoList = BusinessPieceMapper.INSTANCE.addDtoList2Entity(addBusinessPieceDtoList);

        int size = infoList.size();
        int count = 0;
        for (BusinessPiece info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新业务板块库信息
     *
     * @param modifyBusinessPieceDto 更新业务板块库信息
     * @return 更新业务板块库信息
     */
    @Override
    public Boolean update(DataBusinessPieceModifyDto modifyBusinessPieceDto) {
        BusinessPiece info = BusinessPieceMapper.INSTANCE.modifyDto2Entity(modifyBusinessPieceDto);


        UpdateWrapper<BusinessPiece> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BusinessPiece::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除业务板块库信息
     *
     * @param id 业务板块库Id
     * @return 删除业务板块库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BusinessPiece> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BusinessPiece::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询业务板块库 信息
     *
     * @param queryBusinessPieceDto 查询业务板块库dto
     * @return 业务板块库 信息
     */
    @Override
    public BusinessPiece queryByModel(DataBusinessPieceQueryDto queryBusinessPieceDto) {
        QueryWrapper<BusinessPiece> queryWrapper = buildQueryWrapper(queryBusinessPieceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据业务板块库ID查询业务板块库信息
     *
     * @param id 业务板块库ID
     * @return 根据业务板块库ID查询业务板块库信息
     */
    @Override
    public BusinessPiece queryById(String id) {
        QueryWrapper<BusinessPiece> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BusinessPiece::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询业务板块库列表（不分页）
     *
     * @param queryBusinessPieceDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    @Override
    public List<BusinessPiece> queryList(DataBusinessPieceQueryDto queryBusinessPieceDto) {

        // 1、查询业务板块库列表信息
        return dao.selectList(buildQueryWrapper(queryBusinessPieceDto));
    }


    /**
     * 分页查询业务板块库列表
     *
     * @param queryBusinessPieceDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    @Override
    public PageInfo<DataBusinessPieceViewDto> queryBusinessPiecePage(DataBusinessPieceQueryDto queryBusinessPieceDto) {
        if (queryBusinessPieceDto.getIndex() != null && queryBusinessPieceDto.getSize() != null) {
            PageHelper.startPage(queryBusinessPieceDto.getIndex(), queryBusinessPieceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询业务板块库列表信息
        List<BusinessPiece> infoList = dao.selectList(buildQueryWrapper(queryBusinessPieceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BusinessPiece> srcPageInfo = new PageInfo<>(infoList);

        return BusinessPieceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<BusinessPieceResultDto> queryBusinessPieceBySeriesIdList(List<String> seriesIdList) {
        return dao.queryBusinessPieceBySeriesIdList(seriesIdList);
    }


    /**
     * 组装查询业务板块库条件信息
     *
     * @param queryBusinessPieceDto 查询业务板块库dto
     * @return 查询业务板块库条件
     */
    private QueryWrapper<BusinessPiece> buildQueryWrapper(DataBusinessPieceQueryDto queryBusinessPieceDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryBusinessPieceDto);
    }
}
