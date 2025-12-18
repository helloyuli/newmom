package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.data.biz.ReceiveWarehouseBiz;
import com.cnatii.mom.data.entity.ReceiveWarehouse;
import com.cnatii.mom.data.mapper.ReceiveWarehouseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 收货仓   feign控制器
 *
 * @author WangY
 * @date 2023/09/22
 */
@RestController
@RequestMapping("/remote/receiveWarehouse")
public class ReceiveWarehouseRemote {


    private final ReceiveWarehouseBiz biz;

    @Autowired
    public ReceiveWarehouseRemote(ReceiveWarehouseBiz biz) {
        this.biz = biz;
    }

    /**
     * 通过主键查询收货仓
     *
     * @param id id
     * @return {@link DataReceiveWarehouseViewDto}
     */
    @GetMapping("/queryById/{id}")
    public DataReceiveWarehouseViewDto queryById(@PathVariable("id") String id) {
        ReceiveWarehouse receiveWarehouse = biz.queryById(id);

        return ReceiveWarehouseMapper.INSTANCE.entity2ViewDto(receiveWarehouse);
    }


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataReceiveWarehouseViewDto}>
     */
    @PostMapping("/queryList")
    List<DataReceiveWarehouseViewDto> queryList(@RequestBody DataReceiveWarehouseQueryDto queryDto){
        List<ReceiveWarehouse> receiveWarehouseList = biz.queryList(queryDto);
        return ReceiveWarehouseMapper.INSTANCE.entityList2ViewDtoList(receiveWarehouseList);
    }
}
