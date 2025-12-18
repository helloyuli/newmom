
package com.cnatii.mom.product.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.product.biz.MarkerPropBedNumBiz;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.cnatii.mom.product.mapper.MarkerPropBedNumMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * 唛架床次查询
 */
@RestController
@RequestMapping("/remote/product_marker_prop_bed_num")
public class MarkerPropBedNumRemote {
    @Resource
    private MarkerPropBedNumBiz markerPropBedNumBiz;


    /**
     * 查询列表
     *
     * @param queryDto 查询参数
     * @return 列表
     */
    @PostMapping("/queryList")
    List<MarkerPropBedNumViewDto> queryList(@RequestBody MarkerPropBedNumQueryDto queryDto){
        List<MarkerPropBedNum> markerPropBedNums = markerPropBedNumBiz.queryList(queryDto);
        if (CollUtil.isEmpty(markerPropBedNums)){
            return null;
        }
        return MarkerPropBedNumMapper.INSTANCE.entityList2ViewDtoList(markerPropBedNums);
    }
}
