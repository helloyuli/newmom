package com.cnatii.mom.wms.remote;

/**
 * @ClassName FabricPickingDetailItemRemote
 * @Description
 * @Author fyname
 * @Date 2023-10-19 14:24
 * @Version 1.0
 */

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.FabricPickingDetailItemBiz;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.cnatii.mom.wms.mapper.FabricPickingDetailItemMapper;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.cnatii.mom.wms.vo.output.FabricPickingDetailItemGetVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/remote/fabric_picking_detail_item")
public class FabricPickingDetailItemRemote {


    @Resource
    private FabricPickingDetailItemBiz fabricPickingDetailItemBiz;



    /**
     * 获取领料单明细对应的发货明细
     *
     * @param fabricPickingDetailItemBiz
     * @return
     */
    @PostMapping("/queryFabricPickingDetailItem")
    public List<FabricPickingDetailItemViewDto> queryFabricPickingDetailItem(@RequestBody FabricPickingDetailItemQueryDto fabricPickingDetailItemQueryDto) {

        List<FabricPickingDetailItem> fabricPickingDetailViewDtoList = fabricPickingDetailItemBiz.queryList(fabricPickingDetailItemQueryDto);

        List<FabricPickingDetailItemViewDto> getVoList = FabricPickingDetailItemMapper.INSTANCE.entityList2ViewDtoList(fabricPickingDetailViewDtoList);

        return getVoList;
    }


}
