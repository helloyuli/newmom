package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.data.biz.ComponentBiz;
import com.cnatii.mom.data.entity.Component;
import com.cnatii.mom.data.entity.Device;
import com.cnatii.mom.data.mapper.ComponentMapper;
import com.cnatii.mom.data.mapper.DeviceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author sxm
 * @describe
 * @date 2023/12/5 16:37
 */
@RestController
@RequestMapping("/remote/component")
public class ComponentRemote {
    private final ComponentBiz biz;

    @Autowired
    public ComponentRemote(ComponentBiz biz) {
        this.biz = biz;
    }

    /**
     * 查询
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryList")
    List<DataComponentViewDto> queryList(@RequestBody DataComponentQueryDto queryDto) {
        List<Component> componentList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(componentList)) {
            return null;
        }
        return ComponentMapper.INSTANCE.entityList2ViewDtoList(componentList);
    }

    /**
     * 通过主键查询部件信息
     *
     * @param id 身份证件
     * @return {@link DataComponentViewDto }
     */
    @GetMapping(value = "/queryById/{id}")
    DataComponentViewDto queryById(@PathVariable(name = "id") String id){
        Component component = biz.queryById(id);
        return ComponentMapper.INSTANCE.entity2ViewDto(component);
    }
}
