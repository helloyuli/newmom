package com.cnatii.mom.crop.remote;

import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.crop.biz.DispatchBiz;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.mapper.DispatchMapper;
import com.cnatii.mom.crop.service.DispatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zhuangwj
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/dispatch")
public class DispatchRemote {

    private final DispatchService service;

    private final DispatchBiz dispatchBiz;
    /**
     * 配套统计
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/matingStatistic")
    public List<MatingStatisticViewDto> matingStatistic(@RequestBody MatingStatisticQueryDto queryDto) {
        return service.matingStatistic(queryDto);
    }

    /**
     * 裁片外发列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link CropDispatchViewDto}>
     */
    @PostMapping("/queryList")
    public List<CropDispatchViewDto> queryList(@RequestBody CropDispatchQueryDto queryDto){
        List<Dispatch> dispatches = dispatchBiz.queryList(queryDto);
        return DispatchMapper.INSTANCE.entityList2ViewDtoList(dispatches);
    }
}
