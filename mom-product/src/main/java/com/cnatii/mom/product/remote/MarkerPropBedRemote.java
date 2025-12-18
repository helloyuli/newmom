
package com.cnatii.mom.product.remote;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.ProductInstructCropStatus;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.biz.MarkerPropBedBiz;
import com.cnatii.mom.product.biz.MarkerPropBiz;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.mapper.MarkerPropBedMapper;
import com.cnatii.mom.product.service.MarkerPropBedNumService;
import com.cnatii.mom.product.vo.input.MarkerPropBedSplitPutVo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * 唛架床次查询
 */
@RestController
@RequestMapping("/remote/product_marker_prop_bed")
public class MarkerPropBedRemote {
    @Resource
    private MarkerPropBedBiz markerPropBedBiz;
    @Resource
    private MarkerPropBedNumService bedNumService;

    @Resource
    private MarkerPropBiz markerPropBiz;


    /**
     * 查询列表
     *
     * @param queryDto 查询参数
     * @return 列表
     */
    @PostMapping("/queryList")
    List<MarkerPropBedViewDto> queryList(@RequestBody MarkerPropBedQueryDto queryDto){
        List<MarkerPropBed> markerPropBeds = markerPropBedBiz.queryList(queryDto);
        if (CollUtil.isEmpty(markerPropBeds)){
            return null;
        }
        return MarkerPropBedMapper.INSTANCE.entityList2ViewDtoList(markerPropBeds);
    }

    /**
     * 修改推送状态
     * @param modifyDto
     * @return
     */
    @PostMapping("/updatePushPushStatus")
    Boolean updatePushPushStatus(@RequestBody MarkerPropBedModifyDto modifyDto){
        List<MarkerPropBed> markerPropBedList = modifyDto.getIdList()
                .stream()
                .map(id -> MarkerPropBed.builder().id(id).cropPushStatus(modifyDto.getCropPushStatus()).build())
                .toList();
        boolean anyMatch = markerPropBedBiz.updateBatchById(markerPropBedList);


        List<MarkerPropBed> markerPropBeds = markerPropBedBiz.queryList(MarkerPropBedQueryDto.builder().idList(modifyDto.getIdList()).build());

        List<String> propIdList = markerPropBeds.stream().map(MarkerPropBed::getPropId).toList();
        List<MarkerPropBed> allPropBedList = markerPropBedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(propIdList).build());
        Map<String, List<MarkerPropBed>> propIdAndBedGroup =
                allPropBedList.stream().collect(Collectors.groupingBy(MarkerPropBed::getPropId));


        Boolean aTrue = Boolean.TRUE;
        propIdAndBedGroup.forEach((propId, bedList) -> {
            long cropPushCount = bedList.stream().filter(f -> f.getCropPushStatus().equals(Boolean.TRUE)).count();
            if (cropPushCount == 0){
                //都是待下发床次为 待下发
                markerPropBiz.updateById(MarkerProp.builder().id(propId).cropDetailStatus(ProductInstructCropStatus.WAIT_PUSH.getValue()).build());
            }else {
                //有已下发床次，未部分下发
                markerPropBiz.updateById(MarkerProp.builder().id(propId).cropDetailStatus(ProductInstructCropStatus.PART_PUSH.getValue()).build());
            }
        });

        return aTrue;
    }


    /**
     * 拆分拉布剩余层数，新增床次
     * @param modifyDto
     * @return
     */
    @PostMapping("/splitFormBed")
    String splitFormBed(@RequestBody MarkerPropBedModifyDto modifyDto){
        if (StrUtil.isBlank(modifyDto.getId())){
            throw new ServiceException("主键id必填");
        }

        MarkerPropBedSplitPutVo bedSplitPutVo = MarkerPropBedSplitPutVo.builder()
                .bedId(modifyDto.getId())
                .splitStorey(modifyDto.getSplitStorey())
                .oldBedStorey(modifyDto.getOldBedStorey())
                .splitOldArticleNo(modifyDto.getSplitOldArticleNo())
                .splitNewArticleNo(modifyDto.getSplitNewArticleNo())
                .bedCode(modifyDto.getBedCode())
                .build();
        return bedNumService.splitFormBed(bedSplitPutVo);
    }


    /**
     * 查询递增最大床次
     * @param bedQueryDto
     * @return
     */
    @PostMapping("/incrementalBedCode")
    Integer incrementalBedCode(@RequestBody MarkerPropBedQueryDto bedQueryDto){
        return bedNumService.incrementalBedCode(bedQueryDto);
    }

    /**
     * 多色任务唛架合并
     * @param modifyDto
     * @return
     */
    @PostMapping("/mergeMarkerPropFormBed")
    MarkerPropViewDto mergeMarkerPropFormBed(@RequestBody MarkerPropBedModifyDto modifyDto){

        return bedNumService.mergeMarkerPropFormBed(modifyDto);
    }

    /**
     * 删除和扣减多余的层数
     * @param modifyDto
     * @return
     */
    @PostMapping("/deleteAndDeductBedStorey")
    Boolean deleteAndDeductBedStorey(@RequestBody MarkerPropBedModifyDto modifyDto){
        return bedNumService.deleteAndDeductBedStorey(modifyDto);
    }
}
