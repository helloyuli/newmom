package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.product.biz.MarkerPropBiz;
import com.cnatii.mom.product.dao.MarkerPropDao;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.cnatii.mom.product.mapper.MarkerPropMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 唛架配比主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class MarkerPropBizImpl extends ServiceImpl<MarkerPropDao, MarkerProp> implements MarkerPropBiz {

    private final MarkerPropDao dao;

    @Autowired(required = false)
    public MarkerPropBizImpl(MarkerPropDao dao) {
        this.dao = dao;
    }


    /**
     * 新增唛架配比主表信息
     *
     * @param addMarkerPropDto 新增唛架配比主表信息
     * @return 新增唛架配比主表信息
     */
    @Override
    public String add(MarkerPropAddDto addMarkerPropDto) {
        MarkerProp info = MarkerPropMapper.INSTANCE.addDto2Entity(addMarkerPropDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        //布种查询字段设置
        String selectPartCode = info.getPartCode();
        if (StrUtil.isNotBlank(info.getPartCodeMemo())) {
            selectPartCode = selectPartCode + "/" + info.getPartCodeMemo();
        }
        info.setSelectPartCode(selectPartCode);

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增唛架配比主表信息
     *
     * @param addMarkerPropDtoList 批量新增唛架配比主表信息
     * @return 批量新增唛架配比主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<MarkerProp> batchAdd(List<MarkerPropAddDto> addMarkerPropDtoList) {
        List<MarkerProp> infoList = MarkerPropMapper.INSTANCE.addDtoList2Entity(addMarkerPropDtoList);

        int size = infoList.size();
        int count = 0;
        for (MarkerProp info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

            //布种查询字段设置
            String selectPartCode = info.getPartCode();
            if (StrUtil.isNotBlank(info.getPartCodeMemo())) {
                selectPartCode = selectPartCode + "/" + info.getPartCodeMemo();
            }
            info.setSelectPartCode(selectPartCode);

            count += dao.insert(info);
        }
        if (size == count) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新唛架配比主表信息
     *
     * @param modifyMarkerPropDto 更新唛架配比主表信息
     * @return 更新唛架配比主表信息
     */
    @Override
    public Boolean update(MarkerPropModifyDto modifyMarkerPropDto) {
        MarkerProp info = MarkerPropMapper.INSTANCE.modifyDto2Entity(modifyMarkerPropDto);


        UpdateWrapper<MarkerProp> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MarkerProp::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除唛架配比主表信息
     *
     * @param id 唛架配比主表Id
     * @return 删除唛架配比主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MarkerProp> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerProp::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询唛架配比主表 信息
     *
     * @param queryMarkerPropDto 查询唛架配比主表dto
     * @return 唛架配比主表 信息
     */
    @Override
    public MarkerProp queryByModel(MarkerPropQueryDto queryMarkerPropDto) {
        QueryWrapper<MarkerProp> queryWrapper = buildQueryWrapper(queryMarkerPropDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据唛架配比主表ID查询唛架配比主表信息
     *
     * @param id 唛架配比主表ID
     * @return 根据唛架配比主表ID查询唛架配比主表信息
     */
    @Override
    public MarkerProp queryById(String id) {
        QueryWrapper<MarkerProp> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerProp::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询唛架配比主表列表（不分页）
     *
     * @param queryMarkerPropDto 查询唛架配比主表dto
     * @return 唛架配比主表列表
     */
    @Override
    public List<MarkerProp> queryList(MarkerPropQueryDto queryMarkerPropDto) {

        // 1、查询唛架配比主表列表信息
        return dao.selectList(buildQueryWrapper(queryMarkerPropDto));
    }


    /**
     * 分页查询唛架配比主表列表
     *
     * @param queryMarkerPropDto 查询唛架配比主表dto
     * @return 唛架配比主表列表
     */
    @Override
    public PageInfo<MarkerPropViewDto> queryMarkerPropPage(MarkerPropQueryDto queryMarkerPropDto) {
        if (queryMarkerPropDto.getIndex() != null && queryMarkerPropDto.getSize() != null) {
            PageHelper.startPage(queryMarkerPropDto.getIndex(), queryMarkerPropDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询唛架配比主表列表信息
        List<MarkerProp> infoList = dao.selectList(buildQueryWrapper(queryMarkerPropDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MarkerProp> srcPageInfo = new PageInfo<>(infoList);

        return MarkerPropMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }



    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<MarkerProp> buildQueryWrapper(MarkerPropQueryDto queryDto) {
        //因为下面分组原因，这边排序就按照状态排序了
        QueryWrapper<MarkerProp> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto, false);
        if (CollUtil.isNotEmpty(queryDto.getSelectColumns())){
            queryWrapper.select(queryDto.getSelectColumns());
        }
        if (CollUtil.isNotEmpty(queryDto.getGroupByColumns())){
            queryWrapper.groupBy(queryDto.getGroupByColumns());
        }
        return queryWrapper;
    }


}
