
package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.cnatii.mom.wms.biz.WarehouseLocationBiz;
import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.cnatii.mom.wms.mapper.WarehouseLocationMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;



@Slf4j
@RestController
@RequestMapping("/remote/wms_warehouse_location")
public class WarehouseLocationRemote {

    @Resource
    private WarehouseLocationBiz warehouseLocationBiz;


    @PostMapping("/queryList")
    List<WarehouseLocationViewDto> queryList(@RequestBody WarehouseLocationQueryDto queryDto){
        List<WarehouseLocation> warehouseLocations = warehouseLocationBiz.queryList(queryDto);
        if (CollUtil.isEmpty(warehouseLocations)){
            return Collections.emptyList();
        }
        return WarehouseLocationMapper.INSTANCE.entityList2ViewDtoList(warehouseLocations);
    }


}
