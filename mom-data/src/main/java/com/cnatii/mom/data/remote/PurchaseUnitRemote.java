package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.data.dto.view.PurchaseUnitViewDto;
import com.cnatii.mom.data.biz.PurchaseUnitBiz;
import com.cnatii.mom.data.biz.UnitBiz;
import com.cnatii.mom.data.entity.PurchaseUnit;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.mapper.PurchaseUnitMapper;
import com.cnatii.mom.data.mapper.UnitMapper;
import com.cnatii.mom.data.service.UnitService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 计量单位采购单位关联 feign调用控制器
 *
 * @author WangY
 * @date 2023/09/24
 */
@RestController
@RequestMapping("/remote/data_purchase_unit")
public class PurchaseUnitRemote {

    @Resource
    private PurchaseUnitBiz purchaseUnitBiz;


    /**
     *  查询列表
     *
     * @param queryDto 查询DTO
     * @return {@link List }<{@link DataUnitViewDto }>
     */
    @PostMapping("/queryList")
    public List<PurchaseUnitViewDto> queryList(@RequestBody PurchaseUnitQueryDto queryDto) {
        List<PurchaseUnit> purchaseUnits = purchaseUnitBiz.queryList(queryDto);
        return PurchaseUnitMapper.INSTANCE.entityList2ViewDtoList(purchaseUnits);
    }

}
