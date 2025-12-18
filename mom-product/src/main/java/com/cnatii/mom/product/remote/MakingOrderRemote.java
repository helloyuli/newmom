
package com.cnatii.mom.product.remote;


import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import com.cnatii.mom.product.biz.MakingOrderBiz;
import com.cnatii.mom.product.mapper.MakingOrderMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.*;


/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/product_making_order")
public class MakingOrderRemote {

    @Resource
    private MakingOrderBiz modelBiz;

    /**
     * 查询
     */
    @PostMapping(value = "/queryList")
    public List<MakingOrderViewDto> queryList(@RequestBody MakingOrderQueryDto queryDto) {
        return MakingOrderMapper.INSTANCE.entityList2ViewDtoList(modelBiz.queryList(queryDto));
    }
}
