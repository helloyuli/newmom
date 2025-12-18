package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataMergingRuleBrandAddDto;
import com.cnatii.mom.common.data.dto.add.DataMergingRuleCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.biz.CountryBiz;
import com.cnatii.mom.data.biz.MergingRuleBrandBiz;
import com.cnatii.mom.data.biz.MergingRuleCountryBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.entity.Country;
import com.cnatii.mom.data.entity.MergingRuleBrand;
import com.cnatii.mom.data.entity.MergingRuleCountry;
import com.cnatii.mom.data.mapper.MergingRuleBrandMapper;
import com.cnatii.mom.data.mapper.MergingRuleCountryMapper;
import com.cnatii.mom.data.service.MergingRuleBrandService;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 合并规则品牌表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class MergingRuleBrandServiceImpl implements MergingRuleBrandService {

    private final MergingRuleBrandBiz mergingRuleBrandBiz;
    private final MergingRuleCountryBiz mergingRuleCountryBiz;
    private final BrandBiz brandBiz;
    private final CountryBiz countryBiz;

    public MergingRuleBrandServiceImpl(MergingRuleBrandBiz mergingRuleBrandBiz, MergingRuleCountryBiz mergingRuleCountryBiz, BrandBiz brandBiz, CountryBiz countryBiz) {
        this.mergingRuleBrandBiz = mergingRuleBrandBiz;
        this.mergingRuleCountryBiz = mergingRuleCountryBiz;
        this.brandBiz = brandBiz;
        this.countryBiz = countryBiz;
    }


    /**
     * 国家合并规则分页
     * @param queryDto 查询dto
     * @return 返回结果
     */
    @Override
    public PageInfo<DataMergingRuleBrandViewDto> queryMergingRuleBrandPage(DataMergingRuleBrandQueryDto queryDto) {

        PageInfo<DataMergingRuleBrandViewDto> pageInfo = mergingRuleBrandBiz.queryMergingRuleBrandPage(queryDto);
        if (pageInfo == null){
            return null;
        }

        List<DataMergingRuleBrandViewDto> infoList = pageInfo.getList();

        initListResult(infoList);

        return pageInfo;
    }

    /**
     * 国家合并规则不分页查询
     * @param queryDto 查询dto
     * @return 返回结果
     */
    @Override
    public List<DataMergingRuleBrandViewDto> queryList(DataMergingRuleBrandQueryDto queryDto) {

        List<MergingRuleBrand> mergingRuleBrands = mergingRuleBrandBiz.queryList(queryDto);
        if (CollUtil.isEmpty(mergingRuleBrands)){
            return null;
        }
        //查询合并规则品牌
        List<DataMergingRuleBrandViewDto> brandViewDtos = MergingRuleBrandMapper.INSTANCE.entityList2ViewDtoList(mergingRuleBrands);
        return initListResult(brandViewDtos);
    }

    /**
     * 删除国家国标规则表
     * @param id 主键id
     * @return 返回结果
     */
    @Override
    public Boolean delete(String id) {


        List<MergingRuleCountry> mergingRuleCountries = mergingRuleCountryBiz.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(id).build());
        if (CollUtil.isNotEmpty(mergingRuleCountries)){
            List<String> mergingRuleCountryId = mergingRuleCountries.stream().map(MergingRuleCountry::getId).collect(Collectors.toList());
            mergingRuleCountryBiz.removeBatchByIds(mergingRuleCountryId);
        }

        return mergingRuleBrandBiz.delete(id);
    }

    /**
     * 新增国家合并规则
     * @param addDto 新增dto
     * @return 返回结果
     */
    @Override
    public Boolean add(DataMergingRuleBrandAddDto addDto) {

        List<String> countryIdList = addDto.getCountryIdList();
        if (CollUtil.isEmpty(countryIdList)){
            throw new ServiceException("必须选择关联国家");
        }

        //校验国家是否重复添加
        List<MergingRuleBrand> mergingRuleBrands = mergingRuleBrandBiz.queryList(DataMergingRuleBrandQueryDto.builder().eqBrandId(addDto.getBrandId()).build());
        if (CollUtil.isNotEmpty(mergingRuleBrands)){
            List<MergingRuleCountry> mergingRuleCountries = mergingRuleCountryBiz.queryList(DataMergingRuleCountryQueryDto.builder().brandId(addDto.getBrandId()).build());
            if (CollUtil.isNotEmpty(mergingRuleCountries)){

                Map<String, List<MergingRuleCountry>> mergingRuleBrandGroupMap = mergingRuleCountries.stream().collect(Collectors.groupingBy(MergingRuleCountry::getMergingRuleBrandId));

                mergingRuleBrandGroupMap.forEach((mergingRuleBrandId,mergingRuleCountryList)->{

                    if (mergingRuleCountryList.size() == countryIdList.size()){
                        String countryId1 = mergingRuleCountryList.stream().map(MergingRuleCountry::getCountryId).sorted().collect(Collectors.joining("-"));
                        String countryId2 = countryIdList.stream().sorted().collect(Collectors.joining("-"));
                        if (countryId1.equals(countryId2)){
                            throw new ServiceException("当前国家组合品牌已经维护过同样的!");
                        }
                    }
                });

            }
        }


        Brand brand = brandBiz.queryById(addDto.getBrandId());
        addDto.setBrandCode(brand.getBrandCode());
        addDto.setBrandName(brand.getBrandName());

        String mergingRuleBrandId = mergingRuleBrandBiz.add(addDto);
        if (mergingRuleBrandId == null){
            return false;
        }



        //校验国家是否已经存在这个品牌中
//        List<MergingRuleCountry> mergingRuleCountries = mergingRuleCountryBiz.queryList(DataMergingRuleCountryQueryDto.builder().brandId(addDto.getBrandId()).countryIdList(countryIdList).build());
//        if (CollUtil.isNotEmpty(mergingRuleCountries)){
//            throw new ServiceException("国家已关联过品牌");
//        }
        addMergingRuleCountry(countryIdList, mergingRuleBrandId,addDto.getBrandId());

        return true;
    }


    /**
     * 修改国家合并规则
     * @param modifyDto 修改dit
     * @return 返回结果
     */
    @Override
    public Boolean update(DataMergingRuleBrandModifyDto modifyDto) {

        Brand brand = brandBiz.queryById(modifyDto.getBrandId());
        modifyDto.setBrandCode(brand.getBrandCode());
        modifyDto.setBrandName(brand.getBrandName());

        Boolean modifyFlag = mergingRuleBrandBiz.update(modifyDto);

        List<MergingRuleCountry> mergingRuleCountries = mergingRuleCountryBiz.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(modifyDto.getId()).build());


        if (CollUtil.isNotEmpty(mergingRuleCountries)){
            List<String> countryIdList = mergingRuleCountries.stream().map(MergingRuleCountry::getCountryId).toList();
            //新增国家
            List<String> updateCountryIdList = modifyDto.getCountryIdList();

            //校验新增差异国家
            if (CollUtil.isEmpty(updateCountryIdList)){
                throw new ServiceException("必须选择关联国家");
            }


            //校验国家是否重复添加
            List<MergingRuleBrand> mergingRuleBrands = mergingRuleBrandBiz.queryList(DataMergingRuleBrandQueryDto.builder().eqBrandId(modifyDto.getBrandId()).build());
            if (CollUtil.isNotEmpty(mergingRuleBrands)){
                List<MergingRuleCountry> mergingRuleCountrieList = mergingRuleCountryBiz.queryList(DataMergingRuleCountryQueryDto.builder().brandId(modifyDto.getBrandId()).build());
                if (CollUtil.isNotEmpty(mergingRuleCountrieList)){

                    Map<String, List<MergingRuleCountry>> mergingRuleBrandGroupMap = mergingRuleCountrieList.stream().collect(Collectors.groupingBy(MergingRuleCountry::getMergingRuleBrandId));

                    mergingRuleBrandGroupMap.forEach((mergingRuleBrandId,mergingRuleCountryList)->{

                        if (mergingRuleCountryList.size() == updateCountryIdList.size()){
                            String countryId1 = mergingRuleCountryList.stream().map(MergingRuleCountry::getCountryId).sorted().collect(Collectors.joining("-"));
                            String countryId2 = updateCountryIdList.stream().sorted().collect(Collectors.joining("-"));
                            if (countryId1.equals(countryId2)){
                                throw new ServiceException("当前国家组合品牌已经维护过同样的!");
                            }
                        }
                    });

                }
            }



//            List<String> countryIdFilter = updateCountryIdList.stream().filter(f -> !countryIdList.contains(f)).toList();
//
//            //校验国家是否已经存在这个品牌中
//            if (CollUtil.isNotEmpty(countryIdFilter)){
//                List<MergingRuleCountry> mergingRuleCountryList = mergingRuleCountryBiz.queryList(DataMergingRuleCountryQueryDto.builder().brandId(modifyDto.getBrandId()).countryIdList(countryIdFilter).build());
//                if (CollUtil.isNotEmpty(mergingRuleCountryList)){
//                    throw new ServiceException("国家已关联过品牌");
//                }
//            }

            addMergingRuleCountry(updateCountryIdList, modifyDto.getId(),modifyDto.getBrandId());

            List<String> deleteMergingRuleCountryId = mergingRuleCountries.stream().map(MergingRuleCountry::getId).toList();
            boolean removeBatchByIds = mergingRuleCountryBiz.removeBatchByIds(deleteMergingRuleCountryId);

        }else {
            addMergingRuleCountry(modifyDto.getCountryIdList(), modifyDto.getId(),modifyDto.getBrandId());
        }

        return modifyFlag;
    }


    private List<DataMergingRuleBrandViewDto> initListResult(List<DataMergingRuleBrandViewDto> brandViewDtos) {


        Map<String, List<DataMergingRuleCountryViewDto>> mergingRuleCountryGroup = new HashMap<>();
        List<String> mergingRuleBrandIdList = brandViewDtos.stream().map(DataMergingRuleBrandViewDto::getId).toList();
        List<MergingRuleCountry> mergingRuleCountries = mergingRuleCountryBiz.queryList(DataMergingRuleCountryQueryDto.builder().mergingRuleBrandIdList(mergingRuleBrandIdList).build());
        if (CollUtil.isNotEmpty(mergingRuleCountries)){
            List<DataMergingRuleCountryViewDto> countryViewDtos = MergingRuleCountryMapper.INSTANCE.entityList2ViewDtoList(mergingRuleCountries);
            mergingRuleCountryGroup = countryViewDtos.stream().collect(Collectors.groupingBy(DataMergingRuleCountryViewDto::getMergingRuleBrandId));
        }

        //查询转换品牌城市
        for (DataMergingRuleBrandViewDto brandViewDto : brandViewDtos) {
            if (CollUtil.isNotEmpty(mergingRuleCountryGroup)){
                List<DataMergingRuleCountryViewDto> countryViewDtos = mergingRuleCountryGroup.get(brandViewDto.getId());
                if (CollUtil.isNotEmpty(countryViewDtos)){
                    String brandCountryName = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryName).collect(Collectors.joining(","));
                    List<String> brandCountryIdList = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();

                    brandViewDto.setCountryName(brandCountryName);
                    brandViewDto.setCountryIdList(brandCountryIdList);

                    brandViewDto.setMergingRuleCountryList(countryViewDtos);
                }
            }
        }
        return brandViewDtos;
    }

    private void addMergingRuleCountry(List<String> countryIdList, String mergingRuleBrandId,String brandId) {

        //新增国家数据
        List<Country> countries = countryBiz.queryList(DataCountryQueryDto.builder().idList(countryIdList).build());
        if (CollUtil.isNotEmpty(countries)){
            Map<String, Country> countryMap = countries.stream().collect(Collectors.toMap(Country::getId, Function.identity()));

            List<DataMergingRuleCountryAddDto> ruleCountries = new ArrayList<>();
            int sort = 0;
            for (String countryId : countryIdList) {
                Country country = countryMap.get(countryId);
                if (country == null){
                    continue;
                }
                DataMergingRuleCountryAddDto countryAddDto = DataMergingRuleCountryAddDto.builder().build();
                countryAddDto.setBrandId(brandId);
                countryAddDto.setMergingRuleBrandId(mergingRuleBrandId);
                countryAddDto.setCountryId(country.getId());
                countryAddDto.setCountryCode(country.getCode());
                countryAddDto.setCountryName(country.getName());
                countryAddDto.setSort(sort);
                sort++;
                ruleCountries.add(countryAddDto);
            }
            if (CollUtil.isNotEmpty(ruleCountries)){
                mergingRuleCountryBiz.batchAdd(ruleCountries);
            }
        }
    }
}
