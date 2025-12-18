package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapDictionaryDto;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.biz.BrandBusinessPieceBiz;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.entity.BrandBusinessPiece;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.mapper.BrandMapper;
import com.cnatii.mom.data.service.BrandService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 品牌表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class BrandServiceImpl implements BrandService {


    @Resource
    private BrandBiz biz;

    @Resource
    private BrandBusinessPieceBiz connectBiz;

    @Resource
    private ThirdSapClient thirdSapClient;

    @Resource
    private DataDictionaryDetailBiz dictDetailBiz;

    @Override
    public void syncSap() {
        List<ThirdSapDictionaryDto> sapList = thirdSapClient.getBrand();
        if (sapList.isEmpty()) {
            return;
        }
        syncData(LoginHelper.getTenantId(), sapList);
    }

    private void syncData(String tenantId, List<ThirdSapDictionaryDto> sapList) {
        List<Brand> list = biz.list(new LambdaQueryWrapper<Brand>().eq(Brand::getTenantId, tenantId));
        List<Brand> addList = new ArrayList<>();
        List<Brand> updateList = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();
        for (ThirdSapDictionaryDto data : sapList) {
            Brand oldData = list.stream().filter(s -> s.getBrandCode().equals(data.getValue01())
                            && tenantId.equals(s.getTenantId()))
                    .findFirst()
                    .orElse(null);
            if (oldData == null) {
                Brand add = Brand.builder()
                        .brandCode(data.getValue01())
                        .brandName(data.getValue02())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(tenantId);
                addList.add(add);
            } else {
                oldData.setBrandName(data.getValue02());
                oldData.setUpdateTime(now);
                updateList.add(oldData);
            }
        }

        if (addList.isEmpty() && updateList.isEmpty()) {
        } else {
            if (!addList.isEmpty()) {
                VOUtil.fillCreateListSpecial(addList);
                biz.saveBatch(addList);
            }

            if (!updateList.isEmpty()) {
                VOUtil.fillUpdateListSpecial(updateList);
                biz.updateBatchById(updateList);
            }

        }
    }

    /**
     * 通过主键删除品牌    实现方法
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean delete(String id) {

        List<BrandBusinessPiece> businessPieceList = connectBiz.queryList(DataBrandBusinessPieceQueryDto.builder().brandId(id).build());
        if (CollUtil.isNotEmpty(businessPieceList)) {
            throw new ServiceException("当前品牌存在关联关系，无法删除");
        }

        return biz.delete(id);
    }

    /**
     * 查询品牌列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataBrandViewDto}>
     */
    @Override
    public List<DataBrandViewDto> queryList(DataBrandQueryDto queryDto) {

        List<Brand> brandList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(brandList)) {
            return null;
        }
        List<DataBrandViewDto> dataBrandViewDtoList = BrandMapper.INSTANCE.entityList2ViewDtoList(brandList);
        initListResult(dataBrandViewDtoList);

        return dataBrandViewDtoList;
    }

    /**
     * 分页查询品牌列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataBrandViewDto}>
     */
    @Override
    public PageInfo<DataBrandViewDto> queryPage(DataBrandQueryDto queryDto) {

        PageInfo<DataBrandViewDto> pageInfo = biz.queryBrandPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());

        return pageInfo;
    }


    /**
     * 根据id查询品牌详情
     *
     * @param id 品牌id
     * @return 品牌信息
     */
    @Override
    public DataBrandViewDto queryById(String id) {
        Brand brand = biz.queryById(id);
        if (brand == null) {
            return null;
        }
        return BrandMapper.INSTANCE.entity2ViewDto(brand);
    }


    /**
     * 根据条件查询品牌信息
     *
     * @param queryDto 查询dto
     * @return 品牌详情
     */
    @Override
    public DataBrandViewDto queryByModel(DataBrandQueryDto queryDto) {
        Brand brand = biz.queryByModel(queryDto);
        if (brand == null) {
            return null;
        }
        return BrandMapper.INSTANCE.entity2ViewDto(brand);
    }

    /**
     * 创造品牌    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createBrand(DataBrandAddDto addDto) {
        checkCode(addDto.getBrandCode(), null);
        //写入尺码类型
        if (StrUtil.isNotBlank(addDto.getSizeTypeCode())) {
            DictionaryDetail dictionaryDetail = dictDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                    .dictCode(addDto.getSizeTypeCode()).build());
            if (dictionaryDetail != null) {
                addDto.setSizeTypeName(dictionaryDetail.getDictName());
            }
        }
        return biz.add(addDto);
    }

    /**
     * 修改品牌
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyBrand(DataBrandModifyDto modifyDto) {
        checkCode(modifyDto.getBrandCode(), modifyDto.getId());
        Brand brand = biz.queryById(modifyDto.getId());
        if (!Objects.equals(modifyDto.getSizeTypeCode(), brand.getSizeTypeCode())) {
            modifyDto.setSizeTypeName("");
            if (StrUtil.isNotBlank(modifyDto.getSizeTypeCode())) {
                DictionaryDetail dictionaryDetail = dictDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                        .dictCode(modifyDto.getSizeTypeCode()).build());
                if (dictionaryDetail != null) {
                    modifyDto.setSizeTypeName(dictionaryDetail.getDictName());
                }
            }
        }
        return biz.update(modifyDto);
    }


    private void checkCode(String code, String neId) {
        List<Brand> brands = biz.queryList(DataBrandQueryDto.builder().brandCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(brands)) {
            throw new ServiceException("品牌代码重复");
        }
    }

    /**
     * 初始化列表结果
     *
     * @param dataBrandViewDtoList 品牌视图dto列表
     */
    private void initListResult(List<DataBrandViewDto> dataBrandViewDtoList) {
        if (CollUtil.isNotEmpty(dataBrandViewDtoList)) {
            for (DataBrandViewDto viewDto : dataBrandViewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                viewDto.setPdmShowName(BooleanEnum.getNameByIntCode(viewDto.getPdmShow()));
                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
//                    viewDto.setNeedOperation(Boolean.TRUE);
                    viewDto.setBtnsStatus(BooleanEnum.YES.getIntCode());
                } else {
//                    viewDto.setNeedOperation(Boolean.FALSE);
                    viewDto.setBtnsStatus(BooleanEnum.NO.getIntCode());
                }
                if (viewDto.getEnableFlag() == BooleanEnum.YES.getIntCode()){
                    viewDto.setEnableFlagName(BooleanEnum.YES.getName());
                }else if (viewDto.getEnableFlag() == BooleanEnum.NO.getIntCode()){
                    viewDto.setEnableFlagName(BooleanEnum.NO.getName());
                }
            }
        }
    }
}
