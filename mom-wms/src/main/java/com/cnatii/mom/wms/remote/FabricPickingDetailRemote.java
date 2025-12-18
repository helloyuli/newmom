package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailBiz;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.cnatii.mom.wms.mapper.FabricPickingDetailItemMapper;
import com.cnatii.mom.wms.mapper.FabricPickingDetailMapper;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.cnatii.mom.wms.service.FabricPickingService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName FabricPickingRemote
 * @Description
 * @Author fyname
 * @Date 2023-10-13 10:33
 * @Version 1.0
 */
@Slf4j
@RestController
@RequestMapping("remote/fabric_picking_detail")
public class FabricPickingDetailRemote {

    @Resource
    private FabricPickingDetailBiz fabricPickingDetailBiz;



    @PostMapping("/queryFabricPickingDetailList")
    public List<FabricPickingDetailViewDto> queryFabricPickingDetailList(@RequestBody FabricPickingDetailQueryDto queryDto) {

        List<FabricPickingDetail> fabricPickingDetails = fabricPickingDetailBiz.queryList(queryDto);
        if (CollUtil.isEmpty(fabricPickingDetails)){
            return null;
        }

        return FabricPickingDetailMapper.INSTANCE.entityList2ViewDtoList(fabricPickingDetails);
    }

}
