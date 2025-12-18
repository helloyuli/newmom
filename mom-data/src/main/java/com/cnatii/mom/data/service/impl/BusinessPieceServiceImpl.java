package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataBrandBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.biz.BrandBusinessPieceBiz;
import com.cnatii.mom.data.biz.BusinessPieceBiz;
import com.cnatii.mom.data.biz.SeriesBusinessPieceBiz;
import com.cnatii.mom.data.entity.BrandBusinessPiece;
import com.cnatii.mom.data.entity.BusinessPiece;
import com.cnatii.mom.data.entity.SeriesBusinessPiece;
import com.cnatii.mom.data.mapper.BusinessPieceMapper;
import com.cnatii.mom.data.service.BusinessPieceService;
import com.cnatii.mom.data.vo.result.BrandResultDto;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 业务板块库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class BusinessPieceServiceImpl implements BusinessPieceService {

    private final BusinessPieceBiz biz;

    private final BrandBusinessPieceBiz connectBiz;

    private final SeriesBusinessPieceBiz pieceConnectBiz;

    private final BrandBiz brandBiz;

    @Autowired
    public BusinessPieceServiceImpl(BusinessPieceBiz biz, BrandBusinessPieceBiz connectBiz, SeriesBusinessPieceBiz pieceConnectBiz, BrandBiz brandBiz) {
        this.biz = biz;
        this.connectBiz = connectBiz;
        this.pieceConnectBiz = pieceConnectBiz;
        this.brandBiz = brandBiz;
    }

    /**
     * 新增业务板块库    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertBusinessPiece(DataBusinessPieceAddDto addDto) {
        checkCode(addDto.getCode(), null);
        String pieceId = biz.add(addDto);
        if (StrUtil.isBlank(pieceId)) {
            return false;
        }
        if (CollUtil.isNotEmpty(addDto.getBrandIdList())) {
            return addConnect(addDto.getBrandIdList(), pieceId);
        }
        return true;
    }


    /**
     * 更新业务板块库    实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateBusinessPiece(DataBusinessPieceModifyDto modifyDto) {
        checkCode(modifyDto.getCode(), modifyDto.getId());
        if (!biz.update(modifyDto)) {
            return false;
        }

        this.removeConnect(modifyDto.getId());
        if (CollUtil.isNotEmpty(modifyDto.getBrandIdList())) {
            return this.addConnect(modifyDto.getBrandIdList(), modifyDto.getId());
        }

        return true;
    }



    /**
     * 删除业务板块    实现方法
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteBusinessPiece(String id) {

        List<SeriesBusinessPiece> pieceList = pieceConnectBiz.queryList(DataSeriesBusinessPieceQueryDto.builder().businessPieceId(id).build());
        if (CollUtil.isNotEmpty(pieceList)) {
            throw new ServiceException("存在和系列的关联关系，无法删除");
        }

        if (!biz.delete(id)) {
            return false;
        }

        List<BrandBusinessPiece> businessPieceList = connectBiz.queryList(DataBrandBusinessPieceQueryDto.builder().businessPieceId(id).build());
        if (CollUtil.isNotEmpty(businessPieceList)) {
            return connectBiz.remove(new QueryWrapper<BrandBusinessPiece>().lambda().eq(BrandBusinessPiece::getBusinessPieceId, id));
        }

        return true;
    }

    /**
     * 列表查询业务板块    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataBusinessPieceViewDto}>
     */
    @Override
    public List<DataBusinessPieceViewDto> queryList(DataBusinessPieceQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }

        List<BusinessPiece> pieceList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(pieceList)) {
            return null;
        }
        List<DataBusinessPieceViewDto> pieceViewDtoList = BusinessPieceMapper.INSTANCE.entityList2ViewDtoList(pieceList);
        initListResult(pieceViewDtoList);
        return pieceViewDtoList;
    }

    /**
     * 分页查询业务板块    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataBusinessPieceViewDto}>
     */
    @Override
    public PageInfo<DataBusinessPieceViewDto> queryPage(DataBusinessPieceQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }
        PageInfo<DataBusinessPieceViewDto> pageInfo = biz.queryBusinessPiecePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 根据主键查询业务板块    实现方法
     *
     * @param id id
     * @return {@link DataBusinessPieceViewDto}
     */
    @Override
    public DataBusinessPieceViewDto queryById(String id) {
        BusinessPiece businessPiece = biz.queryById(id);
        if (businessPiece == null) {
            return null;
        }
        DataBusinessPieceViewDto viewDto = BusinessPieceMapper.INSTANCE.entity2ViewDto(businessPiece);
        initVoResult(viewDto);
        return viewDto;
    }

    /**
     * 根据条件查询业务板块信息
     *
     * @param queryDto 查询dto
     * @return 业务板块详情
     */
    @Override
    public DataBusinessPieceViewDto queryByModel(DataBusinessPieceQueryDto queryDto) {
        BusinessPiece businessPiece = biz.queryByModel(queryDto);
        if (businessPiece == null) {
            return null;
        }
        DataBusinessPieceViewDto viewDto = BusinessPieceMapper.INSTANCE.entity2ViewDto(businessPiece);
        return viewDto;
    }


    /**
     * 初始化查询条件
     *
     * @param queryDto 查询dto
     */
    private boolean initQuery(DataBusinessPieceQueryDto queryDto) {
        if (queryDto != null) {
            if (StrUtil.isNotBlank(queryDto.getBrandId())) {
                List<BrandBusinessPiece> businessPieceList = connectBiz.queryList(DataBrandBusinessPieceQueryDto.builder().brandId(queryDto.getBrandId()).build());
                if (CollUtil.isEmpty(businessPieceList)) {
                    return false;
                }
                queryDto.setIdList(businessPieceList.stream().map(BrandBusinessPiece::getBusinessPieceId)
                        .filter(StrUtil::isNotBlank).distinct().toList());
            }
        }
        return true;
    }

    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(DataBusinessPieceViewDto viewDto) {
        if (viewDto != null) {
            List<BrandBusinessPiece> businessPieceList = connectBiz.queryList(DataBrandBusinessPieceQueryDto.builder()
                    .businessPieceId(viewDto.getId()).build());
            if (CollUtil.isNotEmpty(businessPieceList)) {
                viewDto.setBrandIdList(businessPieceList.stream().map(BrandBusinessPiece::getBrandId).filter(StrUtil::isNotBlank).distinct().toList());
            }
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param pieceViewDtoList 工件视图dto列表
     */
    private void initListResult(List<DataBusinessPieceViewDto> pieceViewDtoList) {
        if (CollUtil.isNotEmpty(pieceViewDtoList)) {
            List<String> idList = pieceViewDtoList.stream().map(DataBusinessPieceViewDto::getId).toList();
            Map<String, List<BrandResultDto>> brandMap = new HashMap<>();
            if (CollUtil.isNotEmpty(idList)) {
                List<BrandResultDto> brandResultDtoList = brandBiz.queryListByBusinessPieceIdList(idList);
                if (CollUtil.isNotEmpty(brandResultDtoList)) {
                    brandMap = brandResultDtoList.stream().collect(Collectors.groupingBy(BrandResultDto::getBusinessPieceId));
                }
            }

            for (DataBusinessPieceViewDto viewDto : pieceViewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
//                    viewDto.setNeedOperation(Boolean.TRUE);
                    viewDto.setBtnsStatus(BooleanEnum.YES.getIntCode());
                } else {
//                    viewDto.setNeedOperation(Boolean.FALSE);
                    viewDto.setBtnsStatus(BooleanEnum.NO.getIntCode());
                }
                if (CollUtil.isNotEmpty(brandMap)) {
                    List<BrandResultDto> tmpBrandList = brandMap.get(viewDto.getId());
                    if (CollUtil.isNotEmpty(tmpBrandList)) {
                        viewDto.setBrandNameStr(tmpBrandList.stream().map(BrandResultDto::getBrandName)
                                .filter(StrUtil::isNotBlank).distinct().collect(Collectors.joining(",")));
                    }
                }
            }
        }
    }


    /**
     * 向关联表中添加数据
     *
     * @param brandIdList 品牌id列表
     * @param pieceId     工件id
     * @return boolean
     */
    private boolean addConnect(List<String> brandIdList, String pieceId) {
        if (CollUtil.isNotEmpty(brandIdList)) {
            List<DataBrandBusinessPieceAddDto> connectList = new ArrayList<>();
            for (String brandId : brandIdList) {
                DataBrandBusinessPieceAddDto tmpDto = new DataBrandBusinessPieceAddDto();
                tmpDto.setTenantId(LoginHelper.getTenantId());
                tmpDto.setBusinessPieceId(pieceId);
                tmpDto.setBrandId(brandId);
                connectList.add(tmpDto);
            }
            return connectBiz.batchAdd(connectList);
        }
        return true;
    }

    /**
     * 删除关联数据
     *
     * @param pieceId 工件id
     */
    private void removeConnect(String pieceId) {
        connectBiz.remove(new QueryWrapper<BrandBusinessPiece>().lambda().eq(BrandBusinessPiece::getBusinessPieceId, pieceId));
    }

    /**
     * 代码校验
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId){
        List<BusinessPiece> pieceList = biz.queryList(DataBusinessPieceQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(pieceList)) {
            throw new ServiceException("业务板块代码重复");
        }
    }
}
