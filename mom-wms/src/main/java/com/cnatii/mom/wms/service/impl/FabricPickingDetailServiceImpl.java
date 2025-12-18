package com.cnatii.mom.wms.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.product.client.ProductCropPlanTimesClient;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailItemBiz;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.mapper.FabricPickingDetailMapper;
import com.cnatii.mom.wms.mapper.ProductCropPlanTimesFabMapper;
import com.cnatii.mom.wms.service.FabricPickingDetailService;
import com.cnatii.mom.wms.vo.input.CropInfoPostVo;
import com.cnatii.mom.wms.vo.output.*;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 领料单明细 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class FabricPickingDetailServiceImpl implements FabricPickingDetailService {


    @Resource
    private FabricPickingBiz fabricPickingBiz;

    @Resource
    private FabricPickingDetailBiz fabricPickingDetailBiz;

    @Resource
    private FabricPickingDetailItemBiz fabricPickingDetailItemBiz;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;

    @Override
    public PickingDetailViewVo queryFabricPicking(String id) {


        FabricPicking fabricPicking = fabricPickingBiz.queryById(id);
        if (fabricPicking == null){
            return null;
        }

        List<FabricPickingDetail> fabricPickingDetailList = fabricPickingDetailBiz.queryList(FabricPickingDetailQueryDto.builder().fabricPickingId(fabricPicking.getId()).build());

        if (CollectionUtil.isEmpty(fabricPickingDetailList)){
            return null;
        }

        fabricPickingDetailList.stream().forEach(fabricPickingDetail -> {
            fabricPickingDetail.setFabricPickingDetailItemViewDtos(fabricPickingDetailItemBiz.queryList(FabricPickingDetailItemQueryDto.builder().fabricPickingDetailId(fabricPickingDetail.getId()).build()));
        });

        List<FabricPickingDetailGetVo> fabricPickingDetailGetVoList = FabricPickingDetailMapper.INSTANCE.entityList2VoList(fabricPickingDetailList);


        ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto.builder().build();

        if (StrUtil.isNotBlank(fabricPicking.getCropPlanTimesId())){
            //任务单正常都是有裁剪计划裁次的id，不可能没有的
            timesQueryDto.setId(fabricPicking.getCropPlanTimesId());
        }else {
            //这段代码做冗余,正常的数据是不可能走到这里来的
            timesQueryDto.setCropCode(fabricPicking.getCropCode());
            timesQueryDto.setEqArticleNo(fabricPicking.getArticleNo());
            timesQueryDto.setEqPartCode(fabricPicking.getPartCode());

        }

        ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(timesQueryDto);

        if (productCropPlanTimesViewDto == null || CollectionUtil.isEmpty(productCropPlanTimesViewDto.getTimesDetailList())){
            return null;
        }

        CropPlanTimesGetVo cropPlanTimesGetVo = ProductCropPlanTimesFabMapper.INSTANCE.view2getVO(productCropPlanTimesViewDto);

        List<CropPlanTimesDetailGetVo> timesDetailList = cropPlanTimesGetVo.getTimesDetailList();
        //唛架长
        BigDecimal markerLength = timesDetailList.stream().map(CropPlanTimesDetailGetVo::getMarkerLength).reduce(BigDecimal.ZERO, BigDecimal::add);
        cropPlanTimesGetVo.setMarkerLength(markerLength);
        //裁次裁剪指令单的
        cropPlanTimesGetVo.setCropTimes(fabricPicking.getCropTimes());
        BigDecimal useMarker = timesDetailList.get(0).getUseMarker();
        cropPlanTimesGetVo.setUseMarker(useMarker);


        // 应用数重新赋值
//        for (FabricPickingDetailGetVo fabricPickingDetailGetVo : fabricPickingDetailGetVoList) {
//            fabricPickingDetailGetVo.setAppCode(cropPlanTimesGetVo.getUseMarker());
//            fabricPickingDetailGetVo.setAppNumber(cropPlanTimesGetVo.getUseMarker());
//        }


        PickingDetailViewVo pickingDetailViewVo = PickingDetailViewVo.builder().cropPlanTimesGetVo(cropPlanTimesGetVo).fabricPickingDetailGetVoList(fabricPickingDetailGetVoList).build();

        return pickingDetailViewVo;
    }
}
