package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.add.DataSapSyncDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.data.biz.CustomerBiz;
import com.cnatii.mom.data.entity.Customer;
import com.cnatii.mom.data.mapper.CustomerMapper;
import com.cnatii.mom.data.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 客商档案 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/customer")
public class CustomerRemote {
    private final CustomerBiz customerBiz;

    private final CustomerService customerService;

    @Autowired
    public CustomerRemote(CustomerBiz customerBiz, CustomerService customerService) {
        this.customerBiz = customerBiz;
        this.customerService = customerService;
    }

    /**
     * 同步SAP数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    public Boolean syncSap(@RequestBody DataSapSyncDto param) {
        return customerService.syncSap(param);
    }

    /**
     * 根据主键查询客商档案    实现方法
     *
     * @param id id
     * @return {@link DataCustomerViewDto}
     */
    @GetMapping(value = "/queryById")
    public DataCustomerViewDto queryById(@RequestParam("id") String id) {

        return customerService.queryById(id);
    }

    /**
     * 根据条件查询列表
     *
     * @param queryDto 查询dto
     * @return 返回列表
     */
    @PostMapping("/queryList")
    public List<DataCustomerViewDto> queryList(@RequestBody DataCustomerQueryDto queryDto) {
        List<Customer> list = customerBiz.queryList(queryDto);
        if (list == null) {
            return null;
        }

        return CustomerMapper.INSTANCE.entityList2ViewDtoList(list);
    }

    /**
     * 根据条件查询客商信息
     *
     * @param queryDto 查询dto
     * @return 客商详情
     */
    @PostMapping(value = "/queryByModel")
    public DataCustomerViewDto queryByModel(@RequestBody DataCustomerQueryDto queryDto) {
        Customer customer = customerBiz.queryByModel(queryDto);
        if (customer == null) {
            return null;
        }

        return CustomerMapper.INSTANCE.entity2ViewDto(customer);
    }

    /**
     * 通过主键列表获得
     *
     * @param ids ids
     * @return {@link List}<{@link DataCustomerViewDto}>
     */
    @PostMapping("/queryMapByIds")
    Map<String, DataCustomerViewDto> queryMapByIds(@RequestBody List<String> ids) {
        List<Customer> customers = customerBiz.queryList(DataCustomerQueryDto.builder().idList(ids).build());
        Map<String, DataCustomerViewDto> returnMap = null;
        if (CollUtil.isNotEmpty(customers)) {
            List<DataCustomerViewDto> dataCustomerViewDtoList = CustomerMapper.INSTANCE.entityList2ViewDtoList(customers);
            returnMap = dataCustomerViewDtoList.stream().collect(Collectors.toMap(DataCustomerViewDto::getId, Function.identity()));
        }

        return returnMap;
    }

}
