package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.dto.add.DataCustomerAddDto;
import com.cnatii.mom.common.data.dto.add.DataSapSyncDto;
import com.cnatii.mom.common.data.dto.modify.DataCustomerModifyDto;
import com.cnatii.mom.common.data.dto.query.DataChinaAreaQueryDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.AreaLevel;
import com.cnatii.mom.common.enums.data.CustomerType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapCustomDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapGetCustomParam;
import com.cnatii.mom.common.third.dto.sap.ThirdSapGetSupplierParam;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSupplierDto;
import com.cnatii.mom.data.biz.ChinaAreaBiz;
import com.cnatii.mom.data.biz.CountryBiz;
import com.cnatii.mom.data.biz.CustomerBiz;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.entity.ChinaArea;
import com.cnatii.mom.data.entity.Country;
import com.cnatii.mom.data.entity.Customer;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.mapper.CustomerMapper;
import com.cnatii.mom.data.service.CustomerService;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 客商档案 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class CustomerServiceImpl implements CustomerService {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);
    private final CustomerBiz biz;

    private final DataDictionaryDetailBiz detailBiz;

    private final CountryBiz countryBiz;

    private final ChinaAreaBiz areaBiz;
    private final ThirdSapClient thirdSapClient;


    @Autowired
    public CustomerServiceImpl(CustomerBiz biz, DataDictionaryDetailBiz detailBiz, CountryBiz countryBiz, ChinaAreaBiz areaBiz, ThirdSapClient thirdSapClient) {
        this.biz = biz;
        this.detailBiz = detailBiz;
        this.countryBiz = countryBiz;
        this.areaBiz = areaBiz;
        this.thirdSapClient = thirdSapClient;
    }


    @Override
    public Boolean syncSap(DataSapSyncDto param) {
        DateTimeFormatter dfDate = DateTimeFormatter.ofPattern("yyyyMMdd");
        List<ThirdSapSupplierDto> sapSupplierList = getSupplierDtoList(param, dfDate);
        List<ThirdSapCustomDto> sapCustomList = getThirdSapCustomDtoList(param, dfDate);
        if (sapSupplierList.isEmpty() && sapCustomList.isEmpty()) {
            return true;
        }
        List<Customer> addList = new ArrayList<>();
        List<Customer> updateList = new ArrayList<>();

        //按照data.getLifnr()分组
        Map<String, List<ThirdSapSupplierDto>> supplierMap = sapSupplierList.stream()
                .collect(Collectors.groupingBy(ThirdSapSupplierDto::getLifnr));
        for (List<ThirdSapSupplierDto> value : supplierMap.values()) {
            ThirdSapSupplierDto data = value.get(0);
            Customer oldData;
            try {
                oldData = biz.getOne(new LambdaQueryWrapper<Customer>()
                        .eq(Customer::getTenantId, param.getTenantId())
                        .eq(Customer::getCustomerType, CustomerType.SUPPLIER.getCode())
                        .eq(Customer::getCode, data.getLifnr()));
            } catch (Exception e) {
                log.error("查询客商档案异常, tenantId:{}, 客商编号:{}", param.getTenantId(), data.getLifnr(), e);
                continue;
            }
            if (oldData == null) {
                Customer add = Customer.builder()
                        .code(data.getLifnr())
                        .name(data.getName())
                        .simpleName(data.getSortl())
                        //地址
                        .registerAddress(data.getStras())
                        .customerType(CustomerType.SUPPLIER.getCode())
                        .bankCode(data.getBankn())
                        .bankName(data.getBrnch())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(param.getTenantId());
                addList.add(add);
            } else {
                oldData.setName(data.getName());
                oldData.setSimpleName(data.getSortl());
                updateList.add(oldData);
            }
        }
        //按照data.getPartner()分组
        Map<String, List<ThirdSapCustomDto>> customMap = sapCustomList.stream()
                .collect(Collectors.groupingBy(ThirdSapCustomDto::getPartner));
        for (List<ThirdSapCustomDto> value : customMap.values()) {
            ThirdSapCustomDto data = value.get(0);
            Customer oldData;
            try {
                oldData = biz.getOne(new LambdaQueryWrapper<Customer>()
                        .eq(Customer::getTenantId, param.getTenantId())
                        .eq(Customer::getCustomerType, CustomerType.CUSTOM.getCode())
                        .eq(Customer::getCode, data.getPartner()));
            } catch (Exception e) {
                log.error("查询客商档案异常, tenantId:{}, 客商编号:{}", param.getTenantId(), data.getPartner(), e);
                continue;
            }
            if (oldData == null) {
                Customer add = Customer.builder()
                        .code(data.getPartner())
                        .name(data.getBuSort())
                        //地址
                        .registerAddress(data.getAdStreet())
                        .customerType(CustomerType.CUSTOM.getCode())
                        .bankCode(data.getAccounts())
                        .bankName(data.getBanks())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(param.getTenantId());
                addList.add(add);
            } else {
                oldData.setName(data.getBuSort());
                updateList.add(oldData);
            }
        }
        if (!addList.isEmpty()) {
            VOUtil.fillCreateList(addList);
            biz.saveBatch(addList);
        }

        if (!updateList.isEmpty()) {
            VOUtil.fillUpdateList(updateList);
            biz.updateBatchById(updateList);
        }
        return true;
    }

    private List<ThirdSapCustomDto> getThirdSapCustomDtoList(DataSapSyncDto param, DateTimeFormatter dfDate) {
        List<ThirdSapGetCustomParam> sapGetCustomParam = new ArrayList<>();
        if (TenantEnum.CHANGTING.getCode().equals(param.getTenantId())) {
            sapGetCustomParam.add(ThirdSapGetCustomParam.builder()
                    .begdate(param.getStartTime().format(dfDate))
                    .enddate(param.getEndTime().format(dfDate))
                    .bukrs("1500")
                    .vkorg("1050")
                    .build());
        } else if (TenantEnum.TONGAN.getCode().equals(param.getTenantId())) {
            sapGetCustomParam.add(ThirdSapGetCustomParam.builder()
                    .begdate(param.getStartTime().format(dfDate))
                    .enddate(param.getEndTime().format(dfDate))
                    .bukrs("1600")
                    .vkorg("1610")
                    .build());
            sapGetCustomParam.add(ThirdSapGetCustomParam.builder()
                    .begdate(param.getStartTime().format(dfDate))
                    .enddate(param.getEndTime().format(dfDate))
                    .bukrs("1C00")
                    .vkorg("1C10")
                    .build());
        }
        List<ThirdSapCustomDto> sapCustomList = thirdSapClient.getCustom(sapGetCustomParam);
        return sapCustomList;
    }

    private List<ThirdSapSupplierDto> getSupplierDtoList(DataSapSyncDto param, DateTimeFormatter dfDate) {
        if (param.getStartTime() == null) {
            throw new ServiceException("查询起始时间不能为null");
        }
        if (param.getEndTime() == null) {
            throw new ServiceException("查询截至时间不能为null");
        }
        List<ThirdSapGetSupplierParam> sapGetSupplierParam = new ArrayList<>();
        if (TenantEnum.CHANGTING.getCode().equals(param.getTenantId())) {
            sapGetSupplierParam.add(ThirdSapGetSupplierParam.builder()
                    .begdate(param.getStartTime().format(dfDate))
                    .enddate(param.getEndTime().format(dfDate))
                    .bukrs("1500")
                    .ekorg("1050")
                    .build());
        } else if (TenantEnum.TONGAN.getCode().equals(param.getTenantId())) {
            sapGetSupplierParam.add(ThirdSapGetSupplierParam.builder()
                    .begdate(param.getStartTime().format(dfDate))
                    .enddate(param.getEndTime().format(dfDate))
                    .bukrs("1600")
                    .ekorg("1051")
                    .build());
            sapGetSupplierParam.add(ThirdSapGetSupplierParam.builder()
                    .begdate(param.getStartTime().format(dfDate))
                    .enddate(param.getEndTime().format(dfDate))
                    .bukrs("1C00")
                    .ekorg("1052")
                    .build());
        } else {
            throw new ServiceException("租户id不正确,无法同步SAP数据：" + param.getTenantId());
        }
        List<ThirdSapSupplierDto> sapSupplierList = thirdSapClient.getSupplier(sapGetSupplierParam);
        return sapSupplierList;
    }

    /**
     * 新增客商档案
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertCustomer(DataCustomerAddDto addDto) {
        if (StrUtil.isNotBlank(addDto.getCode())) {
            List<Customer> customers = biz.queryList(DataCustomerQueryDto.builder().code(addDto.getCode()).build());
            if (CollUtil.isNotEmpty(customers)) {
                throw new ServiceException("客商编码已存在");
            }
        } else {
            //客商档案代码暂时先用uuid生成
            addDto.setCode(IdUtil.fastSimpleUUID());
        }
        if (CollUtil.isNotEmpty(addDto.getAreaList())) {
            for (int i = 0; i < addDto.getAreaList().size(); i++) {
                if (i == 0) {
                    addDto.setOfficeProvince(addDto.getAreaList().get(0));
                }
                if (i == 1) {
                    addDto.setOfficeCity(addDto.getAreaList().get(1));
                }
                if (i == 2) {
                    addDto.setOfficeArea(addDto.getAreaList().get(2));
                }
            }
        }
        initAddDto(addDto);
        return biz.add(addDto);
    }

    /**
     * 修改客商档案
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateCustomer(DataCustomerModifyDto modifyDto) {

        if (StrUtil.isNotBlank(modifyDto.getCode())) {
            List<Customer> customers = biz.queryList(DataCustomerQueryDto.builder().code(modifyDto.getCode()).neId(modifyDto.getId()).build());
            if (CollUtil.isNotEmpty(customers)) {
                throw new ServiceException("客商编码已存在");
            }
        }

        if (StrUtil.isNotBlank(modifyDto.getAppId())) {
            List<Customer> appCustomers = biz.queryList(DataCustomerQueryDto.builder().appId(modifyDto.getAppId()).neId(modifyDto.getId()).build());
            if (CollUtil.isNotEmpty(appCustomers)) {
                throw new ServiceException("appId已经在：" + appCustomers.get(0).getName() + "中使用");
            }
        }

        if (CollUtil.isNotEmpty(modifyDto.getAreaList())) {
            for (int i = 0; i < modifyDto.getAreaList().size(); i++) {
                if (i == 0) {
                    modifyDto.setOfficeProvince(modifyDto.getAreaList().get(0));
                }
                if (i == 1) {
                    modifyDto.setOfficeCity(modifyDto.getAreaList().get(1));
                }
                if (i == 2) {
                    modifyDto.setOfficeArea(modifyDto.getAreaList().get(2));
                }
            }
        }
        initModifyDto(modifyDto);
        return biz.update(modifyDto);
    }

    /**
     * 根据主键查询客商档案    实现方法
     *
     * @param id id
     * @return {@link DataCustomerViewDto}
     */
    @Override
    public DataCustomerViewDto queryById(String id) {

        Customer customer = biz.queryById(id);
        if (customer == null) {
            return null;
        }
        DataCustomerViewDto dataCustomerViewDto = CustomerMapper.INSTANCE.entity2ViewDto(customer);
        initVoResult(dataCustomerViewDto);

        return dataCustomerViewDto;
    }

    /**
     * 列表查询客商档案   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataCustomerViewDto}>
     */
    @Override
    public List<DataCustomerViewDto> queryList(DataCustomerQueryDto queryDto) {

        initQuery(queryDto);

        List<Customer> customers = biz.queryList(queryDto);
        if (CollUtil.isEmpty(customers)) {
            return null;
        }
        List<DataCustomerViewDto> dataCustomerViewDtoList = CustomerMapper.INSTANCE.entityList2ViewDtoList(customers);
        initListResult(dataCustomerViewDtoList);

        return dataCustomerViewDtoList;
    }

    /**
     * 分页查询客商档案    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataCustomerViewDto}>
     */
    @Override
    public PageInfo<DataCustomerViewDto> queryPage(DataCustomerQueryDto queryDto) {

        initQuery(queryDto);

        PageInfo<DataCustomerViewDto> pageInfo = biz.queryCustomerPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());

        return pageInfo;
    }

    /**
     * 根据条件查询客商信息
     *
     * @param queryDto 查询dto
     * @return 客商详情
     */
    @Override
    public DataCustomerViewDto queryByModel(DataCustomerQueryDto queryDto) {
        Customer customer = biz.queryByModel(queryDto);
        if (customer == null) {
            return null;
        }

        return CustomerMapper.INSTANCE.entity2ViewDto(customer);
    }

    /**
     * 关联账户
     *
     * @param modifyDto 修改dto
     * @return
     */
    @Override
    public Boolean relatedAccounts(DataCustomerModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getRelatedAccountsList())) {
            UpdateWrapper<Customer> updateWrapper = new UpdateWrapper<>();
            updateWrapper.eq("id", modifyDto.getId());
            updateWrapper.set("related_accounts", null);
            biz.update(updateWrapper);
        } else {
            List<String> relateAccountList = modifyDto.getRelatedAccountsList().stream().distinct().collect(Collectors.toList());
            if (modifyDto.getRelatedAccountsList().size() != relateAccountList.size()) {
                throw new ServiceException("关联账户不能重复");
            }
            modifyDto.setRelatedAccounts(CommonStringUtils.join(relateAccountList, ","));
            Customer customer = CustomerMapper.INSTANCE.modifyDto2Entity(modifyDto);
            biz.updateById(customer);
        }
        return Boolean.TRUE;
    }

    /**
     * 初始化新增对象
     *
     * @param addDto 添加dto
     */
    private void initAddDto(DataCustomerAddDto addDto) {
        if (StrUtil.isNotBlank(addDto.getCountryId())) {
            Country country = countryBiz.queryById(addDto.getCountryId());
            if (country != null) {
                addDto.setCountryCode(country.getCode());
                addDto.setCountryName(country.getName());
            }
        }
    }

    private void initModifyDto(DataCustomerModifyDto modifyDto) {
        Customer customer = biz.queryById(modifyDto.getId());

        if (StrUtil.isNotBlank(modifyDto.getCountryId())) {
            if (!StrUtil.equals(customer.getCountryId(), modifyDto.getCountryId())) {
                Country country = countryBiz.queryById(modifyDto.getId());
                if (country != null) {
                    modifyDto.setCountryCode(country.getCode());
                    modifyDto.setCountryName(country.getName());
                }
            }
        } else {
            modifyDto.setCountryCode("");
            modifyDto.setCountryName("");
        }
    }


    /**
     * 初始化对象查询结果
     *
     * @param viewDto 客户视图dto
     */
    private void initVoResult(DataCustomerViewDto viewDto) {
        if (viewDto != null) {
            //客商类型
            if (StrUtil.isNotBlank(viewDto.getCustomerType())) {
                DictionaryDetail dictionaryDetail = getDataDictionaryDetail(SelectDataSource.CUSTOMER_TYPE.getCode(), viewDto.getCustomerType());
                if (dictionaryDetail != null) {
                    viewDto.setCustomerTypeName(dictionaryDetail.getDictName());
                }
            }
            //国家
            if (StrUtil.isNotBlank(viewDto.getCountryId())) {
                Country country = countryBiz.queryById(viewDto.getCountryId());
                if (country != null) {
                    viewDto.setCountryName(country.getName());
                    viewDto.setCountryCode(country.getCode());
                }
            }
            //省市区
            viewDto.setAreaList(CollUtil.toList(viewDto.getOfficeProvince(), viewDto.getOfficeCity(), viewDto.getOfficeArea()));
            //客商来源
            if (StrUtil.isNotBlank(viewDto.getCustomerSource())) {
                DictionaryDetail dictionaryDetail = getDataDictionaryDetail(SelectDataSource.CUSTOMER_SOURCE.getCode(), viewDto.getCustomerSource());
                if (dictionaryDetail != null) {
                    viewDto.setCustomerSourceName(dictionaryDetail.getDictName());
                }
            }
        }
    }

    /**
     * 获取数据字典的信息
     *
     * @param dictionaryCode 字典id
     * @param dictCode       dict码
     * @return {@link DictionaryDetail}
     */
    private DictionaryDetail getDataDictionaryDetail(String dictionaryCode, String dictCode) {
        return detailBiz.queryByModel(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(dictionaryCode).dictCode(dictCode).build());
    }

    /**
     * 初始化列表查询结果
     *
     * @param dtoList dto列表
     */
    private void initListResult(List<DataCustomerViewDto> dtoList) {
        if (CollUtil.isNotEmpty(dtoList)) {
            //字典键值对获取
            Map<String, List<DictionaryDetail>> dictMap = getDictMap();
            Map<String, String> customerSourceMap = getDetailMap(dictMap, SelectDataSource.CUSTOMER_SOURCE.getCode());
            Map<String, String> customerTypeMap = getDetailMap(dictMap, SelectDataSource.CUSTOMER_TYPE.getCode());
            //国家键值对
            List<String> countryIdList = dtoList.stream().map(DataCustomerViewDto::getCountryId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, Country> countryMap = getCountryMap(countryIdList);

            Map<String, ChinaArea> areaMap = getAreaMap(dtoList);


            for (DataCustomerViewDto viewDto : dtoList) {
                //来源
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                initBtnFlag(viewDto);
                //客商类型
                initCustomerTypeName(viewDto, customerTypeMap);
                //国家
                initCountryName(viewDto, countryMap);
                //省市区
                initAreaName(viewDto, areaMap);
                //客商来源
                initCustomerSource(viewDto, customerSourceMap);
                // 关联账户
                initRelatedAccounts(viewDto);
            }
        }
    }

    /**
     * init相关帐户
     *
     * @param viewDto 查看dto
     */
    private void initRelatedAccounts(DataCustomerViewDto viewDto) {
        if (StrUtil.isNotBlank(viewDto.getRelatedAccounts())) {
            viewDto.setRelatedAccountsList(StrUtil.split(viewDto.getRelatedAccounts(), ","));
        }
    }

    /**
     * init客户源
     *
     * @param viewDto           查看dto
     * @param customerSourceMap 客户来源图
     */
    private void initCustomerSource(DataCustomerViewDto viewDto, Map<String, String> customerSourceMap) {
        if (CollUtil.isNotEmpty(customerSourceMap) && StrUtil.isNotBlank(viewDto.getCustomerSource())) {
            viewDto.setCustomerSourceName(customerSourceMap.get(viewDto.getCustomerSource()));
        }
    }

    /**
     * 初始化区域名称
     *
     * @param viewDto 查看dto
     * @param areaMap 区域地图
     */
    private void initAreaName(DataCustomerViewDto viewDto, Map<String, ChinaArea> areaMap) {
        if (CollUtil.isNotEmpty(areaMap) && StrUtil.isNotBlank(viewDto.getOfficeArea())) {
            ChinaArea chinaArea = areaMap.get(viewDto.getOfficeArea());
            if (chinaArea != null) {
                viewDto.setAreaStr(StrUtil.join("-", chinaArea.getProvinceName(), chinaArea.getCityName(), chinaArea.getName()));
            }
        }
    }

    /**
     * init国家名称
     *
     * @param viewDto    查看dto
     * @param countryMap 国家地图
     */
    private void initCountryName(DataCustomerViewDto viewDto, Map<String, Country> countryMap) {
        if (CollUtil.isNotEmpty(countryMap) && StrUtil.isNotBlank(viewDto.getCountryId())) {
            Country country = countryMap.get(viewDto.getCountryId());
            if (country != null) {
                viewDto.setCountryName(country.getName());
            }
        }
    }

    /**
     * init客户类型名称
     *
     * @param viewDto         查看dto
     * @param customerTypeMap 客户类型图
     */
    private void initCustomerTypeName(DataCustomerViewDto viewDto, Map<String, String> customerTypeMap) {
        if (CollUtil.isNotEmpty(customerTypeMap) && StrUtil.isNotBlank(viewDto.getCustomerType())) {
            viewDto.setCustomerTypeName(customerTypeMap.get(viewDto.getCustomerType()));
        }
    }

    /**
     * init btn标志
     *
     * @param viewDto 查看dto
     */
    private void initBtnFlag(DataCustomerViewDto viewDto) {
        if (Source.INSERT.getCode().equals(viewDto.getSource())) {
            viewDto.setBtnsStatus(1);
        } else {
            // 关联账户按钮展示
            viewDto.setBtnsStatus(0);
        }
    }

    /**
     * 获取区域地图
     *
     * @param dtoList dto列表
     * @return {@link Map }<{@link String }, {@link ChinaArea }>
     */
    private Map<String, ChinaArea> getAreaMap(List<DataCustomerViewDto> dtoList) {
        List<String> areaIdList = dtoList.stream().map(DataCustomerViewDto::getOfficeArea).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ChinaArea> areaMap = null;
        if (CollUtil.isNotEmpty(areaIdList)) {
            List<ChinaArea> chinaAreas = areaBiz.queryList(DataChinaAreaQueryDto.builder().idList(areaIdList).level(AreaLevel.AREA.getCode()).build());
            if (CollUtil.isNotEmpty(chinaAreas)) {
                areaMap = chinaAreas.stream().collect(Collectors.toMap(ChinaArea::getCode, Function.identity()));
            }
        }
        return areaMap;
    }

    /**
     * 获取国家地图
     *
     * @param countryIdList 国家id列表
     * @return {@link Map }<{@link String }, {@link Country }>
     */
    private Map<String, Country> getCountryMap(List<String> countryIdList) {
        Map<String, Country> countryMap = new HashMap<>();
        if (CollUtil.isNotEmpty(countryIdList)) {
            List<Country> countryList = countryBiz.queryList(DataCountryQueryDto.builder().idList(countryIdList).build());
            if (CollUtil.isNotEmpty(countryList)) {
                countryMap = countryList.stream().collect(Collectors.toMap(Country::getId, Function.identity()));
            }
        }
        return countryMap;
    }

    /**
     * 获取字典地图
     *
     * @return {@link Map }<{@link String }, {@link List }<{@link DictionaryDetail }>>
     */
    private Map<String, List<DictionaryDetail>> getDictMap() {
        Map<String, List<DictionaryDetail>> dictMap = new HashMap<>();
        List<DictionaryDetail> detailList = detailBiz.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCodeList(CollUtil.toList(SelectDataSource.CUSTOMER_SOURCE.getCode(), SelectDataSource.CUSTOMER_TYPE.getCode())).build());
        if (CollUtil.isNotEmpty(detailList)) {
            dictMap = detailList.stream().collect(Collectors.groupingBy(DictionaryDetail::getDictionaryCode));
        }
        return dictMap;
    }

    /**
     * 获取字典的键值对
     *
     * @param dictMap  所有的字典键值对
     * @param sourceId 客户来源dict id
     * @return {@link Map}<{@link String}, {@link String}>
     */
    private Map<String, String> getDetailMap(Map<String, List<DictionaryDetail>> dictMap, String sourceId) {
        Map<String, String> sourceMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dictMap)) {
            if (StrUtil.isNotBlank(sourceId)) {
                List<DictionaryDetail> customerSourceList = dictMap.get(sourceId);
                if (CollUtil.isNotEmpty(customerSourceList)) {
                    sourceMap = customerSourceList.stream().collect(Collectors.toMap(DictionaryDetail::getDictCode, DictionaryDetail::getDictName));
                }
            }
        }
        return sourceMap;
    }

    /**
     * 初始化查询
     *
     * @param queryDto 查询dto
     */
    private void initQuery(DataCustomerQueryDto queryDto) {
        if (queryDto != null) {
            if (CollUtil.isNotEmpty(queryDto.getCreateTimeInterval())) {
                for (int i = 0; i < queryDto.getCreateTimeInterval().size(); i++) {
                    if (i == 0) {
                        LocalDateTime beginTime = Convert.toLocalDateTime(queryDto.getCreateTimeInterval().get(i));
                        queryDto.setStartCreateTime(LocalDateTimeUtil.beginOfDay(beginTime));
                    }
                    if (i == 1) {
                        LocalDateTime endTime = Convert.toLocalDateTime(queryDto.getCreateTimeInterval().get(i));
                        queryDto.setEndCreateTime(LocalDateTimeUtil.endOfDay(endTime));
                    }
                }
            }
        }
    }
}
