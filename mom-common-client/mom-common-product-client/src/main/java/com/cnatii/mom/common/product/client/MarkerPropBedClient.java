package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.MarkerPropBedClientFallback;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 唛架床次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_marker_prop_bed", contextId = "MarkerPropBedClient", fallback = MarkerPropBedClientFallback.class)
public interface MarkerPropBedClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询参数
     * @return 列表
     */
    @PostMapping("/queryList")
    List<MarkerPropBedViewDto> queryList(@RequestBody MarkerPropBedQueryDto queryDto);


    /**
     * 修改推送状态
     * @param modifyDto
     * @return
     */
    @PostMapping("/updatePushPushStatus")
    Boolean updatePushPushStatus(@RequestBody MarkerPropBedModifyDto modifyDto);

    /**
     * 拆分拉布剩余层数，新增床次
     * @param modifyDto
     * @return
     */
    @PostMapping("/splitFormBed")
    String splitFormBed(@RequestBody MarkerPropBedModifyDto modifyDto);

    /**
     * 多色任务唛架合并
     * @param modifyDto
     * @return
     */
    @PostMapping("/mergeMarkerPropFormBed")
    MarkerPropViewDto mergeMarkerPropFormBed(@RequestBody MarkerPropBedModifyDto modifyDto);



    /**
     * 删除和扣减多余的层数
     * @param modifyDto
     * @return
     */
    @PostMapping("/deleteAndDeductBedStorey")
    Boolean deleteAndDeductBedStorey(@RequestBody MarkerPropBedModifyDto modifyDto);

    /**
     *
     * @param bedQueryDto
     * @return
     */
    @PostMapping("/incrementalBedCode")
    Integer incrementalBedCode(@RequestBody MarkerPropBedQueryDto bedQueryDto);
}
