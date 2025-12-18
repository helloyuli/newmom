
package com.cnatii.mom.product.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.biz.MarkerPropBiz;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.mapper.MarkerPropMapper;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * @Description:
 * @Author: sxm
 * @Date: 2024/4/26 10:40
 */
@RestController
@RequestMapping("/remote/product_marker_prop")
public class MarkerPropRemote {
    @Resource
    private MarkerPropBiz markerPropBiz;


    @PostMapping("/queryList")
    List<MarkerPropViewDto> queryList(@RequestBody MarkerPropQueryDto queryDto){
        List<MarkerProp> markerProps = markerPropBiz.queryList(queryDto);
        if (CollUtil.isEmpty(markerProps)){
            return null;
        }
        return MarkerPropMapper.INSTANCE.entityList2ViewDtoList(markerProps);
    }

}
