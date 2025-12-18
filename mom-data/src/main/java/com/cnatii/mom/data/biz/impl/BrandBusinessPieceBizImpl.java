package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataBrandBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandBusinessPieceViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.BrandBusinessPieceBiz;
import com.cnatii.mom.data.dao.BrandBusinessPieceDao;
import com.cnatii.mom.data.entity.BrandBusinessPiece;
import com.cnatii.mom.data.mapper.BrandBusinessPieceMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 业务板块品牌关联表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class BrandBusinessPieceBizImpl extends ServiceImpl<BrandBusinessPieceDao, BrandBusinessPiece> implements BrandBusinessPieceBiz {

    private final BrandBusinessPieceDao dao;

    @Autowired(required = false)
    public BrandBusinessPieceBizImpl(BrandBusinessPieceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增业务板块品牌关联表信息
     *
     * @param addBrandBusinessPieceDto 新增业务板块品牌关联表信息
     * @return 新增业务板块品牌关联表信息
     */
    @Override
    public Boolean add(DataBrandBusinessPieceAddDto addBrandBusinessPieceDto) {
        BrandBusinessPiece info = BrandBusinessPieceMapper.INSTANCE.addDto2Entity(addBrandBusinessPieceDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setBusinessPieceId(StringUtils.defaultString(info.getBusinessPieceId()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增业务板块品牌关联表信息
     *
     * @param addBrandBusinessPieceDtoList 批量新增业务板块品牌关联表信息
     * @return 批量新增业务板块品牌关联表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataBrandBusinessPieceAddDto> addBrandBusinessPieceDtoList) {
        List<BrandBusinessPiece> infoList = BrandBusinessPieceMapper.INSTANCE.addDtoList2Entity(addBrandBusinessPieceDtoList);

        int size = infoList.size();
        int count = 0;
        for (BrandBusinessPiece info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBusinessPieceId(StringUtils.defaultString(info.getBusinessPieceId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新业务板块品牌关联表信息
     *
     * @param modifyBrandBusinessPieceDto 更新业务板块品牌关联表信息
     * @return 更新业务板块品牌关联表信息
     */
    @Override
    public Boolean update(DataBrandBusinessPieceModifyDto modifyBrandBusinessPieceDto) {
        BrandBusinessPiece info = BrandBusinessPieceMapper.INSTANCE.modifyDto2Entity(modifyBrandBusinessPieceDto);


        UpdateWrapper<BrandBusinessPiece> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BrandBusinessPiece::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除业务板块品牌关联表信息
     *
     * @param id 业务板块品牌关联表Id
     * @return 删除业务板块品牌关联表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BrandBusinessPiece> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BrandBusinessPiece::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询业务板块品牌关联表 信息
     *
     * @param queryBrandBusinessPieceDto 查询业务板块品牌关联表dto
     * @return 业务板块品牌关联表 信息
     */
    @Override
    public BrandBusinessPiece queryByModel(DataBrandBusinessPieceQueryDto queryBrandBusinessPieceDto) {
        QueryWrapper<BrandBusinessPiece> queryWrapper = buildQueryWrapper(queryBrandBusinessPieceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据业务板块品牌关联表ID查询业务板块品牌关联表信息
     *
     * @param id 业务板块品牌关联表ID
     * @return 根据业务板块品牌关联表ID查询业务板块品牌关联表信息
     */
    @Override
    public BrandBusinessPiece queryById(String id) {
        QueryWrapper<BrandBusinessPiece> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BrandBusinessPiece::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询业务板块品牌关联表列表（不分页）
     *
     * @param queryBrandBusinessPieceDto 查询业务板块品牌关联表dto
     * @return 业务板块品牌关联表列表
     */
    @Override
    public List<BrandBusinessPiece> queryList(DataBrandBusinessPieceQueryDto queryBrandBusinessPieceDto) {

        // 1、查询业务板块品牌关联表列表信息
        return dao.selectList(buildQueryWrapper(queryBrandBusinessPieceDto));
    }


    /**
     * 分页查询业务板块品牌关联表列表
     *
     * @param queryBrandBusinessPieceDto 查询业务板块品牌关联表dto
     * @return 业务板块品牌关联表列表
     */
    @Override
    public PageInfo<DataBrandBusinessPieceViewDto> queryBrandBusinessPiecePage(DataBrandBusinessPieceQueryDto queryBrandBusinessPieceDto) {
        if (queryBrandBusinessPieceDto.getIndex() != null && queryBrandBusinessPieceDto.getSize() != null) {
            PageHelper.startPage(queryBrandBusinessPieceDto.getIndex(), queryBrandBusinessPieceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询业务板块品牌关联表列表信息
        List<BrandBusinessPiece> infoList = dao.selectList(buildQueryWrapper(queryBrandBusinessPieceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BrandBusinessPiece> srcPageInfo = new PageInfo<>(infoList);

        return BrandBusinessPieceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询业务板块品牌关联表条件信息
     *
     * @param queryBrandBusinessPieceDto 查询业务板块品牌关联表dto
     * @return 查询业务板块品牌关联表条件
     */
    private QueryWrapper<BrandBusinessPiece> buildQueryWrapper(DataBrandBusinessPieceQueryDto queryBrandBusinessPieceDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryBrandBusinessPieceDto);
    }
}
