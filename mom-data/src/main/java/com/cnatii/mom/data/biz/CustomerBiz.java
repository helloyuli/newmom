package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataCustomerAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCustomerModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.data.entity.Customer;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 客商档案 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface CustomerBiz extends IService<Customer> {

    /**
     * 新增客商档案信息
     *
     * @param addCustomerDto 新增客商档案信息
     * @return 新增客商档案信息
     */
    Boolean add(DataCustomerAddDto addCustomerDto);


    /**
     * 批量新增客商档案信息
     *
     * @param addCustomerDtoList 批量新增客商档案信息
     * @return 批量新增客商档案信息
     */
    Boolean batchAdd(List<DataCustomerAddDto> addCustomerDtoList);


    /**
     * 更新客商档案信息
     *
     * @param modifyCustomerDto 更新客商档案信息
     * @return 更新客商档案信息
     */
    Boolean update(DataCustomerModifyDto modifyCustomerDto);


    /**
     * 删除客商档案信息
     *
     * @param id 客商档案Id
     * @return 删除客商档案信息
     */
    Boolean delete(String id);


    /**
     * 根据客商档案ID查询客商档案信息
     *
     * @param id 客商档案ID
     * @return 根据客商档案ID查询客商档案信息
     */
    Customer queryById(String id);


    /**
     * 根据条件查询客商档案 信息
     *
     * @param queryCustomerDto 查询客商档案dto
     * @return 客商档案 信息
     */
    Customer queryByModel(DataCustomerQueryDto queryCustomerDto);


    /**
     * 查询客商档案列表（不分页）
     *
     * @param queryCustomerDto 查询客商档案dto
     * @return 客商档案列表
     */
    List<Customer> queryList(DataCustomerQueryDto queryCustomerDto);


    /**
     * 分页查询客商档案列表
     *
     * @param queryCustomerDto 查询客商档案dto
     * @return 客商档案列表
     */
    PageInfo<DataCustomerViewDto> queryCustomerPage(DataCustomerQueryDto queryCustomerDto);

}
