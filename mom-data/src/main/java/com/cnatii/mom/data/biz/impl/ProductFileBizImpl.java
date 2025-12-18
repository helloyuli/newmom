package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataProductFileAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProductFileModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProductFileQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProductFileViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ProductFileBiz;
import com.cnatii.mom.data.dao.ProductFileDao;
import com.cnatii.mom.data.entity.ProductFile;
import com.cnatii.mom.data.mapper.ProductFileMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 文件库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class ProductFileBizImpl extends ServiceImpl<ProductFileDao, ProductFile> implements ProductFileBiz {

    private final ProductFileDao dao;

    @Autowired(required = false)
    public ProductFileBizImpl(ProductFileDao dao) {
        this.dao = dao;
    }


    /**
     * 新增文件库信息
     *
     * @param addProductFileDto 新增文件库信息
     * @return 新增文件库信息
     */
    @Override
    public Boolean add(DataProductFileAddDto addProductFileDto) {
        ProductFile info = ProductFileMapper.INSTANCE.addDto2Entity(addProductFileDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setLinkId(StringUtils.defaultString(info.getLinkId()));
        info.setFileNode(StringUtils.defaultString(info.getFileNode()));
        info.setUrl(StringUtils.defaultString(info.getUrl()));
        

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增文件库信息
     *
     * @param addProductFileDtoList 批量新增文件库信息
     * @return 批量新增文件库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataProductFileAddDto> addProductFileDtoList) {
        List<ProductFile> infoList = ProductFileMapper.INSTANCE.addDtoList2Entity(addProductFileDtoList);

        int size = infoList.size();
        int count = 0;
        for (ProductFile info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLinkId(StringUtils.defaultString(info.getLinkId()));
            info.setFileNode(StringUtils.defaultString(info.getFileNode()));
            info.setUrl(StringUtils.defaultString(info.getUrl()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新文件库信息
     *
     * @param modifyProductFileDto 更新文件库信息
     * @return 更新文件库信息
     */
    @Override
    public Boolean update(DataProductFileModifyDto modifyProductFileDto) {
        ProductFile info = ProductFileMapper.INSTANCE.modifyDto2Entity(modifyProductFileDto);


        UpdateWrapper<ProductFile> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProductFile::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除文件库信息
     *
     * @param id 文件库Id
     * @return 删除文件库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProductFile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductFile::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询文件库 信息
     *
     * @param queryProductFileDto 查询文件库dto
     * @return 文件库 信息
     */
    @Override
    public ProductFile queryByModel(DataProductFileQueryDto queryProductFileDto) {
        QueryWrapper<ProductFile> queryWrapper = buildQueryWrapper(queryProductFileDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据文件库ID查询文件库信息
     *
     * @param id 文件库ID
     * @return 根据文件库ID查询文件库信息
     */
    @Override
    public ProductFile queryById(String id) {
        QueryWrapper<ProductFile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductFile::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询文件库列表（不分页）
     *
     * @param queryProductFileDto 查询文件库dto
     * @return 文件库列表
     */
    @Override
    public List<ProductFile> queryList(DataProductFileQueryDto queryProductFileDto) {

        // 1、查询文件库列表信息
        return dao.selectList(buildQueryWrapper(queryProductFileDto));
    }


    /**
     * 分页查询文件库列表
     *
     * @param queryProductFileDto 查询文件库dto
     * @return 文件库列表
     */
    @Override
    public PageInfo<DataProductFileViewDto> queryProductFilePage(DataProductFileQueryDto queryProductFileDto) {
        if (queryProductFileDto.getIndex() != null && queryProductFileDto.getSize() != null) {
            PageHelper.startPage(queryProductFileDto.getIndex(), queryProductFileDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询文件库列表信息
        List<ProductFile> infoList = dao.selectList(buildQueryWrapper(queryProductFileDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProductFile> srcPageInfo = new PageInfo<>(infoList);

        return ProductFileMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询文件库条件信息
     *
     * @param queryProductFileDto 查询文件库dto
     * @return 查询文件库条件
     */
    private QueryWrapper<ProductFile> buildQueryWrapper(DataProductFileQueryDto queryProductFileDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryProductFileDto);
    }
}
