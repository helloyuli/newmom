package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.pdm.dto.add.AgencyNatureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyNatureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.pdm.biz.AgencyNatureBiz;
import com.cnatii.mom.pdm.entity.AgencyNature;
import com.cnatii.mom.pdm.mapper.AgencyNatureMapper;
import com.cnatii.mom.pdm.service.AgencyNatureService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 研发机构属性库 服务实现类
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@Service
public class AgencyNatureServiceImpl implements AgencyNatureService {

    @Resource
    private AgencyNatureBiz biz;

    @Resource
    private DataBrandClient dataBrandClient;

    @Resource
    private DataStyleClassifyClient styleClassifyClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private AccountUserClient accountUserClient;

    /**
     * 新增
     *
     * @param addDto 新增参数
     * @return 新增结果
     */
    @Override
    public Boolean add(AgencyNatureAddDto addDto) {
        // 判断员工和对应机构是否已经存在
        AgencyNatureQueryDto queryDto = AgencyNatureQueryDto.builder().userId(addDto.getUserId())
                .agencyCode(addDto.getAgencyCode()).build();
        if (CollUtil.isNotEmpty(biz.queryList(queryDto))) {
            throw new ServiceException("员工已经存在,请勿重复添加!!!");
        }

        // 根据员工ID查询员工信息
        AccountUserViewDto user = accountUserClient.getUserById(addDto.getUserId());
        if (user != null) {
            addDto.setUserName(user.getName());
            addDto.setWorkNo(user.getWorkNo());
        }

        return biz.add(addDto);
    }

    /**
     * 修改
     *
     * @param modifyDto 修改参数
     * @return 修改结果
     */
    @Override
    public Boolean update(AgencyNatureModifyDto modifyDto) {
        AccountUserViewDto user = accountUserClient.getUserById(modifyDto.getUserId());
        if (user != null) {
            modifyDto.setUserName(user.getName());
            modifyDto.setWorkNo(user.getWorkNo());
        }
        // 处理品牌ID组
        if (CollectionUtil.isNotEmpty(modifyDto.getBrandIdList())) {
            modifyDto.setBrandId(StrUtil.join(",", modifyDto.getBrandIdList()));
        } else if (CollectionUtil.isEmpty(modifyDto.getBrandIdList())) {
            modifyDto.setBrandId("");
        }

        // 处理品名ID组集合
        if (CollectionUtil.isNotEmpty(modifyDto.getStyleClassifyIdList())) {
            modifyDto.setStyleClassifyId(StrUtil.join(",", modifyDto.getStyleClassifyIdList()));
        }else if (CollectionUtil.isEmpty(modifyDto.getStyleClassifyIdList())) {
            modifyDto.setStyleClassifyId("");
        }

        // 处理针织代码组
        if (CollectionUtil.isNotEmpty(modifyDto.getKnittingCodeList())) {
            modifyDto.setKnittingCode(StrUtil.join(",", modifyDto.getKnittingCodeList()));
        }else if (CollectionUtil.isEmpty(modifyDto.getKnittingCodeList())) {
            modifyDto.setKnittingCode("");
        }

        // 处理上下装类型(字典)集合
        if (CollectionUtil.isNotEmpty(modifyDto.getClothingTypeCodeList())) {
            modifyDto.setClothingTypeCode(StrUtil.join(",", modifyDto.getClothingTypeCodeList()));
        }else if (CollectionUtil.isEmpty(modifyDto.getClothingTypeCodeList())) {
            modifyDto.setClothingTypeCode("");
        }

        // 处理性别类型(字典)集合
        if (CollectionUtil.isNotEmpty(modifyDto.getGenderTypeCodeList())) {
            modifyDto.setGenderTypeCode(StrUtil.join(",", modifyDto.getGenderTypeCodeList()));
        }else if (CollectionUtil.isEmpty(modifyDto.getGenderTypeCodeList())) {
            modifyDto.setGenderTypeCode("");
        }

        return biz.update(modifyDto);
    }

    /**
     * 删除
     *
     * @param id 删除参数
     * @return 删除结果
     */
    @Override
    public Boolean delete(String id) {
        return biz.delete(id);
    }

    /**
     * 分页查询
     *
     * @param queryAgencyNatureDto 查询参数
     * @return 分页查询结果
     */
    @Override
    public PageInfo<AgencyNatureViewDto> queryAgencyNaturePage(AgencyNatureQueryDto queryAgencyNatureDto) {
        // 1.查询研发机构属性库列表
        PageInfo<AgencyNatureViewDto> pageInfo = biz.queryAgencyNaturePage(queryAgencyNatureDto);
        if (pageInfo == null || CollectionUtil.isEmpty(pageInfo.getList())) {
            return pageInfo;
        }

        // 2.初始化数据返回逻辑
        pageInfo.getList().forEach(agencyNatureViewDto -> {
            initAgencyNatureView(agencyNatureViewDto);
        });

        return pageInfo;
    }

    /**
     * 查询列表
     *
     * @param queryAgencyNatureDto 查询参数
     * @return 查询列表结果
     */
    @Override
    public List<AgencyNatureViewDto> queryList(AgencyNatureQueryDto queryAgencyNatureDto) {
        // 1.查询研发机构属性库列表
        List<AgencyNature> agencyNatureList = biz.queryList(queryAgencyNatureDto);
        if (CollectionUtil.isEmpty(agencyNatureList)) {
            return null;
        }

        // 2.处理数据返回字段
        List<AgencyNatureViewDto> agencyNatureViewDtoList = AgencyNatureMapper.INSTANCE.entityList2ViewDtoList(agencyNatureList);

        // 初始化数据返回逻辑
        agencyNatureViewDtoList.forEach(agencyNatureViewDto -> {
            initAgencyNatureView(agencyNatureViewDto);
        });

        return agencyNatureViewDtoList;
    }

    /**
     * 根据ID查询
     *
     * @param id 查询参数
     * @return 查询结果
     */
    @Override
    public AgencyNatureViewDto queryById(String id) {
        // 1.根据ID查询研发机构属性库
        AgencyNature agencyNature = biz.queryById(id);
        if (agencyNature == null) {
            return null;
        }

        // 2.处理数据返回字段
        AgencyNatureViewDto agencyNatureViewDto = AgencyNatureMapper.INSTANCE.entity2ViewDto(agencyNature);

        // 初始化数据返回逻辑
        initAgencyNatureView(agencyNatureViewDto);

        return agencyNatureViewDto;
    }

    /**
     * 批量新增
     *
     * @param addDto 新增参数
     * @return 新增结果
     */
    @Override
    public Boolean bathAdd(AgencyNatureAddDto addDto) {
        // 判断员工和对应机构是否已经存在
        AgencyNatureQueryDto queryDto = AgencyNatureQueryDto.builder().userIdList(addDto.getUserIdList())
                .agencyCode(addDto.getAgencyCode()).build();
        List<AgencyNature> agencyNatureList = biz.queryList(queryDto);
        if (CollectionUtil.isNotEmpty(agencyNatureList)) {
            String usernames = agencyNatureList.stream().map(AgencyNature::getUserName).collect(Collectors.joining(","));
            throw new ServiceException(usernames + "员工已经存在,请勿重复添加!!!");
        }

        // 1.根据员工ID集合查询员工信息
        List<AccountUserViewDto> userList = accountUserClient.getAllInfo(addDto.getUserIdList());
        if (CollectionUtil.isEmpty(userList)) {
            throw new RuntimeException("员工信息不存在");
        }

        // 2.组装需要保存的数据内容
        List<AgencyNatureAddDto> addDtoList = new ArrayList<>();

        // 机构编码
        String agencyCode = addDto.getAgencyCode();

        userList.forEach(AccountUserViewDto -> {
            AgencyNatureAddDto addAgencyNatureDto = new AgencyNatureAddDto();

            addAgencyNatureDto.setUserId(AccountUserViewDto.getId());
            addAgencyNatureDto.setUserName(AccountUserViewDto.getName());
            addAgencyNatureDto.setWorkNo(AccountUserViewDto.getWorkNo());

            addAgencyNatureDto.setAgencyCode(agencyCode);

            addDtoList.add(addAgencyNatureDto);
        });

        return biz.batchAdd(addDtoList);
    }

    /**
     * 初始化数据
     *
     * @param agencyNatureViewDto 研发机构属性库视图DTO
     */
    private void initAgencyNatureView(AgencyNatureViewDto agencyNatureViewDto) {
        // 根据员工ID查询员工信息
        AccountUserViewDto user = accountUserClient.getUserById(agencyNatureViewDto.getUserId());
        if (user != null) {
            agencyNatureViewDto.setUserName(user.getName());
            agencyNatureViewDto.setWorkNo(user.getWorkNo());
        }

        // 根据机构编码查询机构信息
        if (StrUtil.isNotBlank(agencyNatureViewDto.getAgencyCode())) {
            DataDictionaryDetailViewDto dataDictionaryDetail = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode())
                    .dictCode(agencyNatureViewDto.getAgencyCode())
                    .build()
            );

            if (dataDictionaryDetail != null) {
                agencyNatureViewDto.setAgencyName(dataDictionaryDetail.getDictName());
            }
        }

        // 处理品牌ID组内容
        if (StrUtil.isNotBlank(agencyNatureViewDto.getBrandId())) {
            List<String> brandIds = StrUtil.split(agencyNatureViewDto.getBrandId(), ",");

            // 品牌ID组集合
            agencyNatureViewDto.setBrandIdList(brandIds);

            // 品牌ID组名称集合
            List<DataBrandViewDto> brandList = dataBrandClient.queryList(DataBrandQueryDto.builder().idList(brandIds).build());

            if (CollUtil.isNotEmpty(brandList)) {
                agencyNatureViewDto.setBrandIdListName(brandList.stream().map(DataBrandViewDto::getBrandName)
                        .collect(Collectors.joining(",")));
            }
        }

        // 处理品名ID组集合内容
        if (StrUtil.isNotBlank(agencyNatureViewDto.getStyleClassifyId())) {
            List<String> styleClassifyIds = StrUtil.split(agencyNatureViewDto.getStyleClassifyId(), ",");

            // 品名ID组集合
            agencyNatureViewDto.setStyleClassifyIdList(styleClassifyIds);

            // 品名ID组名称集合
            List<DataStyleClassifyViewDto> styleClassifyList = styleClassifyClient.queryList(DataStyleClassifyQueryDto
                    .builder().idList(styleClassifyIds).build());

            if (CollUtil.isNotEmpty(styleClassifyList)) {
                agencyNatureViewDto.setStyleClassifyIdListName(styleClassifyList.stream().map(DataStyleClassifyViewDto::getName)
                        .collect(Collectors.joining(",")));
            }
        }

        // 处理针织代码组内容
        if (StrUtil.isNotBlank(agencyNatureViewDto.getKnittingCode())) {
            List<String> knittingCodes = StrUtil.split(agencyNatureViewDto.getKnittingCode(), ",");

            // 针织代码组集合
            agencyNatureViewDto.setKnittingCodeList(knittingCodes);

            // 针织代码组名称集合
            List<DataDictionaryDetailViewDto> dataDictionaryDetailList = dataDictionaryDetailClient.queryList(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.KNITTING.getCode())
                            .dictCodeList(knittingCodes)
                            .build()
            );

            // 针织代码组名称集合
            if (CollUtil.isNotEmpty(dataDictionaryDetailList)) {
                agencyNatureViewDto.setKnittingCodeListName(dataDictionaryDetailList.stream().map(DataDictionaryDetailViewDto::getDictName)
                        .collect(Collectors.joining(",")));
            }
        }

        // 处理上下装类型(字典)集合内容
        if (StrUtil.isNotBlank(agencyNatureViewDto.getClothingTypeCode())) {
            List<String> clothingTypeCodes = StrUtil.split(agencyNatureViewDto.getClothingTypeCode(), ",");

            // 上下装类型(字典)组集合
            agencyNatureViewDto.setClothingTypeCodeList(clothingTypeCodes);

            // 上下装类型(字典)组名称集合
            List<DataDictionaryDetailViewDto> dataDictionaryDetailList = dataDictionaryDetailClient.queryList(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode())
                            .dictCodeList(clothingTypeCodes)
                            .build()
            );

            if (CollUtil.isNotEmpty(dataDictionaryDetailList)) {
                agencyNatureViewDto.setClothingTypeCodeListName(dataDictionaryDetailList.stream()
                        .map(DataDictionaryDetailViewDto::getDictName).collect(Collectors.joining(",")));
            }
        }

        // 处理性别类型(字典)组内容
        if (StrUtil.isNotBlank(agencyNatureViewDto.getGenderTypeCode())) {
            List<String> genderTypeCodes = StrUtil.split(agencyNatureViewDto.getGenderTypeCode(), ",");

            // 性别类型(字典)组集合
            agencyNatureViewDto.setGenderTypeCodeList(genderTypeCodes);

            // 性别类型(字典)组名称集合
            List<DataDictionaryDetailViewDto> dataDictionaryDetailList = dataDictionaryDetailClient.queryList(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.GENDER.getCode())
                            .dictCodeList(genderTypeCodes)
                            .build()
            );

            if (CollUtil.isNotEmpty(dataDictionaryDetailList)) {
                agencyNatureViewDto.setGenderTypeCodeListName(dataDictionaryDetailList.stream()
                        .map(DataDictionaryDetailViewDto::getDictName).collect(Collectors.joining(",")));
            }
        }
    }
}
