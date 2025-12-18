package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.biz.DataSupplierBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.entity.Supplier;
import com.cnatii.mom.data.mapper.BrandMapper;
import com.cnatii.mom.data.mapper.DataSupplierMapper;
import com.cnatii.mom.data.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 品牌表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-06-07
 */
@RestController
@RequestMapping("/remote/data_supplier")
public class SupplierRemote {

    private final DataSupplierBiz biz;

    public SupplierRemote(DataSupplierBiz biz) {
        this.biz = biz;
    }

    /**
     * 根据条件查询品牌信息
     *
     * @param queryDto 查询dto
     * @return 品牌详情
     */
    @PostMapping(value = "/queryList")
    public List<DataSupplierViewDto> queryList(@RequestBody DataSupplierQueryDto queryDto) {
        List<Supplier> suppliers = biz.queryList(queryDto);
        if (suppliers == null) {
            return null;
        }
        return DataSupplierMapper.INSTANCE.entityList2ViewDtoList(suppliers);
    }
}
