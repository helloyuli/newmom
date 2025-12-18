package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataCustomerAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCustomerModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.CustomerBiz;
import com.cnatii.mom.data.dao.CustomerDao;
import com.cnatii.mom.data.entity.Customer;
import com.cnatii.mom.data.mapper.CustomerMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 客商档案 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class CustomerBizImpl extends ServiceImpl<CustomerDao, Customer> implements CustomerBiz {

    private final CustomerDao dao;

    @Autowired(required = false)
    public CustomerBizImpl(CustomerDao dao) {
        this.dao = dao;
    }


    /**
     * 新增客商档案信息
     *
     * @param addCustomerDto 新增客商档案信息
     * @return 新增客商档案信息
     */
    @Override
    public Boolean add(DataCustomerAddDto addCustomerDto) {
        Customer info = CustomerMapper.INSTANCE.addDto2Entity(addCustomerDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setCustomerType(StringUtils.defaultString(info.getCustomerType()));
        info.setUscc(StringUtils.defaultString(info.getUscc()));
        info.setCountryId(StringUtils.defaultString(info.getCountryId()));
        info.setMobile(StringUtils.defaultString(info.getMobile()));
        info.setRegisterAddress(StringUtils.defaultString(info.getRegisterAddress()));
        info.setBankName(StringUtils.defaultString(info.getBankName()));
        info.setBankCode(StringUtils.defaultString(info.getBankCode()));
        info.setOfficeProvince(StringUtils.defaultString(info.getOfficeProvince()));
        info.setOfficeCity(StringUtils.defaultString(info.getOfficeCity()));
        info.setOfficeArea(StringUtils.defaultString(info.getOfficeArea()));
        info.setOfficeAddress(StringUtils.defaultString(info.getOfficeAddress()));
        info.setCompanyNature(StringUtils.defaultString(info.getCompanyNature()));
        info.setLegalPerson(StringUtils.defaultString(info.getLegalPerson()));
        info.setBusinessStatus(StringUtils.defaultString(info.getBusinessStatus()));
        info.setTermCustomer(StringUtils.defaultString(info.getTermCustomer()));
        info.setCustomerSource(StringUtils.defaultString(info.getCustomerSource()));
        info.setOldCode(StringUtils.defaultString(info.getOldCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增客商档案信息
     *
     * @param addCustomerDtoList 批量新增客商档案信息
     * @return 批量新增客商档案信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataCustomerAddDto> addCustomerDtoList) {
        List<Customer> infoList = CustomerMapper.INSTANCE.addDtoList2Entity(addCustomerDtoList);

        int size = infoList.size();
        int count = 0;
        for (Customer info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setCustomerType(StringUtils.defaultString(info.getCustomerType()));
            info.setUscc(StringUtils.defaultString(info.getUscc()));
            info.setCountryId(StringUtils.defaultString(info.getCountryId()));
            info.setMobile(StringUtils.defaultString(info.getMobile()));
            info.setRegisterAddress(StringUtils.defaultString(info.getRegisterAddress()));
            info.setBankName(StringUtils.defaultString(info.getBankName()));
            info.setBankCode(StringUtils.defaultString(info.getBankCode()));
            info.setOfficeProvince(StringUtils.defaultString(info.getOfficeProvince()));
            info.setOfficeCity(StringUtils.defaultString(info.getOfficeCity()));
            info.setOfficeArea(StringUtils.defaultString(info.getOfficeArea()));
            info.setOfficeAddress(StringUtils.defaultString(info.getOfficeAddress()));
            info.setCompanyNature(StringUtils.defaultString(info.getCompanyNature()));
            info.setLegalPerson(StringUtils.defaultString(info.getLegalPerson()));
            info.setBusinessStatus(StringUtils.defaultString(info.getBusinessStatus()));
            info.setTermCustomer(StringUtils.defaultString(info.getTermCustomer()));
            info.setCustomerSource(StringUtils.defaultString(info.getCustomerSource()));
            info.setOldCode(StringUtils.defaultString(info.getOldCode()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新客商档案信息
     *
     * @param modifyCustomerDto 更新客商档案信息
     * @return 更新客商档案信息
     */
    @Override
    public Boolean update(DataCustomerModifyDto modifyCustomerDto) {
        Customer info = CustomerMapper.INSTANCE.modifyDto2Entity(modifyCustomerDto);


        UpdateWrapper<Customer> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Customer::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除客商档案信息
     *
     * @param id 客商档案Id
     * @return 删除客商档案信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Customer::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询客商档案 信息
     *
     * @param queryCustomerDto 查询客商档案dto
     * @return 客商档案 信息
     */
    @Override
    public Customer queryByModel(DataCustomerQueryDto queryCustomerDto) {
        QueryWrapper<Customer> queryWrapper = buildQueryWrapper(queryCustomerDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据客商档案ID查询客商档案信息
     *
     * @param id 客商档案ID
     * @return 根据客商档案ID查询客商档案信息
     */
    @Override
    public Customer queryById(String id) {
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Customer::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询客商档案列表（不分页）
     *
     * @param queryCustomerDto 查询客商档案dto
     * @return 客商档案列表
     */
    @Override
    public List<Customer> queryList(DataCustomerQueryDto queryCustomerDto) {

        // 1、查询客商档案列表信息
        return dao.selectList(buildQueryWrapper(queryCustomerDto));
    }


    /**
     * 分页查询客商档案列表
     *
     * @param queryCustomerDto 查询客商档案dto
     * @return 客商档案列表
     */
    @Override
    public PageInfo<DataCustomerViewDto> queryCustomerPage(DataCustomerQueryDto queryCustomerDto) {
        if (queryCustomerDto.getIndex() != null && queryCustomerDto.getSize() != null) {
            PageHelper.startPage(queryCustomerDto.getIndex(), queryCustomerDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询客商档案列表信息
        List<Customer> infoList = dao.selectList(buildQueryWrapper(queryCustomerDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Customer> srcPageInfo = new PageInfo<>(infoList);

        return CustomerMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询客商档案条件信息
     *
     * @param queryCustomerDto 查询客商档案dto
     * @return 查询客商档案条件
     */
    private QueryWrapper<Customer> buildQueryWrapper(DataCustomerQueryDto queryCustomerDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryCustomerDto);
    }
}
