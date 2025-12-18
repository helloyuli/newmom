package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailBiz;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.cnatii.mom.wms.service.FabricPickingService;
import com.cnatii.mom.wms.vo.output.FabricPickingGetVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @ClassName FabricPickingRemote
 * @Description
 * @Author fyname
 * @Date 2023-10-13 10:33
 * @Version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/remote/fabric_picking")
public class FabricPickingRemote {

    @Resource
    private FabricPickingService fabricPickingService;

    @Resource
    private FabricPickingBiz fabricPickingBiz;
    @Resource
    private FabricPickingDetailBiz fabricPickingDetailBiz;

    /**
     * 添加领料单
     *
     * @param fabricPickingAddDto
     * @return
     */
    @PostMapping("/add")
    public boolean add(@RequestBody FabricPickingAddDto fabricPickingAddDto) {
        log.info("FabricPickingRemote#add,请求参数信息为fabricPickingAddDto:{}", JsonUtils.toJsonString(fabricPickingAddDto));

        boolean flag = fabricPickingService.add(fabricPickingAddDto);

        return flag;
    }


    /**
     * 添加领料单
     *
     * @param fabricPickingAddDtoList
     * @return
     */
    @PostMapping("/addBatch")
    public boolean addBatch(@RequestBody List<FabricPickingAddDto> fabricPickingAddDtoList) {
        log.info("FabricPickingRemote#add,请求参数信息为fabricPickingAddDto:{}", JsonUtils.toJsonString(fabricPickingAddDtoList));

//        boolean flag = fabricPickingService.addBatch(fabricPickingAddDtoList);
        boolean flag = fabricPickingService.addBatchMaterial(fabricPickingAddDtoList);

        return flag;
    }


    /**
     * 获取领料单明细
     *
     * @param cropInfoQueryDto
     * @return
     */
    @PostMapping("/queryFabricPicking")
    public List<FabricPickingDetailViewDto> queryFabricPicking(@RequestBody FabricPickingQueryDto cropInfoQueryDto) {

        List<FabricPickingDetailViewDto> fabricPickingDetailViewDtoList = fabricPickingService.queryFabricPicking(cropInfoQueryDto);

        return fabricPickingDetailViewDtoList;
    }


    @PostMapping("/queryFabricPickingByInstructForm")
    public FabricPickingViewDto queryFabricPickingByInstructForm(@RequestBody FabricPickingQueryDto cropInfoQueryDto) {

        FabricPickingViewDto fabricPickingViewDto = fabricPickingService.queryFabricPickingByInstructForm(cropInfoQueryDto);

        return fabricPickingViewDto;
    }



    @PostMapping("/queryFabricPickingList")
    public List<FabricPickingViewDto> queryFabricPickingList(@RequestBody FabricPickingQueryDto cropInfoQueryDto) {

        List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(cropInfoQueryDto);
        if (CollUtil.isEmpty(fabricPickings)){
            return null;
        }

        return FabricPickingMapper.INSTANCE.entityList2ViewDtoList(fabricPickings);
    }

    /**
     * 添加领料单
     *
     * @param modifyDtos
     * @return
     */
    @PostMapping("/batchUpdate")
    public boolean batchUpdate(@RequestBody List<FabricPickingModifyDto> modifyDtos) {
        log.info("FabricPickingRemote#batchUpdate,请求参数信息为modifyDtos:{}", JsonUtils.toJsonString(modifyDtos));

        for (FabricPickingModifyDto modifyDto : modifyDtos) {
            boolean flag = fabricPickingBiz.update(modifyDto);
        }

        return true;
    }


    @PostMapping("/updateUsage")
    public void updateUsage(@RequestBody List<FabricPickingModifyDto> modifyDtos) {

        List<String> instructFormIdList = modifyDtos.stream().map(FabricPickingModifyDto::getInstructFormId).toList();

        List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(FabricPickingQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(fabricPickings)){
            return;
        }

        //更新领料单应用码数
        Map<String, FabricPickingModifyDto> pickingModifyDtoMap = modifyDtos.stream().collect(Collectors.toMap(FabricPickingModifyDto::getInstructFormId, Function.identity()));
        fabricPickings.forEach(f -> {
            FabricPickingModifyDto pickingModifyDto = pickingModifyDtoMap.get(f.getInstructFormId());
            f.setAppNumber(pickingModifyDto.getAppNumber());
        });
        fabricPickingBiz.updateBatchById(fabricPickings);

        //更新领料单明细应用码数
        Map<String, FabricPicking> fabricPickingMap = fabricPickings.stream().collect(Collectors.toMap(FabricPicking::getId, Function.identity()));
        List<String> fabricPickingIdList = fabricPickings.stream().map(FabricPicking::getId).toList();
        List<FabricPickingDetail> fabricPickingDetails = fabricPickingDetailBiz.queryList(FabricPickingDetailQueryDto.builder().fabricPickingIdList(fabricPickingIdList).build());
        if (CollUtil.isNotEmpty(fabricPickingDetails)){
            fabricPickingDetails.forEach(f -> {
                FabricPicking fabricPicking = fabricPickingMap.get(f.getFabricPickingId());
                f.setAppNumber(fabricPicking.getAppNumber());
                f.setAppCode(fabricPicking.getAppNumber());
            });
            fabricPickingDetailBiz.updateBatchById(fabricPickingDetails);
        }


    }
}
