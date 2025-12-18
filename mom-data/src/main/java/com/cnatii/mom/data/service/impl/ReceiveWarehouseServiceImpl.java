package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataReceiveWarehouseAddDto;
import com.cnatii.mom.common.data.dto.modify.DataReceiveWarehouseModifyDto;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.data.biz.ReceiveWarehouseBiz;
import com.cnatii.mom.data.entity.ReceiveWarehouse;
import com.cnatii.mom.data.mapper.ReceiveWarehouseMapper;
import com.cnatii.mom.data.service.ReceiveWarehouseService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 收货仓 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class ReceiveWarehouseServiceImpl implements ReceiveWarehouseService {


    private final ReceiveWarehouseBiz biz;

    @Autowired
    public ReceiveWarehouseServiceImpl(ReceiveWarehouseBiz biz) {
        this.biz = biz;
    }

    /**
     * 收货仓列表查询    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataReceiveWarehouseViewDto}>
     */
    @Override
    public List<DataReceiveWarehouseViewDto> queryList(DataReceiveWarehouseQueryDto queryDto) {

        List<ReceiveWarehouse> receiveWarehouseList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(receiveWarehouseList)) {
            return null;
        }
        List<DataReceiveWarehouseViewDto> viewDtoList = ReceiveWarehouseMapper.INSTANCE.entityList2ViewDtoList(receiveWarehouseList);
        initListResult(viewDtoList);

        return viewDtoList;
    }

    /**
     * 收货仓分页查询    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataReceiveWarehouseViewDto}>
     */
    @Override
    public PageInfo<DataReceiveWarehouseViewDto> queryPage(DataReceiveWarehouseQueryDto queryDto) {
        PageInfo<DataReceiveWarehouseViewDto> pageInfo = biz.queryReceiveWarehousePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 创建仓库
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createWareHouse(DataReceiveWarehouseAddDto addDto) {
        checkCode(addDto.getCode(), null);
        return biz.add(addDto);
    }

    /**
     * 修改收货仓
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyWareHouse(DataReceiveWarehouseModifyDto modifyDto) {
        checkCode(modifyDto.getCode(), modifyDto.getId());
        return biz.update(modifyDto);
    }


    /**
     * 校验代码
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId){
        List<ReceiveWarehouse> receiveWarehouseList = biz.queryList(DataReceiveWarehouseQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(receiveWarehouseList)) {
            throw new ServiceException("收货仓代码重复");
        }
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataReceiveWarehouseViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataReceiveWarehouseViewDto viewDto : viewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getCode()));
                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
                    viewDto.setNeedOperation(Boolean.TRUE);
                } else {
                    viewDto.setNeedOperation(Boolean.FALSE);
                }
            }
        }
    }
}
