package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataCustomerAddDto;
import com.cnatii.mom.common.data.dto.add.DataSapSyncDto;
import com.cnatii.mom.common.data.dto.modify.DataCustomerModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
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
public interface CustomerService {

    /**
     * 同步SAP 客商数据
     *
     * @return {@link Boolean}
     */
    Boolean syncSap(DataSapSyncDto param);
    /**
     * 新增客商档案
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertCustomer(DataCustomerAddDto addDto);


    /**
     * 修改客商档案
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateCustomer(DataCustomerModifyDto modifyDto);


    /**
     * 根据主键查询客商档案
     *
     * @param id id
     * @return {@link DataCustomerViewDto}
     */
    DataCustomerViewDto queryById(String id);


    /**
     * 列表查询客商档案
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataCustomerViewDto}>
     */
    List<DataCustomerViewDto> queryList(DataCustomerQueryDto queryDto);

    /**
     * 分页查询客商档案
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataCustomerViewDto}>
     */
    PageInfo<DataCustomerViewDto> queryPage(DataCustomerQueryDto queryDto);

    /**
     * 根据条件查询客商信息
     * @param queryDto 查询dto
     * @return 客商详情
     */
    DataCustomerViewDto queryByModel(DataCustomerQueryDto queryDto);

    /**
     * 关联账户
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/14 14:52:20
     */
    Boolean relatedAccounts(DataCustomerModifyDto modifyDto);
}
