package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.data.biz.UnitBiz;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.mapper.UnitMapper;
import com.cnatii.mom.data.service.UnitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 计量单位 feign调用控制器
 *
 * @author WangY
 * @date 2023/09/24
 */
@RestController
@RequestMapping("/remote/unit")
public class UnitRemote {

    private final UnitBiz biz;
    private final UnitService service;

    @Autowired
    public UnitRemote(UnitBiz biz, UnitService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 同步SAP数据
     *
     */
    @PostMapping("/syncSap")
    public void syncSap() {
        service.syncSap();
    }

    /**
     * 查询单位列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataUnitViewDto}>
     */
    @PostMapping("/queryUnitList")
    public List<DataUnitViewDto> queryUnitList(@RequestBody DataUnitQueryDto queryDto) {
        List<Unit> unitList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(unitList)) {
            return null;
        }
        return UnitMapper.INSTANCE.entityList2ViewDtoList(unitList);
    }


    /**
     * 通过主键查询单位列表
     *
     * @param id id
     * @return {@link DataUnitViewDto}
     */
    @GetMapping("/queryById/{id}")
    public DataUnitViewDto queryById(@PathVariable("id") String id) {
        Unit unit = biz.queryById(id);
        if (unit == null) {
            return null;
        }
        return UnitMapper.INSTANCE.entity2ViewDto(unit);
    }
}
